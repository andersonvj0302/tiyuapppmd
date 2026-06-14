package com.tiyu.app.services.sync;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\bH\u0002J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/tiyu/app/services/sync/FirestoreCloudSyncService;", "Lcom/tiyu/app/services/placeholders/CloudSyncService;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "currentStatus", "", "isFirebaseConfigured", "", "isOnline", "syncTrainingSession", "Lcom/tiyu/app/services/sync/SyncResult;", "session", "Lcom/tiyu/app/data/local/entity/TrainingSessionEntity;", "dailyMetric", "Lcom/tiyu/app/data/local/entity/DailyMetricEntity;", "(Lcom/tiyu/app/data/local/entity/TrainingSessionEntity;Lcom/tiyu/app/data/local/entity/DailyMetricEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
public final class FirestoreCloudSyncService implements com.tiyu.app.services.placeholders.CloudSyncService {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String COLLECTION_SESSIONS = "training_sessions";
    @org.jetbrains.annotations.NotNull()
    private static final com.tiyu.app.services.sync.FirestoreCloudSyncService.Companion Companion = null;
    
    public FirestoreCloudSyncService(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String currentStatus() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object syncTrainingSession(@org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.local.entity.TrainingSessionEntity session, @org.jetbrains.annotations.Nullable()
    com.tiyu.app.data.local.entity.DailyMetricEntity dailyMetric, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.tiyu.app.services.sync.SyncResult> $completion) {
        return null;
    }
    
    private final boolean isFirebaseConfigured() {
        return false;
    }
    
    private final boolean isOnline() {
        return false;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tiyu/app/services/sync/FirestoreCloudSyncService$Companion;", "", "()V", "COLLECTION_SESSIONS", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}