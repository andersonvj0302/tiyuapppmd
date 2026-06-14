package com.tiyu.app.services.placeholders

import com.tiyu.app.BuildConfig

interface VoiceControlService {
    fun startListening(): String
    fun stopListening(): String
}

interface LocationTrackingService {
    fun currentStatus(): String
}

interface MotionTrackingService {
    fun currentStatus(): String
}

interface CloudSyncService {
    fun currentStatus(): String
    suspend fun syncTrainingSession(
        session: com.tiyu.app.data.local.entity.TrainingSessionEntity,
        dailyMetric: com.tiyu.app.data.local.entity.DailyMetricEntity?
    ): com.tiyu.app.services.sync.SyncResult
}

interface ReportService {
    fun currentStatus(): String
}

class PlaceholderVoiceControlService : VoiceControlService {
    override fun startListening(): String = "Comandos de voz pendientes de integrar"
    override fun stopListening(): String = "Escucha detenida"
}

class PlaceholderLocationTrackingService : LocationTrackingService {
    override fun currentStatus(): String = "GPS preparado para fase 2"
}

class PlaceholderMotionTrackingService : MotionTrackingService {
    override fun currentStatus(): String = "Sensores de movimiento pendientes"
}

class PlaceholderCloudSyncService : CloudSyncService {
    override fun currentStatus(): String {
        return if (BuildConfig.FIREBASE_PROJECT_ID == "PENDING_CONFIG") {
            "Firebase pendiente de configurar"
        } else {
            "Firebase configurado"
        }
    }

    override suspend fun syncTrainingSession(
        session: com.tiyu.app.data.local.entity.TrainingSessionEntity,
        dailyMetric: com.tiyu.app.data.local.entity.DailyMetricEntity?
    ): com.tiyu.app.services.sync.SyncResult {
        return com.tiyu.app.services.sync.SyncResult.Skipped("Firebase pendiente de configurar")
    }
}

class PlaceholderReportService : ReportService {
    override fun currentStatus(): String {
        return if (BuildConfig.SENDGRID_BASE_URL == "PENDING_CONFIG") {
            "Servicio de reportes y correo pendiente"
        } else {
            "Servicio remoto listo"
        }
    }
}
