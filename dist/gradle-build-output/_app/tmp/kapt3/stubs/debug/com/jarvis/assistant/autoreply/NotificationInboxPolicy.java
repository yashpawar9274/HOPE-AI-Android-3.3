package com.jarvis.assistant.autoreply;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f\u00a8\u0006\r"}, d2 = {"Lcom/jarvis/assistant/autoreply/NotificationInboxPolicy;", "", "<init>", "()V", "upsert", "Lcom/jarvis/assistant/autoreply/NotificationRecord;", "existing", "incoming", "upsertHistory", "", "records", "maxEntries", "", "app_debug"})
public final class NotificationInboxPolicy {
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.NotificationInboxPolicy INSTANCE = null;
    
    private NotificationInboxPolicy() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.autoreply.NotificationRecord upsert(@org.jetbrains.annotations.Nullable()
    com.jarvis.assistant.autoreply.NotificationRecord existing, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.NotificationRecord incoming) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.autoreply.NotificationRecord> upsertHistory(@org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.autoreply.NotificationRecord> records, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.NotificationRecord incoming, int maxEntries) {
        return null;
    }
}