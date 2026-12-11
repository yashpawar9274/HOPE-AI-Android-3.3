package com.jarvis.assistant.data.model;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u00c6\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006\""}, d2 = {"Lcom/jarvis/assistant/data/model/SetupPayload;", "", "model", "", "generationConfig", "Lcom/jarvis/assistant/data/model/GenerationConfigPayload;", "inputAudioTranscription", "Lcom/jarvis/assistant/data/model/EmptyConfig;", "outputAudioTranscription", "systemInstruction", "Lcom/jarvis/assistant/data/model/ContentPayload;", "<init>", "(Ljava/lang/String;Lcom/jarvis/assistant/data/model/GenerationConfigPayload;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/ContentPayload;)V", "getModel", "()Ljava/lang/String;", "getGenerationConfig", "()Lcom/jarvis/assistant/data/model/GenerationConfigPayload;", "getInputAudioTranscription", "()Lcom/jarvis/assistant/data/model/EmptyConfig;", "getOutputAudioTranscription", "getSystemInstruction", "()Lcom/jarvis/assistant/data/model/ContentPayload;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
public final class SetupPayload {
    @com.google.gson.annotations.SerializedName(value = "model")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String model = null;
    @com.google.gson.annotations.SerializedName(value = "generationConfig")
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.model.GenerationConfigPayload generationConfig = null;
    @com.google.gson.annotations.SerializedName(value = "inputAudioTranscription")
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.model.EmptyConfig inputAudioTranscription = null;
    @com.google.gson.annotations.SerializedName(value = "outputAudioTranscription")
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.model.EmptyConfig outputAudioTranscription = null;
    @com.google.gson.annotations.SerializedName(value = "systemInstruction")
    @org.jetbrains.annotations.Nullable()
    private final com.jarvis.assistant.data.model.ContentPayload systemInstruction = null;
    
    public SetupPayload(@org.jetbrains.annotations.NotNull()
    java.lang.String model, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.model.GenerationConfigPayload generationConfig, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.model.EmptyConfig inputAudioTranscription, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.model.EmptyConfig outputAudioTranscription, @org.jetbrains.annotations.Nullable()
    com.jarvis.assistant.data.model.ContentPayload systemInstruction) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getModel() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.data.model.GenerationConfigPayload getGenerationConfig() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.data.model.EmptyConfig getInputAudioTranscription() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.data.model.EmptyConfig getOutputAudioTranscription() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.data.model.ContentPayload getSystemInstruction() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.data.model.GenerationConfigPayload component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.data.model.EmptyConfig component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.data.model.EmptyConfig component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.data.model.ContentPayload component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.data.model.SetupPayload copy(@org.jetbrains.annotations.NotNull()
    java.lang.String model, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.model.GenerationConfigPayload generationConfig, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.model.EmptyConfig inputAudioTranscription, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.model.EmptyConfig outputAudioTranscription, @org.jetbrains.annotations.Nullable()
    com.jarvis.assistant.data.model.ContentPayload systemInstruction) {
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