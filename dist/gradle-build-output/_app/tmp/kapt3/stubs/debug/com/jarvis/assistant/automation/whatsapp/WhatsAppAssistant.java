package com.jarvis.assistant.automation.whatsapp;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 $2\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u0011J\u0016\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011J\u0006\u0010\u0018\u001a\u00020\u0011J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0011H\u0002J\u0006\u0010\u001b\u001a\u00020\u0011J\u0016\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u000eJ\u0018\u0010\u001e\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001f\u001a\u00020\u000eJ\u001a\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/jarvis/assistant/automation/whatsapp/WhatsAppAssistant;", "", "context", "Landroid/content/Context;", "contactResolver", "Lcom/jarvis/assistant/automation/contacts/ContactResolver;", "<init>", "(Landroid/content/Context;Lcom/jarvis/assistant/automation/contacts/ContactResolver;)V", "pendingDraft", "Lcom/jarvis/assistant/automation/whatsapp/PendingWhatsAppDraft;", "disambiguationCandidates", "", "Lcom/jarvis/assistant/automation/contacts/ContactInfo;", "hasPendingDraft", "", "isAwaitingDisambiguation", "createDraft", "", "targetContact", "messageText", "handleDisambiguationChoice", "userChoice", "pendingMessage", "sendMessageDirectly", "confirmAndSend", "isPackageInstalled", "pkgName", "cancelDraft", "makeCall", "isVideo", "deleteLastMessage", "forEveryone", "getWhatsAppCallDataUri", "Landroid/net/Uri;", "contactId", "mimeType", "Companion", "app_debug"})
public final class WhatsAppAssistant {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.automation.contacts.ContactResolver contactResolver = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "WhatsAppAssistant";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String WHATSAPP_PACKAGE = "com.whatsapp";
    @org.jetbrains.annotations.Nullable()
    private com.jarvis.assistant.automation.whatsapp.PendingWhatsAppDraft pendingDraft;
    @org.jetbrains.annotations.Nullable()
    private java.util.List<com.jarvis.assistant.automation.contacts.ContactInfo> disambiguationCandidates;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.automation.whatsapp.WhatsAppAssistant.Companion Companion = null;
    
    public WhatsAppAssistant(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.contacts.ContactResolver contactResolver) {
        super();
    }
    
    public final boolean hasPendingDraft() {
        return false;
    }
    
    public final boolean isAwaitingDisambiguation() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String createDraft(@org.jetbrains.annotations.NotNull()
    java.lang.String targetContact, @org.jetbrains.annotations.NotNull()
    java.lang.String messageText) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String handleDisambiguationChoice(@org.jetbrains.annotations.NotNull()
    java.lang.String userChoice, @org.jetbrains.annotations.NotNull()
    java.lang.String pendingMessage) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String sendMessageDirectly(@org.jetbrains.annotations.NotNull()
    java.lang.String targetContact, @org.jetbrains.annotations.NotNull()
    java.lang.String messageText) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String confirmAndSend() {
        return null;
    }
    
    private final boolean isPackageInstalled(java.lang.String pkgName) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String cancelDraft() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String makeCall(@org.jetbrains.annotations.NotNull()
    java.lang.String targetContact, boolean isVideo) {
        return null;
    }
    
    /**
     * Deletes the most recent message in a WhatsApp chat.
     * - If [targetContact] is given, opens that contact's chat first (via the WhatsApp
     *  deep link, same as sending a message) then arms the accessibility service to
     *  long-press the last bubble and pick the delete option.
     * - If [targetContact] is blank/null, it operates on whichever WhatsApp chat is
     *  already open on screen (e.g. right after sending a message and saying
     *  "delete that message").
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String deleteLastMessage(@org.jetbrains.annotations.Nullable()
    java.lang.String targetContact, boolean forEveryone) {
        return null;
    }
    
    private final android.net.Uri getWhatsAppCallDataUri(java.lang.String contactId, java.lang.String mimeType) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/jarvis/assistant/automation/whatsapp/WhatsAppAssistant$Companion;", "", "<init>", "()V", "TAG", "", "WHATSAPP_PACKAGE", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}