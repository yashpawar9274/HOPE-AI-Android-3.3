package com.jarvis.assistant.autoreply;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003JL\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2*\u0010\u0010\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b0\u0012\u0012\u0004\u0012\u00020\u00130\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013J(\u0010\u0015\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rH\u0002Jd\u0010\u001a\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052*\u0010\u0010\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b0\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0002J\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u001a\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u0005H\u0002J\u0018\u0010%\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0005H\u0002J\b\u0010\'\u001a\u00020\u0007H\u0002J\f\u0010(\u001a\u00020\u0005*\u00020\u0005H\u0002J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0002J\u0012\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010+\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010.\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020,H\u0002J(\u0010/\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J(\u00100\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2 = {"Lcom/jarvis/assistant/autoreply/NotificationIntelligenceProcessor;", "", "<init>", "()V", "TAG", "", "MAX_TEXT", "", "profileScope", "Lkotlinx/coroutines/CoroutineScope;", "process", "", "context", "Landroid/content/Context;", "sbn", "Landroid/service/notification/StatusBarNotification;", "announce", "Lkotlin/Function3;", "Lkotlin/Function1;", "", "allowAutoReply", "announcementText", "appName", "sender", "message", "canSpeakMessageContent", "queueAnnouncement", "announcement", "language", "notificationKey", "notificationContent", "Lkotlin/Pair;", "notification", "Landroid/app/Notification;", "resolveReplyIdentity", "Lcom/jarvis/assistant/autoreply/ReplyContactIdentity;", "displayName", "isGroupNotification", "packageName", "currentMinute", "toSha256", "localeForReply", "defaultSmsPackage", "messageSender", "Landroidx/core/app/NotificationCompat$MessagingStyle$Message;", "hasOutgoingLatestMessage", "isOutgoingMessage", "postRuleNotification", "postSuggestion", "suggestion", "app_debug"})
public final class NotificationIntelligenceProcessor {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "NotificationIntelligence";
    private static final int MAX_TEXT = 2000;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.CoroutineScope profileScope = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.NotificationIntelligenceProcessor INSTANCE = null;
    
    private NotificationIntelligenceProcessor() {
        super();
    }
    
    public final void process(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    android.service.notification.StatusBarNotification sbn, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.String, ? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, java.lang.Boolean> announce, boolean allowAutoReply) {
    }
    
    private final java.lang.String announcementText(android.content.Context context, java.lang.String appName, java.lang.String sender, java.lang.String message) {
        return null;
    }
    
    private final boolean canSpeakMessageContent(android.content.Context context) {
        return false;
    }
    
    private final boolean queueAnnouncement(android.content.Context context, java.lang.String appName, java.lang.String sender, java.lang.String announcement, java.lang.String language, java.lang.String notificationKey, kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.String, ? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, java.lang.Boolean> announce) {
        return false;
    }
    
    private final kotlin.Pair<java.lang.String, java.lang.String> notificationContent(android.app.Notification notification) {
        return null;
    }
    
    private final com.jarvis.assistant.autoreply.ReplyContactIdentity resolveReplyIdentity(android.service.notification.StatusBarNotification sbn, java.lang.String displayName) {
        return null;
    }
    
    private final boolean isGroupNotification(android.service.notification.StatusBarNotification sbn, java.lang.String sender) {
        return false;
    }
    
    private final java.lang.String appName(android.content.Context context, java.lang.String packageName) {
        return null;
    }
    
    private final int currentMinute() {
        return 0;
    }
    
    private final java.lang.String toSha256(java.lang.String $this$toSha256) {
        return null;
    }
    
    private final java.lang.String localeForReply(android.content.Context context) {
        return null;
    }
    
    private final java.lang.String defaultSmsPackage(android.content.Context context) {
        return null;
    }
    
    @kotlin.Suppress(names = {"DEPRECATION"})
    private final java.lang.String messageSender(androidx.core.app.NotificationCompat.MessagingStyle.Message message) {
        return null;
    }
    
    private final boolean hasOutgoingLatestMessage(android.app.Notification notification) {
        return false;
    }
    
    @kotlin.Suppress(names = {"DEPRECATION"})
    private final boolean isOutgoingMessage(androidx.core.app.NotificationCompat.MessagingStyle.Message message) {
        return false;
    }
    
    private final void postRuleNotification(android.content.Context context, java.lang.String appName, java.lang.String sender, java.lang.String message) {
    }
    
    private final void postSuggestion(android.content.Context context, java.lang.String appName, java.lang.String sender, java.lang.String suggestion) {
    }
}