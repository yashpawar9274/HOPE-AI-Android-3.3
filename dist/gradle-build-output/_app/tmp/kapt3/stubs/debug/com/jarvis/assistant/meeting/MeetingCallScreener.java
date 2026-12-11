package com.jarvis.assistant.meeting;

/**
 * Handles incoming SIM calls while Meeting Mode is on: declines the call right away (no ringing),
 * then texts the caller from the owner's own SIM and logs it. Callers who reply are answered by
 * Smart Auto-Reply with the meeting context.
 *
 * HOPE cannot speak or listen inside a cellular call - Android gives apps no access to call audio -
 * so the conversation continues over SMS / WhatsApp instead.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J0\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0082@\u00a2\u0006\u0002\u0010\u0017J \u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0082@\u00a2\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J&\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u000b0\u001d2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/jarvis/assistant/meeting/MeetingCallScreener;", "", "<init>", "()V", "TAG", "", "tracker", "Lcom/jarvis/assistant/meeting/MeetingModeLogic$RecentCallTracker;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "canSendSms", "", "context", "Landroid/content/Context;", "screenIfNeeded", "call", "Landroid/telecom/Call;", "textCaller", "", "app", "number", "contactName", "who", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composeSms", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendSms", "text", "lookupContact", "Lkotlin/Pair;", "app_debug"})
public final class MeetingCallScreener {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "MeetingCallScreener";
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.meeting.MeetingModeLogic.RecentCallTracker tracker = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.CoroutineScope scope = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.meeting.MeetingCallScreener INSTANCE = null;
    
    private MeetingCallScreener() {
        super();
    }
    
    public final boolean canSendSms(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    /**
     * @return true when the call was declined by Meeting Mode and must not reach the normal call screen.
     */
    public final boolean screenIfNeeded(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    android.telecom.Call call) {
        return false;
    }
    
    private final java.lang.Object textCaller(android.content.Context app, java.lang.String number, java.lang.String contactName, java.lang.String who, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.lang.Object composeSms(android.content.Context app, java.lang.String contactName, kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    private final void sendSms(android.content.Context app, java.lang.String number, java.lang.String text) {
    }
    
    /**
     * Contact name and whether the contact is starred; (null, false) without contacts permission.
     */
    private final kotlin.Pair<java.lang.String, java.lang.Boolean> lookupContact(android.content.Context app, java.lang.String number) {
        return null;
    }
}