package com.jarvis.assistant.util;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u0018H\u0002R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/jarvis/assistant/util/LocationRepository;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "preferences", "Landroid/content/SharedPreferences;", "cachedLocation", "Lcom/jarvis/assistant/util/HopeLocation;", "getCurrentLocation", "allowExternalGeocoding", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearCachedLocation", "", "cache", "location", "hasPermission", "permission", "", "toSnapshot", "Landroid/location/Location;", "resolveLocality", "Companion", "app_debug"})
public final class LocationRepository {
    private final android.content.Context appContext = null;
    private final android.content.SharedPreferences preferences = null;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String TAG = "LocationRepository";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String CACHE_PREFS = "hope_location_cache";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_LATITUDE = "latitude";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_LONGITUDE = "longitude";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_ACCURACY = "accuracy";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_UPDATED_AT = "updated_at";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_LOCALITY = "locality";
    @java.lang.Deprecated()
    public static final long LOCATION_TIMEOUT_MILLIS = 15000L;
    @java.lang.Deprecated()
    public static final long MAX_CACHED_FIX_AGE_MILLIS = 15000L;
    @java.lang.Deprecated()
    public static final long MAX_FIX_AGE_MILLIS = 120000L;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.util.LocationRepository.Companion Companion = null;
    
    public LocationRepository(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.util.HopeLocation cachedLocation() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCurrentLocation(boolean allowExternalGeocoding, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.util.HopeLocation> $completion) {
        return null;
    }
    
    public final void clearCachedLocation() {
    }
    
    private final void cache(com.jarvis.assistant.util.HopeLocation location) {
    }
    
    private final boolean hasPermission(java.lang.String permission) {
        return false;
    }
    
    private final com.jarvis.assistant.util.HopeLocation toSnapshot(android.location.Location location, boolean allowExternalGeocoding) {
        return null;
    }
    
    @kotlin.Suppress(names = {"DEPRECATION"})
    private final java.lang.String resolveLocality(android.location.Location location) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/jarvis/assistant/util/LocationRepository$Companion;", "", "<init>", "()V", "TAG", "", "CACHE_PREFS", "KEY_LATITUDE", "KEY_LONGITUDE", "KEY_ACCURACY", "KEY_UPDATED_AT", "KEY_LOCALITY", "LOCATION_TIMEOUT_MILLIS", "", "MAX_CACHED_FIX_AGE_MILLIS", "MAX_FIX_AGE_MILLIS", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}