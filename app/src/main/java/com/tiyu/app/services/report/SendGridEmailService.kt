package com.tiyu.app.services.report

import android.util.Base64
import com.tiyu.app.BuildConfig
import com.tiyu.app.services.report.api.SendGridAttachment
import com.tiyu.app.services.report.api.SendGridContent
import com.tiyu.app.services.report.api.SendGridEmailAddress
import com.tiyu.app.services.report.api.SendGridMailRequest
import com.tiyu.app.services.report.api.SendGridPersonalization
import com.tiyu.app.services.report.api.SendGridRetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.time.LocalDate

class SendGridEmailService {

    suspend fun sendReport(
        recipientEmail: String,
        username: String,
        date: LocalDate,
        reportFile: File
    ): Result<Unit> = withContext(Dispatchers.IO) {
        if (BuildConfig.SENDGRID_API_KEY == "PENDING_CONFIG") {
            return@withContext Result.failure(IllegalStateException("SendGrid pendiente de configurar"))
        }

        if (recipientEmail.isBlank()) {
            return@withContext Result.failure(IllegalStateException("Correo del usuario no registrado"))
        }

        val fromEmail = if (BuildConfig.REPORT_FROM_EMAIL != "PENDING_CONFIG") {
            BuildConfig.REPORT_FROM_EMAIL
        } else {
            "noreply@tiyu.app"
        }

        val attachmentContent = Base64.encodeToString(reportFile.readBytes(), Base64.NO_WRAP)
        val request = SendGridMailRequest(
            personalizations = listOf(
                SendGridPersonalization(
                    to = listOf(SendGridEmailAddress(recipientEmail))
                )
            ),
            from = SendGridEmailAddress(fromEmail),
            subject = "Reporte diario Tiyu - $date",
            content = listOf(
                SendGridContent(
                    type = "text/plain",
                    value = "Hola $username,\n\nAdjunto encontraras tu reporte diario de actividad en Tiyu.\n\nSaludos,\nEquipo Tiyu"
                )
            ),
            attachments = listOf(
                SendGridAttachment(
                    content = attachmentContent,
                    type = "application/vnd.ms-excel",
                    filename = reportFile.name
                )
            )
        )

        runCatching {
            val response = SendGridRetrofitClient.api.sendMail(
                authorization = "Bearer ${BuildConfig.SENDGRID_API_KEY}",
                body = request
            )
            if (!response.isSuccessful) {
                val errorBody = response.errorBody()?.string().orEmpty()
                throw IllegalStateException(
                    "SendGrid respondio ${response.code()}${if (errorBody.isNotBlank()) ": $errorBody" else ""}"
                )
            }
        }
    }
}
