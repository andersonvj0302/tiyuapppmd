package com.tiyu.app.services.firebase

import android.content.Context
import com.google.firebase.messaging.FirebaseMessaging
import com.tiyu.app.ui.common.SessionManager
import kotlinx.coroutines.tasks.await

class FcmTokenManager(
    private val context: Context,
    private val sessionManager: SessionManager
) {
    suspend fun refreshAndStoreToken(): String? {
        if (!FirebaseAuthService.isFirebaseAvailable(context)) return null
        return runCatching {
            val token = FirebaseMessaging.getInstance().token.await()
            sessionManager.saveFcmToken(token)
            token
        }.getOrNull()
    }

    fun getStoredToken(): String? = sessionManager.getFcmToken()
}
