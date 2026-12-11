package com.jarvis.assistant.license;

/**
 * Small strict JSON parser (objects, arrays, strings, numbers, booleans, null) used for the licence
 * API responses, the public-key JWK set and JWT headers/payloads. It has no Android dependencies, so
 * it is unit-tested on the JVM. Objects become Map<String, Any?>, arrays List<Any?>, integers Long,
 * other numbers Double.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b\u00c0\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/license/MiniJson;", "", "<init>", "()V", "MAX_DEPTH", "", "parse", "text", "", "parseObject", "", "Parser", "app_debug"})
public final class MiniJson {
    private static final int MAX_DEPTH = 24;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.license.MiniJson INSTANCE = null;
    
    private MiniJson() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object parse(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return null;
    }
    
    @kotlin.Suppress(names = {"UNCHECKED_CAST"})
    @org.jetbrains.annotations.Nullable()
    public final java.util.Map<java.lang.String, java.lang.Object> parseObject(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u0007J\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0002J\u001e\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00122\u0006\u0010\r\u001a\u00020\u0007H\u0002J\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00142\u0006\u0010\r\u001a\u00020\u0007H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0001H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/jarvis/assistant/license/MiniJson$Parser;", "", "s", "", "<init>", "(Ljava/lang/String;)V", "i", "", "atEnd", "", "skipWhitespace", "", "readValue", "depth", "literal", "word", "value", "readObject", "", "readArray", "", "readString", "readNumber", "peek", "", "app_debug"})
    static final class Parser {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String s = null;
        private int i = 0;
        
        public Parser(@org.jetbrains.annotations.NotNull()
        java.lang.String s) {
            super();
        }
        
        public final boolean atEnd() {
            return false;
        }
        
        public final void skipWhitespace() {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Object readValue(int depth) {
            return null;
        }
        
        private final java.lang.Object literal(java.lang.String word, java.lang.Object value) {
            return null;
        }
        
        private final java.util.Map<java.lang.String, java.lang.Object> readObject(int depth) {
            return null;
        }
        
        private final java.util.List<java.lang.Object> readArray(int depth) {
            return null;
        }
        
        private final java.lang.String readString() {
            return null;
        }
        
        private final java.lang.Object readNumber() {
            return null;
        }
        
        private final char peek() {
            return '\u0000';
        }
    }
}