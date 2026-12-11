package com.jarvis.assistant.ui.settings;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 22\u00020\u0001:\u00012B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\b\u0010\u0012\u001a\u00020\u000eH\u0014J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u001bH\u0002J\b\u0010\"\u001a\u00020\u000eH\u0002J\u001e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\'H\u0002J\u0018\u0010(\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\b\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020,2\u0006\u00101\u001a\u00020,H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\f\u00a8\u00063"}, d2 = {"Lcom/jarvis/assistant/ui/settings/NotificationInboxActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "entries", "Landroid/widget/LinearLayout;", "status", "Landroid/widget/TextView;", "receiverRegistered", "", "inboxChanges", "Landroid/content/BroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onPause", "refreshInbox", "notificationCard", "Landroid/view/View;", "record", "Lcom/jarvis/assistant/autoreply/NotificationRecord;", "openRecord", "showNotificationDetails", "message", "", "previewSpokenReply", "speakReplySuggestion", "suggestion", "appIcon", "Landroid/graphics/drawable/Drawable;", "packageName", "confirmClear", "actionButton", "Landroid/widget/Button;", "label", "action", "Lkotlin/Function0;", "showError", "error", "", "themeColor", "", "attribute", "matchWidth", "Landroid/widget/LinearLayout$LayoutParams;", "dp", "value", "Companion", "app_debug"})
public final class NotificationInboxActivity extends androidx.appcompat.app.AppCompatActivity {
    private android.widget.LinearLayout entries;
    private android.widget.TextView status;
    private boolean receiverRegistered = false;
    @org.jetbrains.annotations.NotNull()
    private final android.content.BroadcastReceiver inboxChanges = null;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String TAG = "NotificationInbox";
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.ui.settings.NotificationInboxActivity.Companion Companion = null;
    
    public NotificationInboxActivity() {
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
    
    private final void refreshInbox() {
    }
    
    private final android.view.View notificationCard(com.jarvis.assistant.autoreply.NotificationRecord record) {
        return null;
    }
    
    private final void openRecord(com.jarvis.assistant.autoreply.NotificationRecord record) {
    }
    
    private final void showNotificationDetails(com.jarvis.assistant.autoreply.NotificationRecord record, java.lang.String message) {
    }
    
    private final void previewSpokenReply(com.jarvis.assistant.autoreply.NotificationRecord record) {
    }
    
    private final void speakReplySuggestion(java.lang.String suggestion) {
    }
    
    private final android.graphics.drawable.Drawable appIcon(java.lang.String packageName) {
        return null;
    }
    
    private final void confirmClear() {
    }
    
    private final android.widget.Button actionButton(java.lang.String label, kotlin.jvm.functions.Function0<kotlin.Unit> action) {
        return null;
    }
    
    private final void showError(java.lang.String message, java.lang.Throwable error) {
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
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/jarvis/assistant/ui/settings/NotificationInboxActivity$Companion;", "", "<init>", "()V", "TAG", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}