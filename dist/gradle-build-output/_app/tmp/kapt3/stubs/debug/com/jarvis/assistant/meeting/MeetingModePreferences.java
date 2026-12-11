package com.jarvis.assistant.meeting;

/**
 * Stored settings, expiry and activity log of HOPE Meeting Mode.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001<B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0011J\u000e\u0010!\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010#\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010$\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\'\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0019J\u000e\u0010)\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010*\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0019J\u000e\u0010+\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010,\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0011J\u000e\u0010-\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0017J$\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010/2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u0005J\u001e\u00101\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005J\u0014\u00104\u001a\b\u0012\u0004\u0012\u000206052\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u00107\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u00108\u001a\u0002092\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010:\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010;\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006="}, d2 = {"Lcom/jarvis/assistant/meeting/MeetingModePreferences;", "", "<init>", "()V", "TAG", "", "FILE", "KEY_ENABLED", "KEY_END_AT", "KEY_SITUATION", "KEY_DURATION", "KEY_PROMPT", "KEY_ALLOW_STARRED", "KEY_ALLOW_REPEATED", "KEY_SMART_BY_MEETING", "KEY_LOG", "MAX_LOG", "", "ALARM_REQUEST_CODE", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "isActive", "", "situation", "Lcom/jarvis/assistant/meeting/MeetingModeLogic$Situation;", "setSituation", "", "durationMinutes", "setDurationMinutes", "minutes", "endAt", "", "customPrompt", "setCustomPrompt", "text", "allowStarred", "setAllowStarred", "value", "allowRepeated", "setAllowRepeated", "untilText", "activate", "deactivate", "replyContext", "Lkotlin/Pair;", "ownerName", "addLog", "title", "detail", "log", "", "Lcom/jarvis/assistant/meeting/MeetingModePreferences$LogEntry;", "clearLog", "alarmIntent", "Landroid/app/PendingIntent;", "scheduleEnd", "cancelEnd", "LogEntry", "app_debug"})
public final class MeetingModePreferences {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "MeetingModePrefs";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String FILE = "hope_meeting_mode";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ENABLED = "enabled";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_END_AT = "end_at";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SITUATION = "situation";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_DURATION = "duration_minutes";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_PROMPT = "custom_prompt";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ALLOW_STARRED = "allow_starred";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ALLOW_REPEATED = "allow_repeated";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SMART_BY_MEETING = "smart_enabled_by_meeting";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_LOG = "activity_log";
    private static final int MAX_LOG = 40;
    private static final int ALARM_REQUEST_CODE = 7421;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.meeting.MeetingModePreferences INSTANCE = null;
    
    private MeetingModePreferences() {
        super();
    }
    
    private final android.content.SharedPreferences prefs(android.content.Context context) {
        return null;
    }
    
    /**
     * True while Meeting Mode is on. Switches itself off once the chosen time is over.
     */
    public final boolean isActive(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.meeting.MeetingModeLogic.Situation situation(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void setSituation(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.meeting.MeetingModeLogic.Situation situation) {
    }
    
    /**
     * Minutes chosen in the screen; 0 means "until I switch it off".
     */
    public final int durationMinutes(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return 0;
    }
    
    public final void setDurationMinutes(@org.jetbrains.annotations.NotNull()
    android.content.Context context, int minutes) {
    }
    
    public final long endAt(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String customPrompt(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void setCustomPrompt(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String text) {
    }
    
    public final boolean allowStarred(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setAllowStarred(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean value) {
    }
    
    public final boolean allowRepeated(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setAllowRepeated(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean value) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String untilText(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    /**
     * Turns Meeting Mode on. It also switches HOPE Smart Auto-Reply on (if it was off) so HOPE can keep
     * chatting with the callers who reply to her SMS; [deactivate] restores the previous state.
     */
    public final void activate(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.meeting.MeetingModeLogic.Situation situation, int durationMinutes) {
    }
    
    public final void deactivate(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    /**
     * Text that tells Smart Auto-Reply about the owner's situation, or null when Meeting Mode is off.
     */
    @org.jetbrains.annotations.Nullable()
    public final kotlin.Pair<java.lang.String, java.lang.String> replyContext(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String ownerName) {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void addLog(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String detail) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.meeting.MeetingModePreferences.LogEntry> log(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void clearLog(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    private final android.app.PendingIntent alarmIntent(android.content.Context context) {
        return null;
    }
    
    private final void scheduleEnd(android.content.Context context, long endAt) {
    }
    
    private final void cancelEnd(android.content.Context context) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00a8\u0006\u0018"}, d2 = {"Lcom/jarvis/assistant/meeting/MeetingModePreferences$LogEntry;", "", "time", "", "title", "", "detail", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getTime", "()J", "getTitle", "()Ljava/lang/String;", "getDetail", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class LogEntry {
        private final long time = 0L;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String title = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String detail = null;
        
        public LogEntry(long time, @org.jetbrains.annotations.NotNull()
        java.lang.String title, @org.jetbrains.annotations.NotNull()
        java.lang.String detail) {
            super();
        }
        
        public final long getTime() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTitle() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDetail() {
            return null;
        }
        
        public final long component1() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.meeting.MeetingModePreferences.LogEntry copy(long time, @org.jetbrains.annotations.NotNull()
        java.lang.String title, @org.jetbrains.annotations.NotNull()
        java.lang.String detail) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}