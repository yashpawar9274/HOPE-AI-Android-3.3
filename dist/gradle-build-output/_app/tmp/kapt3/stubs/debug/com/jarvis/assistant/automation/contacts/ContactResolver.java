package com.jarvis.assistant.automation.contacts;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/jarvis/assistant/automation/contacts/ContactResolver;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "hasPermission", "", "resolveContact", "Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult;", "query", "", "loadAllContacts", "", "Lcom/jarvis/assistant/automation/contacts/ContactInfo;", "calculateSimilarity", "", "s1", "s2", "levenshteinDistance", "", "lhs", "", "rhs", "Companion", "app_debug"})
public final class ContactResolver {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "ContactResolver";
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<java.lang.String, java.util.List<java.lang.String>> NICKNAME_MAP = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.automation.contacts.ContactResolver.Companion Companion = null;
    
    public ContactResolver(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    public final boolean hasPermission() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.automation.contacts.ContactResolutionResult resolveContact(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    private final java.util.List<com.jarvis.assistant.automation.contacts.ContactInfo> loadAllContacts() {
        return null;
    }
    
    private final float calculateSimilarity(java.lang.String s1, java.lang.String s2) {
        return 0.0F;
    }
    
    private final int levenshteinDistance(java.lang.CharSequence lhs, java.lang.CharSequence rhs) {
        return 0;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/jarvis/assistant/automation/contacts/ContactResolver$Companion;", "", "<init>", "()V", "TAG", "", "NICKNAME_MAP", "", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}