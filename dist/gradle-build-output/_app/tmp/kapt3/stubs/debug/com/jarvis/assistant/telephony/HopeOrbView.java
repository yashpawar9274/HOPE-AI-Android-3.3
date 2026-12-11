package com.jarvis.assistant.telephony;

/**
 * The HOPE ORB drawn natively on a Canvas (no WebView / WebGL), so it renders on every phone,
 * on the lock screen, and with any caller background behind it.
 *
 * States: ringing, listening, thinking (connecting), active, idle (on hold), disconnected.
 * Colours, pulse, ripples and spin ease smoothly from one state to the next.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 <2\u00020\u0001:\u0003:;<B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001fJ\b\u0010&\u001a\u00020$H\u0014J\u0010\u0010\'\u001a\u00020$2\u0006\u0010(\u001a\u00020)H\u0014J(\u0010*\u001a\u00020$2\u0006\u0010(\u001a\u00020)2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\tH\u0002J(\u0010.\u001a\u00020$2\u0006\u0010(\u001a\u00020)2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\tH\u0002J0\u0010/\u001a\u00020$2\u0006\u0010(\u001a\u00020)2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\t2\u0006\u00100\u001a\u000201H\u0002J(\u00102\u001a\u00020$2\u0006\u0010(\u001a\u00020)2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\tH\u0002J\u0018\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u0012H\u0002J \u00106\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00122\u0006\u00109\u001a\u00020\tH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006="}, d2 = {"Lcom/jarvis/assistant/telephony/HopeOrbView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "density", "", "fill", "Landroid/graphics/Paint;", "stroke", "matrix", "Landroid/graphics/Matrix;", "target", "Lcom/jarvis/assistant/telephony/HopeOrbView$Look;", "cPrimary", "", "cSecondary", "cGlow", "cScale", "cPulseHz", "cPulseAmp", "cSpin", "cRipple", "cRippleHz", "time", "lastFrame", "", "stateName", "", "particles", "", "Lcom/jarvis/assistant/telephony/HopeOrbView$Particle;", "setState", "", "name", "onAttachedToWindow", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawGlow", "cx", "cy", "r", "drawRipples", "drawParticles", "front", "", "drawSphere", "withAlpha", "color", "alpha", "mixColor", "from", "to", "amount", "Look", "Particle", "Companion", "app_debug"})
public final class HopeOrbView extends android.view.View {
    private final float density = 0.0F;
    @org.jetbrains.annotations.NotNull()
    private final android.graphics.Paint fill = null;
    @org.jetbrains.annotations.NotNull()
    private final android.graphics.Paint stroke = null;
    @org.jetbrains.annotations.NotNull()
    private final android.graphics.Matrix matrix = null;
    @org.jetbrains.annotations.NotNull()
    private com.jarvis.assistant.telephony.HopeOrbView.Look target;
    private int cPrimary;
    private int cSecondary;
    private float cGlow;
    private float cScale;
    private float cPulseHz;
    private float cPulseAmp;
    private float cSpin;
    private float cRipple;
    private float cRippleHz;
    private float time = 0.0F;
    private long lastFrame = 0L;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String stateName = "idle";
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jarvis.assistant.telephony.HopeOrbView.Particle> particles = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<java.lang.String, com.jarvis.assistant.telephony.HopeOrbView.Look> LOOKS = null;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.telephony.HopeOrbView.Companion Companion = null;
    
    @kotlin.jvm.JvmOverloads()
    public HopeOrbView(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super(null);
    }
    
    @kotlin.jvm.JvmOverloads()
    public HopeOrbView(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    android.util.AttributeSet attrs) {
        super(null);
    }
    
    public final void setState(@org.jetbrains.annotations.NotNull()
    java.lang.String name) {
    }
    
    @java.lang.Override()
    protected void onAttachedToWindow() {
    }
    
    @java.lang.Override()
    protected void onDraw(@org.jetbrains.annotations.NotNull()
    android.graphics.Canvas canvas) {
    }
    
    private final void drawGlow(android.graphics.Canvas canvas, float cx, float cy, float r) {
    }
    
    private final void drawRipples(android.graphics.Canvas canvas, float cx, float cy, float r) {
    }
    
    private final void drawParticles(android.graphics.Canvas canvas, float cx, float cy, float r, boolean front) {
    }
    
    private final void drawSphere(android.graphics.Canvas canvas, float cx, float cy, float r) {
    }
    
    private final int withAlpha(int color, int alpha) {
        return 0;
    }
    
    private final int mixColor(int from, int to, float amount) {
        return 0;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/jarvis/assistant/telephony/HopeOrbView$Companion;", "", "<init>", "()V", "LOOKS", "", "", "Lcom/jarvis/assistant/telephony/HopeOrbView$Look;", "getLOOKS", "()Ljava/util/Map;", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.jarvis.assistant.telephony.HopeOrbView.Look> getLOOKS() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u00a2\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013\u00a8\u0006\u001a"}, d2 = {"Lcom/jarvis/assistant/telephony/HopeOrbView$Look;", "", "primary", "", "secondary", "glow", "", "scale", "pulseHz", "pulseAmp", "spin", "ripple", "rippleHz", "<init>", "(IIFFFFFFF)V", "getPrimary", "()I", "getSecondary", "getGlow", "()F", "getScale", "getPulseHz", "getPulseAmp", "getSpin", "getRipple", "getRippleHz", "app_debug"})
    static final class Look {
        private final int primary = 0;
        private final int secondary = 0;
        private final float glow = 0.0F;
        private final float scale = 0.0F;
        private final float pulseHz = 0.0F;
        private final float pulseAmp = 0.0F;
        private final float spin = 0.0F;
        private final float ripple = 0.0F;
        private final float rippleHz = 0.0F;
        
        public Look(int primary, int secondary, float glow, float scale, float pulseHz, float pulseAmp, float spin, float ripple, float rippleHz) {
            super();
        }
        
        public final int getPrimary() {
            return 0;
        }
        
        public final int getSecondary() {
            return 0;
        }
        
        public final float getGlow() {
            return 0.0F;
        }
        
        public final float getScale() {
            return 0.0F;
        }
        
        public final float getPulseHz() {
            return 0.0F;
        }
        
        public final float getPulseAmp() {
            return 0.0F;
        }
        
        public final float getSpin() {
            return 0.0F;
        }
        
        public final float getRipple() {
            return 0.0F;
        }
        
        public final float getRippleHz() {
            return 0.0F;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r\u00a8\u0006\u0014"}, d2 = {"Lcom/jarvis/assistant/telephony/HopeOrbView$Particle;", "", "radius", "", "speed", "phase", "tilt", "flatten", "size", "mix", "<init>", "(FFFFFFF)V", "getRadius", "()F", "getSpeed", "getPhase", "getTilt", "getFlatten", "getSize", "getMix", "app_debug"})
    static final class Particle {
        private final float radius = 0.0F;
        private final float speed = 0.0F;
        private final float phase = 0.0F;
        private final float tilt = 0.0F;
        private final float flatten = 0.0F;
        private final float size = 0.0F;
        private final float mix = 0.0F;
        
        public Particle(float radius, float speed, float phase, float tilt, float flatten, float size, float mix) {
            super();
        }
        
        public final float getRadius() {
            return 0.0F;
        }
        
        public final float getSpeed() {
            return 0.0F;
        }
        
        public final float getPhase() {
            return 0.0F;
        }
        
        public final float getTilt() {
            return 0.0F;
        }
        
        public final float getFlatten() {
            return 0.0F;
        }
        
        public final float getSize() {
            return 0.0F;
        }
        
        public final float getMix() {
            return 0.0F;
        }
    }
}