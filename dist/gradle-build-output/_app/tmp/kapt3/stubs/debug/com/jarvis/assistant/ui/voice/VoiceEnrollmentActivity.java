package com.jarvis.assistant.ui.voice;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\b\u0010#\u001a\u00020 H\u0002J\b\u0010$\u001a\u00020 H\u0002J\b\u0010%\u001a\u00020 H\u0002J\b\u0010&\u001a\u00020 H\u0002J\b\u0010\'\u001a\u00020 H\u0003J\b\u0010(\u001a\u00020 H\u0002J\b\u0010)\u001a\u00020 H\u0003J\b\u0010*\u001a\u00020 H\u0002J\u001c\u0010+\u001a\u00020 2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020 0-H\u0003J\b\u0010/\u001a\u00020 H\u0002J\b\u00100\u001a\u00020 H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2 = {"Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "binding", "Lcom/jarvis/assistant/databinding/ActivityVoiceEnrollmentBinding;", "preferences", "Lcom/jarvis/assistant/data/preferences/AppPreferences;", "getPreferences", "()Lcom/jarvis/assistant/data/preferences/AppPreferences;", "preferences$delegate", "Lkotlin/Lazy;", "samplePrompts", "", "", "recordedVectors", "", "", "currentSampleIndex", "", "isRecording", "", "isTesting", "recordingJob", "Lkotlinx/coroutines/Job;", "audioRecord", "Landroid/media/AudioRecord;", "recordingBuffer", "Ljava/io/ByteArrayOutputStream;", "requestAudioLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "checkPermissions", "setupUI", "updateEnrollmentStepUI", "setupListeners", "startRecordingSample", "stopRecordingSample", "startTestingVoice", "stopTestingVoice", "startAudioCapture", "onChunk", "Lkotlin/Function1;", "", "stopAudioCapture", "onDestroy", "app_debug"})
public final class VoiceEnrollmentActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.jarvis.assistant.databinding.ActivityVoiceEnrollmentBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy preferences$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> samplePrompts = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<float[]> recordedVectors = null;
    private int currentSampleIndex = 0;
    private boolean isRecording = false;
    private boolean isTesting = false;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job recordingJob;
    @org.jetbrains.annotations.Nullable()
    private android.media.AudioRecord audioRecord;
    @org.jetbrains.annotations.NotNull()
    private final java.io.ByteArrayOutputStream recordingBuffer = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> requestAudioLauncher = null;
    
    public VoiceEnrollmentActivity() {
        super();
    }
    
    private final com.jarvis.assistant.data.preferences.AppPreferences getPreferences() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void checkPermissions() {
    }
    
    private final void setupUI() {
    }
    
    private final void updateEnrollmentStepUI() {
    }
    
    private final void setupListeners() {
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    private final void startRecordingSample() {
    }
    
    private final void stopRecordingSample() {
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    private final void startTestingVoice() {
    }
    
    private final void stopTestingVoice() {
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    private final void startAudioCapture(kotlin.jvm.functions.Function1<? super byte[], kotlin.Unit> onChunk) {
    }
    
    private final void stopAudioCapture() {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
}