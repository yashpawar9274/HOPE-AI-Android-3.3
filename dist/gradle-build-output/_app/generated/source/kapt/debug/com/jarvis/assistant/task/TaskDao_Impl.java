package com.jarvis.assistant.task;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.EntityUpsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.Integer;
import java.lang.Long;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class TaskDao_Impl implements TaskDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<TaskDependencyEntity> __insertAdapterOfTaskDependencyEntity;

  private final EntityUpsertAdapter<TaskEntity> __upsertAdapterOfTaskEntity;

  public TaskDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfTaskDependencyEntity = new EntityInsertAdapter<TaskDependencyEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `hope_task_dependencies` (`ownerUid`,`taskId`,`dependsOnTaskId`) VALUES (?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final TaskDependencyEntity entity) {
        if (entity.getOwnerUid() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getOwnerUid());
        }
        if (entity.getTaskId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getTaskId());
        }
        if (entity.getDependsOnTaskId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getDependsOnTaskId());
        }
      }
    };
    this.__upsertAdapterOfTaskEntity = new EntityUpsertAdapter<TaskEntity>(new EntityInsertAdapter<TaskEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `hope_tasks` (`id`,`ownerUid`,`title`,`description`,`category`,`priority`,`startAtMillis`,`deadlineAtMillis`,`estimatedDurationMinutes`,`actualDurationMinutes`,`status`,`progressPercent`,`recurrence`,`timeZoneId`,`reminderAtMillis`,`notes`,`importance`,`parentTaskId`,`createdAtMillis`,`updatedAtMillis`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final TaskEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getOwnerUid() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getOwnerUid());
        }
        if (entity.getTitle() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getTitle());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getDescription());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getCategory());
        }
        if (entity.getPriority() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getPriority());
        }
        if (entity.getStartAtMillis() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getStartAtMillis());
        }
        if (entity.getDeadlineAtMillis() == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.getDeadlineAtMillis());
        }
        if (entity.getEstimatedDurationMinutes() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getEstimatedDurationMinutes());
        }
        statement.bindLong(10, entity.getActualDurationMinutes());
        if (entity.getStatus() == null) {
          statement.bindNull(11);
        } else {
          statement.bindText(11, entity.getStatus());
        }
        statement.bindLong(12, entity.getProgressPercent());
        if (entity.getRecurrence() == null) {
          statement.bindNull(13);
        } else {
          statement.bindText(13, entity.getRecurrence());
        }
        if (entity.getTimeZoneId() == null) {
          statement.bindNull(14);
        } else {
          statement.bindText(14, entity.getTimeZoneId());
        }
        if (entity.getReminderAtMillis() == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, entity.getReminderAtMillis());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(16);
        } else {
          statement.bindText(16, entity.getNotes());
        }
        statement.bindLong(17, entity.getImportance());
        if (entity.getParentTaskId() == null) {
          statement.bindNull(18);
        } else {
          statement.bindText(18, entity.getParentTaskId());
        }
        statement.bindLong(19, entity.getCreatedAtMillis());
        statement.bindLong(20, entity.getUpdatedAtMillis());
      }
    }, new EntityDeleteOrUpdateAdapter<TaskEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `hope_tasks` SET `id` = ?,`ownerUid` = ?,`title` = ?,`description` = ?,`category` = ?,`priority` = ?,`startAtMillis` = ?,`deadlineAtMillis` = ?,`estimatedDurationMinutes` = ?,`actualDurationMinutes` = ?,`status` = ?,`progressPercent` = ?,`recurrence` = ?,`timeZoneId` = ?,`reminderAtMillis` = ?,`notes` = ?,`importance` = ?,`parentTaskId` = ?,`createdAtMillis` = ?,`updatedAtMillis` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final TaskEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getOwnerUid() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getOwnerUid());
        }
        if (entity.getTitle() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getTitle());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getDescription());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getCategory());
        }
        if (entity.getPriority() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getPriority());
        }
        if (entity.getStartAtMillis() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getStartAtMillis());
        }
        if (entity.getDeadlineAtMillis() == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.getDeadlineAtMillis());
        }
        if (entity.getEstimatedDurationMinutes() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getEstimatedDurationMinutes());
        }
        statement.bindLong(10, entity.getActualDurationMinutes());
        if (entity.getStatus() == null) {
          statement.bindNull(11);
        } else {
          statement.bindText(11, entity.getStatus());
        }
        statement.bindLong(12, entity.getProgressPercent());
        if (entity.getRecurrence() == null) {
          statement.bindNull(13);
        } else {
          statement.bindText(13, entity.getRecurrence());
        }
        if (entity.getTimeZoneId() == null) {
          statement.bindNull(14);
        } else {
          statement.bindText(14, entity.getTimeZoneId());
        }
        if (entity.getReminderAtMillis() == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, entity.getReminderAtMillis());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(16);
        } else {
          statement.bindText(16, entity.getNotes());
        }
        statement.bindLong(17, entity.getImportance());
        if (entity.getParentTaskId() == null) {
          statement.bindNull(18);
        } else {
          statement.bindText(18, entity.getParentTaskId());
        }
        statement.bindLong(19, entity.getCreatedAtMillis());
        statement.bindLong(20, entity.getUpdatedAtMillis());
        if (entity.getId() == null) {
          statement.bindNull(21);
        } else {
          statement.bindText(21, entity.getId());
        }
      }
    });
  }

  @Override
  public Object insertDependencies(final List<TaskDependencyEntity> dependencies,
      final Continuation<? super Unit> $completion) {
    if (dependencies == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfTaskDependencyEntity.insert(_connection, dependencies);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object upsert(final TaskEntity task, final Continuation<? super Unit> $completion) {
    if (task == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __upsertAdapterOfTaskEntity.upsert(_connection, task);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<TaskEntity>> observeTasks(final String ownerUid) {
    final String _sql = "SELECT * FROM hope_tasks WHERE ownerUid = ? ORDER BY CASE WHEN deadlineAtMillis IS NULL THEN 1 ELSE 0 END, deadlineAtMillis, createdAtMillis DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"hope_tasks"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerUid == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerUid);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfOwnerUid = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ownerUid");
        final int _columnIndexOfTitle = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "title");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfPriority = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "priority");
        final int _columnIndexOfStartAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "startAtMillis");
        final int _columnIndexOfDeadlineAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "deadlineAtMillis");
        final int _columnIndexOfEstimatedDurationMinutes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "estimatedDurationMinutes");
        final int _columnIndexOfActualDurationMinutes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "actualDurationMinutes");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfProgressPercent = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "progressPercent");
        final int _columnIndexOfRecurrence = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recurrence");
        final int _columnIndexOfTimeZoneId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timeZoneId");
        final int _columnIndexOfReminderAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reminderAtMillis");
        final int _columnIndexOfNotes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "notes");
        final int _columnIndexOfImportance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "importance");
        final int _columnIndexOfParentTaskId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "parentTaskId");
        final int _columnIndexOfCreatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtMillis");
        final int _columnIndexOfUpdatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAtMillis");
        final List<TaskEntity> _result = new ArrayList<TaskEntity>();
        while (_stmt.step()) {
          final TaskEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpOwnerUid;
          if (_stmt.isNull(_columnIndexOfOwnerUid)) {
            _tmpOwnerUid = null;
          } else {
            _tmpOwnerUid = _stmt.getText(_columnIndexOfOwnerUid);
          }
          final String _tmpTitle;
          if (_stmt.isNull(_columnIndexOfTitle)) {
            _tmpTitle = null;
          } else {
            _tmpTitle = _stmt.getText(_columnIndexOfTitle);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final String _tmpPriority;
          if (_stmt.isNull(_columnIndexOfPriority)) {
            _tmpPriority = null;
          } else {
            _tmpPriority = _stmt.getText(_columnIndexOfPriority);
          }
          final Long _tmpStartAtMillis;
          if (_stmt.isNull(_columnIndexOfStartAtMillis)) {
            _tmpStartAtMillis = null;
          } else {
            _tmpStartAtMillis = _stmt.getLong(_columnIndexOfStartAtMillis);
          }
          final Long _tmpDeadlineAtMillis;
          if (_stmt.isNull(_columnIndexOfDeadlineAtMillis)) {
            _tmpDeadlineAtMillis = null;
          } else {
            _tmpDeadlineAtMillis = _stmt.getLong(_columnIndexOfDeadlineAtMillis);
          }
          final Integer _tmpEstimatedDurationMinutes;
          if (_stmt.isNull(_columnIndexOfEstimatedDurationMinutes)) {
            _tmpEstimatedDurationMinutes = null;
          } else {
            _tmpEstimatedDurationMinutes = (int) (_stmt.getLong(_columnIndexOfEstimatedDurationMinutes));
          }
          final int _tmpActualDurationMinutes;
          _tmpActualDurationMinutes = (int) (_stmt.getLong(_columnIndexOfActualDurationMinutes));
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final int _tmpProgressPercent;
          _tmpProgressPercent = (int) (_stmt.getLong(_columnIndexOfProgressPercent));
          final String _tmpRecurrence;
          if (_stmt.isNull(_columnIndexOfRecurrence)) {
            _tmpRecurrence = null;
          } else {
            _tmpRecurrence = _stmt.getText(_columnIndexOfRecurrence);
          }
          final String _tmpTimeZoneId;
          if (_stmt.isNull(_columnIndexOfTimeZoneId)) {
            _tmpTimeZoneId = null;
          } else {
            _tmpTimeZoneId = _stmt.getText(_columnIndexOfTimeZoneId);
          }
          final Long _tmpReminderAtMillis;
          if (_stmt.isNull(_columnIndexOfReminderAtMillis)) {
            _tmpReminderAtMillis = null;
          } else {
            _tmpReminderAtMillis = _stmt.getLong(_columnIndexOfReminderAtMillis);
          }
          final String _tmpNotes;
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null;
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes);
          }
          final int _tmpImportance;
          _tmpImportance = (int) (_stmt.getLong(_columnIndexOfImportance));
          final String _tmpParentTaskId;
          if (_stmt.isNull(_columnIndexOfParentTaskId)) {
            _tmpParentTaskId = null;
          } else {
            _tmpParentTaskId = _stmt.getText(_columnIndexOfParentTaskId);
          }
          final long _tmpCreatedAtMillis;
          _tmpCreatedAtMillis = _stmt.getLong(_columnIndexOfCreatedAtMillis);
          final long _tmpUpdatedAtMillis;
          _tmpUpdatedAtMillis = _stmt.getLong(_columnIndexOfUpdatedAtMillis);
          _item = new TaskEntity(_tmpId,_tmpOwnerUid,_tmpTitle,_tmpDescription,_tmpCategory,_tmpPriority,_tmpStartAtMillis,_tmpDeadlineAtMillis,_tmpEstimatedDurationMinutes,_tmpActualDurationMinutes,_tmpStatus,_tmpProgressPercent,_tmpRecurrence,_tmpTimeZoneId,_tmpReminderAtMillis,_tmpNotes,_tmpImportance,_tmpParentTaskId,_tmpCreatedAtMillis,_tmpUpdatedAtMillis);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getTasks(final String ownerUid,
      final Continuation<? super List<TaskEntity>> $completion) {
    final String _sql = "SELECT * FROM hope_tasks WHERE ownerUid = ? ORDER BY createdAtMillis DESC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerUid == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerUid);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfOwnerUid = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ownerUid");
        final int _columnIndexOfTitle = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "title");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfPriority = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "priority");
        final int _columnIndexOfStartAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "startAtMillis");
        final int _columnIndexOfDeadlineAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "deadlineAtMillis");
        final int _columnIndexOfEstimatedDurationMinutes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "estimatedDurationMinutes");
        final int _columnIndexOfActualDurationMinutes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "actualDurationMinutes");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfProgressPercent = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "progressPercent");
        final int _columnIndexOfRecurrence = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recurrence");
        final int _columnIndexOfTimeZoneId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timeZoneId");
        final int _columnIndexOfReminderAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reminderAtMillis");
        final int _columnIndexOfNotes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "notes");
        final int _columnIndexOfImportance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "importance");
        final int _columnIndexOfParentTaskId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "parentTaskId");
        final int _columnIndexOfCreatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtMillis");
        final int _columnIndexOfUpdatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAtMillis");
        final List<TaskEntity> _result = new ArrayList<TaskEntity>();
        while (_stmt.step()) {
          final TaskEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpOwnerUid;
          if (_stmt.isNull(_columnIndexOfOwnerUid)) {
            _tmpOwnerUid = null;
          } else {
            _tmpOwnerUid = _stmt.getText(_columnIndexOfOwnerUid);
          }
          final String _tmpTitle;
          if (_stmt.isNull(_columnIndexOfTitle)) {
            _tmpTitle = null;
          } else {
            _tmpTitle = _stmt.getText(_columnIndexOfTitle);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final String _tmpPriority;
          if (_stmt.isNull(_columnIndexOfPriority)) {
            _tmpPriority = null;
          } else {
            _tmpPriority = _stmt.getText(_columnIndexOfPriority);
          }
          final Long _tmpStartAtMillis;
          if (_stmt.isNull(_columnIndexOfStartAtMillis)) {
            _tmpStartAtMillis = null;
          } else {
            _tmpStartAtMillis = _stmt.getLong(_columnIndexOfStartAtMillis);
          }
          final Long _tmpDeadlineAtMillis;
          if (_stmt.isNull(_columnIndexOfDeadlineAtMillis)) {
            _tmpDeadlineAtMillis = null;
          } else {
            _tmpDeadlineAtMillis = _stmt.getLong(_columnIndexOfDeadlineAtMillis);
          }
          final Integer _tmpEstimatedDurationMinutes;
          if (_stmt.isNull(_columnIndexOfEstimatedDurationMinutes)) {
            _tmpEstimatedDurationMinutes = null;
          } else {
            _tmpEstimatedDurationMinutes = (int) (_stmt.getLong(_columnIndexOfEstimatedDurationMinutes));
          }
          final int _tmpActualDurationMinutes;
          _tmpActualDurationMinutes = (int) (_stmt.getLong(_columnIndexOfActualDurationMinutes));
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final int _tmpProgressPercent;
          _tmpProgressPercent = (int) (_stmt.getLong(_columnIndexOfProgressPercent));
          final String _tmpRecurrence;
          if (_stmt.isNull(_columnIndexOfRecurrence)) {
            _tmpRecurrence = null;
          } else {
            _tmpRecurrence = _stmt.getText(_columnIndexOfRecurrence);
          }
          final String _tmpTimeZoneId;
          if (_stmt.isNull(_columnIndexOfTimeZoneId)) {
            _tmpTimeZoneId = null;
          } else {
            _tmpTimeZoneId = _stmt.getText(_columnIndexOfTimeZoneId);
          }
          final Long _tmpReminderAtMillis;
          if (_stmt.isNull(_columnIndexOfReminderAtMillis)) {
            _tmpReminderAtMillis = null;
          } else {
            _tmpReminderAtMillis = _stmt.getLong(_columnIndexOfReminderAtMillis);
          }
          final String _tmpNotes;
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null;
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes);
          }
          final int _tmpImportance;
          _tmpImportance = (int) (_stmt.getLong(_columnIndexOfImportance));
          final String _tmpParentTaskId;
          if (_stmt.isNull(_columnIndexOfParentTaskId)) {
            _tmpParentTaskId = null;
          } else {
            _tmpParentTaskId = _stmt.getText(_columnIndexOfParentTaskId);
          }
          final long _tmpCreatedAtMillis;
          _tmpCreatedAtMillis = _stmt.getLong(_columnIndexOfCreatedAtMillis);
          final long _tmpUpdatedAtMillis;
          _tmpUpdatedAtMillis = _stmt.getLong(_columnIndexOfUpdatedAtMillis);
          _item = new TaskEntity(_tmpId,_tmpOwnerUid,_tmpTitle,_tmpDescription,_tmpCategory,_tmpPriority,_tmpStartAtMillis,_tmpDeadlineAtMillis,_tmpEstimatedDurationMinutes,_tmpActualDurationMinutes,_tmpStatus,_tmpProgressPercent,_tmpRecurrence,_tmpTimeZoneId,_tmpReminderAtMillis,_tmpNotes,_tmpImportance,_tmpParentTaskId,_tmpCreatedAtMillis,_tmpUpdatedAtMillis);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTask(final String ownerUid, final String taskId,
      final Continuation<? super TaskEntity> $completion) {
    final String _sql = "SELECT * FROM hope_tasks WHERE ownerUid = ? AND id = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerUid == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerUid);
        }
        _argIndex = 2;
        if (taskId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, taskId);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfOwnerUid = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ownerUid");
        final int _columnIndexOfTitle = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "title");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfPriority = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "priority");
        final int _columnIndexOfStartAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "startAtMillis");
        final int _columnIndexOfDeadlineAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "deadlineAtMillis");
        final int _columnIndexOfEstimatedDurationMinutes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "estimatedDurationMinutes");
        final int _columnIndexOfActualDurationMinutes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "actualDurationMinutes");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfProgressPercent = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "progressPercent");
        final int _columnIndexOfRecurrence = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recurrence");
        final int _columnIndexOfTimeZoneId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timeZoneId");
        final int _columnIndexOfReminderAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reminderAtMillis");
        final int _columnIndexOfNotes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "notes");
        final int _columnIndexOfImportance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "importance");
        final int _columnIndexOfParentTaskId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "parentTaskId");
        final int _columnIndexOfCreatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtMillis");
        final int _columnIndexOfUpdatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAtMillis");
        final TaskEntity _result;
        if (_stmt.step()) {
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpOwnerUid;
          if (_stmt.isNull(_columnIndexOfOwnerUid)) {
            _tmpOwnerUid = null;
          } else {
            _tmpOwnerUid = _stmt.getText(_columnIndexOfOwnerUid);
          }
          final String _tmpTitle;
          if (_stmt.isNull(_columnIndexOfTitle)) {
            _tmpTitle = null;
          } else {
            _tmpTitle = _stmt.getText(_columnIndexOfTitle);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final String _tmpPriority;
          if (_stmt.isNull(_columnIndexOfPriority)) {
            _tmpPriority = null;
          } else {
            _tmpPriority = _stmt.getText(_columnIndexOfPriority);
          }
          final Long _tmpStartAtMillis;
          if (_stmt.isNull(_columnIndexOfStartAtMillis)) {
            _tmpStartAtMillis = null;
          } else {
            _tmpStartAtMillis = _stmt.getLong(_columnIndexOfStartAtMillis);
          }
          final Long _tmpDeadlineAtMillis;
          if (_stmt.isNull(_columnIndexOfDeadlineAtMillis)) {
            _tmpDeadlineAtMillis = null;
          } else {
            _tmpDeadlineAtMillis = _stmt.getLong(_columnIndexOfDeadlineAtMillis);
          }
          final Integer _tmpEstimatedDurationMinutes;
          if (_stmt.isNull(_columnIndexOfEstimatedDurationMinutes)) {
            _tmpEstimatedDurationMinutes = null;
          } else {
            _tmpEstimatedDurationMinutes = (int) (_stmt.getLong(_columnIndexOfEstimatedDurationMinutes));
          }
          final int _tmpActualDurationMinutes;
          _tmpActualDurationMinutes = (int) (_stmt.getLong(_columnIndexOfActualDurationMinutes));
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final int _tmpProgressPercent;
          _tmpProgressPercent = (int) (_stmt.getLong(_columnIndexOfProgressPercent));
          final String _tmpRecurrence;
          if (_stmt.isNull(_columnIndexOfRecurrence)) {
            _tmpRecurrence = null;
          } else {
            _tmpRecurrence = _stmt.getText(_columnIndexOfRecurrence);
          }
          final String _tmpTimeZoneId;
          if (_stmt.isNull(_columnIndexOfTimeZoneId)) {
            _tmpTimeZoneId = null;
          } else {
            _tmpTimeZoneId = _stmt.getText(_columnIndexOfTimeZoneId);
          }
          final Long _tmpReminderAtMillis;
          if (_stmt.isNull(_columnIndexOfReminderAtMillis)) {
            _tmpReminderAtMillis = null;
          } else {
            _tmpReminderAtMillis = _stmt.getLong(_columnIndexOfReminderAtMillis);
          }
          final String _tmpNotes;
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null;
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes);
          }
          final int _tmpImportance;
          _tmpImportance = (int) (_stmt.getLong(_columnIndexOfImportance));
          final String _tmpParentTaskId;
          if (_stmt.isNull(_columnIndexOfParentTaskId)) {
            _tmpParentTaskId = null;
          } else {
            _tmpParentTaskId = _stmt.getText(_columnIndexOfParentTaskId);
          }
          final long _tmpCreatedAtMillis;
          _tmpCreatedAtMillis = _stmt.getLong(_columnIndexOfCreatedAtMillis);
          final long _tmpUpdatedAtMillis;
          _tmpUpdatedAtMillis = _stmt.getLong(_columnIndexOfUpdatedAtMillis);
          _result = new TaskEntity(_tmpId,_tmpOwnerUid,_tmpTitle,_tmpDescription,_tmpCategory,_tmpPriority,_tmpStartAtMillis,_tmpDeadlineAtMillis,_tmpEstimatedDurationMinutes,_tmpActualDurationMinutes,_tmpStatus,_tmpProgressPercent,_tmpRecurrence,_tmpTimeZoneId,_tmpReminderAtMillis,_tmpNotes,_tmpImportance,_tmpParentTaskId,_tmpCreatedAtMillis,_tmpUpdatedAtMillis);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTaskById(final String taskId,
      final Continuation<? super TaskEntity> $completion) {
    final String _sql = "SELECT * FROM hope_tasks WHERE id = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (taskId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, taskId);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfOwnerUid = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ownerUid");
        final int _columnIndexOfTitle = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "title");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfPriority = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "priority");
        final int _columnIndexOfStartAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "startAtMillis");
        final int _columnIndexOfDeadlineAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "deadlineAtMillis");
        final int _columnIndexOfEstimatedDurationMinutes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "estimatedDurationMinutes");
        final int _columnIndexOfActualDurationMinutes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "actualDurationMinutes");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfProgressPercent = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "progressPercent");
        final int _columnIndexOfRecurrence = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recurrence");
        final int _columnIndexOfTimeZoneId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timeZoneId");
        final int _columnIndexOfReminderAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reminderAtMillis");
        final int _columnIndexOfNotes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "notes");
        final int _columnIndexOfImportance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "importance");
        final int _columnIndexOfParentTaskId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "parentTaskId");
        final int _columnIndexOfCreatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtMillis");
        final int _columnIndexOfUpdatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAtMillis");
        final TaskEntity _result;
        if (_stmt.step()) {
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpOwnerUid;
          if (_stmt.isNull(_columnIndexOfOwnerUid)) {
            _tmpOwnerUid = null;
          } else {
            _tmpOwnerUid = _stmt.getText(_columnIndexOfOwnerUid);
          }
          final String _tmpTitle;
          if (_stmt.isNull(_columnIndexOfTitle)) {
            _tmpTitle = null;
          } else {
            _tmpTitle = _stmt.getText(_columnIndexOfTitle);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final String _tmpPriority;
          if (_stmt.isNull(_columnIndexOfPriority)) {
            _tmpPriority = null;
          } else {
            _tmpPriority = _stmt.getText(_columnIndexOfPriority);
          }
          final Long _tmpStartAtMillis;
          if (_stmt.isNull(_columnIndexOfStartAtMillis)) {
            _tmpStartAtMillis = null;
          } else {
            _tmpStartAtMillis = _stmt.getLong(_columnIndexOfStartAtMillis);
          }
          final Long _tmpDeadlineAtMillis;
          if (_stmt.isNull(_columnIndexOfDeadlineAtMillis)) {
            _tmpDeadlineAtMillis = null;
          } else {
            _tmpDeadlineAtMillis = _stmt.getLong(_columnIndexOfDeadlineAtMillis);
          }
          final Integer _tmpEstimatedDurationMinutes;
          if (_stmt.isNull(_columnIndexOfEstimatedDurationMinutes)) {
            _tmpEstimatedDurationMinutes = null;
          } else {
            _tmpEstimatedDurationMinutes = (int) (_stmt.getLong(_columnIndexOfEstimatedDurationMinutes));
          }
          final int _tmpActualDurationMinutes;
          _tmpActualDurationMinutes = (int) (_stmt.getLong(_columnIndexOfActualDurationMinutes));
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final int _tmpProgressPercent;
          _tmpProgressPercent = (int) (_stmt.getLong(_columnIndexOfProgressPercent));
          final String _tmpRecurrence;
          if (_stmt.isNull(_columnIndexOfRecurrence)) {
            _tmpRecurrence = null;
          } else {
            _tmpRecurrence = _stmt.getText(_columnIndexOfRecurrence);
          }
          final String _tmpTimeZoneId;
          if (_stmt.isNull(_columnIndexOfTimeZoneId)) {
            _tmpTimeZoneId = null;
          } else {
            _tmpTimeZoneId = _stmt.getText(_columnIndexOfTimeZoneId);
          }
          final Long _tmpReminderAtMillis;
          if (_stmt.isNull(_columnIndexOfReminderAtMillis)) {
            _tmpReminderAtMillis = null;
          } else {
            _tmpReminderAtMillis = _stmt.getLong(_columnIndexOfReminderAtMillis);
          }
          final String _tmpNotes;
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null;
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes);
          }
          final int _tmpImportance;
          _tmpImportance = (int) (_stmt.getLong(_columnIndexOfImportance));
          final String _tmpParentTaskId;
          if (_stmt.isNull(_columnIndexOfParentTaskId)) {
            _tmpParentTaskId = null;
          } else {
            _tmpParentTaskId = _stmt.getText(_columnIndexOfParentTaskId);
          }
          final long _tmpCreatedAtMillis;
          _tmpCreatedAtMillis = _stmt.getLong(_columnIndexOfCreatedAtMillis);
          final long _tmpUpdatedAtMillis;
          _tmpUpdatedAtMillis = _stmt.getLong(_columnIndexOfUpdatedAtMillis);
          _result = new TaskEntity(_tmpId,_tmpOwnerUid,_tmpTitle,_tmpDescription,_tmpCategory,_tmpPriority,_tmpStartAtMillis,_tmpDeadlineAtMillis,_tmpEstimatedDurationMinutes,_tmpActualDurationMinutes,_tmpStatus,_tmpProgressPercent,_tmpRecurrence,_tmpTimeZoneId,_tmpReminderAtMillis,_tmpNotes,_tmpImportance,_tmpParentTaskId,_tmpCreatedAtMillis,_tmpUpdatedAtMillis);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object search(final String ownerUid, final String query,
      final Continuation<? super List<TaskEntity>> $completion) {
    final String _sql = "SELECT * FROM hope_tasks WHERE ownerUid = ? AND (title LIKE '%' || ? || '%' OR description LIKE '%' || ? || '%' OR notes LIKE '%' || ? || '%') ORDER BY CASE WHEN deadlineAtMillis IS NULL THEN 1 ELSE 0 END, deadlineAtMillis, createdAtMillis DESC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerUid == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerUid);
        }
        _argIndex = 2;
        if (query == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, query);
        }
        _argIndex = 3;
        if (query == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, query);
        }
        _argIndex = 4;
        if (query == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, query);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfOwnerUid = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ownerUid");
        final int _columnIndexOfTitle = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "title");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfPriority = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "priority");
        final int _columnIndexOfStartAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "startAtMillis");
        final int _columnIndexOfDeadlineAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "deadlineAtMillis");
        final int _columnIndexOfEstimatedDurationMinutes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "estimatedDurationMinutes");
        final int _columnIndexOfActualDurationMinutes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "actualDurationMinutes");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfProgressPercent = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "progressPercent");
        final int _columnIndexOfRecurrence = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recurrence");
        final int _columnIndexOfTimeZoneId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timeZoneId");
        final int _columnIndexOfReminderAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reminderAtMillis");
        final int _columnIndexOfNotes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "notes");
        final int _columnIndexOfImportance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "importance");
        final int _columnIndexOfParentTaskId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "parentTaskId");
        final int _columnIndexOfCreatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtMillis");
        final int _columnIndexOfUpdatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAtMillis");
        final List<TaskEntity> _result = new ArrayList<TaskEntity>();
        while (_stmt.step()) {
          final TaskEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpOwnerUid;
          if (_stmt.isNull(_columnIndexOfOwnerUid)) {
            _tmpOwnerUid = null;
          } else {
            _tmpOwnerUid = _stmt.getText(_columnIndexOfOwnerUid);
          }
          final String _tmpTitle;
          if (_stmt.isNull(_columnIndexOfTitle)) {
            _tmpTitle = null;
          } else {
            _tmpTitle = _stmt.getText(_columnIndexOfTitle);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final String _tmpPriority;
          if (_stmt.isNull(_columnIndexOfPriority)) {
            _tmpPriority = null;
          } else {
            _tmpPriority = _stmt.getText(_columnIndexOfPriority);
          }
          final Long _tmpStartAtMillis;
          if (_stmt.isNull(_columnIndexOfStartAtMillis)) {
            _tmpStartAtMillis = null;
          } else {
            _tmpStartAtMillis = _stmt.getLong(_columnIndexOfStartAtMillis);
          }
          final Long _tmpDeadlineAtMillis;
          if (_stmt.isNull(_columnIndexOfDeadlineAtMillis)) {
            _tmpDeadlineAtMillis = null;
          } else {
            _tmpDeadlineAtMillis = _stmt.getLong(_columnIndexOfDeadlineAtMillis);
          }
          final Integer _tmpEstimatedDurationMinutes;
          if (_stmt.isNull(_columnIndexOfEstimatedDurationMinutes)) {
            _tmpEstimatedDurationMinutes = null;
          } else {
            _tmpEstimatedDurationMinutes = (int) (_stmt.getLong(_columnIndexOfEstimatedDurationMinutes));
          }
          final int _tmpActualDurationMinutes;
          _tmpActualDurationMinutes = (int) (_stmt.getLong(_columnIndexOfActualDurationMinutes));
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final int _tmpProgressPercent;
          _tmpProgressPercent = (int) (_stmt.getLong(_columnIndexOfProgressPercent));
          final String _tmpRecurrence;
          if (_stmt.isNull(_columnIndexOfRecurrence)) {
            _tmpRecurrence = null;
          } else {
            _tmpRecurrence = _stmt.getText(_columnIndexOfRecurrence);
          }
          final String _tmpTimeZoneId;
          if (_stmt.isNull(_columnIndexOfTimeZoneId)) {
            _tmpTimeZoneId = null;
          } else {
            _tmpTimeZoneId = _stmt.getText(_columnIndexOfTimeZoneId);
          }
          final Long _tmpReminderAtMillis;
          if (_stmt.isNull(_columnIndexOfReminderAtMillis)) {
            _tmpReminderAtMillis = null;
          } else {
            _tmpReminderAtMillis = _stmt.getLong(_columnIndexOfReminderAtMillis);
          }
          final String _tmpNotes;
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null;
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes);
          }
          final int _tmpImportance;
          _tmpImportance = (int) (_stmt.getLong(_columnIndexOfImportance));
          final String _tmpParentTaskId;
          if (_stmt.isNull(_columnIndexOfParentTaskId)) {
            _tmpParentTaskId = null;
          } else {
            _tmpParentTaskId = _stmt.getText(_columnIndexOfParentTaskId);
          }
          final long _tmpCreatedAtMillis;
          _tmpCreatedAtMillis = _stmt.getLong(_columnIndexOfCreatedAtMillis);
          final long _tmpUpdatedAtMillis;
          _tmpUpdatedAtMillis = _stmt.getLong(_columnIndexOfUpdatedAtMillis);
          _item = new TaskEntity(_tmpId,_tmpOwnerUid,_tmpTitle,_tmpDescription,_tmpCategory,_tmpPriority,_tmpStartAtMillis,_tmpDeadlineAtMillis,_tmpEstimatedDurationMinutes,_tmpActualDurationMinutes,_tmpStatus,_tmpProgressPercent,_tmpRecurrence,_tmpTimeZoneId,_tmpReminderAtMillis,_tmpNotes,_tmpImportance,_tmpParentTaskId,_tmpCreatedAtMillis,_tmpUpdatedAtMillis);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getSubtasks(final String ownerUid, final String parentTaskId,
      final Continuation<? super List<TaskEntity>> $completion) {
    final String _sql = "SELECT * FROM hope_tasks WHERE ownerUid = ? AND parentTaskId = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerUid == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerUid);
        }
        _argIndex = 2;
        if (parentTaskId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, parentTaskId);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfOwnerUid = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ownerUid");
        final int _columnIndexOfTitle = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "title");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfPriority = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "priority");
        final int _columnIndexOfStartAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "startAtMillis");
        final int _columnIndexOfDeadlineAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "deadlineAtMillis");
        final int _columnIndexOfEstimatedDurationMinutes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "estimatedDurationMinutes");
        final int _columnIndexOfActualDurationMinutes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "actualDurationMinutes");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfProgressPercent = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "progressPercent");
        final int _columnIndexOfRecurrence = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recurrence");
        final int _columnIndexOfTimeZoneId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timeZoneId");
        final int _columnIndexOfReminderAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reminderAtMillis");
        final int _columnIndexOfNotes = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "notes");
        final int _columnIndexOfImportance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "importance");
        final int _columnIndexOfParentTaskId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "parentTaskId");
        final int _columnIndexOfCreatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtMillis");
        final int _columnIndexOfUpdatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAtMillis");
        final List<TaskEntity> _result = new ArrayList<TaskEntity>();
        while (_stmt.step()) {
          final TaskEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpOwnerUid;
          if (_stmt.isNull(_columnIndexOfOwnerUid)) {
            _tmpOwnerUid = null;
          } else {
            _tmpOwnerUid = _stmt.getText(_columnIndexOfOwnerUid);
          }
          final String _tmpTitle;
          if (_stmt.isNull(_columnIndexOfTitle)) {
            _tmpTitle = null;
          } else {
            _tmpTitle = _stmt.getText(_columnIndexOfTitle);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final String _tmpPriority;
          if (_stmt.isNull(_columnIndexOfPriority)) {
            _tmpPriority = null;
          } else {
            _tmpPriority = _stmt.getText(_columnIndexOfPriority);
          }
          final Long _tmpStartAtMillis;
          if (_stmt.isNull(_columnIndexOfStartAtMillis)) {
            _tmpStartAtMillis = null;
          } else {
            _tmpStartAtMillis = _stmt.getLong(_columnIndexOfStartAtMillis);
          }
          final Long _tmpDeadlineAtMillis;
          if (_stmt.isNull(_columnIndexOfDeadlineAtMillis)) {
            _tmpDeadlineAtMillis = null;
          } else {
            _tmpDeadlineAtMillis = _stmt.getLong(_columnIndexOfDeadlineAtMillis);
          }
          final Integer _tmpEstimatedDurationMinutes;
          if (_stmt.isNull(_columnIndexOfEstimatedDurationMinutes)) {
            _tmpEstimatedDurationMinutes = null;
          } else {
            _tmpEstimatedDurationMinutes = (int) (_stmt.getLong(_columnIndexOfEstimatedDurationMinutes));
          }
          final int _tmpActualDurationMinutes;
          _tmpActualDurationMinutes = (int) (_stmt.getLong(_columnIndexOfActualDurationMinutes));
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final int _tmpProgressPercent;
          _tmpProgressPercent = (int) (_stmt.getLong(_columnIndexOfProgressPercent));
          final String _tmpRecurrence;
          if (_stmt.isNull(_columnIndexOfRecurrence)) {
            _tmpRecurrence = null;
          } else {
            _tmpRecurrence = _stmt.getText(_columnIndexOfRecurrence);
          }
          final String _tmpTimeZoneId;
          if (_stmt.isNull(_columnIndexOfTimeZoneId)) {
            _tmpTimeZoneId = null;
          } else {
            _tmpTimeZoneId = _stmt.getText(_columnIndexOfTimeZoneId);
          }
          final Long _tmpReminderAtMillis;
          if (_stmt.isNull(_columnIndexOfReminderAtMillis)) {
            _tmpReminderAtMillis = null;
          } else {
            _tmpReminderAtMillis = _stmt.getLong(_columnIndexOfReminderAtMillis);
          }
          final String _tmpNotes;
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null;
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes);
          }
          final int _tmpImportance;
          _tmpImportance = (int) (_stmt.getLong(_columnIndexOfImportance));
          final String _tmpParentTaskId;
          if (_stmt.isNull(_columnIndexOfParentTaskId)) {
            _tmpParentTaskId = null;
          } else {
            _tmpParentTaskId = _stmt.getText(_columnIndexOfParentTaskId);
          }
          final long _tmpCreatedAtMillis;
          _tmpCreatedAtMillis = _stmt.getLong(_columnIndexOfCreatedAtMillis);
          final long _tmpUpdatedAtMillis;
          _tmpUpdatedAtMillis = _stmt.getLong(_columnIndexOfUpdatedAtMillis);
          _item = new TaskEntity(_tmpId,_tmpOwnerUid,_tmpTitle,_tmpDescription,_tmpCategory,_tmpPriority,_tmpStartAtMillis,_tmpDeadlineAtMillis,_tmpEstimatedDurationMinutes,_tmpActualDurationMinutes,_tmpStatus,_tmpProgressPercent,_tmpRecurrence,_tmpTimeZoneId,_tmpReminderAtMillis,_tmpNotes,_tmpImportance,_tmpParentTaskId,_tmpCreatedAtMillis,_tmpUpdatedAtMillis);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getDependencies(final String ownerUid, final String taskId,
      final Continuation<? super List<String>> $completion) {
    final String _sql = "SELECT dependsOnTaskId FROM hope_task_dependencies WHERE ownerUid = ? AND taskId = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerUid == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerUid);
        }
        _argIndex = 2;
        if (taskId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, taskId);
        }
        final List<String> _result = new ArrayList<String>();
        while (_stmt.step()) {
          final String _item;
          if (_stmt.isNull(0)) {
            _item = null;
          } else {
            _item = _stmt.getText(0);
          }
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getDependents(final String ownerUid, final String taskId,
      final Continuation<? super List<String>> $completion) {
    final String _sql = "SELECT taskId FROM hope_task_dependencies WHERE ownerUid = ? AND dependsOnTaskId = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerUid == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerUid);
        }
        _argIndex = 2;
        if (taskId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, taskId);
        }
        final List<String> _result = new ArrayList<String>();
        while (_stmt.step()) {
          final String _item;
          if (_stmt.isNull(0)) {
            _item = null;
          } else {
            _item = _stmt.getText(0);
          }
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object delete(final String ownerUid, final String taskId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "DELETE FROM hope_tasks WHERE ownerUid = ? AND id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerUid == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerUid);
        }
        _argIndex = 2;
        if (taskId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, taskId);
        }
        _stmt.step();
        return SQLiteConnectionUtil.getTotalChangedRows(_connection);
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteDependencies(final String ownerUid, final String taskId,
      final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM hope_task_dependencies WHERE ownerUid = ? AND taskId = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerUid == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerUid);
        }
        _argIndex = 2;
        if (taskId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, taskId);
        }
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
