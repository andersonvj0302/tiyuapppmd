package com.tiyu.app.services.report

import com.tiyu.app.data.local.dao.TrainingSessionDao
import com.tiyu.app.data.local.dao.UserDao
import com.tiyu.app.services.placeholders.ReportService
import java.time.LocalDate

class DailyReportService(
    private val trainingSessionDao: TrainingSessionDao,
    private val userDao: UserDao,
    private val excelReportGenerator: ExcelReportGenerator,
    private val emailService: SendGridEmailService
) : ReportService {

    override fun currentStatus(): String {
        return if (com.tiyu.app.BuildConfig.SENDGRID_API_KEY == "PENDING_CONFIG") {
            "Reporte diario programado a las 23:59 (correo pendiente)"
        } else {
            "Reporte diario programado a las 23:59"
        }
    }

    suspend fun runDailyReport(userId: Long, date: LocalDate = LocalDate.now()): ReportResult {
        if (userId <= 0L) {
            return ReportResult.Skipped("No hay sesion activa para generar reporte")
        }

        val user = userDao.getById(userId)
            ?: return ReportResult.Skipped("Usuario no encontrado")

        return try {
            val sessions = trainingSessionDao.getByUserAndDate(userId, date)
            val file = excelReportGenerator.generate(userId, date, sessions)

            val emailResult = emailService.sendReport(
                recipientEmail = user.email,
                username = user.username,
                date = date,
                reportFile = file
            )

            if (emailResult.isSuccess) {
                ReportResult.Success(
                    file = file,
                    emailSent = true,
                    message = "Reporte enviado a ${user.email}"
                )
            } else {
                ReportResult.Success(
                    file = file,
                    emailSent = false,
                    message = emailResult.exceptionOrNull()?.message ?: "Reporte guardado localmente"
                )
            }
        } catch (error: Exception) {
            ReportResult.Error(error.message ?: "No se pudo generar el reporte")
        }
    }
}
