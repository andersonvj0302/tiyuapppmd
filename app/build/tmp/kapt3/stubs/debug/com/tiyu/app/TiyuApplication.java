package com.tiyu.app;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/tiyu/app/TiyuApplication;", "Landroid/app/Application;", "()V", "<set-?>", "Lcom/tiyu/app/di/AppContainer;", "appContainer", "getAppContainer", "()Lcom/tiyu/app/di/AppContainer;", "appScope", "Lkotlinx/coroutines/CoroutineScope;", "onCreate", "", "app_debug"})
public final class TiyuApplication extends android.app.Application {
    private com.tiyu.app.di.AppContainer appContainer;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope appScope = null;
    
    public TiyuApplication() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.tiyu.app.di.AppContainer getAppContainer() {
        return null;
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
}