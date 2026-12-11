package com.jarvis.assistant.ui.settings;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 62\u00020\u0001:\u00016B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0017H\u0014J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\b\u0010\u001c\u001a\u00020\u0017H\u0002J\b\u0010\u001d\u001a\u00020\u0017H\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\u0016\u0010\u001f\u001a\u00020\u00172\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002J\u0012\u0010#\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010\"H\u0002J\u001a\u0010%\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010&\u001a\u00020\'H\u0002J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\"H\u0002J\b\u0010*\u001a\u00020\u0017H\u0002J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-H\u0002J \u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000202H\u0002J\u0010\u00104\u001a\u0002022\u0006\u00105\u001a\u000202H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00067"}, d2 = {"Lcom/jarvis/assistant/ui/settings/TimeManagerActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "binding", "Lcom/jarvis/assistant/databinding/ActivityTimeManagerBinding;", "calendars", "Lcom/jarvis/assistant/calendar/CalendarManager;", "getCalendars", "()Lcom/jarvis/assistant/calendar/CalendarManager;", "calendars$delegate", "Lkotlin/Lazy;", "reminders", "Lcom/jarvis/assistant/reminder/ReminderManager;", "getReminders", "()Lcom/jarvis/assistant/reminder/ReminderManager;", "reminders$delegate", "calendarPermissionRequest", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "notificationPermissionRequest", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "setupActions", "updatePermissionStatus", "refreshCalendar", "observeReminders", "renderReminders", "items", "", "Lcom/jarvis/assistant/reminder/ReminderEntity;", "showReminderTimePicker", "existing", "showReminderDetails", "triggerAt", "", "showReminderActions", "reminder", "ensureNotificationPermission", "showActionResult", "result", "Lcom/jarvis/assistant/time/AlarmActionResult;", "label", "Landroid/widget/TextView;", "text", "size", "", "color", "dp", "value", "Companion", "app_debug"})
public final class TimeManagerActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.jarvis.assistant.databinding.ActivityTimeManagerBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy calendars$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy reminders$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String[]> calendarPermissionRequest = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> notificationPermissionRequest = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "TimeManagerActivity";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.ui.settings.TimeManagerActivity.Companion Companion = null;
    
    public TimeManagerActivity() {
        super();
    }
    
    private final com.jarvis.assistant.calendar.CalendarManager getCalendars() {
        return null;
    }
    
    private final com.jarvis.assistant.reminder.ReminderManager getReminders() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    private final void setupActions() {
    }
    
    private final void updatePermissionStatus() {
    }
    
    private final void refreshCalendar() {
    }
    
    private final void observeReminders() {
    }
    
    private final void renderReminders(java.util.List<com.jarvis.assistant.reminder.ReminderEntity> items) {
    }
    
    private final void showReminderTimePicker(com.jarvis.assistant.reminder.ReminderEntity existing) {
    }
    
    private final void showReminderDetails(com.jarvis.assistant.reminder.ReminderEntity existing, long triggerAt) {
    }
    
    private final void showReminderActions(com.jarvis.assistant.reminder.ReminderEntity reminder) {
    }
    
    private final void ensureNotificationPermission() {
    }
    
    private final void showActionResult(com.jarvis.assistant.time.AlarmActionResult result) {
    }
    
    private final android.widget.TextView label(java.lang.String text, int size, int color) {
        return null;
    }
    
    private final int dp(int value) {
        return 0;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/jarvis/assistant/ui/settings/TimeManagerActivity$Companion;", "", "<init>", "()V", "TAG", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}