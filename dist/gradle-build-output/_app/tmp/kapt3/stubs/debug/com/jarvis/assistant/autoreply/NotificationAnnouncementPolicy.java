package com.jarvis.assistant.autoreply;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/autoreply/NotificationAnnouncementPolicy;", "", "<init>", "()V", "shouldIncludeMessageContent", "", "privacyModeEnabled", "contentAnnouncementsEnabled", "app_debug"})
public final class NotificationAnnouncementPolicy {
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.NotificationAnnouncementPolicy INSTANCE = null;
    
    private NotificationAnnouncementPolicy() {
        super();
    }
    
    public final boolean shouldIncludeMessageContent(boolean privacyModeEnabled, boolean contentAnnouncementsEnabled) {
        return false;
    }
}