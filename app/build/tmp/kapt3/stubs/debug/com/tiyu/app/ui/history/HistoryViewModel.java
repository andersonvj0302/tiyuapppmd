package com.tiyu.app.ui.history;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/tiyu/app/ui/history/HistoryViewModel;", "Landroidx/lifecycle/ViewModel;", "authRepository", "Lcom/tiyu/app/data/repository/AuthRepository;", "trainingRepository", "Lcom/tiyu/app/data/repository/TrainingRepository;", "(Lcom/tiyu/app/data/repository/AuthRepository;Lcom/tiyu/app/data/repository/TrainingRepository;)V", "currentUserId", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "history", "Landroidx/lifecycle/LiveData;", "", "Lcom/tiyu/app/domain/model/TrainingSession;", "getHistory", "()Landroidx/lifecycle/LiveData;", "refresh", "", "app_debug"})
public final class HistoryViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.repository.TrainingRepository trainingRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Long> currentUserId = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.tiyu.app.domain.model.TrainingSession>> history = null;
    
    public HistoryViewModel(@org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.repository.TrainingRepository trainingRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.tiyu.app.domain.model.TrainingSession>> getHistory() {
        return null;
    }
    
    public final void refresh() {
    }
}