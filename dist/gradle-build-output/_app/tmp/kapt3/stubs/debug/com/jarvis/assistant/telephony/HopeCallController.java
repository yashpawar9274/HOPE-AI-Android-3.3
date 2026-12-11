package com.jarvis.assistant.telephony;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0015J\u000e\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0015J\u0018\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$J\u000e\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0010J\u0016\u0010\'\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0010J\u001c\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0005J\u001c\u0010+\u001a\u0004\u0018\u00010)2\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0005J\u000e\u0010,\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0005J\u000e\u0010-\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0005J\u000e\u0010.\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0005J\u000e\u0010/\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0005J\u0006\u00100\u001a\u00020\u0017J\u0006\u00101\u001a\u00020\u0017J\u0016\u00102\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u00052\u0006\u00103\u001a\u000204J\u0016\u00105\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u0005J\u000e\u00106\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0005J\u000e\u00107\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"J\u0016\u00108\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0010J$\u00109\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u00052\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00170;H\u0002J\u001a\u0010<\u001a\u0004\u0018\u00010)2\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0010H\u0002J\f\u0010=\u001a\u00020\u0017*\u000204H\u0002J\"\u0010>\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u00052\b\b\u0002\u0010?\u001a\u00020\u0017H\u0002J\u001a\u0010@\u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\"2\u0006\u0010A\u001a\u00020\u0005H\u0002J\u0018\u0010B\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020)H\u0002J \u0010C\u001a\u00020D2\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020)2\u0006\u0010E\u001a\u00020\u0017H\u0002J \u0010F\u001a\u00020G2\u0006\u0010!\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005H\u0002J\u0010\u0010H\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010I\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010J\u001a\u00020K2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010L\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T\u00a2\u0006\u0002\n\u0000R*\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020NX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006O"}, d2 = {"Lcom/jarvis/assistant/telephony/HopeCallController;", "", "<init>", "()V", "ACTION_CALL_CHANGED", "", "ACTION_ANSWER", "ACTION_REJECT", "ACTION_HANG_UP", "EXTRA_CALL_ID", "CHANNEL_ID", "TAG", "NOTIFICATION_ID_BASE", "", "calls", "Ljava/util/LinkedHashMap;", "Landroid/telecom/Call;", "Lkotlin/collections/LinkedHashMap;", "ids", "Ljava/util/IdentityHashMap;", "inCallService", "Lcom/jarvis/assistant/telephony/HopeInCallService;", "muted", "", "audioRoute", "supportedAudioRoutes", "mainHandler", "Landroid/os/Handler;", "attachService", "", "service", "detachService", "updateAudioState", "context", "Landroid/content/Context;", "state", "Landroid/telecom/CallAudioState;", "track", "call", "refresh", "incomingCall", "Lcom/jarvis/assistant/telephony/HopeCallSnapshot;", "callId", "currentCall", "answer", "reject", "hangUp", "toggleHold", "toggleMute", "toggleSpeaker", "sendDtmf", "digit", "", "addCall", "mergeCalls", "refreshAll", "remove", "perform", "action", "Lkotlin/Function1;", "snapshot", "isDtmfDigit", "broadcastCallChanged", "removed", "lookupContactName", "number", "postCallNotification", "buildBanner", "Landroid/widget/RemoteViews;", "incoming", "actionPendingIntent", "Landroid/app/PendingIntent;", "createChannel", "canShowCallNotification", "notificationManager", "Landroid/app/NotificationManager;", "notificationId", "DTMF_TONE_DURATION_MS", "", "app_debug"})
public final class HopeCallController {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_CALL_CHANGED = "com.jarvis.assistant.telephony.CALL_CHANGED";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_ANSWER = "com.jarvis.assistant.telephony.ANSWER";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_REJECT = "com.jarvis.assistant.telephony.REJECT";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_HANG_UP = "com.jarvis.assistant.telephony.HANG_UP";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CALL_ID = "call_id";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_ID = "hope_incoming_calls";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "HopeCallController";
    private static final int NOTIFICATION_ID_BASE = 73500;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.LinkedHashMap<java.lang.String, android.telecom.Call> calls = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.IdentityHashMap<android.telecom.Call, java.lang.String> ids = null;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jarvis.assistant.telephony.HopeInCallService inCallService;
    @kotlin.jvm.Volatile()
    private static volatile boolean muted = false;
    @kotlin.jvm.Volatile()
    private static volatile int audioRoute = android.telecom.CallAudioState.ROUTE_EARPIECE;
    @kotlin.jvm.Volatile()
    private static volatile int supportedAudioRoutes = android.telecom.CallAudioState.ROUTE_EARPIECE;
    @org.jetbrains.annotations.NotNull()
    private static final android.os.Handler mainHandler = null;
    private static final long DTMF_TONE_DURATION_MS = 120L;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.telephony.HopeCallController INSTANCE = null;
    
