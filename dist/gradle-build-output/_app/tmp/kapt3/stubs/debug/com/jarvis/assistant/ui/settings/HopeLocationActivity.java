package com.jarvis.assistant.ui.settings;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020\u001dH\u0014J\b\u0010!\u001a\u00020\u001dH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0002J\u0018\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0017H\u0002J\b\u0010\'\u001a\u00020\u001dH\u0002J*\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020\u0017H\u0002J&\u0010/\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020*2\u0006\u00100\u001a\u00020\u001b2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001d02H\u0002J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000204H\u0002J\b\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u0002042\u0006\u00109\u001a\u000204H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006:"}, d2 = {"Lcom/jarvis/assistant/ui/settings/HopeLocationActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "preferences", "Lcom/jarvis/assistant/data/preferences/AppPreferences;", "getPreferences", "()Lcom/jarvis/assistant/data/preferences/AppPreferences;", "preferences$delegate", "Lkotlin/Lazy;", "locationRepository", "Lcom/jarvis/assistant/util/LocationRepository;", "getLocationRepository", "()Lcom/jarvis/assistant/util/LocationRepository;", "locationRepository$delegate", "awarenessSwitch", "Landroidx/appcompat/widget/SwitchCompat;", "sharingSwitch", "geocodingSwitch", "weatherSharingSwitch", "diagnostics", "Landroid/widget/TextView;", "updatingSwitches", "", "locationPermissionRequest", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "refreshCurrentLocation", "renderCachedLocation", "formatDiagnostics", "location", "Lcom/jarvis/assistant/util/HopeLocation;", "isCached", "syncSwitches", "addText", "parent", "Landroid/widget/LinearLayout;", "text", "size", "", "bold", "addButton", "label", "onClick", "Lkotlin/Function0;", "resolveThemeColor", "", "attribute", "matchParentWrap", "Landroid/widget/LinearLayout$LayoutParams;", "dp", "value", "app_debug"})
public final class HopeLocationActivity extends androidx.appcompat.app.AppCompatActivity {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy preferences$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy locationRepository$delegate = null;
    private androidx.appcompat.widget.SwitchCompat awarenessSwitch;
    private androidx.appcompat.widget.SwitchCompat sharingSwitch;
    private androidx.appcompat.widget.SwitchCompat geocodingSwitch;
    private androidx.appcompat.widget.SwitchCompat weatherSharingSwitch;
    private android.widget.TextView diagnostics;
    private boolean updatingSwitches = false;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String[]> locationPermissionRequest = null;
    
    public HopeLocationActivity() {
        super();
    }
    
    private final com.jarvis.assistant.data.preferences.AppPreferences getPreferences() {
        return null;
    }
    
    private final com.jarvis.assistant.util.LocationRepository getLocationRepository() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    private final void refreshCurrentLocation() {
    }
    
    private final void renderCachedLocation() {
    }
    
    private final java.lang.String formatDiagnostics(com.jarvis.assistant.util.HopeLocation location, boolean isCached) {
        return null;
    }
    
    private final void syncSwitches() {
    }
    
    private final android.widget.TextView addText(android.widget.LinearLayout parent, java.lang.String text, float size, boolean bold) {
        return null;
    }
    
    private final void addButton(android.widget.LinearLayout parent, java.lang.String label, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    private final int resolveThemeColor(int attribute) {
        return 0;
    }
    
    private final android.widget.LinearLayout.LayoutParams matchParentWrap() {
        return null;
    }
    
    private final int dp(int value) {
        return 0;
    }
}