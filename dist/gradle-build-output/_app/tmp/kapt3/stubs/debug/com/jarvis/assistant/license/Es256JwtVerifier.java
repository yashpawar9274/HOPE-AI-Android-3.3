package com.jarvis.assistant.license;

/**
 * Verifies ES256 (ECDSA P-256 + SHA-256) JWTs with plain java.security - no extra libraries.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\u0007J\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J \u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00152\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0002\u00a8\u0006\u0018"}, d2 = {"Lcom/jarvis/assistant/license/Es256JwtVerifier;", "", "<init>", "()V", "verify", "Lcom/jarvis/assistant/license/JwtResult;", "token", "", "keys", "", "Lcom/jarvis/assistant/license/JwkKey;", "parseJwks", "json", "publicKeyFromJwk", "Ljava/security/PublicKey;", "x", "y", "decode", "", "part", "decodeObject", "", "joseToDer", "signature", "app_debug"})
public final class Es256JwtVerifier {
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.license.Es256JwtVerifier INSTANCE = null;
    
    private Es256JwtVerifier() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.license.JwtResult verify(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.license.JwkKey> keys) {
        return null;
    }
    
    /**
     * Reads a JWK set (`{"keys":[...]}`), a single JWK, or a wrapper such as `{"ok":true,"keys":[...]}`.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.license.JwkKey> parseJwks(@org.jetbrains.annotations.NotNull()
    java.lang.String json) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.security.PublicKey publicKeyFromJwk(@org.jetbrains.annotations.NotNull()
    java.lang.String x, @org.jetbrains.annotations.NotNull()
    java.lang.String y) {
        return null;
    }
    
    private final byte[] decode(java.lang.String part) {
        return null;
    }
    
    private final java.util.Map<java.lang.String, java.lang.Object> decodeObject(java.lang.String part) {
        return null;
    }
    
    /**
     * JWT signatures are raw R||S (64 bytes); java.security wants ASN.1 DER.
     */
    private final byte[] joseToDer(byte[] signature) {
        return null;
    }
}