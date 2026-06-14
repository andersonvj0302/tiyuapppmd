package com.tiyu.app.data.repository

import com.tiyu.app.data.local.dao.UserDao
import com.tiyu.app.data.local.entity.UserEntity
import com.tiyu.app.domain.model.AuthResult
import com.tiyu.app.services.firebase.FirebaseAuthService
import com.tiyu.app.ui.common.SessionManager

class AuthRepository(
    private val userDao: UserDao,
    private val sessionManager: SessionManager,
    private val firebaseAuthService: FirebaseAuthService
) {
    suspend fun register(username: String, password: String, email: String = ""): AuthResult {
        val normalizedUsername = username.trim()
        val authEmail = resolveAuthEmail(normalizedUsername, email)
        if (normalizedUsername.isBlank() || password.isBlank()) {
            return AuthResult(false, "Completa todos los campos")
        }

        if (userDao.getByUsername(normalizedUsername) != null) {
            return AuthResult(false, "El usuario ya existe")
        }

        var firebaseUid = ""
        if (firebaseAuthService.isAvailable()) {
            val firebaseResult = firebaseAuthService.register(authEmail, password)
            if (firebaseResult.isSuccess) {
                firebaseUid = firebaseResult.getOrThrow()
            }
        }

        val userId = userDao.insert(
            UserEntity(
                username = normalizedUsername,
                password = password,
                email = authEmail,
                firebaseUid = firebaseUid
            )
        )
        sessionManager.saveUserSession(userId)
        sessionManager.setBiometricVerified(false)
        return AuthResult(true, "Registro exitoso", userId)
    }

    suspend fun login(username: String, password: String): AuthResult {
        val user = userDao.getByUsername(username.trim())
            ?: return AuthResult(false, "Usuario no encontrado")

        if (firebaseAuthService.isAvailable() && user.firebaseUid.isNotBlank()) {
            val firebaseResult = firebaseAuthService.login(user.email, password)
            if (firebaseResult.isFailure) {
                return AuthResult(false, "Contrasena incorrecta")
            }
        } else if (user.password != password) {
            return AuthResult(false, "Contrasena incorrecta")
        }

        sessionManager.saveUserSession(user.id)
        sessionManager.setBiometricVerified(false)
        return AuthResult(true, "Bienvenido a Tiyu", user.id)
    }

    suspend fun getCurrentUser(): UserEntity? {
        val userId = sessionManager.getUserSession() ?: return null
        return userDao.getById(userId)
    }

    fun getLoggedInUserId(): Long = sessionManager.getUserSession() ?: 0L

    fun isBiometricVerified(): Boolean = sessionManager.isBiometricVerified()

    fun logout() {
        firebaseAuthService.signOut()
        sessionManager.clearSession()
    }

    private fun resolveAuthEmail(username: String, email: String): String {
        return email.trim().takeIf { it.isNotBlank() } ?: "${username.lowercase()}@tiyu.local"
    }
}
