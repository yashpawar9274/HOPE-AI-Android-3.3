package com.jarvis.assistant.ui.settings;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0011H\u0014J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0002J4\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00110\u001eH\u0002J\"\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u001cH\u0002J\u001e\u0010$\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110&H\u0002J\u0010\u0010\'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0002J\b\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020(H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006."}, d2 = {"Lcom/jarvis/assistant/ui/settings/IncomingCallSettingsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "roleStatus", "Landroid/widget/TextView;", "root", "Landroid/widget/LinearLayout;", "voiceSwitch", "Landroidx/appcompat/widget/SwitchCompat;", "roleRequest", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "micPermissionRequest", "", "notificationPermissionRequest", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "updateRoleStatus", "chooseLanguage", "openCallNotificationSettings", "addSettingSwitch", "title", "description", "initial", "", "onChange", "Lkotlin/Function1;", "addText", "text", "size", "", "bold", "addButton", "onClick", "Lkotlin/Function0;", "themeColor", "", "attribute", "matchWidth", "Landroid/widget/LinearLayout$LayoutParams;", "dp", "value", "app_debug"})
public final class IncomingCallSettingsActivity extends androidx.appcompat.app.AppCompatActivity {
    private android.widget.TextView roleStatus;
    private android.widget.LinearLayout root;
    private androidx.appcompat.widget.SwitchCompat voiceSwitch;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<android.content.Intent> roleRequest = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> micPermissionRequest = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> notificationPermissionRequest = null;
    
    public IncomingCallSettingsActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    private final void updateRoleStatus() {
    }
    
    private final void chooseLanguage() {
    }
    
    private final void openCallNotificationSettings() {
    }
    
    private final androidx.appcompat.widget.SwitchCompat addSettingSwitch(java.lang.String title, java.lang.String description, boolean initial, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onChange) {
        return null;
    }
    
    private final android.widget.TextView addText(java.lang.String text, float size, boolean bold) {
        return null;
    }
    
    private final void addButton(java.lang.String text, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    private final int themeColor(int attribute) {
        return 0;
    }
    
    private final android.widget.LinearLayout.LayoutParams matchWidth() {
        return null;
    }
    
    private final int dp(int value) {
        return 0;
    }
}