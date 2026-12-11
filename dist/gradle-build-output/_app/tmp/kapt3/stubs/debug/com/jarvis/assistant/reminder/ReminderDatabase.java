package com.jarvis.assistant.reminder;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0007"}, d2 = {"Lcom/jarvis/assistant/reminder/ReminderDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "reminderDao", "Lcom/jarvis/assistant/reminder/ReminderDao;", "Companion", "app_debug"})
@androidx.room.Database(entities = {com.jarvis.assistant.reminder.ReminderEntity.class}, version = 2, exportSchema = false)
public abstract class ReminderDatabase extends androidx.room.RoomDatabase {
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jarvis.assistant.reminder.ReminderDatabase instance;
    @org.jetbrains.annotations.NotNull()
    private static final androidx.room.migration.Migration MIGRATION_1_2 = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.reminder.ReminderDatabase.Companion Companion = null;
    
    public ReminderDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.jarvis.assistant.reminder.ReminderDao reminderDao();
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/reminder/ReminderDatabase$Companion;", "", "<init>", "()V", "instance", "Lcom/jarvis/assistant/reminder/ReminderDatabase;", "get", "context", "Landroid/content/Context;", "MIGRATION_1_2", "Landroidx/room/migration/Migration;", "Landroidx/room/migration/Migration;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.reminder.ReminderDatabase get(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return null;
        }
    }
}