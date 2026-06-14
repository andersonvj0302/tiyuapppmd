package com.tiyu.app.data.local.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00112\u0006\u0010\u0004\u001a\u00020\u0005H\'\u00a8\u0006\u0012"}, d2 = {"Lcom/tiyu/app/data/local/dao/DailyMetricDao;", "", "countByUser", "", "userId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByUserAndDate", "Lcom/tiyu/app/data/local/entity/DailyMetricEntity;", "date", "Ljava/time/LocalDate;", "(JLjava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "", "item", "(Lcom/tiyu/app/data/local/entity/DailyMetricEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeLatestByUser", "Landroidx/lifecycle/LiveData;", "app_debug"})
@androidx.room.Dao()
public abstract interface DailyMetricDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.local.entity.DailyMetricEntity item, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM daily_metrics WHERE userId = :userId ORDER BY metricDate DESC LIMIT 1")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<com.tiyu.app.data.local.entity.DailyMetricEntity> observeLatestByUser(long userId);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM daily_metrics WHERE userId = :userId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object countByUser(long userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM daily_metrics WHERE userId = :userId AND metricDate = :date LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getByUserAndDate(long userId, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.tiyu.app.data.local.entity.DailyMetricEntity> $completion);
}