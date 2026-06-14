package com.tiyu.app.services.report

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.tiyu.app.R

object ReportNotificationHelper {
    private const val CHANNEL_ID = "tiyu_daily_report"
    private const val FCM_CHANNEL_ID = "tiyu_fcm_reports"
    private const val NOTIFICATION_ID = 4001
    private const val FCM_NOTIFICATION_ID = 4002

    fun show(context: Context, result: ReportResult) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        createChannels(context, manager)

        val (title, text) = when (result) {
            is ReportResult.Success -> {
                if (result.emailSent) {
                    context.getString(R.string.report_fcm_title) to context.getString(R.string.report_fcm_body)
                } else {
                    "Reporte generado" to result.message
                }
            }
            is ReportResult.Skipped -> "Reporte omitido" to result.message
            is ReportResult.Error -> "Error en reporte" to result.message
        }

        postNotification(context, manager, CHANNEL_ID, NOTIFICATION_ID, title, text)
    }

    fun showFcmMessage(context: Context, title: String, body: String) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        createChannels(context, manager)
        postNotification(context, manager, FCM_CHANNEL_ID, FCM_NOTIFICATION_ID, title, body)
    }

    private fun postNotification(
        context: Context,
        manager: NotificationManager,
        channelId: String,
        notificationId: Int,
        title: String,
        text: String
    ) {
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_email)
            .setContentTitle(title)
            .setContentText(text)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setAutoCancel(true)
            .build()

        manager.notify(notificationId, notification)
    }

    private fun createChannels(context: Context, manager: NotificationManager) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            manager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL_ID,
                    context.getString(R.string.report_channel_name),
                    NotificationManager.IMPORTANCE_DEFAULT
                )
            )
            manager.createNotificationChannel(
                NotificationChannel(
                    FCM_CHANNEL_ID,
                    context.getString(R.string.report_fcm_channel_name),
                    NotificationManager.IMPORTANCE_DEFAULT
                )
            )
        }
    }
}
