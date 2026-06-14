package com.tiyu.app.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.tiyu.app.data.local.dao.DailyMetricDao
import com.tiyu.app.data.local.dao.TrainingSessionDao
import com.tiyu.app.data.local.entity.DailyMetricEntity
import com.tiyu.app.data.local.entity.TrainingSessionEntity
import com.tiyu.app.domain.model.DashboardMetric
import com.tiyu.app.domain.model.TrainingSession
import com.tiyu.app.services.placeholders.CloudSyncService
import com.tiyu.app.services.placeholders.ReportService
import com.tiyu.app.services.sync.SyncResult
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

class TrainingRepository(
    private val trainingSessionDao: TrainingSessionDao,
    private val dailyMetricDao: DailyMetricDao,
    private val cloudSyncService: CloudSyncService,
    private val reportService: ReportService
) {
    fun observeMetrics(userId: Long): LiveData<List<DashboardMetric>> {
        return dailyMetricDao.observeLatestByUser(userId).map { item: DailyMetricEntity? ->
            val metric = item ?: DailyMetricEntity(
                userId = userId,
                metricDate = LocalDate.now(),
                distanceKm = 0.0,
                pushUps = 0,
                minutesActive = 0
            )
            listOf(
                DashboardMetric(
                    "Distancia total",
                    String.format(Locale.US, "%.1f km", metric.distanceKm),
                    "Meta diaria: 5.0 km"
                ),
                DashboardMetric(
                    "Flexiones",
                    metric.pushUps.toString(),
                    "Intensidad del ejercicio"
                ),
                DashboardMetric(
                    "Minutos activos",
                    metric.minutesActive.toString(),
                    reportService.currentStatus()
                )
            )
        }
    }

    fun observeLatestMetric(userId: Long): LiveData<DailyMetricEntity?> {
        return dailyMetricDao.observeLatestByUser(userId)
    }

    fun observeHistory(userId: Long): LiveData<List<TrainingSession>> {
        return trainingSessionDao.observeRecentByUser(userId).map { items: List<TrainingSessionEntity> ->
            items.map { entity -> mapSession(entity) }
        }
    }

    suspend fun seedDemoDataIfNeeded(userId: Long) {
        if (dailyMetricDao.countByUser(userId) == 0) {
            dailyMetricDao.insert(
                DailyMetricEntity(
                    userId = userId,
                    metricDate = LocalDate.now(),
                    distanceKm = 0.0,
                    pushUps = 0,
                    minutesActive = 0
                )
            )
        }
    }

    suspend fun getSessionsForDate(userId: Long, date: LocalDate): List<TrainingSessionEntity> {
        return trainingSessionDao.getByUserAndDate(userId, date)
    }

    suspend fun saveCompletedSession(
        userId: Long,
        durationMinutes: Int,
        distanceKm: Double,
        pushUps: Int,
        motionAvg: Float,
        startTimeEpochMs: Long
    ): SyncResult {
        val today = LocalDate.now()
        val title = when {
            distanceKm >= 0.1 -> "Caminata"
            pushUps > 0 -> "Flexiones"
            motionAvg > 1.5f -> "Movilidad"
            else -> "Actividad mixta"
        }
        val icon = when (title) {
            "Caminata" -> "walk"
            "Flexiones" -> "pushup"
            else -> "movement"
        }

        val session = TrainingSessionEntity(
            userId = userId,
            title = title,
            durationMinutes = durationMinutes,
            distanceKm = distanceKm,
            repetitions = pushUps,
            activityDate = today,
            icon = icon,
            startTimeEpochMs = startTimeEpochMs,
            motionAverage = motionAvg
        )
        trainingSessionDao.insert(session)

        val existing = dailyMetricDao.getByUserAndDate(userId, today)
        val dailyMetric = DailyMetricEntity(
            id = existing?.id ?: 0,
            userId = userId,
            metricDate = today,
            distanceKm = (existing?.distanceKm ?: 0.0) + distanceKm,
            pushUps = (existing?.pushUps ?: 0) + pushUps,
            minutesActive = (existing?.minutesActive ?: 0) + durationMinutes
        )
        dailyMetricDao.insert(dailyMetric)

        return cloudSyncService.syncTrainingSession(session, dailyMetric)
    }

    private fun mapSession(entity: TrainingSessionEntity): TrainingSession {
        val timeLabel = if (entity.startTimeEpochMs > 0L) {
            java.time.Instant.ofEpochMilli(entity.startTimeEpochMs)
                .atZone(java.time.ZoneId.systemDefault())
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale("es", "SV")))
        } else {
            entity.activityDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale("es", "SV")))
        }
        return TrainingSession(
            id = entity.id,
            title = entity.title,
            detail = buildString {
                append(entity.durationMinutes)
                append(" min")
                if (entity.distanceKm > 0) {
                    append(" - ")
                    append(String.format(Locale.US, "%.1f km", entity.distanceKm))
                }
                if (entity.repetitions > 0) {
                    append(" - ")
                    append(entity.repetitions)
                    append(" reps")
                }
            },
            dayLabel = timeLabel,
            durationLabel = "${entity.durationMinutes} min",
            iconRes = when (entity.icon) {
                "walk" -> android.R.drawable.ic_menu_directions
                "pushup" -> android.R.drawable.checkbox_on_background
                else -> android.R.drawable.ic_menu_compass
            },
            repetitions = entity.repetitions
        )
    }
}
