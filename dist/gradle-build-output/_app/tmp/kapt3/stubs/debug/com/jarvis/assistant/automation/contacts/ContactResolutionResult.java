package com.jarvis.assistant.automation.contacts;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004\u00a2\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult;", "", "<init>", "()V", "SingleMatch", "MultipleMatches", "NoMatch", "PermissionDenied", "Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult$MultipleMatches;", "Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult$NoMatch;", "Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult$PermissionDenied;", "Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult$SingleMatch;", "app_debug"})
public abstract class ContactResolutionResult {
    
    private ContactResolutionResult() {
        super();
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0013"}, d2 = {"Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult$MultipleMatches;", "Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult;", "candidates", "", "Lcom/jarvis/assistant/automation/contacts/ContactInfo;", "<init>", "(Ljava/util/List;)V", "getCandidates", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class MultipleMatches extends com.jarvis.assistant.automation.contacts.ContactResolutionResult {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.jarvis.assistant.automation.contacts.ContactInfo> candidates = null;
        
        public MultipleMatches(@org.jetbrains.annotations.NotNull()
        java.util.List<com.jarvis.assistant.automation.contacts.ContactInfo> candidates) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.jarvis.assistant.automation.contacts.ContactInfo> getCandidates() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.jarvis.assistant.automation.contacts.ContactInfo> component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.contacts.ContactResolutionResult.MultipleMatches copy(@org.jetbrains.annotations.NotNull()
        java.util.List<com.jarvis.assistant.automation.contacts.ContactInfo> candidates) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult$NoMatch;", "Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult;", "<init>", "()V", "app_debug"})
    public static final class NoMatch extends com.jarvis.assistant.automation.contacts.ContactResolutionResult {
        @org.jetbrains.annotations.NotNull()
        public static final com.jarvis.assistant.automation.contacts.ContactResolutionResult.NoMatch INSTANCE = null;
        
        private NoMatch() {
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult$PermissionDenied;", "Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult;", "<init>", "()V", "app_debug"})
    public static final class PermissionDenied extends com.jarvis.assistant.automation.contacts.ContactResolutionResult {
        @org.jetbrains.annotations.NotNull()
        public static final com.jarvis.assistant.automation.contacts.ContactResolutionResult.PermissionDenied INSTANCE = null;
        
        private PermissionDenied() {
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult$SingleMatch;", "Lcom/jarvis/assistant/automation/contacts/ContactResolutionResult;", "contact", "Lcom/jarvis/assistant/automation/contacts/ContactInfo;", "<init>", "(Lcom/jarvis/assistant/automation/contacts/ContactInfo;)V", "getContact", "()Lcom/jarvis/assistant/automation/contacts/ContactInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class SingleMatch extends com.jarvis.assistant.automation.contacts.ContactResolutionResult {
        @org.jetbrains.annotations.NotNull()
        private final com.jarvis.assistant.automation.contacts.ContactInfo contact = null;
        
        public SingleMatch(@org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.automation.contacts.ContactInfo contact) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.contacts.ContactInfo getContact() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.contacts.ContactInfo component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.contacts.ContactResolutionResult.SingleMatch copy(@org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.automation.contacts.ContactInfo contact) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}