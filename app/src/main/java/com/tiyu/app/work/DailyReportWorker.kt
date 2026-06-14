package com.tiyu.app.work

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.tiyu.app.TiyuApplication
import com.tiyu.app.services.report.ReportNotificationHelper
import com.tiyu.app.services.report.ReportResult

class DailyReportWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val app = applicationContext as TiyuApplication
        val userId = app.appContainer.authRepository.getLoggedInUserId()
        if (userId <= 0L) {
            return Result.success()
        }

        val reportResult = app.appContainer.dailyReportService.runDailyReport(userId)
        ReportNotificationHelper.show(applicationContext, reportResult)

        return when (reportResult) {
            is ReportResult.Error -> Result.retry()
            else -> Result.success()
        }
    }
}
