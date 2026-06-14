package com.tiyu.app.ui.history

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.liveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.tiyu.app.data.repository.AuthRepository
import com.tiyu.app.data.repository.TrainingRepository
import com.tiyu.app.domain.model.TrainingSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class HistoryViewModel(
    private val authRepository: AuthRepository,
    private val trainingRepository: TrainingRepository
) : ViewModel() {
    private val currentUserId = MutableStateFlow(0L)

    val history: LiveData<List<TrainingSession>> = currentUserId.asLiveData().switchMap { userId ->
        trainingRepository.observeHistory(userId)
    }

    init {
        viewModelScope.launch {
            currentUserId.value = authRepository.getCurrentUser()?.id ?: 0L
        }
    }

    fun refresh() {
        viewModelScope.launch {
            currentUserId.value = authRepository.getCurrentUser()?.id ?: 0L
        }
    }
}
