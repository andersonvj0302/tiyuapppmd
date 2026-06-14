package com.tiyu.app.services.report;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ)\u0010\u0011\u001a\u00020\u0012*\u00060\u0013j\u0002`\u00142\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0016\"\u00020\u0006H\u0002\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/tiyu/app/services/report/ExcelReportGenerator;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "escapeXml", "", "value", "generate", "Ljava/io/File;", "userId", "", "date", "Ljava/time/LocalDate;", "sessions", "", "Lcom/tiyu/app/data/local/entity/TrainingSessionEntity;", "appendRow", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "cells", "", "(Ljava/lang/StringBuilder;[Ljava/lang/String;)V", "app_debug"})
public final class ExcelReportGenerator {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    
    public ExcelReportGenerator(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.io.File generate(long userId, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
    java.util.List<com.tiyu.app.data.local.entity.TrainingSessionEntity> sessions) {
        return null;
    }
    
    private final void appendRow(java.lang.StringBuilder $this$appendRow, java.lang.String... cells) {
    }
    
    private final java.lang.String escapeXml(java.lang.String value) {
        return null;
    }
}