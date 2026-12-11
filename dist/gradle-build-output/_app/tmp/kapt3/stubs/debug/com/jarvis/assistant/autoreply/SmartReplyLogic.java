package com.jarvis.assistant.autoreply;

/**
 * Pure (Android-free) logic for HOPE Smart Auto-Reply.
 *
 * HOPE reads the available conversation context, works out what the sender wants, and replies as
 * itself. No template is needed. The Android/Gemini wiring lives in [AutoReplyCoordinator].
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003DEFB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005J\u0016\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005Jz\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010$\u001a\u00020%2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\'2\b\b\u0002\u0010(\u001a\u00020\u00052\b\b\u0002\u0010)\u001a\u00020\u00052\b\b\u0002\u0010*\u001a\u00020\u00052\b\b\u0002\u0010+\u001a\u00020\u00052\b\b\u0002\u0010,\u001a\u00020\u0005J \u0010-\u001a\b\u0012\u0004\u0012\u0002H.0\'\"\u0004\b\u0000\u0010.2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002H.0\'J\u000e\u00102\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005J\u0018\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0007H\u0002J\u0018\u00108\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u00052\b\b\u0002\u0010:\u001a\u00020;J\u0016\u0010<\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u0007J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050?2\u0006\u00106\u001a\u00020\u0005H\u0002J\u001c\u0010@\u001a\u00020%2\u0006\u00109\u001a\u00020\u00052\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00050\'J\u0016\u0010B\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J\u000e\u0010C\u001a\u00020%2\u0006\u00106\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006G"}, d2 = {"Lcom/jarvis/assistant/autoreply/SmartReplyLogic;", "", "<init>", "()V", "ASSISTANT_NAME", "", "MAX_REPLY_LENGTH", "", "MAX_CONTEXT_MESSAGES", "FIRST_CONTACT_MESSAGE", "MAX_SMART_REPLY_CHARS", "MAX_SMART_INTRO_REPLY_CHARS", "MeetingModeLimit", "CHAT_COOLDOWN_MILLIS", "", "MAX_REPLIES_PER_CHAT_PER_HOUR", "greetingPattern", "Lkotlin/text/Regex;", "howAreYouPattern", "whatToDoPattern", "thanksPattern", "goodbyePattern", "questionPattern", "mediaOnlyPattern", "detectIntent", "Lcom/jarvis/assistant/autoreply/SmartReplyLogic$Intent;", "message", "intentGuidance", "intent", "owner", "ownerLabel", "ownerName", "buildSystemInstruction", "language", "tone", "appName", "needsIntro", "", "previousReplies", "", "situation", "ownerInstructions", "contactInstructions", "latestMessage", "personality", "latestContextMessages", "T", "messages", "hinglishWords", "emojiPattern", "senderStyleHint", "cleanForChat", "raw", "limitEmoji", "text", "max", "humanTypingDelayMillis", "reply", "jitter", "", "shorten", "maxChars", "normalizedWords", "", "isRepeat", "previous", "enforceIdentity", "looksLikeAutomatedMessage", "Intent", "ReplyThrottle", "IntroTracker", "app_debug"})
public final class SmartReplyLogic {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ASSISTANT_NAME = "HOPE";
    public static final int MAX_REPLY_LENGTH = 500;
    public static final int MAX_CONTEXT_MESSAGES = 5;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIRST_CONTACT_MESSAGE = "Hey, I\'m HOPE \ud83d\ude3c";
    
    /**
     * Real WhatsApp / Instagram texts are short: one quick line. The intro reply gets a little more room.
     */
    public static final int MAX_SMART_REPLY_CHARS = 120;
    public static final int MAX_SMART_INTRO_REPLY_CHARS = 180;
    private static final int MeetingModeLimit = 1400;
    
    /**
     * Do not answer the same chat more often than this (stops bot-to-bot reply loops).
     */
    public static final long CHAT_COOLDOWN_MILLIS = 20000L;
    public static final int MAX_REPLIES_PER_CHAT_PER_HOUR = 6;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex greetingPattern = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex howAreYouPattern = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex whatToDoPattern = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex thanksPattern = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex goodbyePattern = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex questionPattern = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex mediaOnlyPattern = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex hinglishWords = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex emojiPattern = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.SmartReplyLogic INSTANCE = null;
    
    private SmartReplyLogic() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.autoreply.SmartReplyLogic.Intent detectIntent(@org.jetbrains.annotations.NotNull()
    java.lang.String message) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String intentGuidance(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.SmartReplyLogic.Intent intent, @org.jetbrains.annotations.NotNull()
    java.lang.String owner) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String ownerLabel(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerName) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String buildSystemInstruction(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerName, @org.jetbrains.annotations.NotNull()
    java.lang.String language, @org.jetbrains.annotations.NotNull()
    java.lang.String tone, @org.jetbrains.annotations.NotNull()
    java.lang.String appName, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.SmartReplyLogic.Intent intent, boolean needsIntro, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> previousReplies, @org.jetbrains.annotations.NotNull()
    java.lang.String situation, @org.jetbrains.annotations.NotNull()
    java.lang.String ownerInstructions, @org.jetbrains.annotations.NotNull()
    java.lang.String contactInstructions, @org.jetbrains.annotations.NotNull()
    java.lang.String latestMessage, @org.jetbrains.annotations.NotNull()
    java.lang.String personality) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final <T extends java.lang.Object>java.util.List<T> latestContextMessages(@org.jetbrains.annotations.NotNull()
    java.util.List<? extends T> messages) {
        return null;
    }
    
    /**
     * One line telling the model how the sender writes, so the reply can match that vibe.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String senderStyleHint(@org.jetbrains.annotations.NotNull()
    java.lang.String message) {
        return null;
    }
    
    /**
     * Makes model output look like a chat message: no markdown/lists, no stiff openers, calm punctuation.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String cleanForChat(@org.jetbrains.annotations.NotNull()
    java.lang.String raw) {
        return null;
    }
    
    private final java.lang.String limitEmoji(java.lang.String text, int max) {
        return null;
    }
    
    /**
     * A person needs a moment to type: about 1.2 s plus 45 ms per character, never under 1.5 s or over 8 s.
     */
    public final long humanTypingDelayMillis(@org.jetbrains.annotations.NotNull()
    java.lang.String reply, double jitter) {
        return 0L;
    }
    
    /**
     * Cuts at a sentence end (or word end) so a reply never exceeds [maxChars].
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String shorten(@org.jetbrains.annotations.NotNull()
    java.lang.String reply, int maxChars) {
        return null;
    }
    
    private final java.util.Set<java.lang.String> normalizedWords(java.lang.String text) {
        return null;
    }
    
    /**
     * True when [reply] says (nearly) the same thing as one of the [previous] replies.
     */
    public final boolean isRepeat(@org.jetbrains.annotations.NotNull()
    java.lang.String reply, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> previous) {
        return false;
    }
    
    /**
     * Keeps first-contact messages exact and cleans subsequent model-generated replies.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String enforceIdentity(@org.jetbrains.annotations.NotNull()
    java.lang.String reply, boolean needsIntro) {
        return null;
    }
    
    /**
     * True when the incoming text itself looks like another auto-responder (prevents two bots
     * answering each other forever).
     */
    public final boolean looksLikeAutomatedMessage(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return false;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/autoreply/SmartReplyLogic$Intent;", "", "<init>", "(Ljava/lang/String;I)V", "GREETING", "HOW_ARE_YOU", "ASKING_WHAT_TO_DO", "THANKS", "GOODBYE", "QUESTION", "MEDIA_ONLY", "OTHER", "app_debug"})
    public static enum Intent {
        /*public static final*/ GREETING /* = new GREETING() */,
        /*public static final*/ HOW_ARE_YOU /* = new HOW_ARE_YOU() */,
        /*public static final*/ ASKING_WHAT_TO_DO /* = new ASKING_WHAT_TO_DO() */,
        /*public static final*/ THANKS /* = new THANKS() */,
        /*public static final*/ GOODBYE /* = new GOODBYE() */,
        /*public static final*/ QUESTION /* = new QUESTION() */,
        /*public static final*/ MEDIA_ONLY /* = new MEDIA_ONLY() */,
        /*public static final*/ OTHER /* = new OTHER() */;
        
        Intent() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.jarvis.assistant.autoreply.SmartReplyLogic.Intent> getEntries() {
            return null;
        }
    }
    
    /**
     * Remembers first-contact introductions indefinitely unless the user clears local context.
     */
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0006J\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\rR*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/jarvis/assistant/autoreply/SmartReplyLogic$IntroTracker;", "", "<init>", "()V", "introducedAt", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "needsIntro", "", "chatKey", "restore", "", "savedAt", "lastIntroAt", "markIntroduced", "now", "clear", "app_debug"})
    public static final class IntroTracker {
        @org.jetbrains.annotations.NotNull()
        private final java.util.HashMap<java.lang.String, java.lang.Long> introducedAt = null;
        
        public IntroTracker() {
            super();
        }
        
        @kotlin.jvm.Synchronized()
        public final synchronized boolean needsIntro(@org.jetbrains.annotations.NotNull()
        java.lang.String chatKey) {
            return false;
        }
        
        /**
         * Loads a saved timestamp (kept across app restarts) without overwriting a newer one.
         */
        @kotlin.jvm.Synchronized()
        public final synchronized void restore(@org.jetbrains.annotations.NotNull()
        java.lang.String chatKey, long savedAt) {
        }
        
        @kotlin.jvm.Synchronized()
        public final synchronized long lastIntroAt(@org.jetbrains.annotations.NotNull()
        java.lang.String chatKey) {
            return 0L;
        }
        
        @kotlin.jvm.Synchronized()
        public final synchronized void markIntroduced(@org.jetbrains.annotations.NotNull()
        java.lang.String chatKey, long now) {
        }
        
        @kotlin.jvm.Synchronized()
        public final synchronized void clear() {
        }
    }
    
    /**
     * Per-chat cooldown + hourly cap. Thread-safe.
     */
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0003J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u0012J\u001e\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R6\u0010\b\u001a*\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b0\tj\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b`\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/jarvis/assistant/autoreply/SmartReplyLogic$ReplyThrottle;", "", "cooldownMillis", "", "maxPerHour", "", "<init>", "(JI)V", "sent", "Ljava/util/HashMap;", "", "Lkotlin/collections/ArrayDeque;", "Lkotlin/collections/HashMap;", "canReply", "", "chatKey", "now", "record", "", "clear", "prune", "q", "app_debug"})
    public static final class ReplyThrottle {
        private final long cooldownMillis = 0L;
        private final int maxPerHour = 0;
        @org.jetbrains.annotations.NotNull()
        private final java.util.HashMap<java.lang.String, kotlin.collections.ArrayDeque<java.lang.Long>> sent = null;
        
        public ReplyThrottle(long cooldownMillis, int maxPerHour) {
            super();
        }
        
        @kotlin.jvm.Synchronized()
        public final synchronized boolean canReply(@org.jetbrains.annotations.NotNull()
        java.lang.String chatKey, long now) {
            return false;
        }
        
        @kotlin.jvm.Synchronized()
        public final synchronized void record(@org.jetbrains.annotations.NotNull()
        java.lang.String chatKey, long now) {
        }
        
        @kotlin.jvm.Synchronized()
        public final synchronized void clear() {
        }
        
        private final void prune(kotlin.collections.ArrayDeque<java.lang.Long> q, long now) {
        }
        
        public ReplyThrottle() {
            super();
        }
    }
}