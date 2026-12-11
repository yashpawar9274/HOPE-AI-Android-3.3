package com.jarvis.assistant.security;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001CB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u0016\u0010\'\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020)H\u0086@\u00a2\u0006\u0002\u0010*J\u000e\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020\u0018J\u000e\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020\u000eJ0\u0010/\u001a\u00020$2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020)2\u0006\u0010,\u001a\u00020\u00182\b\b\u0002\u00103\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u00104J\u0006\u00105\u001a\u00020$J\u0006\u00106\u001a\u00020$J\u0006\u00107\u001a\u00020$J\u000e\u00108\u001a\u00020$2\u0006\u00109\u001a\u00020\u000eJ\u000e\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u00020\u000eJ\u0010\u0010<\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\fH\u0002J\b\u0010=\u001a\u00020$H\u0002J\b\u0010>\u001a\u00020$H\u0002J\b\u0010?\u001a\u00020$H\u0002J\u0010\u0010@\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\f8F\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010 \u001a\u00020\u00128F\u00a2\u0006\u0006\u001a\u0004\b!\u0010\"R\u000e\u0010B\u001a\u00020\u0010X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006D"}, d2 = {"Lcom/jarvis/assistant/security/AppLockManager;", "", "<init>", "()V", "lock", "activities", "", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "vault", "Lcom/jarvis/assistant/security/AppLockVault;", "cachedConfig", "Lcom/jarvis/assistant/security/AppLockConfig;", "authenticated", "", "vaultError", "", "lastBackgroundAt", "", "lockActivityShowing", "value", "isCredentialEntryVisible", "()Z", "startedActivityCount", "", "config", "getConfig", "()Lcom/jarvis/assistant/security/AppLockConfig;", "storageError", "getStorageError", "()Ljava/lang/String;", "isLocked", "lockoutRemainingMillis", "getLockoutRemainingMillis", "()J", "initialize", "", "application", "Landroid/app/Application;", "verify", "Lcom/jarvis/assistant/security/CredentialCheck;", "", "([CLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTimeout", "timeoutMinutes", "updateBiometricEnabled", "enabled", "setCredential", "type", "Lcom/jarvis/assistant/security/AppCredentialType;", "credential", "biometricEnabled", "(Lcom/jarvis/assistant/security/AppCredentialType;[CIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unlockWithBiometric", "disable", "recoverAfterSystemAuthentication", "updateLockActivityShowing", "showing", "updateCredentialEntryVisible", "visible", "save", "lockOnBackground", "lockIfExpired", "updateSecureWindows", "shouldExclude", "activity", "TAG", "LifecycleCallbacks", "app_debug"})
public final class AppLockManager {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.Object lock = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.ref.WeakReference<android.app.Activity>> activities = null;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jarvis.assistant.security.AppLockVault vault;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.NotNull()
    private static volatile com.jarvis.assistant.security.AppLockConfig cachedConfig;
    @kotlin.jvm.Volatile()
    private static volatile boolean authenticated = false;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile java.lang.String vaultError;
    @kotlin.jvm.Volatile()
    private static volatile long lastBackgroundAt = 0L;
    @kotlin.jvm.Volatile()
    private static volatile boolean lockActivityShowing = false;
    @kotlin.jvm.Volatile()
    private static volatile boolean isCredentialEntryVisible = false;
    private static int startedActivityCount = 0;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "AppLockManager";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.security.AppLockManager INSTANCE = null;
    
    private AppLockManager() {
        super();
    }
    
    public final boolean isCredentialEntryVisible() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.security.AppLockConfig getConfig() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStorageError() {
        return null;
    }
    
    public final boolean isLocked() {
        return false;
    }
    
    public final long getLockoutRemainingMillis() {
        return 0L;
    }
    
    public final void initialize(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object verify(@org.jetbrains.annotations.NotNull()
    char[] value, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.security.CredentialCheck> $completion) {
        return null;
    }
    
    public final void updateTimeout(int timeoutMinutes) {
    }
    
    public final void updateBiometricEnabled(boolean enabled) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object setCredential(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.security.AppCredentialType type, @org.jetbrains.annotations.NotNull()
    char[] credential, int timeoutMinutes, boolean biometricEnabled, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public final void unlockWithBiometric() {
    }
    
    public final void disable() {
    }
    
    public final void recoverAfterSystemAuthentication() {
    }
    
    public final void updateLockActivityShowing(boolean showing) {
    }
    
    public final void updateCredentialEntryVisible(boolean visible) {
    }
    
    private final void save(com.jarvis.assistant.security.AppLockConfig config) {
    }
    
    private final void lockOnBackground() {
    }
    
    private final void lockIfExpired() {
    }
    
    private final void updateSecureWindows() {
    }
    
    private final boolean shouldExclude(android.app.Activity activity) {
        return false;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/jarvis/assistant/security/AppLockManager$LifecycleCallbacks;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "state", "Landroid/os/Bundle;", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "onActivityDestroyed", "app_debug"})
    static final class LifecycleCallbacks implements android.app.Application.ActivityLifecycleCallbacks {
        
        public LifecycleCallbacks() {
            super();
        }
        
        @java.lang.Override()
        public void onActivityCreated(@org.jetbrains.annotations.NotNull()
        android.app.Activity activity, @org.jetbrains.annotations.Nullable()
        android.os.Bundle state) {
        }
        
        @java.lang.Override()
        public void onActivityStarted(@org.jetbrains.annotations.NotNull()
        android.app.Activity activity) {
        }
        
        @java.lang.Override()
        public void onActivityResumed(@org.jetbrains.annotations.NotNull()
        android.app.Activity activity) {
        }
        
        @java.lang.Override()
        public void onActivityPaused(@org.jetbrains.annotations.NotNull()
        android.app.Activity activity) {
        }
        
        @java.lang.Override()
        public void onActivityStopped(@org.jetbrains.annotations.NotNull()
        android.app.Activity activity) {
        }
        
        @java.lang.Override()
        public void onActivitySaveInstanceState(@org.jetbrains.annotations.NotNull()
        android.app.Activity activity, @org.jetbrains.annotations.NotNull()
        android.os.Bundle state) {
        }
        
        @java.lang.Override()
        public void onActivityDestroyed(@org.jetbrains.annotations.NotNull()
        android.app.Activity activity) {
        }
    }
}