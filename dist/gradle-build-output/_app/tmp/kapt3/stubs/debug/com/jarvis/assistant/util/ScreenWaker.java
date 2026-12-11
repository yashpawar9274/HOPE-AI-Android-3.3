package com.jarvis.assistant.util;

/**
 * Lets HOPE run screen-based tasks (open app, tap, type, YouTube, WhatsApp...) when the display is off.
 *
 * It turns the screen on with a wake lock and keeps it on while the task runs. It can NOT unlock a
 * phone that is protected by a PIN, pattern, password or fingerprint - Android does not allow that
 * and HOPE never stores unlock credentials. In that case [Result.LOCKED] is returned so HOPE can ask
 * the owner to unlock once.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0018\u00010\u000eR\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/jarvis/assistant/util/ScreenWaker;", "", "<init>", "()V", "TAG", "", "HOLD_MS", "", "SCREEN_ON_WAIT_MS", "SCREEN_TOOLS", "", "getSCREEN_TOOLS", "()Ljava/util/Set;", "lock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "prepareForTask", "Lcom/jarvis/assistant/util/ScreenWaker$Result;", "context", "Landroid/content/Context;", "release", "", "Result", "app_debug"})
public final class ScreenWaker {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "ScreenWaker";
    private static final long HOLD_MS = 120000L;
    private static final long SCREEN_ON_WAIT_MS = 2000L;
    
    /**
     * Tools that need the display. Calls, volume, torch, location etc. work with the screen off.
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.String> SCREEN_TOOLS = null;
    @org.jetbrains.annotations.Nullable()
    private static android.os.PowerManager.WakeLock lock;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.util.ScreenWaker INSTANCE = null;
    
    private ScreenWaker() {
        super();
    }
    
    /**
     * Tools that need the display. Calls, volume, torch, location etc. work with the screen off.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> getSCREEN_TOOLS() {
        return null;
    }
    
    @kotlin.Suppress(names = {"DEPRECATION"})
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.NotNull()
    public final synchronized com.jarvis.assistant.util.ScreenWaker.Result prepareForTask(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    /**
     * Lets the screen go back to sleep normally once the task is over.
     */
    @kotlin.jvm.Synchronized()
    public final synchronized void release() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/jarvis/assistant/util/ScreenWaker$Result;", "", "<init>", "(Ljava/lang/String;I)V", "SCREEN_ON", "LOCKED", "FAILED", "app_debug"})
    public static enum Result {
        /*public static final*/ SCREEN_ON /* = new SCREEN_ON() */,
        /*public static final*/ LOCKED /* = new LOCKED() */,
        /*public static final*/ FAILED /* = new FAILED() */;
        
        Result() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.jarvis.assistant.util.ScreenWaker.Result> getEntries() {
            return null;
        }
    }
}