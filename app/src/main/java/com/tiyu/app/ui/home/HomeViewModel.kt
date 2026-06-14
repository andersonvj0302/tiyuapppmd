package com.tiyu.app.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import androidx.lifecycle.switchMap
import com.tiyu.app.data.local.entity.DailyMetricEntity
import com.tiyu.app.data.local.entity.UserEntity
import com.tiyu.app.data.repository.AuthRepository
import com.tiyu.app.data.repository.TrainingRepository
import com.tiyu.app.domain.model.DashboardMetric
import com.tiyu.app.domain.model.TrackingState
import com.tiyu.app.domain.model.TrainingSession
import com.tiyu.app.services.tracking.ActivityTrackingManager

class HomeViewModel(
    private val authRepository: AuthRepository,
    private val trainingRepository: TrainingRepository,
    private val activityTrackingManager: ActivityTrackingManager
) : ViewModel() {
    private val currentUserTrigger = MutableLiveData(Unit)
    private val emptyUser = UserEntity(id = 0, username = "Atleta", password = "")

    val currentUser: LiveData<UserEntity> = currentUserTrigger.switchMap {
        liveData { emit(authRepository.getCurrentUser() ?: emptyUser) }
    }

    val metrics: LiveData<List<DashboardMetric>> = currentUser.switchMap { user ->
        trainingRepository.observeMetrics(user.id)
    }

    val latestMetric: LiveData<DailyMetricEntity?> = currentUser.switchMap { user ->
        trainingRepository.observeLatestMetric(user.id)
    }

    val recentHistory: LiveData<List<TrainingSession>> = currentUser.switchMap { user ->
        trainingRepository.observeHistory(user.id)
    }

    val trackingState: LiveData<TrackingState> = activityTrackingManager.state
    val syncMessage: LiveData<String?> = activityTrackingManager.syncMessage

    fun refresh() {
        currentUserTrigger.value = Unit
    }

    fun logout() {
        authRepository.logout()
    }

    fun resolveUserId(): Long {
        val liveId = currentUser.value?.id ?: 0L
        return if (liveId > 0L) liveId else authRepository.getLoggedInUserId()
    }

    fun toggleTracking(): Boolean {
        return activityTrackingManager.toggleTracking(resolveUserId())
    }

    fun startTracking(): Boolean {
        return activityTrackingManager.startTracking(resolveUserId())
    }

    fun stopTrackingIfActive(): Boolean {
        return if (activityTrackingManager.isTrackingActive()) {
            activityTrackingManager.stopTracking(resolveUserId())
        } else {
            false
        }
    }
}
