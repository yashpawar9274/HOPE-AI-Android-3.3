package com.jarvis.assistant.license;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0002J \u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u001a\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\bH\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0007J\b\u0010\u001d\u001a\u00020\u001cH\u0007J\b\u0010\u001e\u001a\u00020\u001cH\u0007J\b\u0010\u001f\u001a\u00020\u001cH\u0007J\b\u0010 \u001a\u00020\u001cH\u0007J\b\u0010!\u001a\u00020\u001cH\u0007J\b\u0010\"\u001a\u00020\u001cH\u0007J\b\u0010#\u001a\u00020\u001cH\u0007J\b\u0010$\u001a\u00020\u001cH\u0007J\b\u0010%\u001a\u00020\u001cH\u0007R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/jarvis/assistant/license/LicenseCoreTest;", "", "<init>", "()V", "b64", "Ljava/util/Base64$Encoder;", "kotlin.jvm.PlatformType", "enc", "", "text", "newKeyPair", "Ljava/security/KeyPair;", "fixed32", "", "value", "Ljava/math/BigInteger;", "derToJose", "der", "jwt", "key", "Ljava/security/PrivateKey;", "header", "payload", "jwks", "pub", "Ljava/security/interfaces/ECPublicKey;", "kid", "validTokenVerifiesAndExposesClaims", "", "manySignaturesVerify", "forgedOrTamperedTokensAreRejected", "offlinePolicyChecksUserDeviceExpiryAndClock", "demoJwtCannotOutliveServerLicenseExpiry", "demoExpiryResponsesAreRecognizedForHttp200AndHttp403", "backendExpiryIsParsedAsUtcEpochMilliseconds", "jwksFormatsAreAccepted", "licenceKeysAreFormattedAndValidated", "miniJsonParsesServerResponsesAndRejectsGarbage", "app_debugUnitTest"})
public final class LicenseCoreTest {
    private final java.util.Base64.Encoder b64 = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String payload = "{\"iss\":\"hope-license\",\"sub\":\"uid123\",\"lic\":\"lic_abc\",\"dev\":\"dev-1\",\"plan\":\"business\",\"iat\":1793449852,\"exp\":1793709052}";
    
    public LicenseCoreTest() {
        super();
    }
    
    private final java.lang.String enc(java.lang.String text) {
        return null;
    }
    
    private final java.security.KeyPair newKeyPair() {
        return null;
    }
    
    private final byte[] fixed32(java.math.BigInteger value) {
        return null;
    }
    
    private final byte[] derToJose(byte[] der) {
        return null;
    }
    
    private final java.lang.String jwt(java.security.PrivateKey key, java.lang.String header, java.lang.String payload) {
        return null;
    }
    
    private final java.lang.String jwks(java.security.interfaces.ECPublicKey pub, java.lang.String kid) {
        return null;
    }
    
    @org.junit.Test()
    public final void validTokenVerifiesAndExposesClaims() {
    }
    
    @org.junit.Test()
    public final void manySignaturesVerify() {
    }
    
    @org.junit.Test()
    public final void forgedOrTamperedTokensAreRejected() {
    }
    
    @org.junit.Test()
    public final void offlinePolicyChecksUserDeviceExpiryAndClock() {
    }
    
    @org.junit.Test()
    public final void demoJwtCannotOutliveServerLicenseExpiry() {
    }
    
    @org.junit.Test()
    public final void demoExpiryResponsesAreRecognizedForHttp200AndHttp403() {
    }
    
    @org.junit.Test()
    public final void backendExpiryIsParsedAsUtcEpochMilliseconds() {
    }
    
    @org.junit.Test()
    public final void jwksFormatsAreAccepted() {
    }
    
    @org.junit.Test()
    public final void licenceKeysAreFormattedAndValidated() {
    }
    
    @org.junit.Test()
    public final void miniJsonParsesServerResponsesAndRejectsGarbage() {
    }
}