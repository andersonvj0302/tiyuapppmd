package com.tiyu.app.services.tracking

import android.content.Context
import android.os.Handler
import android.os.Looper
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.tiyu.app.data.repository.TrainingRepository
import com.tiyu.app.domain.model.TrackingState
import com.tiyu.app.services.sync.SyncResult
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class ActivityTrackingManager(
    private val context: Context,
    private val trainingRepository: TrainingRepository
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val mainHandler = Handler(Looper.getMainLooper())

    private val _state = MutableLiveData(TrackingState())
    val state: LiveData<TrackingState> = _state

    private val _syncMessage = MutableLiveData<String?>()
    val syncMessage: LiveData<String?> = _syncMessage

    private var locationTracker: LocationTracker? = null
    private var motionTracker: MotionSensorTracker? = null
    private var proximityCounter: ProximityPushUpCounter? = null

    private var startTimeMs = 0L
    private var sessionDistanceKm = 0.0
    private var sessionPushUps = 0
    private var currentSpeedMs = 0f
    private var motionSum = 0f
    private var motionCount = 0
    private var elapsedRunnable: Runnable? = null
    private var isActiveSession = false

    fun startTracking(userId: Long): Boolean {
        if (isActiveSession || userId <= 0L) return false

        isActiveSession = true
        sessionDistanceKm = 0.0
        sessionPushUps = 0
        motionSum = 0f
        motionCount = 0
        currentSpeedMs = 0f
        startTimeMs = System.currentTimeMillis()

        publishState(isActive = true)

        locationTracker = LocationTracker(context) { distanceKm, speedMs ->
            currentSpeedMs = speedMs
            sessionDistanceKm = distanceKm
            publishState(isActive = true)
        }.also { it.start() }

        motionTracker = MotionSensorTracker(context) { intensity ->
            motionSum += intensity
            motionCount++
            publishState(isActive = true, motionIntensity = intensity)
        }.also { it.start() }

        proximityCounter = ProximityPushUpCounter(
            context = context,
            isStationary = { currentSpeedMs < SensorCalibration.STATIONARY_SPEED_MS },
            onPushUp = {
                sessionPushUps++
                publishState(isActive = true)
            }
        ).also { it.start() }

        startElapsedTimer()
        return true
    }

    fun stopTracking(userId: Long): Boolean {
        if (!isActiveSession || userId <= 0L) return false

        isActiveSession = false
        stopSensors()
        stopElapsedTimer()

        val durationMinutes = ((System.currentTimeMillis() - startTimeMs) / 60_000L)
            .toInt()
            .coerceAtLeast(1)
        val motionAvg = if (motionCount > 0) motionSum / motionCount else 0f
        val capturedStartTime = startTimeMs

        scope.launch {
            val syncResult = trainingRepository.saveCompletedSession(
                userId = userId,
                durationMinutes = durationMinutes,
                distanceKm = sessionDistanceKm,
                pushUps = sessionPushUps,
                motionAvg = motionAvg,
                startTimeEpochMs = capturedStartTime
            )
            _syncMessage.postValue(syncResult.toMessage())
        }

        startTimeMs = 0L
        _state.postValue(TrackingState())
        return true
    }

    fun toggleTracking(userId: Long): Boolean {
        return if (isActiveSession) {
            stopTracking(userId)
        } else {
            startTracking(userId)
        }
    }

    fun isTrackingActive(): Boolean = isActiveSession

    private fun startElapsedTimer() {
        elapsedRunnable = object : Runnable {
            override fun run() {
                if (isActiveSession) {
                    publishState(isActive = true)
                    mainHandler.postDelayed(this, 1000L)
                }
            }
        }
        mainHandler.post(elapsedRunnable!!)
    }

    private fun stopElapsedTimer() {
        elapsedRunnable?.let { mainHandler.removeCallbacks(it) }
        elapsedRunnable = null
    }

    private fun stopSensors() {
        locationTracker?.stop()
        motionTracker?.stop()
        proximityCounter?.stop()
        locationTracker = null
        motionTracker = null
        proximityCounter = null
    }

    private fun publishState(
        isActive: Boolean,
        motionIntensity: Float = _state.value?.motionIntensity ?: 0f
    ) {
        val elapsedMinutes = if (startTimeMs > 0L) {
            ((System.currentTimeMillis() - startTimeMs) / 60_000L).toInt()
        } else {
            0
        }

        val elapsedSeconds = if (startTimeMs > 0L) {
            ((System.currentTimeMillis() - startTimeMs) / 1000L).toInt()
        } else {
            0
        }

        _state.postValue(
            TrackingState(
                isActive = isActive,
                distanceKm = sessionDistanceKm,
                pushUps = sessionPushUps,
                speedKmh = currentSpeedMs * 3.6f,
                motionIntensity = motionIntensity,
                elapsedMinutes = elapsedMinutes,
                elapsedSeconds = elapsedSeconds
            )
        )
    }
}

private fun SyncResult.toMessage(): String {
    return when (this) {
        SyncResult.Success -> "Datos sincronizados con Firebase"
        is SyncResult.Skipped -> reason
        is SyncResult.Error -> message
    }
}
