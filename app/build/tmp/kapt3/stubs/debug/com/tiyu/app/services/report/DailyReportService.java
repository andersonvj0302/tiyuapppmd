package com.tiyu.app.services.report;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/tiyu/app/services/report/DailyReportService;", "Lcom/tiyu/app/services/placeholders/ReportService;", "trainingSessionDao", "Lcom/tiyu/app/data/local/dao/TrainingSessionDao;", "userDao", "Lcom/tiyu/app/data/local/dao/UserDao;", "excelReportGenerator", "Lcom/tiyu/app/services/report/ExcelReportGenerator;", "emailService", "Lcom/tiyu/app/services/report/SendGridEmailService;", "(Lcom/tiyu/app/data/local/dao/TrainingSessionDao;Lcom/tiyu/app/data/local/dao/UserDao;Lcom/tiyu/app/services/report/ExcelReportGenerator;Lcom/tiyu/app/services/report/SendGridEmailService;)V", "currentStatus", "", "runDailyReport", "Lcom/tiyu/app/services/report/ReportResult;", "userId", "", "date", "Ljava/time/LocalDate;", "(JLjava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class DailyReportService implements com.tiyu.app.services.placeholders.ReportService {
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.local.dao.TrainingSessionDao trainingSessionDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.local.dao.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.services.report.ExcelReportGenerator excelReportGenerator = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.services.report.SendGridEmailService emailService = null;
    
    public DailyReportService(@org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.local.dao.TrainingSessionDao trainingSessionDao, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.local.dao.UserDao userDao, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.services.report.ExcelReportGenerator excelReportGenerator, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.services.report.SendGridEmailService emailService) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String currentStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object runDailyReport(long userId, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.tiyu.app.services.report.ReportResult> $completion) {
        return null;
    }
}