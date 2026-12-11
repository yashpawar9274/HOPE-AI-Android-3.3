package com.jarvis.assistant.telephony;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/jarvis/assistant/telephony/HopeInCallService;", "Landroid/telecom/InCallService;", "<init>", "()V", "callbacks", "", "Landroid/telecom/Call;", "Landroid/telecom/Call$Callback;", "openedCallScreens", "", "", "onCreate", "", "onCallAdded", "call", "onCallRemoved", "openCallScreenIfReady", "onCallAudioStateChanged", "audioState", "Landroid/telecom/CallAudioState;", "onDestroy", "Companion", "app_debug"})
public final class HopeInCallService extends android.telecom.InCallService {
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<android.telecom.Call, android.telecom.Call.Callback> callbacks = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Set<java.lang.String> openedCallScreens = null;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String TAG = "HopeInCallService";
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.telephony.HopeInCallService.Companion Companion = null;
    
    public HopeInCallService() {
        super();
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    @java.lang.Override()
    public void onCallAdded(@org.jetbrains.annotations.NotNull()
    android.telecom.Call call) {
    }
    
    @java.lang.Override()
    public void onCallRemoved(@org.jetbrains.annotations.NotNull()
    android.telecom.Call call) {
    }
    
    private final void openCallScreenIfReady(android.telecom.Call call) {
    }
    
    @java.lang.Override()
    public void onCallAudioStateChanged(@org.jetbrains.annotations.NotNull()
    android.telecom.CallAudioState audioState) {
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/jarvis/assistant/telephony/HopeInCallService$Companion;", "", "<init>", "()V", "TAG", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}