package com.tiyu.app.services.report;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J8\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J\u0016\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016J\u001e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/tiyu/app/services/report/ReportNotificationHelper;", "", "()V", "CHANNEL_ID", "", "FCM_CHANNEL_ID", "FCM_NOTIFICATION_ID", "", "NOTIFICATION_ID", "createChannels", "", "context", "Landroid/content/Context;", "manager", "Landroid/app/NotificationManager;", "postNotification", "channelId", "notificationId", "title", "text", "show", "result", "Lcom/tiyu/app/services/report/ReportResult;", "showFcmMessage", "body", "app_debug"})
public final class ReportNotificationHelper {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_ID = "tiyu_daily_report";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String FCM_CHANNEL_ID = "tiyu_fcm_reports";
    private static final int NOTIFICATION_ID = 4001;
    private static final int FCM_NOTIFICATION_ID = 4002;
    @org.jetbrains.annotations.NotNull()
    public static final com.tiyu.app.services.report.ReportNotificationHelper INSTANCE = null;
    
    private ReportNotificationHelper() {
        super();
    }
    
    public final void show(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.services.report.ReportResult result) {
    }
    
    public final void showFcmMessage(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String body) {
    }
    
    private final void postNotification(android.content.Context context, android.app.NotificationManager manager, java.lang.String channelId, int notificationId, java.lang.String title, java.lang.String text) {
    }
    
    private final void createChannels(android.content.Context context, android.app.NotificationManager manager) {
    }
}