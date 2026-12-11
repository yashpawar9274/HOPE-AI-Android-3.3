package com.jarvis.assistant.ui.settings;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u0000 \'2\u00020\u0001:\u0001\'B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0012H\u0002J\b\u0010\u001c\u001a\u00020\u0012H\u0002J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020\u0012H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2 = {"Lcom/jarvis/assistant/ui/settings/GemmaModelActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "binding", "Lcom/jarvis/assistant/databinding/ActivityGemmaModelBinding;", "app", "Lcom/jarvis/assistant/JarvisApp;", "getApp", "()Lcom/jarvis/assistant/JarvisApp;", "downloadJobRunning", "", "importingModel", "modelPicker", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "loadSettings", "setupActions", "startDownload", "importModel", "uri", "Landroid/net/Uri;", "saveSettings", "observeModelState", "renderModelState", "state", "Lcom/jarvis/assistant/ai/GemmaModelState;", "formatMiB", "bytes", "", "errorSummary", "error", "", "onDestroy", "Companion", "app_debug"})
public final class GemmaModelActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.jarvis.assistant.databinding.ActivityGemmaModelBinding binding;
    private boolean downloadJobRunning = false;
    private boolean importingModel = false;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String[]> modelPicker = null;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String TAG = "GemmaModelActivity";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String MODEL_TERMS_URL = "https://huggingface.co/litert-community/Gemma3-1B-IT";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String MODEL_DOWNLOAD_URL = "https://huggingface.co/litert-community/Gemma3-1B-IT/resolve/d448835d84411a08f577e25f3afebe528402d73b/Gemma3-1B-IT_multi-prefill-seq_q4_ekv4096.litertlm";
    @java.lang.Deprecated()
    public static final int MAX_SYSTEM_INSTRUCTION_LENGTH = 4000;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.ui.settings.GemmaModelActivity.Companion Companion = null;
    
    public GemmaModelActivity() {
        super();
    }
    
    private final com.jarvis.assistant.JarvisApp getApp() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void loadSettings() {
    }
    
    private final void setupActions() {
    }
    
    private final void startDownload() {
    }
    
    private final void importModel(android.net.Uri uri) {
    }
    
    private final void saveSettings() {
    }
    
    private final void observeModelState() {
    }
    
    private final void renderModelState(com.jarvis.assistant.ai.GemmaModelState state) {
    }
    
    private final java.lang.String formatMiB(long bytes) {
        return null;
    }
    
    private final java.lang.String errorSummary(java.lang.Throwable error) {
        return null;
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/jarvis/assistant/ui/settings/GemmaModelActivity$Companion;", "", "<init>", "()V", "TAG", "", "MODEL_TERMS_URL", "MODEL_DOWNLOAD_URL", "MAX_SYSTEM_INSTRUCTION_LENGTH", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}