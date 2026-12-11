package com.jarvis.assistant.voice;

/**
 * Required companion of a voice-interaction service on some Android versions. HOPE does its own
 * speech handling (Gemini Live / Vosk), so this service just reports that it cannot transcribe and
 * is deliberately NOT registered as a system speech-recognition provider.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0018\u00010\tR\u00020\u0001H\u0014J\u0016\u0010\n\u001a\u00020\u00052\f\u0010\b\u001a\b\u0018\u00010\tR\u00020\u0001H\u0014J\u0016\u0010\u000b\u001a\u00020\u00052\f\u0010\b\u001a\b\u0018\u00010\tR\u00020\u0001H\u0014\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/voice/HopeRecognitionService;", "Landroid/speech/RecognitionService;", "<init>", "()V", "onStartListening", "", "recognizerIntent", "Landroid/content/Intent;", "listener", "Landroid/speech/RecognitionService$Callback;", "onCancel", "onStopListening", "app_debug"})
public final class HopeRecognitionService extends android.speech.RecognitionService {
    
    public HopeRecognitionService() {
        super();
    }
    
    @java.lang.Override()
    protected void onStartListening(@org.jetbrains.annotations.Nullable()
    android.content.Intent recognizerIntent, @org.jetbrains.annotations.Nullable()
    android.speech.RecognitionService.Callback listener) {
    }
    
    @java.lang.Override()
    protected void onCancel(@org.jetbrains.annotations.Nullable()
    android.speech.RecognitionService.Callback listener) {
    }
    
    @java.lang.Override()
    protected void onStopListening(@org.jetbrains.annotations.Nullable()
    android.speech.RecognitionService.Callback listener) {
    }
}