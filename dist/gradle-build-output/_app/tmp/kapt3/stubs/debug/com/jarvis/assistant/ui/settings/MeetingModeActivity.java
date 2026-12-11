package com.jarvis.assistant.ui.settings;

/**
 * Settings for HOPE Meeting Mode: on/off switch, situation (meeting / sleeping / busy), how long,
 * the owner's own prompt that tells HOPE how to talk to callers, setup status and a short log.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0016H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0016H\u0002J\u0018\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0016H\u0002J\b\u0010\"\u001a\u00020\u0005H\u0002J\u0018\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&H\u0002J6\u0010\'\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020\u00072\b\b\u0002\u0010,\u001a\u00020\u00072\b\b\u0002\u0010-\u001a\u00020\u0007H\u0002J2\u0010.\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010/\u001a\u000200H\u0002J\u0010\u00101\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\fH\u0002J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0007H\u0002J<\u00105\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00052\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\u0006\u00104\u001a\u00020\u00072\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e09H\u0002J6\u0010:\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00052\u0006\u00106\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\f2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000e0>H\u0002J2\u0010?\u001a\u00020\u000e2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\f0A2\u0006\u0010B\u001a\u00020\u00162\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e09H\u0002J\u001e\u0010D\u001a\u00020(2\u0006\u0010E\u001a\u00020\f2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000e0>H\u0002J\b\u0010F\u001a\u00020\u000eH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006G"}, d2 = {"Lcom/jarvis/assistant/ui/settings/MeetingModeActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "root", "Landroid/widget/LinearLayout;", "pendingActivate", "", "promptField", "Landroid/widget/EditText;", "smsPermission", "Landroidx/activity/result/ActivityResultLauncher;", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "turnOn", "savePrompt", "render", "themeColor", "", "attribute", "dp", "value", "matchWidth", "Landroid/widget/LinearLayout$LayoutParams;", "rounded", "Landroid/graphics/drawable/GradientDrawable;", "color", "radiusDp", "card", "padDp", "group", "addRow", "target", "row", "Landroid/view/View;", "label", "Landroid/widget/TextView;", "size", "", "bold", "muted", "secondary", "text", "pad", "", "header", "iosSwitch", "Landroidx/appcompat/widget/SwitchCompat;", "initial", "switchRow", "title", "description", "onChange", "Lkotlin/Function1;", "statusRow", "ok", "hint", "onClick", "Lkotlin/Function0;", "segmented", "options", "", "selected", "onSelect", "button", "textValue", "onPause", "app_debug"})
public final class MeetingModeActivity extends androidx.appcompat.app.AppCompatActivity {
    private android.widget.LinearLayout root;
    private boolean pendingActivate = false;
    private android.widget.EditText promptField;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> smsPermission = null;
    
    public MeetingModeActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    private final void turnOn() {
    }
    
    private final void savePrompt() {
    }
    
    private final void render() {
    }
    
    private final int themeColor(int attribute) {
        return 0;
    }
    
    private final int dp(int value) {
        return 0;
    }
    
    private final android.widget.LinearLayout.LayoutParams matchWidth() {
        return null;
    }
    
    private final android.graphics.drawable.GradientDrawable rounded(int color, int radiusDp) {
        return null;
    }
    
    private final android.widget.LinearLayout card(int radiusDp, int padDp) {
        return null;
    }
    
    private final android.widget.LinearLayout group() {
        return null;
    }
    
    private final void addRow(android.widget.LinearLayout target, android.view.View row) {
    }
    
    private final android.widget.TextView label(java.lang.String value, float size, boolean bold, boolean muted, boolean secondary) {
        return null;
    }
    
    private final void text(java.lang.String value, float size, boolean bold, int color, int[] pad) {
    }
    
    private final void header(java.lang.String value) {
    }
    
    private final androidx.appcompat.widget.SwitchCompat iosSwitch(boolean initial) {
        return null;
    }
    
    private final void switchRow(android.widget.LinearLayout target, java.lang.String title, java.lang.String description, boolean initial, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onChange) {
    }
    
    private final void statusRow(android.widget.LinearLayout target, java.lang.String title, boolean ok, java.lang.String hint, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    private final void segmented(java.util.List<java.lang.String> options, int selected, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onSelect) {
    }
    
    private final android.widget.TextView button(java.lang.String textValue, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
        return null;
    }
    
    @java.lang.Override()
    protected void onPause() {
    }
}