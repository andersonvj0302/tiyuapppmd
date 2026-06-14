package com.tiyu.app.ui.common

import android.content.Context

class SessionManager(context: Context) {
    private val preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveUserSession(userId: Long) {
        preferences.edit().putLong(KEY_USER_ID, userId).apply()
    }

    fun getUserSession(): Long? {
        val value = preferences.getLong(KEY_USER_ID, NO_USER)
        return value.takeIf { it != NO_USER }
    }

    fun setBiometricVerified(verified: Boolean) {
        preferences.edit().putBoolean(KEY_BIOMETRIC_VERIFIED, verified).apply()
    }

    fun isBiometricVerified(): Boolean {
        return preferences.getBoolean(KEY_BIOMETRIC_VERIFIED, false)
    }

    fun saveFcmToken(token: String) {
        preferences.edit().putString(KEY_FCM_TOKEN, token).apply()
    }

    fun getFcmToken(): String? {
        return preferences.getString(KEY_FCM_TOKEN, null)
    }

    fun clearSession() {
        preferences.edit()
            .remove(KEY_USER_ID)
            .remove(KEY_BIOMETRIC_VERIFIED)
            .apply()
    }

    private companion object {
        const val PREF_NAME = "tiyu_session"
        const val KEY_USER_ID = "current_user_id"
        const val KEY_BIOMETRIC_VERIFIED = "biometric_verified"
        const val KEY_FCM_TOKEN = "fcm_token"
        const val NO_USER = -1L
    }
}
