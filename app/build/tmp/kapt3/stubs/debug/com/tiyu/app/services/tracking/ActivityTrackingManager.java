package com.tiyu.app.services.tracking;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010+\u001a\u00020\u0012J\u001a\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00122\b\b\u0002\u0010/\u001a\u00020\u000eH\u0002J\b\u00100\u001a\u00020-H\u0002J\u000e\u00101\u001a\u00020\u00122\u0006\u00102\u001a\u00020$J\b\u00103\u001a\u00020-H\u0002J\b\u00104\u001a\u00020-H\u0002J\u000e\u00105\u001a\u00020\u00122\u0006\u00102\u001a\u00020$J\u000e\u00106\u001a\u00020\u00122\u0006\u00102\u001a\u00020$R\u001c\u0010\u0007\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0&\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010(R\u0019\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0&\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00067"}, d2 = {"Lcom/tiyu/app/services/tracking/ActivityTrackingManager;", "", "context", "Landroid/content/Context;", "trainingRepository", "Lcom/tiyu/app/data/repository/TrainingRepository;", "(Landroid/content/Context;Lcom/tiyu/app/data/repository/TrainingRepository;)V", "_state", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tiyu/app/domain/model/TrackingState;", "kotlin.jvm.PlatformType", "_syncMessage", "", "currentSpeedMs", "", "elapsedRunnable", "Ljava/lang/Runnable;", "isActiveSession", "", "locationTracker", "Lcom/tiyu/app/services/tracking/LocationTracker;", "mainHandler", "Landroid/os/Handler;", "motionCount", "", "motionSum", "motionTracker", "Lcom/tiyu/app/services/tracking/MotionSensorTracker;", "proximityCounter", "Lcom/tiyu/app/services/tracking/ProximityPushUpCounter;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "sessionDistanceKm", "", "sessionPushUps", "startTimeMs", "", "state", "Landroidx/lifecycle/LiveData;", "getState", "()Landroidx/lifecycle/LiveData;", "syncMessage", "getSyncMessage", "isTrackingActive", "publishState", "", "isActive", "motionIntensity", "startElapsedTimer", "startTracking", "userId", "stopElapsedTimer", "stopSensors", "stopTracking", "toggleTracking", "app_debug"})
public final class ActivityTrackingManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.repository.TrainingRepository trainingRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope scope = null;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler mainHandler = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.tiyu.app.domain.model.TrackingState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.tiyu.app.domain.model.TrackingState> state = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _syncMessage = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.String> syncMessage = null;
    @org.jetbrains.annotations.Nullable()
    private com.tiyu.app.services.tracking.LocationTracker locationTracker;
    @org.jetbrains.annotations.Nullable()
    private com.tiyu.app.services.tracking.MotionSensorTracker motionTracker;
    @org.jetbrains.annotations.Nullable()
    private com.tiyu.app.services.tracking.ProximityPushUpCounter proximityCounter;
    private long startTimeMs = 0L;
    private double sessionDistanceKm = 0.0;
    private int sessionPushUps = 0;
    private float currentSpeedMs = 0.0F;
    private float motionSum = 0.0F;
    private int motionCount = 0;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Runnable elapsedRunnable;
    private boolean isActiveSession = false;
    
    public ActivityTrackingManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.repository.TrainingRepository trainingRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.tiyu.app.domain.model.TrackingState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.String> getSyncMessage() {
        return null;
    }
    
    public final boolean startTracking(long userId) {
        return false;
    }
    
    public final boolean stopTracking(long userId) {
        return false;
    }
    
    public final boolean toggleTracking(long userId) {
        return false;
    }
    
    public final boolean isTrackingActive() {
        return false;
    }
    
    private final void startElapsedTimer() {
    }
    
    private final void stopElapsedTimer() {
    }
    
    private final void stopSensors() {
    }
    
    private final void publishState(boolean isActive, float motionIntensity) {
    }
}