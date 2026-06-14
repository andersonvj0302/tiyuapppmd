package com.tiyu.app.services.tracking;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/tiyu/app/services/tracking/SensorCalibration;", "", "()V", "MOTION_DELTA_THRESHOLD", "", "PROXIMITY_MIN_CYCLE_MS", "", "PROXIMITY_NEAR_RATIO", "STATIONARY_SPEED_MS", "VOICE_COMMAND_COOLDOWN_MS", "app_debug"})
public final class SensorCalibration {
    public static final float PROXIMITY_NEAR_RATIO = 0.6F;
    public static final long PROXIMITY_MIN_CYCLE_MS = 700L;
    public static final float MOTION_DELTA_THRESHOLD = 0.4F;
    public static final float STATIONARY_SPEED_MS = 0.5F;
    public static final long VOICE_COMMAND_COOLDOWN_MS = 2500L;
    @org.jetbrains.annotations.NotNull()
    public static final com.tiyu.app.services.tracking.SensorCalibration INSTANCE = null;
    
    private SensorCalibration() {
        super();
    }
}