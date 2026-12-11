package com.jarvis.assistant.util;

/**
 * Opens the owner's UPI app with the payee and amount filled in. The owner confirms with their UPI
 * PIN or biometric. HOPE never completes, approves or enters credentials for a payment.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/jarvis/assistant/util/UpiPaymentHelper;", "", "<init>", "()V", "TAG", "", "prepare", "Lcom/jarvis/assistant/util/UpiPaymentHelper$Result;", "context", "Landroid/content/Context;", "payeeUpiId", "payeeName", "amountRupees", "", "note", "confirmedByOwner", "", "Result", "app_debug"})
public final class UpiPaymentHelper {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "UpiPayment";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.util.UpiPaymentHelper INSTANCE = null;
    
    private UpiPaymentHelper() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.util.UpiPaymentHelper.Result prepare(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String payeeUpiId, @org.jetbrains.annotations.NotNull()
    java.lang.String payeeName, double amountRupees, @org.jetbrains.annotations.NotNull()
    java.lang.String note, boolean confirmedByOwner) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/util/UpiPaymentHelper$Result;", "", "ok", "", "message", "", "<init>", "(ZLjava/lang/String;)V", "getOk", "()Z", "getMessage", "()Ljava/lang/String;", "app_debug"})
    public static final class Result {
        private final boolean ok = false;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String message = null;
        
        public Result(boolean ok, @org.jetbrains.annotations.NotNull()
        java.lang.String message) {
            super();
        }
        
        public final boolean getOk() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getMessage() {
            return null;
        }
    }
}