package com.jarvis.assistant.license;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004\u00a2\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/license/JwtResult;", "", "<init>", "()V", "Valid", "Invalid", "Lcom/jarvis/assistant/license/JwtResult$Invalid;", "Lcom/jarvis/assistant/license/JwtResult$Valid;", "app_debug"})
public abstract class JwtResult {
    
    private JwtResult() {
        super();
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/license/JwtResult$Invalid;", "Lcom/jarvis/assistant/license/JwtResult;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "app_debug"})
    public static final class Invalid extends com.jarvis.assistant.license.JwtResult {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String reason = null;
        
        public Invalid(@org.jetbrains.annotations.NotNull()
        java.lang.String reason) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getReason() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/license/JwtResult$Valid;", "Lcom/jarvis/assistant/license/JwtResult;", "claims", "Lcom/jarvis/assistant/license/JwtClaims;", "<init>", "(Lcom/jarvis/assistant/license/JwtClaims;)V", "getClaims", "()Lcom/jarvis/assistant/license/JwtClaims;", "app_debug"})
    public static final class Valid extends com.jarvis.assistant.license.JwtResult {
        @org.jetbrains.annotations.NotNull()
        private final com.jarvis.assistant.license.JwtClaims claims = null;
        
        public Valid(@org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.license.JwtClaims claims) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.license.JwtClaims getClaims() {
            return null;
        }
    }
}