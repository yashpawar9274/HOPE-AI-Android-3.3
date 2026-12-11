package com.jarvis.assistant.security;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0014J\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014J\u000e\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0005J&\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"Lcom/jarvis/assistant/security/AppCredentialPolicy;", "", "<init>", "()V", "ITERATIONS", "", "KEY_BITS", "MIN_PATTERN_POINTS", "MAX_PIN_LENGTH", "MAX_PASSWORD_LENGTH", "LOCKOUT_THRESHOLD", "MAX_LOCKOUT_MILLIS", "", "validate", "", "type", "Lcom/jarvis/assistant/security/AppCredentialType;", "value", "", "createSalt", "", "random", "Ljava/security/SecureRandom;", "createVerifier", "salt", "matches", "", "expected", "lockoutDurationMillis", "failedAttempts", "hasTimedOut", "timeoutMinutes", "lastBackgroundAt", "now", "authenticated", "app_debug"})
public final class AppCredentialPolicy {
    private static final int ITERATIONS = 600000;
    private static final int KEY_BITS = 256;
    private static final int MIN_PATTERN_POINTS = 4;
    private static final int MAX_PIN_LENGTH = 12;
    private static final int MAX_PASSWORD_LENGTH = 128;
    private static final int LOCKOUT_THRESHOLD = 5;
    private static final long MAX_LOCKOUT_MILLIS = 900000L;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.security.AppCredentialPolicy INSTANCE = null;
    
    private AppCredentialPolicy() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String validate(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.security.AppCredentialType type, @org.jetbrains.annotations.NotNull()
    char[] value) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final byte[] createSalt(@org.jetbrains.annotations.NotNull()
    java.security.SecureRandom random) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final byte[] createVerifier(@org.jetbrains.annotations.NotNull()
    char[] value, @org.jetbrains.annotations.NotNull()
    byte[] salt) {
        return null;
    }
    
    public final boolean matches(@org.jetbrains.annotations.NotNull()
    char[] value, @org.jetbrains.annotations.NotNull()
    byte[] salt, @org.jetbrains.annotations.NotNull()
    byte[] expected) {
        return false;
    }
    
    public final long lockoutDurationMillis(int failedAttempts) {
        return 0L;
    }
    
    public final boolean hasTimedOut(int timeoutMinutes, long lastBackgroundAt, long now, boolean authenticated) {
        return false;
    }
}