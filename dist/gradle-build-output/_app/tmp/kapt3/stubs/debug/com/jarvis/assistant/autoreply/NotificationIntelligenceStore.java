package com.jarvis.assistant.autoreply;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\"\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010(\u001a\n **\u0004\u0018\u00010)0)2\u0006\u0010+\u001a\u00020,H\u0002J\u000e\u0010-\u001a\u00020.2\u0006\u0010+\u001a\u00020,J\u0016\u0010/\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020.J\u000e\u00102\u001a\u00020.2\u0006\u0010+\u001a\u00020,J\u0016\u00103\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020.J\u000e\u00104\u001a\u00020.2\u0006\u0010+\u001a\u00020,J\u0016\u00105\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020.J\u000e\u00106\u001a\u00020.2\u0006\u0010+\u001a\u00020,J\u0016\u00107\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020.J\u000e\u00108\u001a\u00020.2\u0006\u0010+\u001a\u00020,J\u0016\u00109\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020.J\u000e\u0010:\u001a\u00020.2\u0006\u0010+\u001a\u00020,J\u0016\u0010;\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020.J\u000e\u0010<\u001a\u00020.2\u0006\u0010+\u001a\u00020,J\u0016\u0010=\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020.J\u000e\u0010>\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,J\u0016\u0010?\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020\u0005J\u000e\u0010@\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,J\u0016\u0010A\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020\u0005J\u000e\u0010B\u001a\u00020&2\u0006\u0010+\u001a\u00020,J\u0016\u0010C\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020&J\u000e\u0010D\u001a\u00020&2\u0006\u0010+\u001a\u00020,J\u0016\u0010E\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020&J\u0016\u0010F\u001a\u00020.2\u0006\u0010+\u001a\u00020,2\u0006\u0010G\u001a\u00020\u0005J\u001e\u0010H\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010G\u001a\u00020\u00052\u0006\u0010I\u001a\u00020.J\u0014\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050K2\u0006\u0010+\u001a\u00020,J\u0016\u0010L\u001a\u00020.2\u0006\u0010+\u001a\u00020,2\u0006\u0010G\u001a\u00020\u0005J\u001e\u0010M\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010G\u001a\u00020\u00052\u0006\u0010I\u001a\u00020.J\u000e\u0010N\u001a\u00020.2\u0006\u0010+\u001a\u00020,J\u0016\u0010O\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010I\u001a\u00020.J\u000e\u0010P\u001a\u00020.2\u0006\u0010+\u001a\u00020,J\u0016\u0010Q\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010I\u001a\u00020.J\u000e\u0010R\u001a\u00020&2\u0006\u0010+\u001a\u00020,J\u0016\u0010S\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010T\u001a\u00020&J\u001e\u0010U\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010G\u001a\u00020\u00052\u0006\u0010V\u001a\u00020WJ\u0014\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00050K2\u0006\u0010+\u001a\u00020,J\u000e\u0010Y\u001a\u00020W2\u0006\u0010+\u001a\u00020,J\u0016\u0010Z\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010[\u001a\u00020.J\u000e\u0010\\\u001a\u00020.2\u0006\u0010+\u001a\u00020,J\u0016\u0010]\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010^\u001a\u00020\u0005J\u000e\u0010_\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,J\u0016\u0010`\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010^\u001a\u00020\u0005J\u000e\u0010a\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,J\u0014\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00050K2\u0006\u0010+\u001a\u00020,J\u001c\u0010c\u001a\u0002002\u0006\u0010+\u001a\u00020,2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00050KJ\u0014\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00050K2\u0006\u0010+\u001a\u00020,J\u001c\u0010f\u001a\u0002002\u0006\u0010+\u001a\u00020,2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00050KJ\'\u0010g\u001a\u0002002\u0006\u0010+\u001a\u00020,2\b\u0010h\u001a\u0004\u0018\u00010&2\b\u0010i\u001a\u0004\u0018\u00010&\u00a2\u0006\u0002\u0010jJ\u001e\u0010k\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0006\u0012\u0004\u0018\u00010&0l2\u0006\u0010+\u001a\u00020,J\u0016\u0010m\u001a\u00020.2\u0006\u0010+\u001a\u00020,2\u0006\u0010n\u001a\u00020&J\u0014\u0010o\u001a\b\u0012\u0004\u0012\u00020q0p2\u0006\u0010+\u001a\u00020,J\u0016\u0010r\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010s\u001a\u00020qJ\u0016\u0010t\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010u\u001a\u00020vJ\u0016\u0010w\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010u\u001a\u00020vJ\u0016\u0010x\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010y\u001a\u00020\u0005J\u000e\u0010z\u001a\u0002002\u0006\u0010+\u001a\u00020,J\u0016\u0010{\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010|\u001a\u00020\u0005J7\u0010}\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010y\u001a\u00020\u00052\b\b\u0002\u0010~\u001a\u00020.2\u0013\u0010\u007f\u001a\u000f\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020v0\u0080\u0001H\u0002J\u0015\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020v0p2\u0006\u0010+\u001a\u00020,J\u000f\u0010\u0082\u0001\u001a\u0002002\u0006\u0010+\u001a\u00020,J\u0011\u0010\u0083\u0001\u001a\u00020W2\u0006\u0010+\u001a\u00020,H\u0002J!\u0010\u0084\u0001\u001a\u0002002\u0007\u0010\u0085\u0001\u001a\u00020)2\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020v0pH\u0002J\u0018\u0010\u0087\u0001\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0007\u0010\u0088\u0001\u001a\u00020\u0005J\u0015\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050p2\u0006\u0010+\u001a\u00020,J\u000f\u0010\u008a\u0001\u001a\u0002002\u0006\u0010+\u001a\u00020,J\u0017\u0010\u008b\u0001\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010y\u001a\u00020\u0005J\u0017\u0010\u008c\u0001\u001a\u00020.2\u0006\u0010+\u001a\u00020,2\u0006\u0010|\u001a\u00020\u0005J0\u0010\u008d\u0001\u001a\u00020.2\u0006\u0010+\u001a\u00020,2\u0006\u0010|\u001a\u00020\u00052\u0007\u0010\u008e\u0001\u001a\u00020\u00052\u000e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020.0\u0090\u0001J \u0010\u0091\u0001\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0006\u0010|\u001a\u00020\u00052\u0007\u0010\u008e\u0001\u001a\u00020\u0005J\u0018\u0010\u0092\u0001\u001a\u00020&2\u0006\u0010+\u001a\u00020,2\u0007\u0010\u0093\u0001\u001a\u00020\u0005J\u0018\u0010\u0094\u0001\u001a\u00020.2\u0006\u0010+\u001a\u00020,2\u0007\u0010\u0093\u0001\u001a\u00020\u0005J\u0018\u0010\u0095\u0001\u001a\u0002002\u0006\u0010+\u001a\u00020,2\u0007\u0010\u0093\u0001\u001a\u00020\u0005J\u0017\u0010\u0096\u0001\u001a\f **\u0005\u0018\u00010\u0097\u00010\u0097\u0001*\u00020vH\u0002J\u001a\u0010\u0098\u0001\u001a\u00020\u00052\u0006\u0010|\u001a\u00020\u00052\u0007\u0010\u008e\u0001\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020&X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0099\u0001"}, d2 = {"Lcom/jarvis/assistant/autoreply/NotificationIntelligenceStore;", "", "<init>", "()V", "PREFS", "", "KEY_MASTER", "KEY_CONTACT_REPLY_PROFILES", "KEY_READING", "KEY_ANNOUNCEMENTS", "KEY_SENSITIVE_ANNOUNCEMENTS", "KEY_PAUSED", "KEY_READING_APPS", "KEY_EXCLUDED_CONTACTS", "KEY_EXCLUDED_KEYWORDS", "KEY_QUIET_START", "KEY_QUIET_END", "KEY_RULES", "KEY_HISTORY", "KEY_PROCESSED", "KEY_REPLY_DAY", "KEY_DAILY_REPLIES", "KEY_REPLY_AI", "KEY_REPLY_TEMPLATE", "KEY_REPLY_LANGUAGE", "KEY_REPLY_DELAY_SECONDS", "KEY_DAILY_LIMIT", "KEY_EXECUTION_LOG", "KEY_ANNOUNCEMENT_APPS", "KEY_ANNOUNCE_MESSAGE", "KEY_HEADPHONES_ONLY", "KEY_HISTORY_RETENTION_DAYS", "KEY_OBSERVED_APPS", "KEY_LAST_NOTIFICATION_AT", "KEY_LISTENER_CONNECTED", "KEY_LAST_SPEECH_STATUS", "KEY_LAST_AUTO_REPLY_STATUS", "MAX_HISTORY", "", "MAX_PROCESSED", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "isMasterEnabled", "", "setMasterEnabled", "", "value", "areContactReplyProfilesEnabled", "setContactReplyProfilesEnabled", "isReadingEnabled", "setReadingEnabled", "areAnnouncementsEnabled", "setAnnouncementsEnabled", "canAnnounceSensitive", "setAnnounceSensitive", "isPaused", "setPaused", "aiRepliesEnabled", "setAiRepliesEnabled", "replyTemplate", "setReplyTemplate", "replyLanguage", "setReplyLanguage", "replyDelaySeconds", "setReplyDelaySeconds", "dailyReplyLimit", "setDailyReplyLimit", "isAppReadingEnabled", "packageName", "setAppReadingEnabled", "enabled", "monitoredApps", "", "isAnnouncementAppEnabled", "setAnnouncementAppEnabled", "announcesMessageContent", "setAnnouncesMessageContent", "announcementsHeadphonesOnly", "setAnnouncementsHeadphonesOnly", "historyRetentionDays", "setHistoryRetentionDays", "days", "rememberObservedApp", "receivedAt", "", "observedApps", "lastNotificationAt", "setListenerConnected", "connected", "isListenerConnected", "setSpeechStatus", "status", "speechStatus", "setLastAutoReplyStatus", "lastAutoReplyStatus", "excludedContacts", "setExcludedContacts", "values", "excludedKeywords", "setExcludedKeywords", "setQuietHours", "startMinute", "endMinute", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;)V", "quietHours", "Lkotlin/Pair;", "isQuietNow", "nowMinute", "rules", "", "Lcom/jarvis/assistant/autoreply/NotificationRule;", "saveRule", "rule", "addHistory", "record", "Lcom/jarvis/assistant/autoreply/NotificationRecord;", "upsertNotification", "markNotificationRead", "id", "markAllNotificationsRead", "markNotificationDismissed", "notificationKey", "updateNotification", "matchByNotificationKey", "update", "Lkotlin/Function1;", "history", "clearHistory", "retentionCutoff", "persistHistory", "store", "records", "addExecutionLog", "description", "executionLog", "clearExecutionLog", "removeRule", "isDuplicate", "claimAnnouncement", "message", "enqueue", "Lkotlin/Function0;", "releaseAnnouncement", "dailyReplyCount", "day", "reserveDailyReply", "releaseDailyReply", "toJson", "Lorg/json/JSONObject;", "announcementClaim", "app_debug"})
public final class NotificationIntelligenceStore {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS = "hope_notification_intelligence";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_MASTER = "master_enabled";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_CONTACT_REPLY_PROFILES = "contact_reply_profiles_enabled";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_READING = "reading_enabled";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ANNOUNCEMENTS = "announcements_enabled";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SENSITIVE_ANNOUNCEMENTS = "sensitive_announcements";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_PAUSED = "notifications_paused";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_READING_APPS = "reading_apps";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_EXCLUDED_CONTACTS = "excluded_contacts";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_EXCLUDED_KEYWORDS = "excluded_keywords";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_QUIET_START = "quiet_start";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_QUIET_END = "quiet_end";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_RULES = "notification_rules";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_HISTORY = "notification_history";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_PROCESSED = "processed_notification_ids";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_REPLY_DAY = "reply_day";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_DAILY_REPLIES = "daily_replies";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_REPLY_AI = "reply_ai";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_REPLY_TEMPLATE = "reply_template";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_REPLY_LANGUAGE = "reply_language";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_REPLY_DELAY_SECONDS = "reply_delay_seconds";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_DAILY_LIMIT = "daily_limit";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_EXECUTION_LOG = "execution_log";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ANNOUNCEMENT_APPS = "announcement_apps";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ANNOUNCE_MESSAGE = "announce_message_content";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_HEADPHONES_ONLY = "announce_headphones_only";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_HISTORY_RETENTION_DAYS = "history_retention_days";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_OBSERVED_APPS = "observed_notification_apps";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_LAST_NOTIFICATION_AT = "last_notification_at";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_LISTENER_CONNECTED = "listener_connected";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_LAST_SPEECH_STATUS = "last_speech_status";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_LAST_AUTO_REPLY_STATUS = "last_auto_reply_status";
    private static final int MAX_HISTORY = 100;
    private static final int MAX_PROCESSED = 500;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.NotificationIntelligenceStore INSTANCE = null;
    
