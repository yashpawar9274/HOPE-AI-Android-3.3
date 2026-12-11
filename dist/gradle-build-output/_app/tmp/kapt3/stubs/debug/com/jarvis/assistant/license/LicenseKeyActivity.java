package com.jarvis.assistant.license;

/**
 * Licence key screen: one field (HOPE-XXXXX-XXXXX-XXXXX-XXXXX, upper-cased and dashed as you type or
 * paste), "Unlock" (POST /api/activate), "Buy HOPE AI" and "Sign out". The server's own message is
 * shown for every error (WRONG_ACCOUNT, DEVICE_LIMIT, KEY_NOT_FOUND, LICENSE_REVOKED, RATE_LIMITED...).
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \'2\u00020\u0001:\u0001\'B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0015H\u0014J\b\u0010\u0019\u001a\u00020\u0015H\u0014J\b\u0010\u001a\u001a\u00020\u0015H\u0014J\b\u0010\u001b\u001a\u00020\u0013H\u0002J \u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002J\u0018\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0013H\u0002J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0013H\u0002J\b\u0010\n\u001a\u00020\u0015H\u0002J\b\u0010%\u001a\u00020\u0015H\u0002J\b\u0010&\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2 = {"Lcom/jarvis/assistant/license/LicenseKeyActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "banner", "Landroid/widget/TextView;", "keyLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "keyInput", "Lcom/google/android/material/textfield/TextInputEditText;", "unlock", "Lcom/google/android/material/button/MaterialButton;", "buy", "signOut", "progress", "Landroid/view/View;", "orb", "Lcom/jarvis/assistant/license/LicenseOrb;", "loading", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onPause", "onDestroy", "startVoiceSession", "reasonMessage", "Lkotlin/Pair;", "", "reason", "showBanner", "message", "error", "setLoading", "value", "openBuyPage", "signOutAndLogin", "Companion", "app_debug"})
public final class LicenseKeyActivity extends androidx.appcompat.app.AppCompatActivity {
    private android.widget.TextView banner;
    private com.google.android.material.textfield.TextInputLayout keyLayout;
    private com.google.android.material.textfield.TextInputEditText keyInput;
    private com.google.android.material.button.MaterialButton unlock;
    private com.google.android.material.button.MaterialButton buy;
    private com.google.android.material.button.MaterialButton signOut;
    private android.view.View progress;
    @org.jetbrains.annotations.Nullable()
    private com.jarvis.assistant.license.LicenseOrb orb;
    private boolean loading = false;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String EXTRA_REASON = "hope_license_reason";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.license.LicenseKeyActivity.Companion Companion = null;
    
    public LicenseKeyActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    @java.lang.Override()
    protected void onPause() {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
    
    private final boolean startVoiceSession() {
        return false;
    }
    
    /**
     * Returns (message, isError) for the reason the gate sent the user here, or null.
     */
    private final kotlin.Pair<java.lang.String, java.lang.Boolean> reasonMessage(java.lang.String reason) {
        return null;
    }
    
    private final void showBanner(java.lang.String message, boolean error) {
    }
    
    private final void setLoading(boolean value) {
    }
    
    private final void unlock() {
    }
    
    private final void openBuyPage() {
    }
    
    private final void signOutAndLogin() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/jarvis/assistant/license/LicenseKeyActivity$Companion;", "", "<init>", "()V", "EXTRA_REASON", "", "intent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "reason", "startVoice", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.content.Intent intent(@org.jetbrains.annotations.NotNull()
        android.content.Context context, @org.jetbrains.annotations.Nullable()
        java.lang.String reason, boolean startVoice) {
            return null;
        }
    }
}