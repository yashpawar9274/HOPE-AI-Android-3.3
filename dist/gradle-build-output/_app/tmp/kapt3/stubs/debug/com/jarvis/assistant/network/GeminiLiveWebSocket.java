package com.jarvis.assistant.network;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u0000 G2\u00020\u0001:\u0002FGB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020\u0019J\b\u0010(\u001a\u00020&H\u0002J\u0018\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u000fH\u0002J\u0010\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020\u000fH\u0002J\u0010\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020\u0003H\u0002J\u001e\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u000205J\u000e\u00106\u001a\u00020&2\u0006\u00107\u001a\u000208J\u000e\u0010<\u001a\u00020&2\u0006\u0010=\u001a\u000208J\u0006\u0010>\u001a\u00020&J\u0018\u0010?\u001a\u00020&2\u0006\u0010@\u001a\u00020\u00032\b\b\u0002\u0010A\u001a\u00020$J\b\u0010B\u001a\u00020&H\u0002J\b\u0010C\u001a\u00020&H\u0002J\b\u0010D\u001a\u00020&H\u0002J\u0006\u0010E\u001a\u00020&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u00109\u001a\u00020:X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006H"}, d2 = {"Lcom/jarvis/assistant/network/GeminiLiveWebSocket;", "", "apiKey", "", "model", "voiceName", "systemPrompt", "listener", "Lcom/jarvis/assistant/network/GeminiLiveWebSocket$Listener;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/jarvis/assistant/network/GeminiLiveWebSocket$Listener;)V", "client", "Lokhttp3/OkHttpClient;", "activeModel", "webSocket", "Lokhttp3/WebSocket;", "isConnected", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isSetupComplete", "isManuallyStopped", "connectionAttemptActive", "connectionAttempt", "Ljava/util/concurrent/atomic/AtomicLong;", "hasUsedModelFallback", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "sessionRenewalJob", "Lkotlinx/coroutines/Job;", "reconnectJob", "promptProvider", "Lkotlin/Function0;", "getPromptProvider", "()Lkotlin/jvm/functions/Function0;", "setPromptProvider", "(Lkotlin/jvm/functions/Function0;)V", "isSessionReady", "", "connect", "", "scope", "initiateConnection", "isCurrentSocket", "attempt", "", "socket", "sendSetupMessage", "ws", "handleIncomingMessage", "jsonText", "sendToolResponse", "callId", "functionName", "result", "Lorg/json/JSONObject;", "sendAudioChunk", "pcm16k", "", "mediaChunksSent", "", "lastVideoFrameSentAt", "sendMediaChunk", "jpegBytes", "sendAudioStreamEnd", "sendClientContent", "text", "turnComplete", "startSessionRenewal", "scheduleReconnect", "stopTimers", "disconnect", "Listener", "Companion", "app_debug"})
public final class GeminiLiveWebSocket {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String apiKey = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String model = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String voiceName = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String systemPrompt = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.network.GeminiLiveWebSocket.Listener listener = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "GeminiLiveWebSocket";
    @org.jetbrains.annotations.NotNull()
    private static final okhttp3.OkHttpClient sharedClient = null;
    @org.jetbrains.annotations.NotNull()
    private final okhttp3.OkHttpClient client = null;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String activeModel;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile okhttp3.WebSocket webSocket;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicBoolean isConnected = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicBoolean isSetupComplete = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicBoolean isManuallyStopped = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicBoolean connectionAttemptActive = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicLong connectionAttempt = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicBoolean hasUsedModelFallback = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.CoroutineScope coroutineScope;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job sessionRenewalJob;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job reconnectJob;
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function0<java.lang.String> promptProvider;
    private int mediaChunksSent = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicLong lastVideoFrameSentAt = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.network.GeminiLiveWebSocket.Companion Companion = null;
    
