package com.tiyu.app.domain.model

data class TrackingState(
    val isActive: Boolean = false,
    val distanceKm: Double = 0.0,
    val pushUps: Int = 0,
    val speedKmh: Float = 0f,
    val motionIntensity: Float = 0f,
    val elapsedMinutes: Int = 0,
    val elapsedSeconds: Int = 0
)
