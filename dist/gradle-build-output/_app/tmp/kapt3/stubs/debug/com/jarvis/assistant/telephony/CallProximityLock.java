package com.jarvis.assistant.telephony;

/**
 * Turns the display off while the phone is held to the ear, like every phone app does.
 * It is only held while the call uses the earpiece; speaker, Bluetooth or a wired headset release it.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0018\u00010\tR\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\f\u00a8\u0006\u0012"}, d2 = {"Lcom/jarvis/assistant/telephony/CallProximityLock;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "power", "Landroid/os/PowerManager;", "lock", "Landroid/os/PowerManager$WakeLock;", "isSupported", "", "()Z", "setEnabled", "", "enabled", "release", "Companion", "app_debug"})
public final class CallProximityLock {
    @org.jetbrains.annotations.NotNull()
    private final android.os.PowerManager power = null;
    @org.jetbrains.annotations.Nullable()
    private android.os.PowerManager.WakeLock lock;
    private final boolean isSupported = false;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "CallProximityLock";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.telephony.CallProximityLock.Companion Companion = null;
    
    public CallProximityLock(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    public final boolean isSupported() {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void setEnabled(boolean enabled) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void release() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/jarvis/assistant/telephony/CallProximityLock$Companion;", "", "<init>", "()V", "TAG", "", "isHeadsetConnected", "", "context", "Landroid/content/Context;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * True when a Bluetooth or wired headset is connected, so the phone is not at the ear.
         */
        public final boolean isHeadsetConnected(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return false;
        }
    }
}