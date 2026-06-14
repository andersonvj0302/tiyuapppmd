package com.tiyu.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "training_sessions")
data class TrainingSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long,
    val title: String,
    val durationMinutes: Int,
    val distanceKm: Double,
    val repetitions: Int,
    val activityDate: LocalDate,
    val icon: String,
    val startTimeEpochMs: Long = 0L,
    val motionAverage: Float = 0f
)
