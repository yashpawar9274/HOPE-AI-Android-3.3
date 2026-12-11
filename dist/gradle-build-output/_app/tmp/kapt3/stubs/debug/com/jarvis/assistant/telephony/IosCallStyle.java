package com.jarvis.assistant.telephony;

/**
 * iPhone-style design tokens and small view factories shared by the HOPE Phone screens
 * (dialer, contacts, recents, incoming / outgoing / active call).
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002,-B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0005J&\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0005J&\u0010%\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\'2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)J\u000e\u0010*\u001a\u00020\'2\u0006\u0010+\u001a\u00020\'R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007\u00a8\u0006."}, d2 = {"Lcom/jarvis/assistant/telephony/IosCallStyle;", "", "<init>", "()V", "GREEN", "", "getGREEN", "()I", "RED", "getRED", "BLUE", "getBLUE", "ORANGE", "getORANGE", "dp", "context", "Landroid/content/Context;", "value", "roundRect", "Landroid/graphics/drawable/GradientDrawable;", "color", "radiusPx", "", "circle", "rippleCircle", "Landroid/graphics/drawable/RippleDrawable;", "icon", "Landroid/widget/ImageView;", "resId", "tint", "sizeDp", "bold", "Landroid/widget/TextView;", "view", "spacer", "Landroid/view/View;", "heightDp", "avatar", "name", "", "dark", "", "lettersFor", "digit", "Palette", "RoundAction", "app_debug"})
public final class IosCallStyle {
    private static final int GREEN = 0;
    private static final int RED = 0;
    private static final int BLUE = 0;
    private static final int ORANGE = 0;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.telephony.IosCallStyle INSTANCE = null;
    
    private IosCallStyle() {
        super();
    }
    
    public final int getGREEN() {
        return 0;
    }
    
    public final int getRED() {
        return 0;
    }
    
    public final int getBLUE() {
        return 0;
    }
    
    public final int getORANGE() {
        return 0;
    }
    
    public final int dp(@org.jetbrains.annotations.NotNull()
    android.content.Context context, int value) {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.graphics.drawable.GradientDrawable roundRect(int color, float radiusPx) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.graphics.drawable.GradientDrawable circle(int color) {
        return null;
    }
    
    /**
     * Circle with a press ripple.
     */
    @org.jetbrains.annotations.NotNull()
    public final android.graphics.drawable.RippleDrawable rippleCircle(int color) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.widget.ImageView icon(@org.jetbrains.annotations.NotNull()
    android.content.Context context, int resId, int tint, int sizeDp) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.widget.TextView bold(@org.jetbrains.annotations.NotNull()
    android.widget.TextView view) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.view.View spacer(@org.jetbrains.annotations.NotNull()
    android.content.Context context, int heightDp) {
        return null;
    }
    
    /**
     * Soft initial-letter avatar like the iPhone contact placeholder.
     */
    @org.jetbrains.annotations.NotNull()
    public final android.widget.TextView avatar(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String name, int sizeDp, boolean dark) {
        return null;
    }
    
    /**
     * DTMF / dialpad letters under each digit, exactly as on iOS.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String lettersFor(@org.jetbrains.annotations.NotNull()
    java.lang.String digit) {
        return null;
    }
    
    /**
     * Colour set for list screens (dialer, contacts, recents).
     */
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0011\u0010\u0016\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR\u0011\u0010\u0018\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000b\u00a8\u0006\u001a"}, d2 = {"Lcom/jarvis/assistant/telephony/IosCallStyle$Palette;", "", "dark", "", "<init>", "(Z)V", "getDark", "()Z", "background", "", "getBackground", "()I", "cell", "getCell", "label", "getLabel", "secondary", "getSecondary", "separator", "getSeparator", "key", "getKey", "search", "getSearch", "tabBar", "getTabBar", "app_debug"})
    public static final class Palette {
        private final boolean dark = false;
        private final int background = 0;
        private final int cell = 0;
        private final int label = 0;
        private final int secondary = 0;
        private final int separator = 0;
        private final int key = 0;
        private final int search = 0;
        private final int tabBar = 0;
        
        public Palette(boolean dark) {
            super();
        }
        
        public final boolean getDark() {
            return false;
        }
        
        public final int getBackground() {
            return 0;
        }
        
        public final int getCell() {
            return 0;
        }
        
        public final int getLabel() {
            return 0;
        }
        
        public final int getSecondary() {
            return 0;
        }
        
        public final int getSeparator() {
            return 0;
        }
        
        public final int getKey() {
            return 0;
        }
        
        public final int getSearch() {
            return 0;
        }
        
        public final int getTabBar() {
            return 0;
        }
    }
    
    /**
     * Round button with an icon and a small caption underneath, like the iPhone in-call grid.
     */
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u00a2\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0007J\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0005J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0019H\u0016R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/jarvis/assistant/telephony/IosCallStyle$RoundAction;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "iconRes", "", "caption", "", "sizeDp", "<init>", "(Landroid/content/Context;ILjava/lang/String;I)V", "disc", "Landroid/widget/FrameLayout;", "glyph", "Landroid/widget/ImageView;", "captionView", "Landroid/widget/TextView;", "activeFill", "idleFill", "setFill", "", "color", "iconTint", "setActive", "active", "", "setCaption", "text", "setIcon", "resId", "setEnabled", "enabled", "app_debug"})
    public static final class RoundAction extends android.widget.LinearLayout {
        private final int sizeDp = 0;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.FrameLayout disc = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.ImageView glyph = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView captionView = null;
        private int activeFill = android.graphics.Color.WHITE;
        private int idleFill;
        
        public RoundAction(@org.jetbrains.annotations.NotNull()
        android.content.Context context, int iconRes, @org.jetbrains.annotations.NotNull()
        java.lang.String caption, int sizeDp) {
            super(null);
        }
        
        public final void setFill(int color, int iconTint) {
        }
        
        /**
         * iPhone toggle look: white disc with dark icon when on, translucent disc when off.
         */
        public final void setActive(boolean active) {
        }
        
        public final void setCaption(@org.jetbrains.annotations.NotNull()
        java.lang.String text) {
        }
        
        public final void setIcon(int resId) {
        }
        
        @java.lang.Override()
        public void setEnabled(boolean enabled) {
        }
    }
}