package com.jarvis.assistant.autoreply;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J \u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00040\u0003H\'J\u0016\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u00a7@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u001f\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010 J\u000e\u0010\"\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010 \u00a8\u0006#\u00c0\u0006\u0003"}, d2 = {"Lcom/jarvis/assistant/autoreply/ContactReplyProfileDao;", "", "observeProfiles", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/jarvis/assistant/autoreply/ContactReplyProfile;", "findProfile", "platformPackage", "", "identityKey", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveProfile", "", "profile", "(Lcom/jarvis/assistant/autoreply/ContactReplyProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteProfile", "", "profileId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeDiscoveredContacts", "Lcom/jarvis/assistant/autoreply/DiscoveredReplyContact;", "recordDiscoveredContact", "contact", "(Lcom/jarvis/assistant/autoreply/DiscoveredReplyContact;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordReplyEvent", "event", "Lcom/jarvis/assistant/autoreply/ReplyEventMetadata;", "(Lcom/jarvis/assistant/autoreply/ReplyEventMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteReplyEventsBefore", "", "before", "clearProfiles", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearDiscoveredContacts", "clearReplyEvents", "app_debug"})
@androidx.room.Dao()
public abstract interface ContactReplyProfileDao {
    
    @androidx.room.Query(value = "SELECT * FROM contact_reply_profiles ORDER BY displayName COLLATE NOCASE")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.jarvis.assistant.autoreply.ContactReplyProfile>> observeProfiles();
    
    @androidx.room.Query(value = "SELECT * FROM contact_reply_profiles WHERE platformPackage = :platformPackage AND identityKey = :identityKey LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object findProfile(@org.jetbrains.annotations.NotNull()
    java.lang.String platformPackage, @org.jetbrains.annotations.NotNull()
    java.lang.String identityKey, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.autoreply.ContactReplyProfile> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object saveProfile(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.ContactReplyProfile profile, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Query(value = "DELETE FROM contact_reply_profiles WHERE id = :profileId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteProfile(long profileId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM discovered_reply_contacts ORDER BY lastSeenAt DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.jarvis.assistant.autoreply.DiscoveredReplyContact>> observeDiscoveredContacts();
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object recordDiscoveredContact(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.DiscoveredReplyContact contact, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object recordReplyEvent(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.ReplyEventMetadata event, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM reply_event_metadata WHERE createdAt < :before")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteReplyEventsBefore(long before, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "DELETE FROM contact_reply_profiles")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clearProfiles(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM discovered_reply_contacts")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clearDiscoveredContacts(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM reply_event_metadata")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clearReplyEvents(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}