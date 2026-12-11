package com.jarvis.assistant.meeting;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c0\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/jarvis/assistant/meeting/MeetingNotifications;", "", "<init>", "()V", "TAG", "", "CHANNEL_ID", "post", "", "context", "Landroid/content/Context;", "title", "text", "app_debug"})
public final class MeetingNotifications {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "MeetingNotifications";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_ID = "hope_meeting_mode";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.meeting.MeetingNotifications INSTANCE = null;
    
    private MeetingNotifications() {
        super();
    }
    
    public final void post(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String text) {
    }
}