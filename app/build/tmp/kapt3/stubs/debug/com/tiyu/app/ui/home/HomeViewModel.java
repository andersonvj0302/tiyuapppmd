package com.tiyu.app.ui.home;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010#\u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0010J\u0006\u0010%\u001a\u00020&J\u0006\u0010\'\u001a\u00020(J\u0006\u0010)\u001a\u00020(J\u0006\u0010*\u001a\u00020(R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2 = {"Lcom/tiyu/app/ui/home/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "authRepository", "Lcom/tiyu/app/data/repository/AuthRepository;", "trainingRepository", "Lcom/tiyu/app/data/repository/TrainingRepository;", "activityTrackingManager", "Lcom/tiyu/app/services/tracking/ActivityTrackingManager;", "(Lcom/tiyu/app/data/repository/AuthRepository;Lcom/tiyu/app/data/repository/TrainingRepository;Lcom/tiyu/app/services/tracking/ActivityTrackingManager;)V", "currentUser", "Landroidx/lifecycle/LiveData;", "Lcom/tiyu/app/data/local/entity/UserEntity;", "getCurrentUser", "()Landroidx/lifecycle/LiveData;", "currentUserTrigger", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "emptyUser", "latestMetric", "Lcom/tiyu/app/data/local/entity/DailyMetricEntity;", "getLatestMetric", "metrics", "", "Lcom/tiyu/app/domain/model/DashboardMetric;", "getMetrics", "recentHistory", "Lcom/tiyu/app/domain/model/TrainingSession;", "getRecentHistory", "syncMessage", "", "getSyncMessage", "trackingState", "Lcom/tiyu/app/domain/model/TrackingState;", "getTrackingState", "logout", "refresh", "resolveUserId", "", "startTracking", "", "stopTrackingIfActive", "toggleTracking", "app_debug"})
public final class HomeViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.repository.TrainingRepository trainingRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.services.tracking.ActivityTrackingManager activityTrackingManager = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<kotlin.Unit> currentUserTrigger = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.local.entity.UserEntity emptyUser = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.tiyu.app.data.local.entity.UserEntity> currentUser = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.tiyu.app.domain.model.DashboardMetric>> metrics = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.tiyu.app.data.local.entity.DailyMetricEntity> latestMetric = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.tiyu.app.domain.model.TrainingSession>> recentHistory = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.tiyu.app.domain.model.TrackingState> trackingState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.String> syncMessage = null;
    
    public HomeViewModel(@org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.repository.TrainingRepository trainingRepository, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.services.tracking.ActivityTrackingManager activityTrackingManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.tiyu.app.data.local.entity.UserEntity> getCurrentUser() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.tiyu.app.domain.model.DashboardMetric>> getMetrics() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.tiyu.app.data.local.entity.DailyMetricEntity> getLatestMetric() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.tiyu.app.domain.model.TrainingSession>> getRecentHistory() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.tiyu.app.domain.model.TrackingState> getTrackingState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.String> getSyncMessage() {
        return null;
    }
    
    public final void refresh() {
    }
    
    public final void logout() {
    }
    
    public final long resolveUserId() {
        return 0L;
    }
    
    public final boolean toggleTracking() {
        return false;
    }
    
    public final boolean startTracking() {
        return false;
    }
    
    public final boolean stopTrackingIfActive() {
        return false;
    }
}