    public GeminiLiveWebSocket(@org.jetbrains.annotations.NotNull()
    java.lang.String apiKey, @org.jetbrains.annotations.NotNull()
    java.lang.String model, @org.jetbrains.annotations.NotNull()
    java.lang.String voiceName, @org.jetbrains.annotations.NotNull()
    java.lang.String systemPrompt, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.network.GeminiLiveWebSocket.Listener listener) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final kotlin.jvm.functions.Function0<java.lang.String> getPromptProvider() {
        return null;
    }
    
    public final void setPromptProvider(@org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function0<java.lang.String> p0) {
    }
    
    public final boolean isSessionReady() {
        return false;
    }
    
    public final void connect(@org.jetbrains.annotations.NotNull()
    kotlinx.coroutines.CoroutineScope scope) {
    }
    
    private final void initiateConnection() {
    }
    
    private final boolean isCurrentSocket(long attempt, okhttp3.WebSocket socket) {
        return false;
    }
    
    private final void sendSetupMessage(okhttp3.WebSocket ws) {
    }
    
    private final void handleIncomingMessage(java.lang.String jsonText) {
    }
    
    public final void sendToolResponse(@org.jetbrains.annotations.NotNull()
    java.lang.String callId, @org.jetbrains.annotations.NotNull()
    java.lang.String functionName, @org.jetbrains.annotations.NotNull()
    org.json.JSONObject result) {
    }
    
    public final void sendAudioChunk(@org.jetbrains.annotations.NotNull()
    byte[] pcm16k) {
    }
    
    /**
     * Streams real-time screen frames to Gemini Live (BidiGenerateContent).
     */
    public final void sendMediaChunk(@org.jetbrains.annotations.NotNull()
    byte[] jpegBytes) {
    }
    
    /**
     * In Gemini Live BidiGenerateContent, streaming audio via realtimeInput handles turn-taking
     * natively via server-side neural VAD. Sending empty client_content cancels active generation.
     */
    public final void sendAudioStreamEnd() {
    }
    
    /**
     * Sends a text prompt to Gemini Live using the client_content turn protocol.
     */
    public final void sendClientContent(@org.jetbrains.annotations.NotNull()
    java.lang.String text, boolean turnComplete) {
    }
    
    private final void startSessionRenewal() {
    }
    
    private final void scheduleReconnect() {
    }
    
    private final void stopTimers() {
    }
    
    public final void disconnect() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/network/GeminiLiveWebSocket$Companion;", "", "<init>", "()V", "TAG", "", "sharedClient", "Lokhttp3/OkHttpClient;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J&\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005H&J \u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H&\u00a8\u0006\u0018\u00c0\u0006\u0003"}, d2 = {"Lcom/jarvis/assistant/network/GeminiLiveWebSocket$Listener;", "", "onConnectionStateChanged", "", "status", "", "onAudioDataReceived", "pcmData", "", "onAssistantTextReceived", "textChunk", "onUserTextReceived", "onInterrupted", "onTurnCompleted", "onError", "message", "isFatal", "", "errorCode", "onToolCall", "callId", "name", "args", "Lorg/json/JSONObject;", "app_debug"})
    public static abstract interface Listener {
        
        public abstract void onConnectionStateChanged(@org.jetbrains.annotations.NotNull()
        java.lang.String status);
        
        public abstract void onAudioDataReceived(@org.jetbrains.annotations.NotNull()
        byte[] pcmData);
        
        public abstract void onAssistantTextReceived(@org.jetbrains.annotations.NotNull()
        java.lang.String textChunk);
        
        public abstract void onUserTextReceived(@org.jetbrains.annotations.NotNull()
        java.lang.String textChunk);
        
        public abstract void onInterrupted();
        
        public abstract void onTurnCompleted();
        
        public abstract void onError(@org.jetbrains.annotations.NotNull()
        java.lang.String message, boolean isFatal, @org.jetbrains.annotations.Nullable()
        java.lang.String errorCode);
        
        public abstract void onToolCall(@org.jetbrains.annotations.NotNull()
        java.lang.String callId, @org.jetbrains.annotations.NotNull()
        java.lang.String name, @org.jetbrains.annotations.NotNull()
        org.json.JSONObject args);
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 3, xi = 48)
        public static final class DefaultImpls {
        }
    }
}