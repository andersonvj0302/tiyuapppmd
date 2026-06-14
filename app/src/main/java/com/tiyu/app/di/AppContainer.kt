package com.tiyu.app.di

import android.content.Context
import com.tiyu.app.data.local.TiyuDatabase
import com.tiyu.app.data.repository.AuthRepository
import com.tiyu.app.data.repository.TrainingRepository
import com.tiyu.app.services.firebase.FcmTokenManager
import com.tiyu.app.services.firebase.FirebaseAuthService
import com.tiyu.app.services.report.DailyReportService
import com.tiyu.app.services.report.ExcelReportGenerator
import com.tiyu.app.services.report.SendGridEmailService
import com.tiyu.app.services.sync.FirestoreCloudSyncService
import com.tiyu.app.services.tracking.ActivityTrackingManager
import com.tiyu.app.ui.common.SessionManager

class AppContainer(context: Context) {
    private val appContext = context.applicationContext
    private val database = TiyuDatabase.getInstance(appContext)

    val sessionManager = SessionManager(appContext)
    val firebaseAuthService = FirebaseAuthService(appContext)
    val fcmTokenManager = FcmTokenManager(appContext, sessionManager)

    val authRepository = AuthRepository(
        userDao = database.userDao(),
        sessionManager = sessionManager,
        firebaseAuthService = firebaseAuthService
    )

    val dailyReportService = DailyReportService(
        trainingSessionDao = database.trainingSessionDao(),
        userDao = database.userDao(),
        excelReportGenerator = ExcelReportGenerator(appContext),
        emailService = SendGridEmailService()
    )

    val trainingRepository = TrainingRepository(
        trainingSessionDao = database.trainingSessionDao(),
        dailyMetricDao = database.dailyMetricDao(),
        cloudSyncService = FirestoreCloudSyncService(appContext),
        reportService = dailyReportService
    )

    val activityTrackingManager = ActivityTrackingManager(appContext, trainingRepository)
}
