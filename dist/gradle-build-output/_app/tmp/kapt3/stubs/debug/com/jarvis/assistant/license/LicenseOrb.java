package com.jarvis.assistant.license;

/**
 * The same HOPE ORB the main screen shows (assets/orb.html), set up exactly like HomeFragment does:
 * transparent hardware-layer WebView, file access on, loaded as orb.html?embedded=1.
 * States: idle, listening, thinking, speaking.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0007J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u000bJ\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/jarvis/assistant/license/LicenseOrb;", "", "webView", "Landroid/webkit/WebView;", "<init>", "(Landroid/webkit/WebView;)V", "pageLoaded", "", "pendingState", "", "start", "", "setState", "state", "resume", "pause", "destroy", "run", "script", "app_debug"})
public final class LicenseOrb {
    @org.jetbrains.annotations.NotNull()
    private final android.webkit.WebView webView = null;
    private boolean pageLoaded = false;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String pendingState = "idle";
    
    public LicenseOrb(@org.jetbrains.annotations.NotNull()
    android.webkit.WebView webView) {
        super();
    }
    
    @android.annotation.SuppressLint(value = {"SetJavaScriptEnabled"})
    public final void start() {
    }
    
    public final void setState(@org.jetbrains.annotations.NotNull()
    java.lang.String state) {
    }
    
    public final void resume() {
    }
    
    public final void pause() {
    }
    
    public final void destroy() {
    }
    
    private final void run(java.lang.String script) {
    }
}