    private HopeCallController() {
        super();
    }
    
    public final void attachService(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.telephony.HopeInCallService service) {
    }
    
    public final void detachService(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.telephony.HopeInCallService service) {
    }
    
    public final void updateAudioState(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    android.telecom.CallAudioState state) {
    }
    
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.NotNull()
    public final synchronized java.lang.String track(@org.jetbrains.annotations.NotNull()
    android.telecom.Call call) {
        return null;
    }
    
    public final void refresh(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    android.telecom.Call call) {
    }
    
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.Nullable()
    public final synchronized com.jarvis.assistant.telephony.HopeCallSnapshot incomingCall(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    java.lang.String callId) {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.Nullable()
    public final synchronized com.jarvis.assistant.telephony.HopeCallSnapshot currentCall(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    java.lang.String callId) {
        return null;
    }
    
    public final boolean answer(@org.jetbrains.annotations.NotNull()
    java.lang.String callId) {
        return false;
    }
    
    public final boolean reject(@org.jetbrains.annotations.NotNull()
    java.lang.String callId) {
        return false;
    }
    
    public final boolean hangUp(@org.jetbrains.annotations.NotNull()
    java.lang.String callId) {
        return false;
    }
    
    public final boolean toggleHold(@org.jetbrains.annotations.NotNull()
    java.lang.String callId) {
        return false;
    }
    
    public final boolean toggleMute() {
        return false;
    }
    
    public final boolean toggleSpeaker() {
        return false;
    }
    
    public final boolean sendDtmf(@org.jetbrains.annotations.NotNull()
    java.lang.String callId, char digit) {
        return false;
    }
    
    public final boolean addCall(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String callId) {
        return false;
    }
    
    public final boolean mergeCalls(@org.jetbrains.annotations.NotNull()
    java.lang.String callId) {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void refreshAll(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void remove(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    android.telecom.Call call) {
    }
    
    private final boolean perform(java.lang.String callId, kotlin.jvm.functions.Function1<? super android.telecom.Call, java.lang.Boolean> action) {
        return false;
    }
    
    private final com.jarvis.assistant.telephony.HopeCallSnapshot snapshot(android.content.Context context, android.telecom.Call call) {
        return null;
    }
    
    private final boolean isDtmfDigit(char $this$isDtmfDigit) {
        return false;
    }
    
    private final void broadcastCallChanged(android.content.Context context, java.lang.String callId, boolean removed) {
    }
    
    private final java.lang.String lookupContactName(android.content.Context context, java.lang.String number) {
        return null;
    }
    
    private final void postCallNotification(android.content.Context context, com.jarvis.assistant.telephony.HopeCallSnapshot call) {
    }
    
    /**
     * iPhone-style call banner: avatar, caller, "mobile" / "calling..." / live timer and round
     * Decline + Accept buttons (a single red End button once the call is going on).
     */
    private final android.widget.RemoteViews buildBanner(android.content.Context context, com.jarvis.assistant.telephony.HopeCallSnapshot call, boolean incoming) {
        return null;
    }
    
    private final android.app.PendingIntent actionPendingIntent(android.content.Context context, java.lang.String callId, java.lang.String action) {
        return null;
    }
    
    private final void createChannel(android.content.Context context) {
    }
    
    private final boolean canShowCallNotification(android.content.Context context) {
        return false;
    }
    
    private final android.app.NotificationManager notificationManager(android.content.Context context) {
        return null;
    }
    
    private final int notificationId(java.lang.String callId) {
        return 0;
    }
}