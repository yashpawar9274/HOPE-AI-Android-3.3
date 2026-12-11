package com.jarvis.assistant.audio;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u0013\u001a\u00020\u0011J\b\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\rH\u0002J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u0019H\u0002R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2 = {"Lcom/jarvis/assistant/audio/SpeakerProfileStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "preferences", "Landroid/content/SharedPreferences;", "keyAlias", "", "associatedData", "", "read", "Lcom/jarvis/assistant/audio/SpeakerProfileData;", "write", "", "data", "deleteAll", "key", "Ljavax/crypto/SecretKey;", "cipher", "Ljavax/crypto/Cipher;", "mode", "", "iv", "encode", "decode", "json", "validate", "isSafeLabel", "", "value", "maxLength", "Companion", "app_debug"})
public final class SpeakerProfileStore {
    private final android.content.Context appContext = null;
    private final android.content.SharedPreferences preferences = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String keyAlias = null;
    @org.jetbrains.annotations.NotNull()
    private final byte[] associatedData = null;
    public static final int MIN_SAMPLES = 3;
    public static final int MAX_SAMPLES = 3;
    public static final int MAX_PROFILES = 12;
    private static final int MIN_VECTOR_SIZE = 64;
    private static final int MAX_VECTOR_SIZE = 512;
    private static final int IV_LENGTH = 12;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFERENCES_NAME = "hope_speaker_profiles";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_DATA = "encrypted_profiles_v1";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.audio.SpeakerProfileStore.Companion Companion = null;
    
    public SpeakerProfileStore(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.NotNull()
    public final synchronized com.jarvis.assistant.audio.SpeakerProfileData read() {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void write(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.audio.SpeakerProfileData data) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void deleteAll() {
    }
    
    private final javax.crypto.SecretKey key() {
        return null;
    }
    
    private final javax.crypto.Cipher cipher(int mode, javax.crypto.SecretKey key, byte[] iv) {
        return null;
    }
    
    private final java.lang.String encode(com.jarvis.assistant.audio.SpeakerProfileData data) {
        return null;
    }
    
    private final com.jarvis.assistant.audio.SpeakerProfileData decode(java.lang.String json) {
        return null;
    }
    
    private final void validate(com.jarvis.assistant.audio.SpeakerProfileData data) {
    }
    
    private final boolean isSafeLabel(java.lang.String value, int maxLength) {
        return false;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/jarvis/assistant/audio/SpeakerProfileStore$Companion;", "", "<init>", "()V", "MIN_SAMPLES", "", "MAX_SAMPLES", "MAX_PROFILES", "MIN_VECTOR_SIZE", "MAX_VECTOR_SIZE", "IV_LENGTH", "PREFERENCES_NAME", "", "KEY_DATA", "newProfileId", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String newProfileId() {
            return null;
        }
    }
}