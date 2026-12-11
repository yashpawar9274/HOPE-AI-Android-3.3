package com.jarvis.assistant.meeting;

/**
 * Pure (Android-free) rules for HOPE Meeting Mode.
 *
 * While Meeting Mode is on, HOPE declines incoming SIM calls, texts the caller from the owner's own
 * SIM and keeps chatting with them over SMS/WhatsApp (via Smart Auto-Reply). A second call from the
 * same number within [REPEAT_WINDOW_MS] and starred contacts can still ring through.
 *
 * Android does not let an app hear or speak into a cellular call, so HOPE never tries to talk on the
 * call itself - see README_CHANGES.md.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\'()B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J.\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0016J&\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\nJ\u000e\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0016J>\u0010\"\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\nJ\u0016\u0010%\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0016X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2 = {"Lcom/jarvis/assistant/meeting/MeetingModeLogic;", "", "<init>", "()V", "REPEAT_WINDOW_MS", "", "MAX_CUSTOM_PROMPT_CHARS", "", "MAX_SMS_CHARS", "isActive", "", "enabled", "endAtMillis", "now", "decide", "Lcom/jarvis/assistant/meeting/MeetingModeLogic$Decision;", "active", "isStarred", "allowStarred", "allowRepeated", "earlierCallsInWindow", "normalizeNumber", "", "raw", "ownerLabel", "ownerName", "cleanCustomPrompt", "text", "situationContext", "situation", "Lcom/jarvis/assistant/meeting/MeetingModeLogic$Situation;", "untilText", "ownerInstructionsBlock", "customPrompt", "buildCallerSmsPrompt", "callerName", "language", "fallbackCallerSms", "ASSISTANT_NAME", "Situation", "Decision", "RecentCallTracker", "app_debug"})
public final class MeetingModeLogic {
    public static final long REPEAT_WINDOW_MS = 300000L;
    public static final int MAX_CUSTOM_PROMPT_CHARS = 1200;
    public static final int MAX_SMS_CHARS = 300;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ASSISTANT_NAME = "HOPE";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.meeting.MeetingModeLogic INSTANCE = null;
    
    private MeetingModeLogic() {
        super();
    }
    
    public final boolean isActive(boolean enabled, long endAtMillis, long now) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.meeting.MeetingModeLogic.Decision decide(boolean active, boolean isStarred, boolean allowStarred, boolean allowRepeated, int earlierCallsInWindow) {
        return null;
    }
    
    /**
     * Last 10 digits, so "+91 98765 43210", "09876543210" and "9876543210" are the same caller.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String normalizeNumber(@org.jetbrains.annotations.NotNull()
    java.lang.String raw) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String ownerLabel(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerName) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String cleanCustomPrompt(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return null;
    }
    
    /**
     * One sentence describing the owner's situation (used inside prompts).
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String situationContext(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerName, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.meeting.MeetingModeLogic.Situation situation, @org.jetbrains.annotations.NotNull()
    java.lang.String untilText, boolean allowRepeated) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String ownerInstructionsBlock(@org.jetbrains.annotations.NotNull()
    java.lang.String customPrompt) {
        return null;
    }
    
    /**
     * System prompt for the one SMS HOPE sends right after declining a call.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String buildCallerSmsPrompt(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerName, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.meeting.MeetingModeLogic.Situation situation, @org.jetbrains.annotations.NotNull()
    java.lang.String untilText, @org.jetbrains.annotations.NotNull()
    java.lang.String customPrompt, @org.jetbrains.annotations.NotNull()
    java.lang.String callerName, @org.jetbrains.annotations.NotNull()
    java.lang.String language, boolean allowRepeated) {
        return null;
    }
    
    /**
     * Used only if the AI service is not reachable at the moment the call is declined.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String fallbackCallerSms(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerName, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.meeting.MeetingModeLogic.Situation situation) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/meeting/MeetingModeLogic$Decision;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_ACTIVE", "SCREEN", "RING_THROUGH_REPEATED", "RING_THROUGH_STARRED", "app_debug"})
    public static enum Decision {
        /*public static final*/ NOT_ACTIVE /* = new NOT_ACTIVE() */,
        /*public static final*/ SCREEN /* = new SCREEN() */,
        /*public static final*/ RING_THROUGH_REPEATED /* = new RING_THROUGH_REPEATED() */,
        /*public static final*/ RING_THROUGH_STARRED /* = new RING_THROUGH_STARRED() */;
        
        Decision() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.jarvis.assistant.meeting.MeetingModeLogic.Decision> getEntries() {
            return null;
        }
    }
    
    /**
     * Counts earlier calls per number inside a time window. Thread-safe.
     */
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bR6\u0010\u0004\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/jarvis/assistant/meeting/MeetingModeLogic$RecentCallTracker;", "", "<init>", "()V", "calls", "Ljava/util/HashMap;", "", "Lkotlin/collections/ArrayDeque;", "", "Lkotlin/collections/HashMap;", "countWithin", "", "key", "windowMs", "now", "record", "", "app_debug"})
    public static final class RecentCallTracker {
        @org.jetbrains.annotations.NotNull()
        private final java.util.HashMap<java.lang.String, kotlin.collections.ArrayDeque<java.lang.Long>> calls = null;
        
        public RecentCallTracker() {
            super();
        }
        
        @kotlin.jvm.Synchronized()
        public final synchronized int countWithin(@org.jetbrains.annotations.NotNull()
        java.lang.String key, long windowMs, long now) {
            return 0;
        }
        
        @kotlin.jvm.Synchronized()
        public final synchronized void record(@org.jetbrains.annotations.NotNull()
        java.lang.String key, long now) {
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u0010"}, d2 = {"Lcom/jarvis/assistant/meeting/MeetingModeLogic$Situation;", "", "label", "", "phrase", "hinglish", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getPhrase", "getHinglish", "MEETING", "SLEEPING", "BUSY", "Companion", "app_debug"})
    public static enum Situation {
        /*public static final*/ MEETING /* = new MEETING(null, null, null) */,
        /*public static final*/ SLEEPING /* = new SLEEPING(null, null, null) */,
        /*public static final*/ BUSY /* = new BUSY(null, null, null) */;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String label = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String phrase = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String hinglish = null;
        @org.jetbrains.annotations.NotNull()
        public static final com.jarvis.assistant.meeting.MeetingModeLogic.Situation.Companion Companion = null;
        
        Situation(java.lang.String label, java.lang.String phrase, java.lang.String hinglish) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getLabel() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getPhrase() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getHinglish() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.jarvis.assistant.meeting.MeetingModeLogic.Situation> getEntries() {
            return null;
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/meeting/MeetingModeLogic$Situation$Companion;", "", "<init>", "()V", "fromName", "Lcom/jarvis/assistant/meeting/MeetingModeLogic$Situation;", "name", "", "app_debug"})
        public static final class Companion {
            
            private Companion() {
                super();
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.jarvis.assistant.meeting.MeetingModeLogic.Situation fromName(@org.jetbrains.annotations.Nullable()
            java.lang.String name) {
                return null;
            }
        }
    }
}