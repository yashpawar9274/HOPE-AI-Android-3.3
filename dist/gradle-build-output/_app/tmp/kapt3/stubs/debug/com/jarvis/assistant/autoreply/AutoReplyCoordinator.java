package com.jarvis.assistant.autoreply;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u00ca\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001uB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J6\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\'2\b\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+J<\u0010,\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0082@\u00a2\u0006\u0002\u0010-J \u0010.\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0005H\u0002J\u0006\u00100\u001a\u00020\"J\u0006\u00101\u001a\u00020\"J\u000e\u00102\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J\u0006\u00103\u001a\u00020\"J\u001e\u00104\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005J@\u00106\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00052\u0018\u00109\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050;\u0012\u0004\u0012\u00020\"0:J&\u0010<\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010=\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\u0005J.\u0010?\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010=\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005J\b\u0010@\u001a\u00020\bH\u0002J\b\u0010A\u001a\u00020\u0005H\u0002J\u000e\u0010B\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005J\u0016\u0010C\u001a\u00020\u00182\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0005J \u0010D\u001a\u00020\u00182\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005H\u0002JL\u0010E\u001a\u00020\u00182\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00052\b\u0010F\u001a\u0004\u0018\u00010\u00052\b\u0010G\u001a\u0004\u0018\u00010H2\b\u0010*\u001a\u0004\u0018\u00010+H\u0082@\u00a2\u0006\u0002\u0010IJ\u0012\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010K\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\'H\u0002J\u0016\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00140M2\u0006\u0010&\u001a\u00020\'H\u0002J \u0010N\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\'2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u0005H\u0002J\u0010\u0010P\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\'H\u0002J\u0010\u0010Q\u001a\u00020\u00052\u0006\u00108\u001a\u00020RH\u0002J\u0010\u0010S\u001a\u00020\u00182\u0006\u00108\u001a\u00020RH\u0002J\u0016\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00050M2\u0006\u0010U\u001a\u00020\u0005H\u0002J\u0018\u0010V\u001a\u00020\"2\u0006\u0010U\u001a\u00020\u00052\u0006\u0010W\u001a\u00020\u0005H\u0002J$\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00140M2\u0006\u0010U\u001a\u00020\u00052\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00140MH\u0002J.\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00140M2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u0014H\u0002J\u0012\u0010\\\u001a\u0004\u0018\u00010]2\u0006\u0010&\u001a\u00020\'H\u0002JV\u0010^\u001a\u00020\u00052\u0006\u0010_\u001a\u00020`2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00140M2\u0006\u0010b\u001a\u00020\u00052\b\b\u0002\u0010c\u001a\u00020\u00182\b\b\u0002\u0010d\u001a\u00020\u00052\b\b\u0002\u0010U\u001a\u00020\u00052\n\b\u0002\u0010G\u001a\u0004\u0018\u00010HH\u0082@\u00a2\u0006\u0002\u0010eJ \u0010f\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010g\u001a\u00020]2\u0006\u0010W\u001a\u00020\u0005H\u0002J\u0018\u0010h\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u0005H\u0002J\u0014\u0010i\u001a\u00020\u00052\n\u0010j\u001a\u00060kj\u0002`lH\u0002J(\u0010m\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005H\u0002J\u0018\u0010n\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005H\u0002J\u0010\u0010o\u001a\u00020p2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010q\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000RN\u0010\u0015\u001aB\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00180\u0018 \u0017* \u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00180\u0018\u0018\u00010\u00160\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u001a0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00130\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006v"}, d2 = {"Lcom/jarvis/assistant/autoreply/AutoReplyCoordinator;", "", "<init>", "()V", "TAG", "", "CHANNEL_ID", "MAX_HISTORY_MESSAGES", "", "MAX_MESSAGE_LENGTH", "MAX_REPLY_LENGTH", "scope", "Lkotlinx/coroutines/CoroutineScope;", "chatLocks", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/sync/Mutex;", "chatGenerations", "Ljava/util/concurrent/atomic/AtomicLong;", "histories", "", "Lcom/jarvis/assistant/autoreply/AutoReplyCoordinator$Message;", "inFlightSubmissions", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "", "pendingReplyJobs", "Lkotlin/Pair;", "Lkotlinx/coroutines/Job;", "throttle", "Lcom/jarvis/assistant/autoreply/SmartReplyLogic$ReplyThrottle;", "introTracker", "Lcom/jarvis/assistant/autoreply/SmartReplyLogic$IntroTracker;", "sentReplies", "onNotification", "", "context", "Landroid/content/Context;", "packageName", "notification", "Landroid/app/Notification;", "authorizedRule", "Lcom/jarvis/assistant/autoreply/NotificationRule;", "identity", "Lcom/jarvis/assistant/autoreply/ReplyContactIdentity;", "processNotification", "(Landroid/content/Context;Ljava/lang/String;Landroid/app/Notification;Lcom/jarvis/assistant/autoreply/NotificationRule;Lcom/jarvis/assistant/autoreply/ReplyContactIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "skip", "reason", "cancelPendingReplies", "cancelAllPendingReplies", "clearConversationContext", "cancelPendingWhatsAppReplies", "dismissChatNotification", "conversation", "generateSpokenReplySuggestion", "sender", "message", "onComplete", "Lkotlin/Function1;", "Lkotlin/Result;", "postIntelligenceNotification", "title", "body", "postDirectQueryAlert", "currentMinute", "currentDay", "appName", "isAppEnabled", "isChatAllowed", "isReplyStillApplicable", "ruleId", "profile", "Lcom/jarvis/assistant/autoreply/ContactReplyProfile;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/jarvis/assistant/autoreply/ContactReplyProfile;Lcom/jarvis/assistant/autoreply/ReplyContactIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultSmsPackage", "notificationText", "extractIncomingMessages", "", "resolveConversation", "text", "hasOutgoingLatestMessage", "messageSender", "Landroidx/core/app/NotificationCompat$MessagingStyle$Message;", "isOutgoingMessage", "previousRepliesFor", "chatKey", "rememberReply", "reply", "appendAndGetHistory", "incoming", "loadPersistedConversationHistory", "latest", "findReplyAction", "Landroid/app/Notification$Action;", "generateReply", "app", "Lcom/jarvis/assistant/JarvisApp;", "history", "language", "smartMode", "appLabel", "(Lcom/jarvis/assistant/JarvisApp;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/jarvis/assistant/autoreply/ContactReplyProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendInlineReply", "action", "messageFingerprint", "safeFailureMessage", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "postStatusNotification", "notificationId", "notificationManager", "Landroid/app/NotificationManager;", "ensureNotificationChannel", "WHATSAPP_SETTING_KEY", "INSTAGRAM_SETTING_KEY", "SMS_SETTING_KEY", "Message", "app_debug"})
public final class AutoReplyCoordinator {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "AutoReplyCoordinator";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_ID = "jarvis_auto_reply";
    private static final int MAX_HISTORY_MESSAGES = 12;
    private static final int MAX_MESSAGE_LENGTH = 1200;
    private static final int MAX_REPLY_LENGTH = 500;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.CoroutineScope scope = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlinx.coroutines.sync.Mutex> chatLocks = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.atomic.AtomicLong> chatGenerations = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<com.jarvis.assistant.autoreply.AutoReplyCoordinator.Message>> histories = null;
    private static final java.util.concurrent.ConcurrentHashMap.KeySetView<java.lang.String, java.lang.Boolean> inFlightSubmissions = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlin.Pair<java.lang.String, kotlinx.coroutines.Job>> pendingReplyJobs = null;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.autoreply.SmartReplyLogic.ReplyThrottle throttle = null;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.autoreply.SmartReplyLogic.IntroTracker introTracker = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<java.lang.String>> sentReplies = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String WHATSAPP_SETTING_KEY = "com.whatsapp";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String INSTAGRAM_SETTING_KEY = "com.instagram.android";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String SMS_SETTING_KEY = "sms";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.AutoReplyCoordinator INSTANCE = null;
    
