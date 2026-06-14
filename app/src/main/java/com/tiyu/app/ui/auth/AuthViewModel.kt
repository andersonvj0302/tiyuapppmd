package com.tiyu.app.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tiyu.app.data.repository.AuthRepository
import com.tiyu.app.data.repository.TrainingRepository
import com.tiyu.app.domain.model.AuthMode
import com.tiyu.app.domain.model.AuthResult
import com.tiyu.app.TiyuApplication
import com.tiyu.app.work.ReportWorkScheduler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AuthViewModel(
    private val authRepository: AuthRepository,
    private val trainingRepository: TrainingRepository,
    private val application: android.app.Application
) : ViewModel() {
    private val _authState = MutableLiveData<AuthResult>()
    val authState: LiveData<AuthResult> = _authState

    fun submit(mode: AuthMode, username: String, password: String, confirmPassword: String?, email: String = "") {
        viewModelScope.launch {
            val result = when (mode) {
                AuthMode.LOGIN -> authRepository.login(username, password)
                AuthMode.REGISTER -> {
                    if (password != confirmPassword) {
                        AuthResult(false, "Las contrasenas no coinciden")
                    } else {
                        authRepository.register(username, password, email)
                    }
                }
            }

            if (result.success) {
                result.userId?.let { trainingRepository.seedDemoDataIfNeeded(it) }
                ReportWorkScheduler.scheduleDailyReport(application)
                withContext(Dispatchers.IO) {
                    (application as TiyuApplication).appContainer.fcmTokenManager.refreshAndStoreToken()
                }
            }
            _authState.value = result
        }
    }
}
