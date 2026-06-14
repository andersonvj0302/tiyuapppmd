package com.tiyu.app.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\rH\u0002J\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\f0\u00172\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00172\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\f0\u00172\u0006\u0010\u000e\u001a\u00020\u000fJ>\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010&J\u0016\u0010\'\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010)R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2 = {"Lcom/tiyu/app/data/repository/TrainingRepository;", "", "trainingSessionDao", "Lcom/tiyu/app/data/local/dao/TrainingSessionDao;", "dailyMetricDao", "Lcom/tiyu/app/data/local/dao/DailyMetricDao;", "cloudSyncService", "Lcom/tiyu/app/services/placeholders/CloudSyncService;", "reportService", "Lcom/tiyu/app/services/placeholders/ReportService;", "(Lcom/tiyu/app/data/local/dao/TrainingSessionDao;Lcom/tiyu/app/data/local/dao/DailyMetricDao;Lcom/tiyu/app/services/placeholders/CloudSyncService;Lcom/tiyu/app/services/placeholders/ReportService;)V", "getSessionsForDate", "", "Lcom/tiyu/app/data/local/entity/TrainingSessionEntity;", "userId", "", "date", "Ljava/time/LocalDate;", "(JLjava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapSession", "Lcom/tiyu/app/domain/model/TrainingSession;", "entity", "observeHistory", "Landroidx/lifecycle/LiveData;", "observeLatestMetric", "Lcom/tiyu/app/data/local/entity/DailyMetricEntity;", "observeMetrics", "Lcom/tiyu/app/domain/model/DashboardMetric;", "saveCompletedSession", "Lcom/tiyu/app/services/sync/SyncResult;", "durationMinutes", "", "distanceKm", "", "pushUps", "motionAvg", "", "startTimeEpochMs", "(JIDIFJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "seedDemoDataIfNeeded", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class TrainingRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.local.dao.TrainingSessionDao trainingSessionDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.local.dao.DailyMetricDao dailyMetricDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.services.placeholders.CloudSyncService cloudSyncService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.services.placeholders.ReportService reportService = null;
    
    public TrainingRepository(@org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.local.dao.TrainingSessionDao trainingSessionDao, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.local.dao.DailyMetricDao dailyMetricDao, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.services.placeholders.CloudSyncService cloudSyncService, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.services.placeholders.ReportService reportService) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.tiyu.app.domain.model.DashboardMetric>> observeMetrics(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.tiyu.app.data.local.entity.DailyMetricEntity> observeLatestMetric(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.tiyu.app.domain.model.TrainingSession>> observeHistory(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object seedDemoDataIfNeeded(long userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getSessionsForDate(long userId, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.tiyu.app.data.local.entity.TrainingSessionEntity>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveCompletedSession(long userId, int durationMinutes, double distanceKm, int pushUps, float motionAvg, long startTimeEpochMs, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.tiyu.app.services.sync.SyncResult> $completion) {
        return null;
    }
    
    private final com.tiyu.app.domain.model.TrainingSession mapSession(com.tiyu.app.data.local.entity.TrainingSessionEntity entity) {
        return null;
    }
}