    private NotificationIntelligenceStore() {
        super();
    }
    
    private final android.content.SharedPreferences prefs(android.content.Context context) {
        return null;
    }
    
    public final boolean isMasterEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setMasterEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean value) {
    }
    
    public final boolean areContactReplyProfilesEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setContactReplyProfilesEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean value) {
    }
    
    public final boolean isReadingEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setReadingEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean value) {
    }
    
    public final boolean areAnnouncementsEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setAnnouncementsEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean value) {
    }
    
    public final boolean canAnnounceSensitive(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setAnnounceSensitive(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean value) {
    }
    
    public final boolean isPaused(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setPaused(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean value) {
    }
    
    public final boolean aiRepliesEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setAiRepliesEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean value) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String replyTemplate(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void setReplyTemplate(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String replyLanguage(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void setReplyLanguage(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final int replyDelaySeconds(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return 0;
    }
    
    public final void setReplyDelaySeconds(@org.jetbrains.annotations.NotNull()
    android.content.Context context, int value) {
    }
    
    public final int dailyReplyLimit(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return 0;
    }
    
    public final void setDailyReplyLimit(@org.jetbrains.annotations.NotNull()
    android.content.Context context, int value) {
    }
    
    public final boolean isAppReadingEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName) {
        return false;
    }
    
    public final void setAppReadingEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName, boolean enabled) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> monitoredApps(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final boolean isAnnouncementAppEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName) {
        return false;
    }
    
    public final void setAnnouncementAppEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName, boolean enabled) {
    }
    
    public final boolean announcesMessageContent(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setAnnouncesMessageContent(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean enabled) {
    }
    
    public final boolean announcementsHeadphonesOnly(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setAnnouncementsHeadphonesOnly(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean enabled) {
    }
    
    public final int historyRetentionDays(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return 0;
    }
    
    public final void setHistoryRetentionDays(@org.jetbrains.annotations.NotNull()
    android.content.Context context, int days) {
    }
    
    public final void rememberObservedApp(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName, long receivedAt) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> observedApps(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final long lastNotificationAt(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return 0L;
    }
    
    public final void setListenerConnected(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean connected) {
    }
    
    public final boolean isListenerConnected(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setSpeechStatus(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String status) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String speechStatus(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void setLastAutoReplyStatus(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String status) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String lastAutoReplyStatus(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> excludedContacts(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void setExcludedContacts(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> values) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> excludedKeywords(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void setExcludedKeywords(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> values) {
    }
    
    public final void setQuietHours(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    java.lang.Integer startMinute, @org.jetbrains.annotations.Nullable()
    java.lang.Integer endMinute) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> quietHours(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final boolean isQuietNow(@org.jetbrains.annotations.NotNull()
    android.content.Context context, int nowMinute) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.autoreply.NotificationRule> rules(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void saveRule(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.NotificationRule rule) {
    }
    
    public final void addHistory(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.NotificationRecord record) {
    }
    
    public final void upsertNotification(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.NotificationRecord record) {
    }
    
    public final void markNotificationRead(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void markAllNotificationsRead(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final void markNotificationDismissed(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String notificationKey) {
    }
    
    private final void updateNotification(android.content.Context context, java.lang.String id, boolean matchByNotificationKey, kotlin.jvm.functions.Function1<? super com.jarvis.assistant.autoreply.NotificationRecord, com.jarvis.assistant.autoreply.NotificationRecord> update) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.autoreply.NotificationRecord> history(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void clearHistory(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    private final long retentionCutoff(android.content.Context context) {
        return 0L;
    }
    
    private final void persistHistory(android.content.SharedPreferences store, java.util.List<com.jarvis.assistant.autoreply.NotificationRecord> records) {
    }
    
    public final void addExecutionLog(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String description) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> executionLog(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void clearExecutionLog(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final void removeRule(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final boolean isDuplicate(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String notificationKey) {
        return false;
    }
    
    public final boolean claimAnnouncement(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String notificationKey, @org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<java.lang.Boolean> enqueue) {
        return false;
    }
    
    public final void releaseAnnouncement(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String notificationKey, @org.jetbrains.annotations.NotNull()
    java.lang.String message) {
    }
    
    public final int dailyReplyCount(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String day) {
        return 0;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean reserveDailyReply(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String day) {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void releaseDailyReply(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String day) {
    }
    
    private final org.json.JSONObject toJson(com.jarvis.assistant.autoreply.NotificationRecord $this$toJson) {
        return null;
    }
    
    private final java.lang.String announcementClaim(java.lang.String notificationKey, java.lang.String message) {
        return null;
    }
}