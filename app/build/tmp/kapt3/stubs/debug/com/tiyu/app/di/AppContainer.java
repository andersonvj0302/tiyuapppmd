package com.tiyu.app.di;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n \n*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\"\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$\u00a8\u0006%"}, d2 = {"Lcom/tiyu/app/di/AppContainer;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "activityTrackingManager", "Lcom/tiyu/app/services/tracking/ActivityTrackingManager;", "getActivityTrackingManager", "()Lcom/tiyu/app/services/tracking/ActivityTrackingManager;", "appContext", "kotlin.jvm.PlatformType", "authRepository", "Lcom/tiyu/app/data/repository/AuthRepository;", "getAuthRepository", "()Lcom/tiyu/app/data/repository/AuthRepository;", "dailyReportService", "Lcom/tiyu/app/services/report/DailyReportService;", "getDailyReportService", "()Lcom/tiyu/app/services/report/DailyReportService;", "database", "Lcom/tiyu/app/data/local/TiyuDatabase;", "fcmTokenManager", "Lcom/tiyu/app/services/firebase/FcmTokenManager;", "getFcmTokenManager", "()Lcom/tiyu/app/services/firebase/FcmTokenManager;", "firebaseAuthService", "Lcom/tiyu/app/services/firebase/FirebaseAuthService;", "getFirebaseAuthService", "()Lcom/tiyu/app/services/firebase/FirebaseAuthService;", "sessionManager", "Lcom/tiyu/app/ui/common/SessionManager;", "getSessionManager", "()Lcom/tiyu/app/ui/common/SessionManager;", "trainingRepository", "Lcom/tiyu/app/data/repository/TrainingRepository;", "getTrainingRepository", "()Lcom/tiyu/app/data/repository/TrainingRepository;", "app_debug"})
public final class AppContainer {
    private final android.content.Context appContext = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.local.TiyuDatabase database = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.ui.common.SessionManager sessionManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.services.firebase.FirebaseAuthService firebaseAuthService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.services.firebase.FcmTokenManager fcmTokenManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.services.report.DailyReportService dailyReportService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.repository.TrainingRepository trainingRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.services.tracking.ActivityTrackingManager activityTrackingManager = null;
    
    public AppContainer(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.tiyu.app.ui.common.SessionManager getSessionManager() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.tiyu.app.services.firebase.FirebaseAuthService getFirebaseAuthService() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.tiyu.app.services.firebase.FcmTokenManager getFcmTokenManager() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.tiyu.app.data.repository.AuthRepository getAuthRepository() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.tiyu.app.services.report.DailyReportService getDailyReportService() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.tiyu.app.data.repository.TrainingRepository getTrainingRepository() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.tiyu.app.services.tracking.ActivityTrackingManager getActivityTrackingManager() {
        return null;
    }
}