package com.jarvis.assistant.data.memory;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0003\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\tH\u00c6\u0003J\t\u0010 \u001a\u00020\u000bH\u00c6\u0003J\t\u0010!\u001a\u00020\tH\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\'\u001a\u00020(H\u00d6\u0001J\t\u0010)\u001a\u00020\tH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011\u00a8\u0006*"}, d2 = {"Lcom/jarvis/assistant/data/memory/CognitiveMemoryRecord;", "", "entityId", "", "layer", "Lcom/jarvis/assistant/data/memory/MemoryLayer;", "importance", "Lcom/jarvis/assistant/data/memory/MemoryImportance;", "text", "", "confidence", "", "source", "timestamp", "<init>", "(JLcom/jarvis/assistant/data/memory/MemoryLayer;Lcom/jarvis/assistant/data/memory/MemoryImportance;Ljava/lang/String;FLjava/lang/String;J)V", "getEntityId", "()J", "getLayer", "()Lcom/jarvis/assistant/data/memory/MemoryLayer;", "getImportance", "()Lcom/jarvis/assistant/data/memory/MemoryImportance;", "getText", "()Ljava/lang/String;", "getConfidence", "()F", "getSource", "getTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
public final class CognitiveMemoryRecord {
    private final long entityId = 0L;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.memory.MemoryLayer layer = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.memory.MemoryImportance importance = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String text = null;
    private final float confidence = 0.0F;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String source = null;
    private final long timestamp = 0L;
    
    public CognitiveMemoryRecord(long entityId, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.memory.MemoryLayer layer, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.memory.MemoryImportance importance, @org.jetbrains.annotations.NotNull()
    java.lang.String text, float confidence, @org.jetbrains.annotations.NotNull()
    java.lang.String source, long timestamp) {
        super();
    }
    
    public final long getEntityId() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.data.memory.MemoryLayer getLayer() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.data.memory.MemoryImportance getImportance() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getText() {
        return null;
    }
    
    public final float getConfidence() {
        return 0.0F;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getSource() {
        return null;
    }
    
    public final long getTimestamp() {
        return 0L;
    }
    
    public final long component1() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.data.memory.MemoryLayer component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.data.memory.MemoryImportance component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    public final float component5() {
        return 0.0F;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    public final long component7() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.data.memory.CognitiveMemoryRecord copy(long entityId, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.memory.MemoryLayer layer, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.memory.MemoryImportance importance, @org.jetbrains.annotations.NotNull()
    java.lang.String text, float confidence, @org.jetbrains.annotations.NotNull()
    java.lang.String source, long timestamp) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}