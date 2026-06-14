package com.tiyu.app.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J(\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/tiyu/app/data/repository/AuthRepository;", "", "userDao", "Lcom/tiyu/app/data/local/dao/UserDao;", "sessionManager", "Lcom/tiyu/app/ui/common/SessionManager;", "firebaseAuthService", "Lcom/tiyu/app/services/firebase/FirebaseAuthService;", "(Lcom/tiyu/app/data/local/dao/UserDao;Lcom/tiyu/app/ui/common/SessionManager;Lcom/tiyu/app/services/firebase/FirebaseAuthService;)V", "getCurrentUser", "Lcom/tiyu/app/data/local/entity/UserEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLoggedInUserId", "", "isBiometricVerified", "", "login", "Lcom/tiyu/app/domain/model/AuthResult;", "username", "", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "", "register", "email", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveAuthEmail", "app_debug"})
public final class AuthRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.data.local.dao.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.ui.common.SessionManager sessionManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tiyu.app.services.firebase.FirebaseAuthService firebaseAuthService = null;
    
    public AuthRepository(@org.jetbrains.annotations.NotNull()
    com.tiyu.app.data.local.dao.UserDao userDao, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.ui.common.SessionManager sessionManager, @org.jetbrains.annotations.NotNull()
    com.tiyu.app.services.firebase.FirebaseAuthService firebaseAuthService) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object register(@org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.tiyu.app.domain.model.AuthResult> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object login(@org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.tiyu.app.domain.model.AuthResult> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCurrentUser(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.tiyu.app.data.local.entity.UserEntity> $completion) {
        return null;
    }
    
    public final long getLoggedInUserId() {
        return 0L;
    }
    
    public final boolean isBiometricVerified() {
        return false;
    }
    
    public final void logout() {
    }
    
    private final java.lang.String resolveAuthEmail(java.lang.String username, java.lang.String email) {
        return null;
    }
}