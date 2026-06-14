package com.tiyu.app.services.placeholders;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u00a6@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tiyu/app/services/placeholders/CloudSyncService;", "", "currentStatus", "", "syncTrainingSession", "Lcom/tiyu/app/services/sync/SyncResult;", "session", "Lcom/tiyu/app/data/local/entity/TrainingSessionEntity;", "dailyMetric", "Lcom/tiyu/app/data/local/entity/DailyMetricEntity;", "(Lcom/tiyu/app/data/local/entity/TrainingSessionEntity;Lcom/tiyu/app/data/local/entity/DailyMetricEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface CloudSyncService {
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.lang.String currentStatus();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object syncTrainingSession(@org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.local.entity.TrainingSessionEntity session, @org.jetbrains.annotations.Nullable()
    com.tiyu.app.data.local.entity.DailyMetricEntity dailyMetric, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.tiyu.app.services.sync.SyncResult> $completion);
}