    private AutoReplyCoordinator() {
        super();
    }
    
    public final void onNotification(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName, @org.jetbrains.annotations.Nullable()
    android.app.Notification notification, @org.jetbrains.annotations.Nullable()
    com.jarvis.assistant.autoreply.NotificationRule authorizedRule, @org.jetbrains.annotations.Nullable()
    com.jarvis.assistant.autoreply.ReplyContactIdentity identity) {
    }
    
    private final java.lang.Object processNotification(android.content.Context context, java.lang.String packageName, android.app.Notification notification, com.jarvis.assistant.autoreply.NotificationRule authorizedRule, com.jarvis.assistant.autoreply.ReplyContactIdentity identity, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Remembers why a message was not answered so the Auto-Reply screen can show it.
     */
    private final void skip(android.content.Context context, java.lang.String packageName, java.lang.String reason) {
    }
    
    public final void cancelPendingReplies() {
    }
    
    public final void cancelAllPendingReplies() {
    }
    
    public final void clearConversationContext(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final void cancelPendingWhatsAppReplies() {
    }
    
    public final void dismissChatNotification(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName, @org.jetbrains.annotations.NotNull()
    java.lang.String conversation) {
    }
    
    public final void generateSpokenReplySuggestion(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName, @org.jetbrains.annotations.NotNull()
    java.lang.String sender, @org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super kotlin.Result<java.lang.String>, kotlin.Unit> onComplete) {
    }
    
    public final void postIntelligenceNotification(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String sender, @org.jetbrains.annotations.NotNull()
    java.lang.String body) {
    }
    
    public final void postDirectQueryAlert(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String sender, @org.jetbrains.annotations.NotNull()
    java.lang.String body, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName) {
    }
    
    private final int currentMinute() {
        return 0;
    }
    
    private final java.lang.String currentDay() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String appName(@org.jetbrains.annotations.NotNull()
    java.lang.String packageName) {
        return null;
    }
    
    public final boolean isAppEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName) {
        return false;
    }
    
    private final boolean isChatAllowed(android.content.Context context, java.lang.String packageName, java.lang.String conversation) {
        return false;
    }
    
    private final java.lang.Object isReplyStillApplicable(android.content.Context context, java.lang.String packageName, java.lang.String sender, java.lang.String message, java.lang.String ruleId, com.jarvis.assistant.autoreply.ContactReplyProfile profile, com.jarvis.assistant.autoreply.ReplyContactIdentity identity, kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    private final java.lang.String defaultSmsPackage(android.content.Context context) {
        return null;
    }
    
    private final java.lang.String notificationText(android.app.Notification notification) {
        return null;
    }
    
    private final java.util.List<com.jarvis.assistant.autoreply.AutoReplyCoordinator.Message> extractIncomingMessages(android.app.Notification notification) {
        return null;
    }
    
    private final java.lang.String resolveConversation(android.app.Notification notification, java.lang.String packageName, java.lang.String text) {
        return null;
    }
    
    private final boolean hasOutgoingLatestMessage(android.app.Notification notification) {
        return false;
    }
    
    @kotlin.Suppress(names = {"DEPRECATION"})
    private final java.lang.String messageSender(androidx.core.app.NotificationCompat.MessagingStyle.Message message) {
        return null;
    }
    
    @kotlin.Suppress(names = {"DEPRECATION"})
    private final boolean isOutgoingMessage(androidx.core.app.NotificationCompat.MessagingStyle.Message message) {
        return false;
    }
    
    private final java.util.List<java.lang.String> previousRepliesFor(java.lang.String chatKey) {
        return null;
    }
    
    private final void rememberReply(java.lang.String chatKey, java.lang.String reply) {
    }
    
    private final java.util.List<com.jarvis.assistant.autoreply.AutoReplyCoordinator.Message> appendAndGetHistory(java.lang.String chatKey, java.util.List<com.jarvis.assistant.autoreply.AutoReplyCoordinator.Message> incoming) {
        return null;
    }
    
    private final java.util.List<com.jarvis.assistant.autoreply.AutoReplyCoordinator.Message> loadPersistedConversationHistory(android.content.Context context, java.lang.String packageName, java.lang.String conversation, com.jarvis.assistant.autoreply.AutoReplyCoordinator.Message latest) {
        return null;
    }
    
    private final android.app.Notification.Action findReplyAction(android.app.Notification notification) {
        return null;
    }
    
    private final java.lang.Object generateReply(com.jarvis.assistant.JarvisApp app, java.util.List<com.jarvis.assistant.autoreply.AutoReplyCoordinator.Message> history, java.lang.String language, boolean smartMode, java.lang.String appLabel, java.lang.String chatKey, com.jarvis.assistant.autoreply.ContactReplyProfile profile, kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    private final void sendInlineReply(android.content.Context context, android.app.Notification.Action action, java.lang.String reply) {
    }
    
    private final java.lang.String messageFingerprint(java.lang.String sender, java.lang.String text) {
        return null;
    }
    
    private final java.lang.String safeFailureMessage(java.lang.Exception error) {
        return null;
    }
    
    private final void postStatusNotification(android.content.Context context, java.lang.String packageName, java.lang.String conversation, java.lang.String message) {
    }
    
    private final int notificationId(java.lang.String packageName, java.lang.String conversation) {
        return 0;
    }
    
    private final android.app.NotificationManager notificationManager(android.content.Context context) {
        return null;
    }
    
    private final void ensureNotificationChannel(android.content.Context context) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J\'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018"}, d2 = {"Lcom/jarvis/assistant/autoreply/AutoReplyCoordinator$Message;", "", "sender", "", "text", "timestamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getSender", "()Ljava/lang/String;", "getText", "getTimestamp", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    static final class Message {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String sender = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String text = null;
        private final long timestamp = 0L;
        
        public Message(@org.jetbrains.annotations.NotNull()
        java.lang.String sender, @org.jetbrains.annotations.NotNull()
        java.lang.String text, long timestamp) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getSender() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getText() {
            return null;
        }
        
        public final long getTimestamp() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        public final long component3() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.autoreply.AutoReplyCoordinator.Message copy(@org.jetbrains.annotations.NotNull()
        java.lang.String sender, @org.jetbrains.annotations.NotNull()
        java.lang.String text, long timestamp) {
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