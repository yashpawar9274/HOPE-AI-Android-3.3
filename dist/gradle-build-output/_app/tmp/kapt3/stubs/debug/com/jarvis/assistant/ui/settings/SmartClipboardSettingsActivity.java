package com.jarvis.assistant.ui.settings;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J6\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00172\b\b\u0002\u0010!\u001a\u00020\u00172\b\b\u0002\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020\rH\u0002J\u0010\u0010%\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020#H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/jarvis/assistant/ui/settings/SmartClipboardSettingsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "preferences", "Lcom/jarvis/assistant/data/preferences/AppPreferences;", "getPreferences", "()Lcom/jarvis/assistant/data/preferences/AppPreferences;", "preferences$delegate", "Lkotlin/Lazy;", "historyButton", "Landroid/widget/Button;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "createContent", "Landroid/view/View;", "toggle", "Lcom/google/android/material/switchmaterial/SwitchMaterial;", "title", "", "checked", "", "onChanged", "Lkotlin/Function1;", "button", "text", "Landroid/widget/TextView;", "value", "size", "", "bold", "muted", "top", "", "showHistory", "dp", "app_debug"})
public final class SmartClipboardSettingsActivity extends androidx.appcompat.app.AppCompatActivity {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy preferences$delegate = null;
    private android.widget.Button historyButton;
    
    public SmartClipboardSettingsActivity() {
        super();
    }
    
    private final com.jarvis.assistant.data.preferences.AppPreferences getPreferences() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final android.view.View createContent() {
        return null;
    }
    
    private final com.google.android.material.switchmaterial.SwitchMaterial toggle(java.lang.String title, boolean checked, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onChanged) {
        return null;
    }
    
    private final android.widget.Button button(java.lang.String title) {
        return null;
    }
    
    private final android.widget.TextView text(java.lang.String value, float size, boolean bold, boolean muted, int top) {
        return null;
    }
    
    private final void showHistory() {
    }
    
    private final int dp(int value) {
        return 0;
    }
}