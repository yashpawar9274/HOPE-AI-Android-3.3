package com.jarvis.assistant.license;

/**
 * What the app requires of a licenceToken before it lets HOPE run offline.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003JK\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/jarvis/assistant/license/LicenseTokenPolicy;", "", "<init>", "()V", "ISSUER", "", "CLOCK_ROLLBACK_TOLERANCE_SECONDS", "", "evaluate", "Lcom/jarvis/assistant/license/LicenseTokenPolicy$Verdict;", "claims", "Lcom/jarvis/assistant/license/JwtClaims;", "firebaseUid", "deviceId", "nowSeconds", "latestSeenSeconds", "expectedPlan", "licenseValidUntilMs", "(Lcom/jarvis/assistant/license/JwtClaims;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/Long;)Lcom/jarvis/assistant/license/LicenseTokenPolicy$Verdict;", "Verdict", "app_debug"})
public final class LicenseTokenPolicy {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ISSUER = "hope-license";
    private static final long CLOCK_ROLLBACK_TOLERANCE_SECONDS = 300L;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.license.LicenseTokenPolicy INSTANCE = null;
    
    private LicenseTokenPolicy() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.license.LicenseTokenPolicy.Verdict evaluate(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.license.JwtClaims claims, @org.jetbrains.annotations.NotNull()
    java.lang.String firebaseUid, @org.jetbrains.annotations.NotNull()
    java.lang.String deviceId, long nowSeconds, long latestSeenSeconds, @org.jetbrains.annotations.Nullable()
    java.lang.String expectedPlan, @org.jetbrains.annotations.Nullable()
    java.lang.Long licenseValidUntilMs) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/license/LicenseTokenPolicy$Verdict;", "", "<init>", "(Ljava/lang/String;I)V", "OK", "BAD_ISSUER", "BAD_PLAN", "WRONG_USER", "WRONG_DEVICE", "EXPIRED", "TOKEN_OUTLIVES_LICENSE", "CLOCK_TAMPERED", "app_debug"})
    public static enum Verdict {
        /*public static final*/ OK /* = new OK() */,
        /*public static final*/ BAD_ISSUER /* = new BAD_ISSUER() */,
        /*public static final*/ BAD_PLAN /* = new BAD_PLAN() */,
        /*public static final*/ WRONG_USER /* = new WRONG_USER() */,
        /*public static final*/ WRONG_DEVICE /* = new WRONG_DEVICE() */,
        /*public static final*/ EXPIRED /* = new EXPIRED() */,
        /*public static final*/ TOKEN_OUTLIVES_LICENSE /* = new TOKEN_OUTLIVES_LICENSE() */,
        /*public static final*/ CLOCK_TAMPERED /* = new CLOCK_TAMPERED() */;
        
        Verdict() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.jarvis.assistant.license.LicenseTokenPolicy.Verdict> getEntries() {
            return null;
        }
    }
}