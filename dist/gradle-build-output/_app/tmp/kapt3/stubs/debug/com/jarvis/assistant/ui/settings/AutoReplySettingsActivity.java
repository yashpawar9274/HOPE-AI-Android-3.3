package com.jarvis.assistant.ui.settings;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 V2\u00020\u0001:\u0001VB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0011H\u0014J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0002J\b\u0010\u001a\u001a\u00020\u0011H\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u0005H\u0002J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\'2\u0006\u0010(\u001a\u00020)H\u0002J4\u0010*\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00110-H\u0002J\b\u0010.\u001a\u00020\u0011H\u0002J\b\u0010/\u001a\u00020\u0011H\u0002J\b\u00100\u001a\u00020\u0011H\u0002J\b\u00101\u001a\u00020\u0011H\u0002J\b\u00102\u001a\u00020\u0011H\u0002J4\u00103\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u0002062\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00110-H\u0002J\b\u00108\u001a\u00020\u0011H\u0002J\u0010\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020)H\u0002J\b\u0010;\u001a\u00020\u0011H\u0002J,\u0010<\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00110-H\u0002J\b\u0010>\u001a\u00020\u0011H\u0002J\u0010\u0010?\u001a\u00020\u00112\u0006\u0010@\u001a\u00020AH\u0002J\b\u0010B\u001a\u00020\u0011H\u0002J\b\u0010C\u001a\u00020\u0011H\u0002J\b\u0010D\u001a\u00020\u0011H\u0002J\b\u0010E\u001a\u00020\u0011H\u0002J\b\u0010F\u001a\u00020\u0011H\u0002J\"\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020J2\b\b\u0002\u0010K\u001a\u00020)H\u0002J\u001e\u0010L\u001a\u00020\u00112\u0006\u0010M\u001a\u00020\u000f2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00110OH\u0002J\b\u0010P\u001a\u00020QH\u0002J\u0010\u0010R\u001a\u00020\u001f2\u0006\u0010S\u001a\u00020\u001fH\u0002J\u0010\u0010T\u001a\u00020\u001f2\u0006\u0010U\u001a\u00020\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006W"}, d2 = {"Lcom/jarvis/assistant/ui/settings/AutoReplySettingsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "root", "Landroid/widget/LinearLayout;", "serviceStatus", "Landroid/widget/TextView;", "notificationStatus", "replyStatus", "dashboardSummary", "dashboardStats", "dashboardActivity", "requestNotificationPermission", "Landroidx/activity/result/ActivityResultLauncher;", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "addLargeTitle", "title", "subtitle", "addSmartHeroCard", "addDashboardSummary", "refreshDashboard", "group", "rounded", "Landroid/graphics/drawable/GradientDrawable;", "color", "", "radiusDp", "ensureGroup", "addRowTo", "target", "row", "Landroid/view/View;", "iosSwitch", "Landroidx/appcompat/widget/SwitchCompat;", "initial", "", "addSettingSwitch", "description", "onChange", "Lkotlin/Function1;", "chooseReplyLanguage", "editReplyTemplate", "previewReply", "editReplyDelay", "editDailyLimit", "showNumberInput", "current", "range", "Lkotlin/ranges/IntRange;", "save", "editQuietHours", "editExclusions", "contacts", "createRule", "promptRuleField", "onValue", "showRules", "testRule", "rule", "Lcom/jarvis/assistant/autoreply/NotificationRule;", "showNotificationHistory", "clearNotificationHistory", "chooseHistoryRetention", "showExecutionLog", "updatePermissionStatus", "addText", "textValue", "size", "", "bold", "addButton", "label", "onClick", "Lkotlin/Function0;", "matchWidth", "Landroid/widget/LinearLayout$LayoutParams;", "themeColor", "attribute", "dp", "value", "Companion", "app_debug"})
public final class AutoReplySettingsActivity extends androidx.appcompat.app.AppCompatActivity {
    private android.widget.LinearLayout root;
    private android.widget.TextView serviceStatus;
    private android.widget.TextView notificationStatus;
    private android.widget.TextView replyStatus;
    private android.widget.TextView dashboardSummary;
    private android.widget.TextView dashboardStats;
    private android.widget.TextView dashboardActivity;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> requestNotificationPermission = null;
    @org.jetbrains.annotations.Nullable()
    private android.widget.LinearLayout group;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String TAG = "AutoReplySettings";
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.ui.settings.AutoReplySettingsActivity.Companion Companion = null;
    
    public AutoReplySettingsActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    private final void addLargeTitle(java.lang.String title, java.lang.String subtitle) {
    }
    
    /**
     * The one switch that turns the whole feature on: HOPE Smart Auto-Reply.
     */
    private final void addSmartHeroCard() {
    }
    
    private final void addDashboardSummary() {
    }
    
    private final void refreshDashboard() {
    }
    
    private final android.graphics.drawable.GradientDrawable rounded(int color, int radiusDp) {
        return null;
    }
    
    private final android.widget.LinearLayout ensureGroup() {
        return null;
    }
    
    private final void addRowTo(android.widget.LinearLayout target, android.view.View row) {
    }
    
    private final androidx.appcompat.widget.SwitchCompat iosSwitch(boolean initial) {
        return null;
    }
    
    private final void addSettingSwitch(java.lang.String title, java.lang.String description, boolean initial, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onChange) {
    }
    
    private final void chooseReplyLanguage() {
    }
    
    private final void editReplyTemplate() {
    }
    
    private final void previewReply() {
    }
    
    private final void editReplyDelay() {
    }
    
    private final void editDailyLimit() {
    }
    
    private final void showNumberInput(java.lang.String title, java.lang.String current, kotlin.ranges.IntRange range, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> save) {
    }
    
    private final void editQuietHours() {
    }
    
    private final void editExclusions(boolean contacts) {
    }
    
    private final void createRule() {
    }
    
    private final void promptRuleField(java.lang.String title, java.lang.String initial, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onValue) {
    }
    
    private final void showRules() {
    }
    
    private final void testRule(com.jarvis.assistant.autoreply.NotificationRule rule) {
    }
    
    private final void showNotificationHistory() {
    }
    
    private final void clearNotificationHistory() {
    }
    
    private final void chooseHistoryRetention() {
    }
    
    private final void showExecutionLog() {
    }
    
    private final void updatePermissionStatus() {
    }
    
    private final android.widget.TextView addText(java.lang.String textValue, float size, boolean bold) {
        return null;
    }
    
    private final void addButton(java.lang.String label, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    private final android.widget.LinearLayout.LayoutParams matchWidth() {
        return null;
    }
    
    private final int themeColor(int attribute) {
        return 0;
    }
    
    private final int dp(int value) {
        return 0;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/jarvis/assistant/ui/settings/AutoReplySettingsActivity$Companion;", "", "<init>", "()V", "TAG", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}