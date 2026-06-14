package com.tiyu.app.services.voice

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.SystemClock
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import java.util.Locale

class VoiceCommandManager(
    private val context: Context,
    private val onCommand: (VoiceCommand) -> Unit,
    private val onStatus: (String) -> Unit = {},
    private val isTrackingActive: () -> Boolean = { false }
) : RecognitionListener {

    enum class VoiceCommand {
        START,
        STOP
    }

    private var speechRecognizer: SpeechRecognizer? = null
    private var listening = false
    private var lastCommandAt = 0L
    private var lastCommand: VoiceCommand? = null

    fun isAvailable(): Boolean = SpeechRecognizer.isRecognitionAvailable(context)

    fun startListening() {
        if (listening) return
        if (!isAvailable()) {
            onStatus("Reconocimiento de voz no disponible en este dispositivo")
            return
        }

        listening = true
        speechRecognizer?.destroy()
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context).apply {
            setRecognitionListener(this@VoiceCommandManager)
        }
        updateIdleStatus()
        listenAgain()
    }

    fun stopListening() {
        listening = false
        speechRecognizer?.cancel()
        speechRecognizer?.destroy()
        speechRecognizer = null
    }

    private fun listenAgain() {
        if (!listening) return
        val recognizer = speechRecognizer ?: return
        recognizer.cancel()
        recognizer.startListening(buildRecognizerIntent())
    }

    private fun buildRecognizerIntent(): Intent {
        return Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "es")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 1200L)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 1200L)
        }
    }

    override fun onReadyForSpeech(params: Bundle?) = Unit

    override fun onBeginningOfSpeech() {
        if (!isTrackingActive()) {
            onStatus("Te estoy escuchando...")
        }
    }

    override fun onRmsChanged(rmsdB: Float) = Unit

    override fun onBufferReceived(buffer: ByteArray?) = Unit

    override fun onEndOfSpeech() = Unit

    override fun onError(error: Int) {
        if (listening) listenAgain()
    }

    override fun onResults(results: Bundle?) {
        handlePhrases(results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION).orEmpty())
        if (listening) listenAgain()
    }

    override fun onPartialResults(partialResults: Bundle?) {
        val phrase = partialResults
            ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
            ?.firstOrNull()
            .orEmpty()

        if (phrase.isNotBlank() && !isTrackingActive()) {
            onStatus("Escuchado: $phrase")
        }

        handlePhrases(listOf(phrase))
    }

    override fun onEvent(eventType: Int, params: Bundle?) = Unit

    private fun handlePhrases(phrases: List<String>) {
        phrases.forEach { phrase ->
            parseCommand(phrase)?.let { command ->
                dispatchCommand(command)
                return
            }
        }
    }

    private fun dispatchCommand(command: VoiceCommand) {
        val now = SystemClock.elapsedRealtime()
        if (command == lastCommand && now - lastCommandAt < 2500L) return

        lastCommand = command
        lastCommandAt = now
        onCommand(command)
        onStatus(
            if (command == VoiceCommand.START) {
                "Comando detectado: Iniciar control"
            } else {
                "Comando detectado: Finalizar control"
            }
        )
    }

    private fun updateIdleStatus() {
        onStatus(
            if (isTrackingActive()) {
                "Control activo. Di Finalizar control para terminar."
            } else {
                "Escuchando... di Iniciar control"
            }
        )
    }

    companion object {
        fun parseCommand(rawText: String): VoiceCommand? {
            val text = rawText
                .lowercase(Locale.getDefault())
                .replace("á", "a")
                .replace("é", "e")
                .replace("í", "i")
                .replace("ó", "o")
                .replace("ú", "u")
                .trim()

            if (text.isBlank()) return null

            val wantsStart = listOf("iniciar", "inicia", "comenzar", "comienza", "empezar", "empieza", "start")
                .any { text.contains(it) }
            val wantsStop = listOf("finalizar", "finaliza", "terminar", "termina", "detener", "deten", "parar", "para")
                .any { text.contains(it) }
            val mentionsControl = text.contains("control")

            return when {
                wantsStop && (mentionsControl || text.length <= 16) -> VoiceCommand.STOP
                wantsStart && (mentionsControl || text.length <= 16) -> VoiceCommand.START
                else -> null
            }
        }
    }
}
