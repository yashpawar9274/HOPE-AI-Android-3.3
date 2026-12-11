package com.jarvis.assistant.task;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class TaskDatabase_Impl extends TaskDatabase {
  private volatile TaskDao _taskDao;

  @Override
  @NonNull
  protected RoomOpenDelegate createOpenDelegate() {
    final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(1, "9426b2fb7a6cd33251f150c782d60a3e", "0c6377b0cb2580496bf8fd43fe8f216d") {
      @Override
      public void createAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `hope_tasks` (`id` TEXT NOT NULL, `ownerUid` TEXT NOT NULL, `title` TEXT NOT NULL, `description` TEXT NOT NULL, `category` TEXT NOT NULL, `priority` TEXT NOT NULL, `startAtMillis` INTEGER, `deadlineAtMillis` INTEGER, `estimatedDurationMinutes` INTEGER, `actualDurationMinutes` INTEGER NOT NULL, `status` TEXT NOT NULL, `progressPercent` INTEGER NOT NULL, `recurrence` TEXT NOT NULL, `timeZoneId` TEXT NOT NULL, `reminderAtMillis` INTEGER, `notes` TEXT NOT NULL, `importance` INTEGER NOT NULL, `parentTaskId` TEXT, `createdAtMillis` INTEGER NOT NULL, `updatedAtMillis` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`parentTaskId`) REFERENCES `hope_tasks`(`id`) ON UPDATE NO ACTION ON DELETE RESTRICT )");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_hope_tasks_ownerUid` ON `hope_tasks` (`ownerUid`)");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_hope_tasks_status` ON `hope_tasks` (`status`)");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_hope_tasks_deadlineAtMillis` ON `hope_tasks` (`deadlineAtMillis`)");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_hope_tasks_parentTaskId` ON `hope_tasks` (`parentTaskId`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `hope_task_dependencies` (`ownerUid` TEXT NOT NULL, `taskId` TEXT NOT NULL, `dependsOnTaskId` TEXT NOT NULL, PRIMARY KEY(`ownerUid`, `taskId`, `dependsOnTaskId`), FOREIGN KEY(`taskId`) REFERENCES `hope_tasks`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`dependsOnTaskId`) REFERENCES `hope_tasks`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_hope_task_dependencies_taskId` ON `hope_task_dependencies` (`taskId`)");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_hope_task_dependencies_dependsOnTaskId` ON `hope_task_dependencies` (`dependsOnTaskId`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9426b2fb7a6cd33251f150c782d60a3e')");
      }

      @Override
      public void dropAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `hope_tasks`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `hope_task_dependencies`");
      }

      @Override
      public void onCreate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      public void onOpen(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(connection);
      }

      @Override
      public void onPreMigrate(@NonNull final SQLiteConnection connection) {
        DBUtil.dropFtsSyncTriggers(connection);
      }

      @Override
      public void onPostMigrate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      @NonNull
      public RoomOpenDelegate.ValidationResult onValidateSchema(
          @NonNull final SQLiteConnection connection) {
        final Map<String, TableInfo.Column> _columnsHopeTasks = new HashMap<String, TableInfo.Column>(20);
        _columnsHopeTasks.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("ownerUid", new TableInfo.Column("ownerUid", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("priority", new TableInfo.Column("priority", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("startAtMillis", new TableInfo.Column("startAtMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("deadlineAtMillis", new TableInfo.Column("deadlineAtMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("estimatedDurationMinutes", new TableInfo.Column("estimatedDurationMinutes", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("actualDurationMinutes", new TableInfo.Column("actualDurationMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("progressPercent", new TableInfo.Column("progressPercent", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("recurrence", new TableInfo.Column("recurrence", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("timeZoneId", new TableInfo.Column("timeZoneId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("reminderAtMillis", new TableInfo.Column("reminderAtMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("importance", new TableInfo.Column("importance", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("parentTaskId", new TableInfo.Column("parentTaskId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("createdAtMillis", new TableInfo.Column("createdAtMillis", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTasks.put("updatedAtMillis", new TableInfo.Column("updatedAtMillis", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysHopeTasks = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysHopeTasks.add(new TableInfo.ForeignKey("hope_tasks", "RESTRICT", "NO ACTION", Arrays.asList("parentTaskId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesHopeTasks = new HashSet<TableInfo.Index>(4);
        _indicesHopeTasks.add(new TableInfo.Index("index_hope_tasks_ownerUid", false, Arrays.asList("ownerUid"), Arrays.asList("ASC")));
        _indicesHopeTasks.add(new TableInfo.Index("index_hope_tasks_status", false, Arrays.asList("status"), Arrays.asList("ASC")));
        _indicesHopeTasks.add(new TableInfo.Index("index_hope_tasks_deadlineAtMillis", false, Arrays.asList("deadlineAtMillis"), Arrays.asList("ASC")));
        _indicesHopeTasks.add(new TableInfo.Index("index_hope_tasks_parentTaskId", false, Arrays.asList("parentTaskId"), Arrays.asList("ASC")));
        final TableInfo _infoHopeTasks = new TableInfo("hope_tasks", _columnsHopeTasks, _foreignKeysHopeTasks, _indicesHopeTasks);
        final TableInfo _existingHopeTasks = TableInfo.read(connection, "hope_tasks");
        if (!_infoHopeTasks.equals(_existingHopeTasks)) {
          return new RoomOpenDelegate.ValidationResult(false, "hope_tasks(com.jarvis.assistant.task.TaskEntity).\n"
                  + " Expected:\n" + _infoHopeTasks + "\n"
                  + " Found:\n" + _existingHopeTasks);
        }
        final Map<String, TableInfo.Column> _columnsHopeTaskDependencies = new HashMap<String, TableInfo.Column>(3);
        _columnsHopeTaskDependencies.put("ownerUid", new TableInfo.Column("ownerUid", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTaskDependencies.put("taskId", new TableInfo.Column("taskId", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHopeTaskDependencies.put("dependsOnTaskId", new TableInfo.Column("dependsOnTaskId", "TEXT", true, 3, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysHopeTaskDependencies = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysHopeTaskDependencies.add(new TableInfo.ForeignKey("hope_tasks", "CASCADE", "NO ACTION", Arrays.asList("taskId"), Arrays.asList("id")));
        _foreignKeysHopeTaskDependencies.add(new TableInfo.ForeignKey("hope_tasks", "CASCADE", "NO ACTION", Arrays.asList("dependsOnTaskId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesHopeTaskDependencies = new HashSet<TableInfo.Index>(2);
        _indicesHopeTaskDependencies.add(new TableInfo.Index("index_hope_task_dependencies_taskId", false, Arrays.asList("taskId"), Arrays.asList("ASC")));
        _indicesHopeTaskDependencies.add(new TableInfo.Index("index_hope_task_dependencies_dependsOnTaskId", false, Arrays.asList("dependsOnTaskId"), Arrays.asList("ASC")));
        final TableInfo _infoHopeTaskDependencies = new TableInfo("hope_task_dependencies", _columnsHopeTaskDependencies, _foreignKeysHopeTaskDependencies, _indicesHopeTaskDependencies);
        final TableInfo _existingHopeTaskDependencies = TableInfo.read(connection, "hope_task_dependencies");
        if (!_infoHopeTaskDependencies.equals(_existingHopeTaskDependencies)) {
          return new RoomOpenDelegate.ValidationResult(false, "hope_task_dependencies(com.jarvis.assistant.task.TaskDependencyEntity).\n"
                  + " Expected:\n" + _infoHopeTaskDependencies + "\n"
                  + " Found:\n" + _existingHopeTaskDependencies);
        }
        return new RoomOpenDelegate.ValidationResult(true, null);
      }
    };
    return _openDelegate;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final Map<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final Map<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "hope_tasks", "hope_task_dependencies");
  }

  @Override
  public void clearAllTables() {
    super.performClear(true, "hope_tasks", "hope_task_dependencies");
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(TaskDao.class, TaskDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final Set<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public TaskDao taskDao() {
    if (_taskDao != null) {
      return _taskDao;
    } else {
      synchronized(this) {
        if(_taskDao == null) {
          _taskDao = new TaskDao_Impl(this);
        }
        return _taskDao;
      }
    }
  }
}
