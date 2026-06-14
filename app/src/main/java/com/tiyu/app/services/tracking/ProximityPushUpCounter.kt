package com.tiyu.app.services.tracking

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.SystemClock

class ProximityPushUpCounter(
    context: Context,
    private val isStationary: () -> Boolean,
    private val onPushUp: () -> Unit
) : SensorEventListener {

    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val proximitySensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY)
    private var wasNear = false
    private var lastCountAt = 0L

    fun start() {
        proximitySensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    fun stop() {
        sensorManager.unregisterListener(this)
        wasNear = false
        lastCountAt = 0L
    }

    override fun onSensorChanged(event: SensorEvent) {
        if (!isStationary()) {
            wasNear = false
            return
        }

        val distance = event.values.firstOrNull() ?: return
        val maxRange = proximitySensor?.maximumRange ?: 5f
        val isNear = distance < maxRange * SensorCalibration.PROXIMITY_NEAR_RATIO

        if (isNear && !wasNear) {
            wasNear = true
        } else if (!isNear && wasNear) {
            wasNear = false
            val now = SystemClock.elapsedRealtime()
            if (now - lastCountAt >= SensorCalibration.PROXIMITY_MIN_CYCLE_MS) {
                lastCountAt = now
                onPushUp()
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
}
