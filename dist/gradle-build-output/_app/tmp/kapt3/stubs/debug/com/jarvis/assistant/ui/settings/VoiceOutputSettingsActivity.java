package com.jarvis.assistant.ui.settings;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0002J\b\u0010\u0017\u001a\u00020\u000fH\u0002J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J,\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001a2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f0!H\u0002J\u0010\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u001eH\u0002J\u0010\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u001eH\u0002J\u0010\u0010%\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u001eH\u0002J\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010\'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020(2\u0006\u0010#\u001a\u00020(H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2 = {"Lcom/jarvis/assistant/ui/settings/VoiceOutputSettingsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "preferences", "Lcom/jarvis/assistant/data/preferences/AppPreferences;", "getPreferences", "()Lcom/jarvis/assistant/data/preferences/AppPreferences;", "preferences$delegate", "Lkotlin/Lazy;", "statusText", "Landroid/widget/TextView;", "personaText", "quietHoursText", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "buildContent", "Landroid/view/View;", "updatePersona", "refreshStatus", "updateQuietHours", "chooseQuietHour", "isStart", "", "switch", "Landroidx/appcompat/widget/SwitchCompat;", "label", "", "checked", "onChange", "Lkotlin/Function1;", "title", "value", "sectionTitle", "body", "formatTime", "minute", "", "dp", "app_debug"})
public final class VoiceOutputSettingsActivity extends androidx.appcompat.app.AppCompatActivity {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy preferences$delegate = null;
    private android.widget.TextView statusText;
    private android.widget.TextView personaText;
    private android.widget.TextView quietHoursText;
    
    public VoiceOutputSettingsActivity() {
        super();
    }
    
    private final com.jarvis.assistant.data.preferences.AppPreferences getPreferences() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    private final android.view.View buildContent() {
        return null;
    }
    
    private final void updatePersona() {
    }
    
    private final void refreshStatus() {
    }
    
    private final void updateQuietHours() {
    }
    
    private final void chooseQuietHour(boolean isStart) {
    }
    
    private final android.widget.TextView title(java.lang.String value) {
        return null;
    }
    
    private final android.widget.TextView sectionTitle(java.lang.String value) {
        return null;
    }
    
    private final android.widget.TextView body(java.lang.String value) {
        return null;
    }
    
    private final java.lang.String formatTime(int minute) {
        return null;
    }
    
    private final int dp(int value) {
        return 0;
    }
}