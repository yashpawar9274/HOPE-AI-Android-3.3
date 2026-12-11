package com.jarvis.assistant.util;

/**
 * Rules for HOPE's "prepare a UPI payment" tool. HOPE only OPENS the payment screen with the payee
 * and amount filled in. The owner always confirms with their own UPI PIN or biometric inside the
 * payment app; HOPE never enters a PIN/OTP and never completes a payment.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005J.\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000bJ\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/jarvis/assistant/util/UpiPaymentLogic;", "", "<init>", "()V", "MAX_AMOUNT_RUPEES", "", "MAX_NOTE_CHARS", "", "upiId", "Lkotlin/text/Regex;", "isValidUpiId", "", "value", "", "formatAmount", "amount", "check", "Lcom/jarvis/assistant/util/UpiPaymentLogic$Check;", "payeeUpiId", "payeeName", "amountRupees", "note", "confirmedByOwner", "encode", "Check", "app_debug"})
public final class UpiPaymentLogic {
    public static final double MAX_AMOUNT_RUPEES = 100000.0;
    private static final int MAX_NOTE_CHARS = 60;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex upiId = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.util.UpiPaymentLogic INSTANCE = null;
    
    private UpiPaymentLogic() {
        super();
    }
    
    public final boolean isValidUpiId(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatAmount(double amount) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.util.UpiPaymentLogic.Check check(@org.jetbrains.annotations.NotNull()
    java.lang.String payeeUpiId, @org.jetbrains.annotations.NotNull()
    java.lang.String payeeName, double amountRupees, @org.jetbrains.annotations.NotNull()
    java.lang.String note, boolean confirmedByOwner) {
        return null;
    }
    
    private final java.lang.String encode(java.lang.String value) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004\u00a2\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/util/UpiPaymentLogic$Check;", "", "<init>", "()V", "Ok", "Refused", "Lcom/jarvis/assistant/util/UpiPaymentLogic$Check$Ok;", "Lcom/jarvis/assistant/util/UpiPaymentLogic$Check$Refused;", "app_debug"})
    public static abstract class Check {
        
        private Check() {
            super();
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00a8\u0006\n"}, d2 = {"Lcom/jarvis/assistant/util/UpiPaymentLogic$Check$Ok;", "Lcom/jarvis/assistant/util/UpiPaymentLogic$Check;", "uri", "", "summary", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "getSummary", "app_debug"})
        public static final class Ok extends com.jarvis.assistant.util.UpiPaymentLogic.Check {
            @org.jetbrains.annotations.NotNull()
            private final java.lang.String uri = null;
            @org.jetbrains.annotations.NotNull()
            private final java.lang.String summary = null;
            
            public Ok(@org.jetbrains.annotations.NotNull()
            java.lang.String uri, @org.jetbrains.annotations.NotNull()
            java.lang.String summary) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String getUri() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String getSummary() {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/util/UpiPaymentLogic$Check$Refused;", "Lcom/jarvis/assistant/util/UpiPaymentLogic$Check;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "app_debug"})
        public static final class Refused extends com.jarvis.assistant.util.UpiPaymentLogic.Check {
            @org.jetbrains.annotations.NotNull()
            private final java.lang.String message = null;
            
            public Refused(@org.jetbrains.annotations.NotNull()
            java.lang.String message) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String getMessage() {
                return null;
            }
        }
    }
}