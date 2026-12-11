package com.jarvis.assistant.autoreply;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u001dJ(\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u001aH\u0086@\u00a2\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%H\u0086@\u00a2\u0006\u0002\u0010&J\u0018\u0010\'\u001a\u00020\u00152\b\b\u0002\u0010(\u001a\u00020\u001aH\u0086@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b\u00a8\u0006*"}, d2 = {"Lcom/jarvis/assistant/autoreply/ContactReplyProfileRepository;", "", "dao", "Lcom/jarvis/assistant/autoreply/ContactReplyProfileDao;", "<init>", "(Lcom/jarvis/assistant/autoreply/ContactReplyProfileDao;)V", "profiles", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/jarvis/assistant/autoreply/ContactReplyProfile;", "getProfiles", "()Lkotlinx/coroutines/flow/Flow;", "discoveredContacts", "Lcom/jarvis/assistant/autoreply/DiscoveredReplyContact;", "getDiscoveredContacts", "findProfile", "platformPackage", "", "identityKey", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveProfile", "", "profile", "(Lcom/jarvis/assistant/autoreply/ContactReplyProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteProfile", "profileId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearLocalData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordDiscoveredContact", "identity", "Lcom/jarvis/assistant/autoreply/ReplyContactIdentity;", "now", "(Ljava/lang/String;Lcom/jarvis/assistant/autoreply/ReplyContactIdentity;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordEvent", "event", "Lcom/jarvis/assistant/autoreply/ReplyEventMetadata;", "(Lcom/jarvis/assistant/autoreply/ReplyEventMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pruneEvents", "retentionMillis", "Companion", "app_debug"})
public final class ContactReplyProfileRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.autoreply.ContactReplyProfileDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.jarvis.assistant.autoreply.ContactReplyProfile>> profiles = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.jarvis.assistant.autoreply.DiscoveredReplyContact>> discoveredContacts = null;
    public static final long DEFAULT_EVENT_RETENTION_MILLIS = 7776000000L;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.ContactReplyProfileRepository.Companion Companion = null;
    
    public ContactReplyProfileRepository(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.ContactReplyProfileDao dao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.jarvis.assistant.autoreply.ContactReplyProfile>> getProfiles() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.jarvis.assistant.autoreply.DiscoveredReplyContact>> getDiscoveredContacts() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object findProfile(@org.jetbrains.annotations.NotNull()
    java.lang.String platformPackage, @org.jetbrains.annotations.NotNull()
    java.lang.String identityKey, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.autoreply.ContactReplyProfile> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveProfile(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.ContactReplyProfile profile, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteProfile(long profileId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object clearLocalData(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object recordDiscoveredContact(@org.jetbrains.annotations.NotNull()
    java.lang.String platformPackage, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.ReplyContactIdentity identity, long now, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object recordEvent(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.ReplyEventMetadata event, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object pruneEvents(long retentionMillis, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/jarvis/assistant/autoreply/ContactReplyProfileRepository$Companion;", "", "<init>", "()V", "DEFAULT_EVENT_RETENTION_MILLIS", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}