package com.jarvis.assistant.telephony;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u00c6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u0089\u00012\u00020\u0001:\n\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0014J\u0010\u00104\u001a\u0002012\u0006\u00105\u001a\u000206H\u0014J\b\u00107\u001a\u000201H\u0014J\b\u00108\u001a\u000201H\u0014J\b\u00109\u001a\u00020\u001bH\u0002J\b\u0010:\u001a\u000201H\u0002J\u0010\u0010;\u001a\u0002012\u0006\u0010<\u001a\u00020\u0015H\u0002J\b\u0010=\u001a\u00020\u0005H\u0002J\u0010\u0010>\u001a\u0002012\u0006\u0010?\u001a\u00020\u0010H\u0002J\b\u0010@\u001a\u000201H\u0002J\b\u0010A\u001a\u000201H\u0002J,\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00152\u0006\u0010D\u001a\u00020\u00152\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002010FH\u0002J\u0010\u0010G\u001a\u0002012\u0006\u0010H\u001a\u00020\u0015H\u0002J\u0010\u0010M\u001a\u0002012\u0006\u0010N\u001a\u00020\u0015H\u0002J\b\u0010O\u001a\u000201H\u0002J\u0018\u0010P\u001a\u0002012\u0006\u0010N\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020\u0005H\u0002J\b\u0010R\u001a\u000201H\u0002J\u0010\u0010S\u001a\u00020\u00152\u0006\u0010T\u001a\u00020\u0015H\u0002J\u0016\u0010U\u001a\b\u0012\u0004\u0012\u00020V0\u00192\u0006\u0010N\u001a\u00020\u0015H\u0002J\u0016\u0010W\u001a\b\u0012\u0004\u0012\u00020V0\u00192\u0006\u0010X\u001a\u00020\"H\u0002J\u0010\u0010Y\u001a\u00020\u00152\u0006\u0010Z\u001a\u00020$H\u0002J&\u0010[\u001a\u0002012\u0006\u0010\\\u001a\u00020\u00052\u0006\u0010]\u001a\u00020V2\f\u0010^\u001a\b\u0012\u0004\u0012\u0002010_H\u0002J\u0018\u0010`\u001a\u0002012\u0006\u0010a\u001a\u00020b2\u0006\u0010]\u001a\u00020VH\u0002J\u0010\u0010c\u001a\u0002012\u0006\u0010]\u001a\u00020VH\u0002J\u0010\u0010d\u001a\u0002012\u0006\u0010]\u001a\u00020VH\u0002J\u0018\u0010e\u001a\u0002012\u0006\u0010f\u001a\u00020$2\u0006\u0010g\u001a\u00020\u001bH\u0002J\u0018\u0010h\u001a\u0002012\u0006\u0010f\u001a\u00020$2\u0006\u0010g\u001a\u00020\u001bH\u0002J\u0010\u0010i\u001a\u00020\u00152\u0006\u0010j\u001a\u00020\u0015H\u0002J\u0010\u0010k\u001a\u00020\u00152\u0006\u0010l\u001a\u00020$H\u0002J\u0018\u0010m\u001a\u0002012\u0006\u0010\\\u001a\u00020\u00052\u0006\u0010n\u001a\u00020\u0015H\u0002J\u0010\u0010o\u001a\u0002012\u0006\u0010n\u001a\u00020\u0015H\u0002J\u001e\u0010p\u001a\u0002012\u0006\u0010q\u001a\u00020\u00152\f\u0010r\u001a\b\u0012\u0004\u0012\u0002010_H\u0002J\u0010\u0010s\u001a\u0002012\u0006\u0010j\u001a\u00020\u0015H\u0002J\u0012\u0010t\u001a\u0002012\b\b\u0002\u0010u\u001a\u00020\u001bH\u0002J\b\u0010v\u001a\u000201H\u0002J\b\u0010w\u001a\u000201H\u0002J\b\u0010x\u001a\u00020\u0015H\u0002J\u0012\u0010y\u001a\u0002012\b\u00105\u001a\u0004\u0018\u000106H\u0002J\u0010\u0010z\u001a\u0002012\u0006\u0010j\u001a\u00020\u0015H\u0002J\u0010\u0010{\u001a\u00020\u001b2\u0006\u0010|\u001a\u00020\u0015H\u0002J\b\u0010}\u001a\u00020~H\u0002J\u0013\u0010\u007f\u001a\u00030\u0080\u00012\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0002J\u0014\u0010\u0082\u0001\u001a\u00030\u0080\u00012\b\u0010\u0083\u0001\u001a\u00030\u0080\u0001H\u0002J\t\u0010\u0084\u0001\u001a\u000201H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u00110\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010%R\u000e\u0010&\u001a\u00020\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u00150(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u00020*X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010+R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00150(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00150(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00150(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00150(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u008a\u0001"}, d2 = {"Lcom/jarvis/assistant/telephony/HopeDialerActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "content", "Landroid/widget/LinearLayout;", "numberInput", "Landroid/widget/EditText;", "simButton", "Landroid/widget/TextView;", "pal", "Lcom/jarvis/assistant/telephony/IosCallStyle$Palette;", "contentScroll", "Landroid/widget/ScrollView;", "pageTabs", "", "Lcom/jarvis/assistant/telephony/HopeDialerActivity$Page;", "Lkotlin/Pair;", "Landroid/widget/ImageView;", "activePage", "pendingNumber", "", "selectedAccount", "Landroid/telecom/PhoneAccountHandle;", "availableAccounts", "", "callUpdatesRegistered", "", "contactsJob", "Lkotlinx/coroutines/Job;", "recentCallsJob", "dialSuggestionsJob", "dialNumber", "recentFilter", "Lcom/jarvis/assistant/telephony/HopeDialerActivity$RecentFilter;", "pendingFavoriteContactId", "", "Ljava/lang/Long;", "pendingFavoriteState", "favoritePermissionRequest", "Landroidx/activity/result/ActivityResultLauncher;", "callUpdates", "Landroid/content/BroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "callPermissionRequest", "contactsPermissionRequest", "callLogPermissionRequest", "phoneStatePermissionRequest", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onResume", "onPause", "isDarkTheme", "buildUi", "largeTitle", "text", "card", "showPage", "page", "placeCallFromDialPad", "showDialPad", "searchField", "initial", "hintText", "onChange", "Lkotlin/Function1;", "showContacts", "initialQuery", "contactsResults", "contactsLetters", "contactsIndex", "Landroid/widget/HorizontalScrollView;", "load", "query", "showRecents", "loadDialSuggestions", "results", "deleteLastDigit", "contactInitial", "name", "queryContacts", "Lcom/jarvis/assistant/telephony/HopeDialerActivity$PhoneEntry;", "queryRecentCalls", "filter", "shortDate", "millis", "addEntry", "parent", "entry", "onCall", "Lkotlin/Function0;", "showEntryMenu", "anchor", "Landroid/view/View;", "showEntryDetails", "saveNumber", "requestFavoriteChange", "contactId", "wasStarred", "setFavorite", "formatPhoneNumber", "number", "formatDuration", "durationSeconds", "addListMessage", "message", "showPermissionMessage", "addActionButton", "label", "action", "placeCallAfterPermission", "refreshPhoneAccounts", "showChooser", "chooseSim", "showSimChooser", "simButtonLabel", "handleDialIntent", "placeCall", "hasPermission", "permission", "matchWidth", "Landroid/widget/LinearLayout$LayoutParams;", "themeColor", "", "attribute", "dp", "value", "onDestroy", "Page", "RecentFilter", "PhoneEntry", "SimpleTextWatcher", "Companion", "app_debug"})
public final class HopeDialerActivity extends androidx.appcompat.app.AppCompatActivity {
    private android.widget.LinearLayout content;
    private android.widget.EditText numberInput;
    private android.widget.TextView simButton;
    private com.jarvis.assistant.telephony.IosCallStyle.Palette pal;
    private android.widget.ScrollView contentScroll;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<com.jarvis.assistant.telephony.HopeDialerActivity.Page, kotlin.Pair<android.widget.ImageView, android.widget.TextView>> pageTabs = null;
    @org.jetbrains.annotations.NotNull()
    private com.jarvis.assistant.telephony.HopeDialerActivity.Page activePage = com.jarvis.assistant.telephony.HopeDialerActivity.Page.DIAL;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String pendingNumber;
    @org.jetbrains.annotations.Nullable()
    private android.telecom.PhoneAccountHandle selectedAccount;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<android.telecom.PhoneAccountHandle> availableAccounts;
    private boolean callUpdatesRegistered = false;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job contactsJob;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job recentCallsJob;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job dialSuggestionsJob;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String dialNumber = "";
    @org.jetbrains.annotations.NotNull()
    private com.jarvis.assistant.telephony.HopeDialerActivity.RecentFilter recentFilter = com.jarvis.assistant.telephony.HopeDialerActivity.RecentFilter.ALL;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Long pendingFavoriteContactId;
    private boolean pendingFavoriteState = false;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> favoritePermissionRequest = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.BroadcastReceiver callUpdates = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> callPermissionRequest = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> contactsPermissionRequest = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> callLogPermissionRequest = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> phoneStatePermissionRequest = null;
    @org.jetbrains.annotations.Nullable()
    private android.widget.LinearLayout contactsResults;
    @org.jetbrains.annotations.Nullable()
    private android.widget.LinearLayout contactsLetters;
    @org.jetbrains.annotations.Nullable()
    private android.widget.HorizontalScrollView contactsIndex;
    
    /**
     * Optional extra: "contacts", "recents" or "keypad" opens that tab first.
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_START_PAGE = "start_page";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "HopeDialerActivity";
    private static final int MAX_PHONE_LIST_ITEMS = 150;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.telephony.HopeDialerActivity.Companion Companion = null;
    
    public HopeDialerActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onNewIntent(@org.jetbrains.annotations.NotNull()
    android.content.Intent intent) {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    @java.lang.Override()
    protected void onPause() {
    }
    
    private final boolean isDarkTheme() {
        return false;
    }
    
    private final void buildUi() {
    }
    
    private final void largeTitle(java.lang.String text) {
    }
    
    private final android.widget.LinearLayout card() {
        return null;
    }
    
    private final void showPage(com.jarvis.assistant.telephony.HopeDialerActivity.Page page) {
    }
    
    private final void placeCallFromDialPad() {
    }
    
    private final void showDialPad() {
    }
    
    private final android.widget.EditText searchField(java.lang.String initial, java.lang.String hintText, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onChange) {
        return null;
    }
    
    private final void showContacts(java.lang.String initialQuery) {
    }
    
    private final void load(java.lang.String query) {
    }
    
    private final void showRecents() {
    }
    
    private final void loadDialSuggestions(java.lang.String query, android.widget.LinearLayout results) {
    }
    
    private final void deleteLastDigit() {
    }
    
    private final java.lang.String contactInitial(java.lang.String name) {
        return null;
    }
    
    private final java.util.List<com.jarvis.assistant.telephony.HopeDialerActivity.PhoneEntry> queryContacts(java.lang.String query) {
        return null;
    }
    
    private final java.util.List<com.jarvis.assistant.telephony.HopeDialerActivity.PhoneEntry> queryRecentCalls(com.jarvis.assistant.telephony.HopeDialerActivity.RecentFilter filter) {
        return null;
    }
    
    private final java.lang.String shortDate(long millis) {
        return null;
    }
    
    private final void addEntry(android.widget.LinearLayout parent, com.jarvis.assistant.telephony.HopeDialerActivity.PhoneEntry entry, kotlin.jvm.functions.Function0<kotlin.Unit> onCall) {
    }
    
    private final void showEntryMenu(android.view.View anchor, com.jarvis.assistant.telephony.HopeDialerActivity.PhoneEntry entry) {
    }
    
    private final void showEntryDetails(com.jarvis.assistant.telephony.HopeDialerActivity.PhoneEntry entry) {
    }
    
    private final void saveNumber(com.jarvis.assistant.telephony.HopeDialerActivity.PhoneEntry entry) {
    }
    
    private final void requestFavoriteChange(long contactId, boolean wasStarred) {
    }
    
    private final void setFavorite(long contactId, boolean wasStarred) {
    }
    
    private final java.lang.String formatPhoneNumber(java.lang.String number) {
        return null;
    }
    
    private final java.lang.String formatDuration(long durationSeconds) {
        return null;
    }
    
    private final void addListMessage(android.widget.LinearLayout parent, java.lang.String message) {
    }
    
    private final void showPermissionMessage(java.lang.String message) {
    }
    
    private final void addActionButton(java.lang.String label, kotlin.jvm.functions.Function0<kotlin.Unit> action) {
    }
    
    private final void placeCallAfterPermission(java.lang.String number) {
    }
    
    private final void refreshPhoneAccounts(boolean showChooser) {
    }
    
    private final void chooseSim() {
    }
    
    private final void showSimChooser() {
    }
    
    private final java.lang.String simButtonLabel() {
        return null;
    }
    
    private final void handleDialIntent(android.content.Intent intent) {
    }
    
    private final void placeCall(java.lang.String number) {
    }
    
    private final boolean hasPermission(java.lang.String permission) {
        return false;
    }
    
    private final android.widget.LinearLayout.LayoutParams matchWidth() {
        return null;
    }
    
    private final int themeColor(int attribute) {
        return 0;
    }
    
    private final int dp(int value) {
        return 0;
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/jarvis/assistant/telephony/HopeDialerActivity$Companion;", "", "<init>", "()V", "EXTRA_START_PAGE", "", "TAG", "MAX_PHONE_LIST_ITEMS", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/jarvis/assistant/telephony/HopeDialerActivity$Page;", "", "<init>", "(Ljava/lang/String;I)V", "DIAL", "CONTACTS", "RECENTS", "app_debug"})
    static enum Page {
        /*public static final*/ DIAL /* = new DIAL() */,
        /*public static final*/ CONTACTS /* = new CONTACTS() */,
        /*public static final*/ RECENTS /* = new RECENTS() */;
        
        Page() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.jarvis.assistant.telephony.HopeDialerActivity.Page> getEntries() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0082\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u00a2\u0006\u0004\b\u000f\u0010\u0010J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0016J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\'\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001bJ\t\u0010(\u001a\u00020\rH\u00c6\u0003J\t\u0010)\u001a\u00020\u0007H\u00c6\u0003Jp\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010.\u001a\u00020\u000bH\u00d6\u0001J\t\u0010/\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 \u00a8\u00060"}, d2 = {"Lcom/jarvis/assistant/telephony/HopeDialerActivity$PhoneEntry;", "", "name", "", "number", "detail", "contactId", "", "lookupKey", "lookupUri", "callType", "", "starred", "", "date", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZJ)V", "getName", "()Ljava/lang/String;", "getNumber", "getDetail", "getContactId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLookupKey", "getLookupUri", "getCallType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStarred", "()Z", "getDate", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZJ)Lcom/jarvis/assistant/telephony/HopeDialerActivity$PhoneEntry;", "equals", "other", "hashCode", "toString", "app_debug"})
    static final class PhoneEntry {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String name = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String number = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String detail = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Long contactId = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String lookupKey = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String lookupUri = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer callType = null;
        private final boolean starred = false;
        private final long date = 0L;
        
        public PhoneEntry(@org.jetbrains.annotations.NotNull()
        java.lang.String name, @org.jetbrains.annotations.NotNull()
        java.lang.String number, @org.jetbrains.annotations.NotNull()
        java.lang.String detail, @org.jetbrains.annotations.Nullable()
        java.lang.Long contactId, @org.jetbrains.annotations.Nullable()
        java.lang.String lookupKey, @org.jetbrains.annotations.Nullable()
        java.lang.String lookupUri, @org.jetbrains.annotations.Nullable()
        java.lang.Integer callType, boolean starred, long date) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getNumber() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDetail() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long getContactId() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getLookupKey() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getLookupUri() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getCallType() {
            return null;
        }
        
        public final boolean getStarred() {
            return false;
        }
        
        public final long getDate() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long component4() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component5() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component6() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component7() {
            return null;
        }
        
        public final boolean component8() {
            return false;
        }
        
        public final long component9() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.telephony.HopeDialerActivity.PhoneEntry copy(@org.jetbrains.annotations.NotNull()
        java.lang.String name, @org.jetbrains.annotations.NotNull()
        java.lang.String number, @org.jetbrains.annotations.NotNull()
        java.lang.String detail, @org.jetbrains.annotations.Nullable()
        java.lang.Long contactId, @org.jetbrains.annotations.Nullable()
        java.lang.String lookupKey, @org.jetbrains.annotations.Nullable()
        java.lang.String lookupUri, @org.jetbrains.annotations.Nullable()
        java.lang.Integer callType, boolean starred, long date) {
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
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u00a8\u0006\u0011"}, d2 = {"Lcom/jarvis/assistant/telephony/HopeDialerActivity$RecentFilter;", "", "label", "", "callType", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V", "getLabel", "()Ljava/lang/String;", "getCallType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "ALL", "MISSED", "INCOMING", "OUTGOING", "app_debug"})
    static enum RecentFilter {
        /*public static final*/ ALL /* = new ALL(null, null) */,
        /*public static final*/ MISSED /* = new MISSED(null, null) */,
        /*public static final*/ INCOMING /* = new INCOMING(null, null) */,
        /*public static final*/ OUTGOING /* = new OUTGOING(null, null) */;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String label = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer callType = null;
        
        RecentFilter(java.lang.String label, java.lang.Integer callType) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getLabel() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getCallType() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.jarvis.assistant.telephony.HopeDialerActivity.RecentFilter> getEntries() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016J*\u0010\u000f\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0012H\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/jarvis/assistant/telephony/HopeDialerActivity$SimpleTextWatcher;", "Landroid/text/TextWatcher;", "onChanged", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "beforeTextChanged", "s", "", "start", "", "count", "after", "onTextChanged", "before", "afterTextChanged", "Landroid/text/Editable;", "app_debug"})
    static final class SimpleTextWatcher implements android.text.TextWatcher {
        @org.jetbrains.annotations.NotNull()
        private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onChanged = null;
        
        public SimpleTextWatcher(@org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onChanged) {
            super();
        }
        
        @java.lang.Override()
        public void beforeTextChanged(@org.jetbrains.annotations.Nullable()
        java.lang.CharSequence s, int start, int count, int after) {
        }
        
        @java.lang.Override()
        public void onTextChanged(@org.jetbrains.annotations.Nullable()
        java.lang.CharSequence s, int start, int before, int count) {
        }
        
        @java.lang.Override()
        public void afterTextChanged(@org.jetbrains.annotations.Nullable()
        android.text.Editable s) {
        }
    }
}