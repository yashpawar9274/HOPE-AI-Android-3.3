package com.jarvis.assistant.license;

/**
 * Firebase Authentication: Email/Password (sign in, sign up, forgot password) and Google
 * (Credential Manager). Same Firebase project and sign-in methods as the HOPE AI website, so users
 * sign in with the account they bought with.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\b\u0010\"\u001a\u00020\u001fH\u0014J\b\u0010#\u001a\u00020\u001fH\u0014J\u0006\u0010$\u001a\u00020\u001fJ\b\u0010%\u001a\u00020\u001fH\u0014J\b\u0010&\u001a\u00020\u001fH\u0014J\b\u0010\'\u001a\u00020\u001fH\u0002J\b\u0010(\u001a\u00020\u001fH\u0002J\u0018\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0005H\u0002J\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u0005H\u0002J\b\u0010/\u001a\u00020\u0005H\u0002J\n\u00100\u001a\u0004\u0018\u00010+H\u0002J\u0010\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020+H\u0002J\b\u00103\u001a\u00020\u001fH\u0002J\b\u00104\u001a\u00020\u001fH\u0002J\n\u00105\u001a\u0004\u0018\u00010+H\u0002J\b\u00106\u001a\u00020\u001fH\u0002J\b\u00107\u001a\u00020\u001fH\u0002J\u0010\u00108\u001a\u00020+2\u0006\u0010,\u001a\u000209H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006:"}, d2 = {"Lcom/jarvis/assistant/license/LoginActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "createMode", "", "title", "Landroid/widget/TextView;", "subtitle", "banner", "nameLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "nameInput", "Lcom/google/android/material/textfield/TextInputEditText;", "emailLayout", "emailInput", "passwordLayout", "passwordInput", "confirmLayout", "confirmInput", "passwordStrength", "forgot", "primary", "Lcom/google/android/material/button/MaterialButton;", "google", "toggle", "progress", "Landroid/view/View;", "orb", "Lcom/jarvis/assistant/license/LicenseOrb;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onPostResume", "showPendingDemoExpiredNotice", "onPause", "onDestroy", "applyMode", "clearErrors", "showBanner", "message", "", "error", "setLoading", "loading", "firebaseReady", "readEmail", "updatePasswordStrength", "password", "submit", "sendPasswordReset", "webClientId", "signInWithGoogle", "onSignedIn", "describe", "", "app_debug"})
public final class LoginActivity extends androidx.appcompat.app.AppCompatActivity {
    private boolean createMode = false;
    private android.widget.TextView title;
    private android.widget.TextView subtitle;
    private android.widget.TextView banner;
    private com.google.android.material.textfield.TextInputLayout nameLayout;
    private com.google.android.material.textfield.TextInputEditText nameInput;
    private com.google.android.material.textfield.TextInputLayout emailLayout;
    private com.google.android.material.textfield.TextInputEditText emailInput;
    private com.google.android.material.textfield.TextInputLayout passwordLayout;
    private com.google.android.material.textfield.TextInputEditText passwordInput;
    private com.google.android.material.textfield.TextInputLayout confirmLayout;
    private com.google.android.material.textfield.TextInputEditText confirmInput;
    private android.widget.TextView passwordStrength;
    private android.widget.TextView forgot;
    private com.google.android.material.button.MaterialButton primary;
    private com.google.android.material.button.MaterialButton google;
    private android.widget.TextView toggle;
    private android.view.View progress;
    private com.jarvis.assistant.license.LicenseOrb orb;
    
    public LoginActivity() {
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
    protected void onPostResume() {
    }
    
    public final void showPendingDemoExpiredNotice() {
    }
    
    @java.lang.Override()
    protected void onPause() {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
    
    private final void applyMode() {
    }
    
    private final void clearErrors() {
    }
    
    private final void showBanner(java.lang.String message, boolean error) {
    }
    
    private final void setLoading(boolean loading) {
    }
    
    private final boolean firebaseReady() {
        return false;
    }
    
    private final java.lang.String readEmail() {
        return null;
    }
    
    private final void updatePasswordStrength(java.lang.String password) {
    }
    
    private final void submit() {
    }
    
    private final void sendPasswordReset() {
    }
    
    /**
     * `default_web_client_id` is generated from google-services.json; it is absent until that file is added.
     */
    private final java.lang.String webClientId() {
        return null;
    }
    
    private final void signInWithGoogle() {
    }
    
    private final void onSignedIn() {
    }
    
    private final java.lang.String describe(java.lang.Throwable error) {
        return null;
    }
}