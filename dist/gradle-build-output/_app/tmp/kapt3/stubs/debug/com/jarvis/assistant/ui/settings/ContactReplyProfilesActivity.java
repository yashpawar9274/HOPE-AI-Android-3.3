package com.jarvis.assistant.ui.settings;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\nH\u0002J*\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2 = {"Lcom/jarvis/assistant/ui/settings/ContactReplyProfilesActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "list", "Landroid/widget/LinearLayout;", "search", "Landroid/widget/EditText;", "allDiscoveredContacts", "", "Lcom/jarvis/assistant/autoreply/DiscoveredReplyContact;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "renderContacts", "contacts", "chooseProfileMode", "contact", "editProfile", "existing", "Lcom/jarvis/assistant/autoreply/ContactReplyProfile;", "mode", "Lcom/jarvis/assistant/autoreply/ReplyProfileMode;", "autoReplyConfirmed", "", "dp", "", "value", "app_debug"})
public final class ContactReplyProfilesActivity extends androidx.appcompat.app.AppCompatActivity {
    private android.widget.LinearLayout list;
    private android.widget.EditText search;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.jarvis.assistant.autoreply.DiscoveredReplyContact> allDiscoveredContacts;
    
    public ContactReplyProfilesActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void renderContacts(java.util.List<com.jarvis.assistant.autoreply.DiscoveredReplyContact> contacts) {
    }
    
    private final void chooseProfileMode(com.jarvis.assistant.autoreply.DiscoveredReplyContact contact) {
    }
    
    private final void editProfile(com.jarvis.assistant.autoreply.DiscoveredReplyContact contact, com.jarvis.assistant.autoreply.ContactReplyProfile existing, com.jarvis.assistant.autoreply.ReplyProfileMode mode, boolean autoReplyConfirmed) {
    }
    
    private final int dp(int value) {
        return 0;
    }
}