package com.jarvis.assistant.ui.files;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u001aH\u0014J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001aH\u0002J\b\u0010!\u001a\u00020\u001aH\u0002J\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0012H\u0002J\b\u0010$\u001a\u00020%H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\'"}, d2 = {"Lcom/jarvis/assistant/ui/files/FileAnalysisActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "app", "Lcom/jarvis/assistant/JarvisApp;", "getApp", "()Lcom/jarvis/assistant/JarvisApp;", "app$delegate", "Lkotlin/Lazy;", "status", "Landroid/widget/TextView;", "selectedFile", "result", "chooseButton", "Landroid/widget/Button;", "analyzeButton", "selectedUri", "Landroid/net/Uri;", "analysisJob", "Lkotlinx/coroutines/Job;", "filePicker", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "createContent", "Landroid/view/View;", "launchPicker", "confirmAndAnalyze", "analyze", "uri", "createRepository", "Lcom/jarvis/assistant/ai/GeneralFileAnalysisRepository;", "Companion", "app_debug"})
public final class FileAnalysisActivity extends androidx.appcompat.app.AppCompatActivity {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_START_PICKER = "file_analysis.start_picker";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_QUESTION = "file_analysis.question";
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy app$delegate = null;
    private android.widget.TextView status;
    private android.widget.TextView selectedFile;
    private android.widget.TextView result;
    private android.widget.Button chooseButton;
    private android.widget.Button analyzeButton;
    @org.jetbrains.annotations.Nullable()
    private android.net.Uri selectedUri;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job analysisJob;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String[]> filePicker = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.ui.files.FileAnalysisActivity.Companion Companion = null;
    
    public FileAnalysisActivity() {
        super();
    }
    
    private final com.jarvis.assistant.JarvisApp getApp() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
    
    private final android.view.View createContent() {
        return null;
    }
    
    private final void launchPicker() {
    }
    
    private final void confirmAndAnalyze() {
    }
    
    private final void analyze(android.net.Uri uri) {
    }
    
    private final com.jarvis.assistant.ai.GeneralFileAnalysisRepository createRepository() {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/jarvis/assistant/ui/files/FileAnalysisActivity$Companion;", "", "<init>", "()V", "EXTRA_START_PICKER", "", "EXTRA_QUESTION", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}