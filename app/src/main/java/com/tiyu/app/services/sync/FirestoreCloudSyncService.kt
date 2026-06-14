package com.tiyu.app.services.sync

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.tiyu.app.BuildConfig
import com.tiyu.app.data.local.entity.DailyMetricEntity
import com.tiyu.app.data.local.entity.TrainingSessionEntity
import com.tiyu.app.services.placeholders.CloudSyncService
import com.google.firebase.FirebaseApp
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class FirestoreCloudSyncService(
    private val context: Context
) : CloudSyncService {

    override fun currentStatus(): String {
        return when {
            !isFirebaseConfigured() -> "Firebase pendiente: agrega google-services.json"
            !isOnline() -> "Sin internet. Datos guardados solo en el telefono"
            else -> "Firebase listo para sincronizar"
        }
    }

    override suspend fun syncTrainingSession(
        session: TrainingSessionEntity,
        dailyMetric: DailyMetricEntity?
    ): SyncResult {
        if (!isFirebaseConfigured()) {
            return SyncResult.Skipped("Firebase no configurado")
        }
        if (!isOnline()) {
            return SyncResult.Skipped("Sin conexion a internet")
        }

        return withContext(Dispatchers.IO) {
            try {
                val payload = hashMapOf(
                    "userId" to session.userId,
                    "title" to session.title,
                    "durationMinutes" to session.durationMinutes,
                    "distanceKm" to session.distanceKm,
                    "repetitions" to session.repetitions,
                    "activityDate" to session.activityDate.toString(),
                    "icon" to session.icon,
                    "startTimeEpochMs" to session.startTimeEpochMs,
                    "motionAverage" to session.motionAverage,
                    "dailyDistanceKm" to (dailyMetric?.distanceKm ?: 0.0),
                    "dailyPushUps" to (dailyMetric?.pushUps ?: 0),
                    "dailyMinutesActive" to (dailyMetric?.minutesActive ?: 0),
                    "syncedAt" to System.currentTimeMillis()
                )

                FirebaseFirestore.getInstance()
                    .collection(COLLECTION_SESSIONS)
                    .add(payload)
                    .await()

                SyncResult.Success
            } catch (exception: Exception) {
                SyncResult.Error(exception.message ?: "Error de sincronizacion")
            }
        }
    }

    private fun isFirebaseConfigured(): Boolean {
        if (BuildConfig.FIREBASE_PROJECT_ID == "PENDING_CONFIG") return false
        return FirebaseApp.getApps(context).isNotEmpty()
    }

    private fun isOnline(): Boolean {
        val manager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = manager.activeNetwork ?: return false
        val capabilities = manager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    private companion object {
        const val COLLECTION_SESSIONS = "training_sessions"
    }
}

sealed class SyncResult {
    data object Success : SyncResult()
    data class Skipped(val reason: String) : SyncResult()
    data class Error(val message: String) : SyncResult()
}
