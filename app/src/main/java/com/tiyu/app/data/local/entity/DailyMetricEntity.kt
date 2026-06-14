package com.tiyu.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "daily_metrics")
data class DailyMetricEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long,
    val metricDate: LocalDate,
    val distanceKm: Double,
    val pushUps: Int,
    val minutesActive: Int
)
