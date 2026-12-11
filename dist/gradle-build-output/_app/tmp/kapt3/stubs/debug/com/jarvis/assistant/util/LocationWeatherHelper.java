package com.jarvis.assistant.util;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0087@\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0083@\u00a2\u0006\u0002\u0010\fJ \u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\"\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/jarvis/assistant/util/LocationWeatherHelper;", "", "<init>", "()V", "TAG", "", "httpClient", "Lokhttp3/OkHttpClient;", "fetchWeather", "Lcom/jarvis/assistant/util/WeatherData;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBestLocation", "Landroid/location/Location;", "resolveCityName", "lat", "", "lon", "fetchOpenMeteoWeather", "cityName", "getWeatherCondition", "Lkotlin/Pair;", "", "code", "app_debug"})
public final class LocationWeatherHelper {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "LocationWeatherHelper";
    @org.jetbrains.annotations.NotNull()
    private static final okhttp3.OkHttpClient httpClient = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.util.LocationWeatherHelper INSTANCE = null;
    
    private LocationWeatherHelper() {
        super();
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object fetchWeather(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.util.WeatherData> $completion) {
        return null;
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    private final java.lang.Object getBestLocation(android.content.Context context, kotlin.coroutines.Continuation<? super android.location.Location> $completion) {
        return null;
    }
    
    private final java.lang.String resolveCityName(android.content.Context context, double lat, double lon) {
        return null;
    }
    
    private final com.jarvis.assistant.util.WeatherData fetchOpenMeteoWeather(double lat, double lon, java.lang.String cityName) {
        return null;
    }
    
    private final kotlin.Pair<java.lang.String, java.lang.Integer> getWeatherCondition(int code) {
        return null;
    }
}