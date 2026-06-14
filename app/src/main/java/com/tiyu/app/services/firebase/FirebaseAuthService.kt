package com.tiyu.app.services.firebase

import android.content.Context
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await

class FirebaseAuthService(context: Context) {
    private val auth: FirebaseAuth? = if (isFirebaseAvailable(context)) FirebaseAuth.getInstance() else null

    fun isAvailable(): Boolean = auth != null

    suspend fun register(email: String, password: String): Result<String> {
        val firebaseAuth = auth ?: return Result.failure(IllegalStateException("Firebase no configurado"))
        return runCatching {
            val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
            result.user?.uid ?: error("No se pudo crear el usuario en Firebase")
        }
    }

    suspend fun login(email: String, password: String): Result<String> {
        val firebaseAuth = auth ?: return Result.failure(IllegalStateException("Firebase no configurado"))
        return runCatching {
            val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
            result.user?.uid ?: error("No se pudo iniciar sesion en Firebase")
        }
    }

    fun signOut() {
        auth?.signOut()
    }

    fun currentUid(): String? = auth?.currentUser?.uid

    companion object {
        fun isFirebaseAvailable(context: Context): Boolean {
            return FirebaseApp.getApps(context).isNotEmpty()
        }
    }
}
