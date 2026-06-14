package com.tiyu.app

import android.app.Application
import com.tiyu.app.di.AppContainer
import com.tiyu.app.work.ReportWorkScheduler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class TiyuApplication : Application() {
    lateinit var appContainer: AppContainer
        private set

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        appContainer = AppContainer(this)
        if (appContainer.authRepository.getLoggedInUserId() > 0L) {
            ReportWorkScheduler.scheduleDailyReport(this)
        }
        appScope.launch {
            appContainer.fcmTokenManager.refreshAndStoreToken()
        }
    }
}
