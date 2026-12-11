package com.jarvis.assistant.license;

/**
 * Launcher screen. HOPE's own screens open only after this gate:
 *  not signed in -> Login, signed in -> verify(), licensed -> MainActivity,
 *  NO_LICENSE / DEVICE_NOT_ACTIVATED / REVOKED / EXPIRED -> Key screen.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\b\u0010\u0012\u001a\u00020\u000eH\u0014J\b\u0010\u0013\u001a\u00020\u000eH\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\b\u0010\u0017\u001a\u00020\u000eH\u0002J\b\u0010\u0018\u001a\u00020\u000eH\u0002J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/jarvis/assistant/license/LicenseGateActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "orb", "Lcom/jarvis/assistant/license/LicenseOrb;", "status", "Landroid/widget/TextView;", "progress", "Landroid/view/View;", "retry", "Lcom/google/android/material/button/MaterialButton;", "signOut", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onPause", "onDestroy", "startVoiceSession", "", "runGate", "goToLogin", "showLoading", "showProblem", "message", "", "canRetry", "Companion", "app_debug"})
public final class LicenseGateActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.jarvis.assistant.license.LicenseOrb orb;
    private android.widget.TextView status;
    private android.view.View progress;
    private com.google.android.material.button.MaterialButton retry;
    private com.google.android.material.button.MaterialButton signOut;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_START_VOICE_SESSION = "hope_license_start_voice_session";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.license.LicenseGateActivity.Companion Companion = null;
    
    public LicenseGateActivity() {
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
    
    private final void runGate() {
    }
    
    private final void goToLogin() {
    }
    
    private final void showLoading() {
    }
    
    private final void showProblem(java.lang.String message, boolean canRetry) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/jarvis/assistant/license/LicenseGateActivity$Companion;", "", "<init>", "()V", "EXTRA_START_VOICE_SESSION", "", "redirect", "", "from", "Landroid/app/Activity;", "original", "Landroid/content/Intent;", "openMain", "startVoice", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * Used by MainActivity when it is opened without a valid licence (recents, assistant gesture...).
         * Only the known "start voice session" flag is carried over, never a whole Intent, so another app
         * cannot use this exported screen to launch HOPE's private components.
         */
        public final void redirect(@org.jetbrains.annotations.NotNull()
        android.app.Activity from, @org.jetbrains.annotations.Nullable()
        android.content.Intent original) {
        }
        
        /**
         * Opens the existing HOPE main screen and closes the licence screens.
         */
        public final void openMain(@org.jetbrains.annotations.NotNull()
        android.app.Activity from, boolean startVoice) {
        }
    }
}