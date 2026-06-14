package com.tiyu.app.services.firebase

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.tiyu.app.TiyuApplication
import com.tiyu.app.services.report.ReportNotificationHelper

class TiyuFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(message: RemoteMessage) {
        val title = message.notification?.title ?: getString(com.tiyu.app.R.string.report_fcm_title)
        val body = message.notification?.body
            ?: message.data["body"]
            ?: getString(com.tiyu.app.R.string.report_fcm_body)
        ReportNotificationHelper.showFcmMessage(this, title, body)
    }

    override fun onNewToken(token: String) {
        val app = applicationContext as? TiyuApplication ?: return
        app.appContainer.sessionManager.saveFcmToken(token)
    }
}
