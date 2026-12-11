package com.jarvis.assistant.security;

/**
 * Local identity check. Remote publisher verification still requires the configured HTTPS service.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/security/AppIdentityVerifier;", "", "<init>", "()V", "currentSignerSha256", "", "", "context", "Landroid/content/Context;", "isTrustedRelease", "", "report", "app_debug"})
public final class AppIdentityVerifier {
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.security.AppIdentityVerifier INSTANCE = null;
    
    private AppIdentityVerifier() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> currentSignerSha256(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final boolean isTrustedRelease(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String report(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
}