package com.jarvis.assistant.security;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eJ\u0006\u0010\u0012\u001a\u00020\u0010J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/jarvis/assistant/security/AppLockVault;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "preferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "keyAlias", "", "associatedData", "", "read", "Lcom/jarvis/assistant/security/AppLockConfig;", "write", "", "config", "clear", "getKey", "Ljavax/crypto/SecretKey;", "create", "", "Companion", "app_debug"})
final class AppLockVault {
    private final android.content.SharedPreferences preferences = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String keyAlias = null;
    @org.jetbrains.annotations.NotNull()
    private final byte[] associatedData = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_RECORD = "encrypted_record";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String ANDROID_KEYSTORE = "AndroidKeyStore";
    private static final int GCM_IV_LENGTH = 12;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.Integer> ALLOWED_TIMEOUTS = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.security.AppLockVault.Companion Companion = null;
    
    public AppLockVault(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.NotNull()
    public final synchronized com.jarvis.assistant.security.AppLockConfig read() {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void write(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.security.AppLockConfig config) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void clear() {
    }
    
    private final javax.crypto.SecretKey getKey(boolean create) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/jarvis/assistant/security/AppLockVault$Companion;", "", "<init>", "()V", "KEY_RECORD", "", "ANDROID_KEYSTORE", "GCM_IV_LENGTH", "", "ALLOWED_TIMEOUTS", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}