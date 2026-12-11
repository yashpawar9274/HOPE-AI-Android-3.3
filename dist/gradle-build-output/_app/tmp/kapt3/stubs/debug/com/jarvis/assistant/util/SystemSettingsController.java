package com.jarvis.assistant.util;

/**
 * Opens Android settings screens and changes the few settings an app may change directly.
 * Android does not let apps flip Wi-Fi, Bluetooth, airplane mode or mobile data switches themselves,
 * so for those HOPE opens the right screen or quick panel. Brightness, screen timeout and auto-rotate
 * are changed directly once "Modify system settings" is allowed.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u001e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/jarvis/assistant/util/SystemSettingsController;", "", "<init>", "()V", "TAG", "", "intentFor", "Landroid/content/Intent;", "page", "Lcom/jarvis/assistant/util/SystemSettingsLogic$Page;", "open", "Lcom/jarvis/assistant/util/SystemSettingsController$Result;", "context", "Landroid/content/Context;", "name", "set", "setting", "value", "Result", "app_debug"})
public final class SystemSettingsController {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "SystemSettings";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.util.SystemSettingsController INSTANCE = null;
    
    private SystemSettingsController() {
        super();
    }
    
    private final android.content.Intent intentFor(com.jarvis.assistant.util.SystemSettingsLogic.Page page) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.util.SystemSettingsController.Result open(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String name) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.util.SystemSettingsController.Result set(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String setting, @org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/util/SystemSettingsController$Result;", "", "ok", "", "message", "", "<init>", "(ZLjava/lang/String;)V", "getOk", "()Z", "getMessage", "()Ljava/lang/String;", "app_debug"})
    public static final class Result {
        private final boolean ok = false;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String message = null;
        
        public Result(boolean ok, @org.jetbrains.annotations.NotNull()
        java.lang.String message) {
            super();
        }
        
        public final boolean getOk() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getMessage() {
            return null;
        }
    }
}