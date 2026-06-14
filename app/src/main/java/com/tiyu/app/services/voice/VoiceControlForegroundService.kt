package com.tiyu.app.services.voice

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import android.os.SystemClock
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.core.app.NotificationCompat
import com.tiyu.app.R
import com.tiyu.app.TiyuApplication
import com.tiyu.app.services.voice.VoiceEventBus

class VoiceControlForegroundService : Service(), RecognitionListener {

    private var speechRecognizer: SpeechRecognizer? = null
    private var userId: Long = 0L
    private var shouldListen = false
    private var lastCommandAt = 0L
    private var lastCommand: VoiceCommandManager.VoiceCommand? = null

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        if (SpeechRecognizer.isRecognitionAvailable(this)) {
            speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this).apply {
                setRecognitionListener(this@VoiceControlForegroundService)
            }
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> {
                userId = intent.getLongExtra(EXTRA_USER_ID, 0L)
                shouldListen = true
                startForeground(NOTIFICATION_ID, buildNotification(getString(R.string.voice_listening)))
                VoiceEventBus.emit(VoiceEvent.Status(getString(R.string.voice_commands_hint)))
                startListening()
            }
            ACTION_STOP -> {
                shouldListen = false
                speechRecognizer?.cancel()
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
            }
        }
        return START_STICKY
    }

    override fun onDestroy() {
        shouldListen = false
        speechRecognizer?.destroy()
        speechRecognizer = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onReadyForSpeech(params: Bundle?) = Unit

    override fun onBeginningOfSpeech() {
        VoiceEventBus.emit(VoiceEvent.Status("Te estoy escuchando..."))
    }

    override fun onRmsChanged(rmsdB: Float) = Unit

    override fun onBufferReceived(buffer: ByteArray?) = Unit

    override fun onEndOfSpeech() = Unit

    override fun onError(error: Int) {
        if (shouldListen) startListening()
    }

    override fun onResults(results: Bundle?) {
        handlePhrases(results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION).orEmpty())
        if (shouldListen) startListening()
    }

    override fun onPartialResults(partialResults: Bundle?) {
        val phrase = partialResults
            ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
            ?.firstOrNull()
            .orEmpty()
        if (phrase.isNotBlank()) {
            VoiceEventBus.emit(VoiceEvent.Status("Escuchado: $phrase"))
        }
        handlePhrases(listOf(phrase))
    }

    override fun onEvent(eventType: Int, params: Bundle?) = Unit

    private fun handlePhrases(phrases: List<String>) {
        phrases.forEach { phrase ->
            VoiceCommandManager.parseCommand(phrase)?.let { command ->
                dispatchCommand(command)
                return
            }
        }
    }

    private fun dispatchCommand(command: VoiceCommandManager.VoiceCommand) {
        val now = SystemClock.elapsedRealtime()
        if (command == lastCommand && now - lastCommandAt < com.tiyu.app.services.tracking.SensorCalibration.VOICE_COMMAND_COOLDOWN_MS) {
            return
        }

        lastCommand = command
        lastCommandAt = now
        VoiceEventBus.emit(VoiceEvent.Command(command))

        val manager = (application as TiyuApplication).appContainer.activityTrackingManager
        when (command) {
            VoiceCommandManager.VoiceCommand.START -> manager.startTracking(userId)
            VoiceCommandManager.VoiceCommand.STOP -> manager.stopTracking(userId)
        }
    }

    private fun startListening() {
        val recognizer = speechRecognizer ?: return
        recognizer.cancel()
        recognizer.startListening(
            Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "es")
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5)
                putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 1200L)
                putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 1200L)
            }
        )
    }

    private fun buildNotification(content: String): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(getString(R.string.app_name))
            .setContentText(content)
            .setSmallIcon(android.R.drawable.ic_btn_speak_now)
            .setOngoing(true)
            .build()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                getString(R.string.voice_channel_name),
                NotificationManager.IMPORTANCE_LOW
            )
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }

    companion object {
        const val ACTION_START = "com.tiyu.app.action.START_VOICE"
        const val ACTION_STOP = "com.tiyu.app.action.STOP_VOICE"
        const val EXTRA_USER_ID = "extra_user_id"
        private const val CHANNEL_ID = "tiyu_voice_control"
        private const val NOTIFICATION_ID = 1001

        fun start(context: Context, userId: Long) {
            val intent = Intent(context, VoiceControlForegroundService::class.java).apply {
                action = ACTION_START
                putExtra(EXTRA_USER_ID, userId)
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }

        fun stop(context: Context) {
            val intent = Intent(context, VoiceControlForegroundService::class.java).apply {
                action = ACTION_STOP
            }
            context.startService(intent)
        }
    }
}
