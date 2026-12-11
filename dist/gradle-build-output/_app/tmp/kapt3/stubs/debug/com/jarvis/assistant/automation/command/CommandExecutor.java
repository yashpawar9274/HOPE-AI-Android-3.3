package com.jarvis.assistant.automation.command;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/jarvis/assistant/automation/command/CommandExecutor;", "", "phoneManager", "Lcom/jarvis/assistant/automation/phone/PhoneControlManager;", "youtubeManager", "Lcom/jarvis/assistant/automation/youtube/YouTubeAutomationManager;", "whatsappAssistant", "Lcom/jarvis/assistant/automation/whatsapp/WhatsAppAssistant;", "memoryManager", "Lcom/jarvis/assistant/data/memory/MemoryManager;", "<init>", "(Lcom/jarvis/assistant/automation/phone/PhoneControlManager;Lcom/jarvis/assistant/automation/youtube/YouTubeAutomationManager;Lcom/jarvis/assistant/automation/whatsapp/WhatsAppAssistant;Lcom/jarvis/assistant/data/memory/MemoryManager;)V", "execute", "", "command", "Lcom/jarvis/assistant/automation/command/JarvisCommand;", "(Lcom/jarvis/assistant/automation/command/JarvisCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
public final class CommandExecutor {
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.automation.phone.PhoneControlManager phoneManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.automation.youtube.YouTubeAutomationManager youtubeManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.automation.whatsapp.WhatsAppAssistant whatsappAssistant = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.memory.MemoryManager memoryManager = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "CommandExecutor";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.automation.command.CommandExecutor.Companion Companion = null;
    
    public CommandExecutor(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.phone.PhoneControlManager phoneManager, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.youtube.YouTubeAutomationManager youtubeManager, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.whatsapp.WhatsAppAssistant whatsappAssistant, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.memory.MemoryManager memoryManager) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object execute(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.command.JarvisCommand command, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/jarvis/assistant/automation/command/CommandExecutor$Companion;", "", "<init>", "()V", "TAG", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}