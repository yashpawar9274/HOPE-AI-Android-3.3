package com.jarvis.assistant.license;

/**
 * HOPE licence logic (see hope_license_api.md):
 * - verify()   POST /api/verify   on every app start and at least every 24 h
 * - activate() POST /api/activate from the key screen
 * - offline grace: the cached ES256 licenceToken is accepted when its signature verifies with the
 *   public key, sub == current Firebase uid, dev == this device id and exp is in the future.
 *
 * The uid is never sent by the app; the server takes it from the Firebase ID token.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u00aa\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003bcdB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010 \u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010!\u001a\u00020\u0005J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@\u00a2\u0006\u0002\u0010$J.\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0082@\u00a2\u0006\u0002\u0010*J2\u0010+\u001a\u00020#2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u001d2\b\u0010-\u001a\u0004\u0018\u00010\u0005H\u0002J\u001e\u0010.\u001a\u00020/2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0002\u00101J\u0010\u00102\u001a\u00020\u00052\u0006\u0010\'\u001a\u00020(H\u0002J\u000e\u00103\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u00104\u001a\u0002052\u0006\u0010\u0019\u001a\u00020\u001aJ2\u00106\u001a\u0002052\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0005J\u0010\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010<\u001a\u0002052\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010=\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010>\u001a\u0002052\u0006\u0010?\u001a\u00020@J\u0010\u0010A\u001a\u0002052\u0006\u0010&\u001a\u00020\u001aH\u0002J\u0010\u0010B\u001a\u0002052\u0006\u0010&\u001a\u00020\u001aH\u0002J\u001f\u0010C\u001a\u0002052\u0006\u0010D\u001a\u00020\u00052\f\u0010E\u001a\b\u0012\u0004\u0012\u0002050FH\u0082\bJ\u0010\u0010G\u001a\u0002052\u0006\u0010&\u001a\u00020\u001aH\u0002J\u0010\u0010H\u001a\u0002052\u0006\u0010?\u001a\u00020@H\u0002J\u0012\u0010I\u001a\u00020\u00052\b\u0010J\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010K\u001a\u0002052\u0006\u0010&\u001a\u00020\u001aH\u0002J\u0018\u0010L\u001a\u0002052\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u0005H\u0002J\u0016\u0010M\u001a\u0002052\u0006\u0010&\u001a\u00020\u001aH\u0082@\u00a2\u0006\u0002\u0010$J\u0010\u0010N\u001a\u0002052\u0006\u0010&\u001a\u00020\u001aH\u0002J(\u0010O\u001a\u00020P2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010Q\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002J \u0010R\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002J \u0010S\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002J0\u0010T\u001a\u0002052\u0006\u0010&\u001a\u00020\u001a2\b\u0010Q\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0082@\u00a2\u0006\u0002\u0010UJ\u001e\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020\u001f2\u0006\u0010Y\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0002\u0010ZJ2\u0010[\u001a\u00020\\2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010]\u001a\u00020\u00052\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050_H\u0082@\u00a2\u0006\u0002\u0010`J\u0010\u0010a\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006e"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager;", "", "<init>", "()V", "TAG", "", "DEFAULT_DEMO_EXPIRED_TITLE", "DEFAULT_DEMO_EXPIRED_MESSAGE", "api", "Lcom/jarvis/assistant/license/LicenseApi;", "verifyMutex", "Lkotlinx/coroutines/sync/Mutex;", "storeInstance", "Lcom/jarvis/assistant/license/SecureStore;", "keysInstance", "Lcom/jarvis/assistant/license/LicensePublicKeys;", "verifiedAtElapsed", "", "verifiedUid", "graceUntilElapsed", "graceUid", "lastVerifiedLicenseInfo", "Lcom/jarvis/assistant/license/LicenseInfo;", "OFFLINE_GRACE_WINDOW_MS", "store", "context", "Landroid/content/Context;", "publicKeys", "isFirebaseConfigured", "", "currentUser", "Lcom/google/firebase/auth/FirebaseUser;", "deviceId", "deviceName", "verify", "Lcom/jarvis/assistant/license/VerifyOutcome;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleVerifyResponse", "app", "result", "Lcom/jarvis/assistant/license/LicenseApi$HttpResult;", "uid", "(Landroid/content/Context;Lcom/jarvis/assistant/license/LicenseApi$HttpResult;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offlineOutcome", "networkProblem", "message", "activate", "Lcom/jarvis/assistant/license/ActivateOutcome;", "formattedKey", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rejectionMessage", "guardAllows", "signOut", "", "handleDemoExpired", "popupTitle", "popupMessage", "upgradeUrl", "pendingDemoExpiredNotice", "Lcom/jarvis/assistant/license/DemoExpiredNotice;", "consumeDemoExpiredNotice", "hasPendingDemoExpiredNotice", "onAppForeground", "activity", "Landroid/app/Activity;", "signOutFirebase", "stopProtectedServices", "stopProtected", "component", "action", "Lkotlin/Function0;", "navigateToLoginIfForeground", "navigateToGate", "safeUpgradeUrl", "value", "clearCachedLicense", "markVerified", "rescheduleProtectedReminders", "touchClock", "inspect", "Lcom/jarvis/assistant/license/LicenseManager$Inspection;", "token", "offlineTokenIsValid", "localDemoExpired", "acceptServerToken", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idToken", "Lcom/jarvis/assistant/license/LicenseManager$IdToken;", "user", "forceRefresh", "(Lcom/google/firebase/auth/FirebaseUser;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authorizedPost", "Lcom/jarvis/assistant/license/LicenseManager$Exchange;", "path", "fields", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isOnline", "Inspection", "Exchange", "IdToken", "app_debug"})
public final class LicenseManager {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "LicenseManager";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String DEFAULT_DEMO_EXPIRED_TITLE = "Demo Expired";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String DEFAULT_DEMO_EXPIRED_MESSAGE = "Aapka Demo khatam ho gaya hai (7 days complete). Continue karne ke liye full plan lein.";
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.license.LicenseApi api = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.sync.Mutex verifyMutex = null;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jarvis.assistant.license.SecureStore storeInstance;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jarvis.assistant.license.LicensePublicKeys keysInstance;
    
    /**
     * SystemClock.elapsedRealtime() of the last successful online verify/activate in this process.
     */
    @kotlin.jvm.Volatile()
    private static volatile long verifiedAtElapsed = 0L;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile java.lang.String verifiedUid;
    
    /**
     * Short grace window after the gate accepted the cached token because the server was unreachable
     * or returned an error. Without it MainActivity would send the user straight back to the gate
     * (stale verification + online) in an endless loop.
     */
    @kotlin.jvm.Volatile()
    private static volatile long graceUntilElapsed = 0L;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile java.lang.String graceUid;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jarvis.assistant.license.LicenseInfo lastVerifiedLicenseInfo;
    private static final long OFFLINE_GRACE_WINDOW_MS = 900000L;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.license.LicenseManager INSTANCE = null;
    
    private LicenseManager() {
        super();
    }
    
    private final com.jarvis.assistant.license.SecureStore store(android.content.Context context) {
        return null;
    }
    
    private final com.jarvis.assistant.license.LicensePublicKeys publicKeys(android.content.Context context) {
        return null;
    }
    
    /**
     * False until google-services.json is added to the app (Firebase would crash otherwise).
     */
    public final boolean isFirebaseConfigured(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.google.firebase.auth.FirebaseUser currentUser(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String deviceId(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String deviceName() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object verify(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.license.VerifyOutcome> $completion) {
        return null;
    }
    
    private final java.lang.Object handleVerifyResponse(android.content.Context app, com.jarvis.assistant.license.LicenseApi.HttpResult result, java.lang.String uid, java.lang.String deviceId, kotlin.coroutines.Continuation<? super com.jarvis.assistant.license.VerifyOutcome> $completion) {
        return null;
    }
    
    private final com.jarvis.assistant.license.VerifyOutcome offlineOutcome(android.content.Context app, java.lang.String uid, java.lang.String deviceId, boolean networkProblem, java.lang.String message) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object activate(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String formattedKey, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.license.ActivateOutcome> $completion) {
        return null;
    }
    
    /**
     * The server's own message is always shown; a fallback is used only if it sent none.
     */
    private final java.lang.String rejectionMessage(com.jarvis.assistant.license.LicenseApi.HttpResult result) {
        return null;
    }
    
    /**
     * Fast, synchronous check for the main screen: may HOPE open right now?
     * True when this process verified online within 24 h, or when the cached licence token passes
     * the offline rules. Forces a re-verify (false) when the last verification is older than 24 h
     * and the phone is online.
     */
    public final boolean guardAllows(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    /**
     * Signs out of Firebase and forgets the cached licence. The device id is kept.
     */
    public final void signOut(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    /**
     * Expires a demo entitlement, stops protected work, clears the license cache, and logs out.
     * A pending notice is persisted for LoginActivity so a background expiry is shown on next launch.
     */
    @kotlin.jvm.Synchronized()
    public final synchronized void handleDemoExpired(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    java.lang.String popupTitle, @org.jetbrains.annotations.Nullable()
    java.lang.String popupMessage, @org.jetbrains.annotations.Nullable()
    java.lang.String upgradeUrl) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.license.DemoExpiredNotice pendingDemoExpiredNotice(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void consumeDemoExpiredNotice(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final boolean hasPendingDemoExpiredNotice(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void onAppForeground(@org.jetbrains.annotations.NotNull()
    android.app.Activity activity) {
    }
    
    private final void signOutFirebase(android.content.Context app) {
    }
    
    private final void stopProtectedServices(android.content.Context app) {
    }
    
    private final void stopProtected(java.lang.String component, kotlin.jvm.functions.Function0<kotlin.Unit> action) {
    }
    
    private final void navigateToLoginIfForeground(android.content.Context app) {
    }
    
    private final void navigateToGate(android.app.Activity activity) {
    }
    
    private final java.lang.String safeUpgradeUrl(java.lang.String value) {
        return null;
    }
    
    private final void clearCachedLicense(android.content.Context app) {
    }
    
    private final void markVerified(android.content.Context app, java.lang.String uid) {
    }
    
    private final java.lang.Object rescheduleProtectedReminders(android.content.Context app, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final void touchClock(android.content.Context app) {
    }
    
    private final com.jarvis.assistant.license.LicenseManager.Inspection inspect(android.content.Context app, java.lang.String token, java.lang.String uid, java.lang.String deviceId) {
        return null;
    }
    
    private final boolean offlineTokenIsValid(android.content.Context app, java.lang.String uid, java.lang.String deviceId) {
        return false;
    }
    
    private final boolean localDemoExpired(android.content.Context app, java.lang.String uid, java.lang.String deviceId) {
        return false;
    }
    
    /**
     * Stores the token from a successful verify/activate for offline use, after checking it against
     * the public key (fetching the key once if it is missing or has been rotated).
     */
    private final java.lang.Object acceptServerToken(android.content.Context app, java.lang.String token, java.lang.String uid, java.lang.String deviceId, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.lang.Object idToken(com.google.firebase.auth.FirebaseUser user, boolean forceRefresh, kotlin.coroutines.Continuation<? super com.jarvis.assistant.license.LicenseManager.IdToken> $completion) {
        return null;
    }
    
    /**
     * POST with `Authorization: Bearer <Firebase ID token>`. On 401 the token is force-refreshed and
     * the call retried once; a second 401 means the user must sign in again.
     */
    private final java.lang.Object authorizedPost(android.content.Context app, java.lang.String path, java.util.Map<java.lang.String, java.lang.String> fields, kotlin.coroutines.Continuation<? super com.jarvis.assistant.license.LicenseManager.Exchange> $completion) {
        return null;
    }
    
    private final boolean isOnline(android.content.Context app) {
        return false;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004\u00a2\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t\u00a8\u0006\n"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager$Exchange;", "", "<init>", "()V", "Done", "SignedOut", "Offline", "Lcom/jarvis/assistant/license/LicenseManager$Exchange$Done;", "Lcom/jarvis/assistant/license/LicenseManager$Exchange$Offline;", "Lcom/jarvis/assistant/license/LicenseManager$Exchange$SignedOut;", "app_debug"})
    static abstract class Exchange {
        
        private Exchange() {
            super();
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager$Exchange$Done;", "Lcom/jarvis/assistant/license/LicenseManager$Exchange;", "result", "Lcom/jarvis/assistant/license/LicenseApi$HttpResult;", "<init>", "(Lcom/jarvis/assistant/license/LicenseApi$HttpResult;)V", "getResult", "()Lcom/jarvis/assistant/license/LicenseApi$HttpResult;", "app_debug"})
        public static final class Done extends com.jarvis.assistant.license.LicenseManager.Exchange {
            @org.jetbrains.annotations.NotNull()
            private final com.jarvis.assistant.license.LicenseApi.HttpResult result = null;
            
            public Done(@org.jetbrains.annotations.NotNull()
            com.jarvis.assistant.license.LicenseApi.HttpResult result) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.jarvis.assistant.license.LicenseApi.HttpResult getResult() {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager$Exchange$Offline;", "Lcom/jarvis/assistant/license/LicenseManager$Exchange;", "<init>", "()V", "app_debug"})
        public static final class Offline extends com.jarvis.assistant.license.LicenseManager.Exchange {
            @org.jetbrains.annotations.NotNull()
            public static final com.jarvis.assistant.license.LicenseManager.Exchange.Offline INSTANCE = null;
            
            private Offline() {
            }
        }
        
        /**
         * [sessionRejected] is true when the server refused a freshly refreshed token twice.
         */
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager$Exchange$SignedOut;", "Lcom/jarvis/assistant/license/LicenseManager$Exchange;", "sessionRejected", "", "<init>", "(Z)V", "getSessionRejected", "()Z", "app_debug"})
        public static final class SignedOut extends com.jarvis.assistant.license.LicenseManager.Exchange {
            private final boolean sessionRejected = false;
            
            public SignedOut(boolean sessionRejected) {
            }
            
            public final boolean getSessionRejected() {
                return false;
            }
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004\u00a2\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t\u00a8\u0006\n"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager$IdToken;", "", "<init>", "()V", "Value", "SignedOut", "Offline", "Lcom/jarvis/assistant/license/LicenseManager$IdToken$Offline;", "Lcom/jarvis/assistant/license/LicenseManager$IdToken$SignedOut;", "Lcom/jarvis/assistant/license/LicenseManager$IdToken$Value;", "app_debug"})
    static abstract class IdToken {
        
        private IdToken() {
            super();
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager$IdToken$Offline;", "Lcom/jarvis/assistant/license/LicenseManager$IdToken;", "<init>", "()V", "app_debug"})
        public static final class Offline extends com.jarvis.assistant.license.LicenseManager.IdToken {
            @org.jetbrains.annotations.NotNull()
            public static final com.jarvis.assistant.license.LicenseManager.IdToken.Offline INSTANCE = null;
            
            private Offline() {
            }
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager$IdToken$SignedOut;", "Lcom/jarvis/assistant/license/LicenseManager$IdToken;", "<init>", "()V", "app_debug"})
        public static final class SignedOut extends com.jarvis.assistant.license.LicenseManager.IdToken {
            @org.jetbrains.annotations.NotNull()
            public static final com.jarvis.assistant.license.LicenseManager.IdToken.SignedOut INSTANCE = null;
            
            private SignedOut() {
            }
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager$IdToken$Value;", "Lcom/jarvis/assistant/license/LicenseManager$IdToken;", "token", "", "<init>", "(Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "app_debug"})
        public static final class Value extends com.jarvis.assistant.license.LicenseManager.IdToken {
            @org.jetbrains.annotations.NotNull()
            private final java.lang.String token = null;
            
            public Value(@org.jetbrains.annotations.NotNull()
            java.lang.String token) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String getToken() {
                return null;
            }
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004\u00a2\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t\u00a8\u0006\n"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager$Inspection;", "", "<init>", "()V", "Valid", "BadSignature", "Rejected", "Lcom/jarvis/assistant/license/LicenseManager$Inspection$BadSignature;", "Lcom/jarvis/assistant/license/LicenseManager$Inspection$Rejected;", "Lcom/jarvis/assistant/license/LicenseManager$Inspection$Valid;", "app_debug"})
    static abstract class Inspection {
        
        private Inspection() {
            super();
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager$Inspection$BadSignature;", "Lcom/jarvis/assistant/license/LicenseManager$Inspection;", "<init>", "()V", "app_debug"})
        public static final class BadSignature extends com.jarvis.assistant.license.LicenseManager.Inspection {
            @org.jetbrains.annotations.NotNull()
            public static final com.jarvis.assistant.license.LicenseManager.Inspection.BadSignature INSTANCE = null;
            
            private BadSignature() {
            }
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager$Inspection$Rejected;", "Lcom/jarvis/assistant/license/LicenseManager$Inspection;", "verdict", "Lcom/jarvis/assistant/license/LicenseTokenPolicy$Verdict;", "<init>", "(Lcom/jarvis/assistant/license/LicenseTokenPolicy$Verdict;)V", "getVerdict", "()Lcom/jarvis/assistant/license/LicenseTokenPolicy$Verdict;", "app_debug"})
        public static final class Rejected extends com.jarvis.assistant.license.LicenseManager.Inspection {
            @org.jetbrains.annotations.NotNull()
            private final com.jarvis.assistant.license.LicenseTokenPolicy.Verdict verdict = null;
            
            public Rejected(@org.jetbrains.annotations.NotNull()
            com.jarvis.assistant.license.LicenseTokenPolicy.Verdict verdict) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.jarvis.assistant.license.LicenseTokenPolicy.Verdict getVerdict() {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/jarvis/assistant/license/LicenseManager$Inspection$Valid;", "Lcom/jarvis/assistant/license/LicenseManager$Inspection;", "<init>", "()V", "app_debug"})
        public static final class Valid extends com.jarvis.assistant.license.LicenseManager.Inspection {
            @org.jetbrains.annotations.NotNull()
            public static final com.jarvis.assistant.license.LicenseManager.Inspection.Valid INSTANCE = null;
            
            private Valid() {
            }
        }
    }
}