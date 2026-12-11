package com.jarvis.assistant.ui.settings;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0003J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u000fH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "avatarGallery", "Landroid/webkit/WebView;", "overlaySwitch", "Landroidx/appcompat/widget/SwitchCompat;", "preferences", "Lcom/jarvis/assistant/data/preferences/AppPreferences;", "getPreferences", "()Lcom/jarvis/assistant/data/preferences/AppPreferences;", "assetLoader", "Landroidx/webkit/WebViewAssetLoader;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setupGallery", "selectInGallery", "name", "", "themeColor", "attribute", "", "onDestroy", "AvatarPickerBridge", "app_debug"})
public final class OverlayAvatarActivity extends androidx.appcompat.app.AppCompatActivity {
    private android.webkit.WebView avatarGallery;
    private androidx.appcompat.widget.SwitchCompat overlaySwitch;
    private androidx.webkit.WebViewAssetLoader assetLoader;
    
    public OverlayAvatarActivity() {
        super();
    }
    
    private final com.jarvis.assistant.data.preferences.AppPreferences getPreferences() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @android.annotation.SuppressLint(value = {"SetJavaScriptEnabled", "JavascriptInterface"})
    private final void setupGallery() {
    }
    
    private final void selectInGallery(java.lang.String name) {
    }
    
    private final java.lang.String themeColor(int attribute) {
        return null;
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007\u00a8\u0006\t"}, d2 = {"Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity$AvatarPickerBridge;", "", "<init>", "(Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;)V", "pageReady", "", "selectAvatar", "name", "", "app_debug"})
    final class AvatarPickerBridge {
        
        public AvatarPickerBridge() {
            super();
        }
        
        @android.webkit.JavascriptInterface()
        public final void pageReady() {
        }
        
        @android.webkit.JavascriptInterface()
        public final void selectAvatar(@org.jetbrains.annotations.NotNull()
        java.lang.String name) {
        }
    }
}