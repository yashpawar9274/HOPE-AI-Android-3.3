package com.jarvis.assistant.ai;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 72\u00020\u0001:\u000278B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\"\u001a\u00020#J\u0016\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020&H\u0086@\u00a2\u0006\u0002\u0010\'J\u0016\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*H\u0086@\u00a2\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020#2\u0006\u0010%\u001a\u00020&H\u0082@\u00a2\u0006\u0002\u0010\'J\u000e\u0010-\u001a\u00020#H\u0086@\u00a2\u0006\u0002\u0010.J\u000e\u0010/\u001a\u00020\u001fH\u0086@\u00a2\u0006\u0002\u0010.J\b\u00100\u001a\u00020\u0019H\u0002J\u0010\u00101\u001a\u0002022\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u00103\u001a\u00020&2\u0006\u00104\u001a\u00020\u000bH\u0002J\u0010\u00105\u001a\u00020#2\u0006\u00106\u001a\u00020&H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f8F\u00a2\u0006\u0006\u001a\u0004\b \u0010!\u00a8\u00069"}, d2 = {"Lcom/jarvis/assistant/ai/GemmaModelManager;", "", "context", "Landroid/content/Context;", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Landroid/content/Context;Lokhttp3/OkHttpClient;)V", "appContext", "kotlin.jvm.PlatformType", "directory", "Ljava/io/File;", "modelFile", "getModelFile", "()Ljava/io/File;", "partialFile", "integrityFile", "paused", "Ljava/util/concurrent/atomic/AtomicBoolean;", "downloadMutex", "Lkotlinx/coroutines/sync/Mutex;", "activeCall", "Lokhttp3/Call;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/jarvis/assistant/ai/GemmaModelState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "hasModelFiles", "", "getHasModelFiles", "()Z", "pause", "", "download", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importModel", "uri", "Landroid/net/Uri;", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadInternal", "deleteModel", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyInstalledModel", "initialState", "fetchModelMetadata", "Lcom/jarvis/assistant/ai/GemmaModelManager$VerifiedModelMetadata;", "sha256", "file", "finalizeVerifiedModel", "expectedDigest", "Companion", "VerifiedModelMetadata", "app_debug"})
public final class GemmaModelManager {
    @org.jetbrains.annotations.NotNull()
    private final okhttp3.OkHttpClient client = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String MODEL_REPOSITORY = "litert-community/Gemma3-1B-IT";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String MODEL_REVISION = "d448835d84411a08f577e25f3afebe528402d73b";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String MODEL_FILE = "Gemma3-1B-IT_multi-prefill-seq_q4_ekv4096.litertlm";
    public static final long MODEL_BYTES = 584417280L;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String MODEL_GIT_BLOB_OID = "fc3b47f8da81c0a6d4747425655ea51ea4166980";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String MODEL_SHA256 = "1325ae366d31950f137c9c357b9fa89448b176d76998180c08ceaca78bba98be";
    private static final long MODEL_SIZE_LIMIT_BYTES = 584417280L;
    private final android.content.Context appContext = null;
    @org.jetbrains.annotations.NotNull()
    private final java.io.File directory = null;
    @org.jetbrains.annotations.NotNull()
    private final java.io.File modelFile = null;
    @org.jetbrains.annotations.NotNull()
    private final java.io.File partialFile = null;
    @org.jetbrains.annotations.NotNull()
    private final java.io.File integrityFile = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicBoolean paused = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.sync.Mutex downloadMutex = null;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile okhttp3.Call activeCall;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.jarvis.assistant.ai.GemmaModelState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.ai.GemmaModelState> state = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.ai.GemmaModelManager.Companion Companion = null;
    
    public GemmaModelManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient client) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.io.File getModelFile() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.ai.GemmaModelState> getState() {
        return null;
    }
    
    public final boolean getHasModelFiles() {
        return false;
    }
    
    public final void pause() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object download(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object importModel(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.lang.Object downloadInternal(java.lang.String token, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteModel(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object verifyInstalledModel(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    private final com.jarvis.assistant.ai.GemmaModelState initialState() {
        return null;
    }
    
    private final com.jarvis.assistant.ai.GemmaModelManager.VerifiedModelMetadata fetchModelMetadata(java.lang.String token) {
        return null;
    }
    
    private final java.lang.String sha256(java.io.File file) {
        return null;
    }
    
    private final void finalizeVerifiedModel(java.lang.String expectedDigest) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/jarvis/assistant/ai/GemmaModelManager$Companion;", "", "<init>", "()V", "MODEL_REPOSITORY", "", "MODEL_REVISION", "MODEL_FILE", "MODEL_BYTES", "", "MODEL_GIT_BLOB_OID", "MODEL_SHA256", "MODEL_SIZE_LIMIT_BYTES", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2 = {"Lcom/jarvis/assistant/ai/GemmaModelManager$VerifiedModelMetadata;", "", "size", "", "sha256", "", "<init>", "(JLjava/lang/String;)V", "getSize", "()J", "getSha256", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    static final class VerifiedModelMetadata {
        private final long size = 0L;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String sha256 = null;
        
        public VerifiedModelMetadata(long size, @org.jetbrains.annotations.NotNull()
        java.lang.String sha256) {
            super();
        }
        
        public final long getSize() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getSha256() {
            return null;
        }
        
        public final long component1() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.ai.GemmaModelManager.VerifiedModelMetadata copy(long size, @org.jetbrains.annotations.NotNull()
        java.lang.String sha256) {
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
}