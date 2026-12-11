package com.jarvis.assistant.reminder;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.Integer;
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
public final class ReminderDao_Impl implements ReminderDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<ReminderEntity> __insertAdapterOfReminderEntity;

  public ReminderDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfReminderEntity = new EntityInsertAdapter<ReminderEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `hope_reminders` (`id`,`text`,`triggerAtMillis`,`localDateTime`,`timeZoneId`,`recurrence`,`completed`,`createdAtMillis`,`taskId`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final ReminderEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getText() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getText());
        }
        statement.bindLong(3, entity.getTriggerAtMillis());
        if (entity.getLocalDateTime() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getLocalDateTime());
        }
        if (entity.getTimeZoneId() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getTimeZoneId());
        }
        if (entity.getRecurrence() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getRecurrence());
        }
        final int _tmp = entity.getCompleted() ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindLong(8, entity.getCreatedAtMillis());
        if (entity.getTaskId() == null) {
          statement.bindNull(9);
        } else {
          statement.bindText(9, entity.getTaskId());
        }
      }
    };
  }

  @Override
  public Object upsert(final ReminderEntity reminder,
      final Continuation<? super Unit> $completion) {
    if (reminder == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfReminderEntity.insert(_connection, reminder);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<ReminderEntity>> observePending() {
    final String _sql = "SELECT * FROM hope_reminders WHERE completed = 0 ORDER BY triggerAtMillis ASC";
    return FlowUtil.createFlow(__db, false, new String[] {"hope_reminders"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfText = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "text");
        final int _columnIndexOfTriggerAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "triggerAtMillis");
        final int _columnIndexOfLocalDateTime = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "localDateTime");
        final int _columnIndexOfTimeZoneId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timeZoneId");
        final int _columnIndexOfRecurrence = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recurrence");
        final int _columnIndexOfCompleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "completed");
        final int _columnIndexOfCreatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtMillis");
        final int _columnIndexOfTaskId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "taskId");
        final List<ReminderEntity> _result = new ArrayList<ReminderEntity>();
        while (_stmt.step()) {
          final ReminderEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpText;
          if (_stmt.isNull(_columnIndexOfText)) {
            _tmpText = null;
          } else {
            _tmpText = _stmt.getText(_columnIndexOfText);
          }
          final long _tmpTriggerAtMillis;
          _tmpTriggerAtMillis = _stmt.getLong(_columnIndexOfTriggerAtMillis);
          final String _tmpLocalDateTime;
          if (_stmt.isNull(_columnIndexOfLocalDateTime)) {
            _tmpLocalDateTime = null;
          } else {
            _tmpLocalDateTime = _stmt.getText(_columnIndexOfLocalDateTime);
          }
          final String _tmpTimeZoneId;
          if (_stmt.isNull(_columnIndexOfTimeZoneId)) {
            _tmpTimeZoneId = null;
          } else {
            _tmpTimeZoneId = _stmt.getText(_columnIndexOfTimeZoneId);
          }
          final String _tmpRecurrence;
          if (_stmt.isNull(_columnIndexOfRecurrence)) {
            _tmpRecurrence = null;
          } else {
            _tmpRecurrence = _stmt.getText(_columnIndexOfRecurrence);
          }
          final boolean _tmpCompleted;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfCompleted));
          _tmpCompleted = _tmp != 0;
          final long _tmpCreatedAtMillis;
          _tmpCreatedAtMillis = _stmt.getLong(_columnIndexOfCreatedAtMillis);
          final String _tmpTaskId;
          if (_stmt.isNull(_columnIndexOfTaskId)) {
            _tmpTaskId = null;
          } else {
            _tmpTaskId = _stmt.getText(_columnIndexOfTaskId);
          }
          _item = new ReminderEntity(_tmpId,_tmpText,_tmpTriggerAtMillis,_tmpLocalDateTime,_tmpTimeZoneId,_tmpRecurrence,_tmpCompleted,_tmpCreatedAtMillis,_tmpTaskId);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object pending(final Continuation<? super List<ReminderEntity>> $completion) {
    final String _sql = "SELECT * FROM hope_reminders WHERE completed = 0 ORDER BY triggerAtMillis ASC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfText = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "text");
        final int _columnIndexOfTriggerAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "triggerAtMillis");
        final int _columnIndexOfLocalDateTime = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "localDateTime");
        final int _columnIndexOfTimeZoneId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timeZoneId");
        final int _columnIndexOfRecurrence = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recurrence");
        final int _columnIndexOfCompleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "completed");
        final int _columnIndexOfCreatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtMillis");
        final int _columnIndexOfTaskId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "taskId");
        final List<ReminderEntity> _result = new ArrayList<ReminderEntity>();
        while (_stmt.step()) {
          final ReminderEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpText;
          if (_stmt.isNull(_columnIndexOfText)) {
            _tmpText = null;
          } else {
            _tmpText = _stmt.getText(_columnIndexOfText);
          }
          final long _tmpTriggerAtMillis;
          _tmpTriggerAtMillis = _stmt.getLong(_columnIndexOfTriggerAtMillis);
          final String _tmpLocalDateTime;
          if (_stmt.isNull(_columnIndexOfLocalDateTime)) {
            _tmpLocalDateTime = null;
          } else {
            _tmpLocalDateTime = _stmt.getText(_columnIndexOfLocalDateTime);
          }
          final String _tmpTimeZoneId;
          if (_stmt.isNull(_columnIndexOfTimeZoneId)) {
            _tmpTimeZoneId = null;
          } else {
            _tmpTimeZoneId = _stmt.getText(_columnIndexOfTimeZoneId);
          }
          final String _tmpRecurrence;
          if (_stmt.isNull(_columnIndexOfRecurrence)) {
            _tmpRecurrence = null;
          } else {
            _tmpRecurrence = _stmt.getText(_columnIndexOfRecurrence);
          }
          final boolean _tmpCompleted;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfCompleted));
          _tmpCompleted = _tmp != 0;
          final long _tmpCreatedAtMillis;
          _tmpCreatedAtMillis = _stmt.getLong(_columnIndexOfCreatedAtMillis);
          final String _tmpTaskId;
          if (_stmt.isNull(_columnIndexOfTaskId)) {
            _tmpTaskId = null;
          } else {
            _tmpTaskId = _stmt.getText(_columnIndexOfTaskId);
          }
          _item = new ReminderEntity(_tmpId,_tmpText,_tmpTriggerAtMillis,_tmpLocalDateTime,_tmpTimeZoneId,_tmpRecurrence,_tmpCompleted,_tmpCreatedAtMillis,_tmpTaskId);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object get(final String id, final Continuation<? super ReminderEntity> $completion) {
    final String _sql = "SELECT * FROM hope_reminders WHERE id = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, id);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfText = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "text");
        final int _columnIndexOfTriggerAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "triggerAtMillis");
        final int _columnIndexOfLocalDateTime = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "localDateTime");
        final int _columnIndexOfTimeZoneId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timeZoneId");
        final int _columnIndexOfRecurrence = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recurrence");
        final int _columnIndexOfCompleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "completed");
        final int _columnIndexOfCreatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtMillis");
        final int _columnIndexOfTaskId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "taskId");
        final ReminderEntity _result;
        if (_stmt.step()) {
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpText;
          if (_stmt.isNull(_columnIndexOfText)) {
            _tmpText = null;
          } else {
            _tmpText = _stmt.getText(_columnIndexOfText);
          }
          final long _tmpTriggerAtMillis;
          _tmpTriggerAtMillis = _stmt.getLong(_columnIndexOfTriggerAtMillis);
          final String _tmpLocalDateTime;
          if (_stmt.isNull(_columnIndexOfLocalDateTime)) {
            _tmpLocalDateTime = null;
          } else {
            _tmpLocalDateTime = _stmt.getText(_columnIndexOfLocalDateTime);
          }
          final String _tmpTimeZoneId;
          if (_stmt.isNull(_columnIndexOfTimeZoneId)) {
            _tmpTimeZoneId = null;
          } else {
            _tmpTimeZoneId = _stmt.getText(_columnIndexOfTimeZoneId);
          }
          final String _tmpRecurrence;
          if (_stmt.isNull(_columnIndexOfRecurrence)) {
            _tmpRecurrence = null;
          } else {
            _tmpRecurrence = _stmt.getText(_columnIndexOfRecurrence);
          }
          final boolean _tmpCompleted;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfCompleted));
          _tmpCompleted = _tmp != 0;
          final long _tmpCreatedAtMillis;
          _tmpCreatedAtMillis = _stmt.getLong(_columnIndexOfCreatedAtMillis);
          final String _tmpTaskId;
          if (_stmt.isNull(_columnIndexOfTaskId)) {
            _tmpTaskId = null;
          } else {
            _tmpTaskId = _stmt.getText(_columnIndexOfTaskId);
          }
          _result = new ReminderEntity(_tmpId,_tmpText,_tmpTriggerAtMillis,_tmpLocalDateTime,_tmpTimeZoneId,_tmpRecurrence,_tmpCompleted,_tmpCreatedAtMillis,_tmpTaskId);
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
  public Object getPendingForTask(final String taskId,
      final Continuation<? super List<ReminderEntity>> $completion) {
    final String _sql = "SELECT * FROM hope_reminders WHERE taskId = ? AND completed = 0";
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
        final int _columnIndexOfText = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "text");
        final int _columnIndexOfTriggerAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "triggerAtMillis");
        final int _columnIndexOfLocalDateTime = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "localDateTime");
        final int _columnIndexOfTimeZoneId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timeZoneId");
        final int _columnIndexOfRecurrence = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recurrence");
        final int _columnIndexOfCompleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "completed");
        final int _columnIndexOfCreatedAtMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtMillis");
        final int _columnIndexOfTaskId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "taskId");
        final List<ReminderEntity> _result = new ArrayList<ReminderEntity>();
        while (_stmt.step()) {
          final ReminderEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpText;
          if (_stmt.isNull(_columnIndexOfText)) {
            _tmpText = null;
          } else {
            _tmpText = _stmt.getText(_columnIndexOfText);
          }
          final long _tmpTriggerAtMillis;
          _tmpTriggerAtMillis = _stmt.getLong(_columnIndexOfTriggerAtMillis);
          final String _tmpLocalDateTime;
          if (_stmt.isNull(_columnIndexOfLocalDateTime)) {
            _tmpLocalDateTime = null;
          } else {
            _tmpLocalDateTime = _stmt.getText(_columnIndexOfLocalDateTime);
          }
          final String _tmpTimeZoneId;
          if (_stmt.isNull(_columnIndexOfTimeZoneId)) {
            _tmpTimeZoneId = null;
          } else {
            _tmpTimeZoneId = _stmt.getText(_columnIndexOfTimeZoneId);
          }
          final String _tmpRecurrence;
          if (_stmt.isNull(_columnIndexOfRecurrence)) {
            _tmpRecurrence = null;
          } else {
            _tmpRecurrence = _stmt.getText(_columnIndexOfRecurrence);
          }
          final boolean _tmpCompleted;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfCompleted));
          _tmpCompleted = _tmp != 0;
          final long _tmpCreatedAtMillis;
          _tmpCreatedAtMillis = _stmt.getLong(_columnIndexOfCreatedAtMillis);
          final String _tmpTaskId;
          if (_stmt.isNull(_columnIndexOfTaskId)) {
            _tmpTaskId = null;
          } else {
            _tmpTaskId = _stmt.getText(_columnIndexOfTaskId);
          }
          _item = new ReminderEntity(_tmpId,_tmpText,_tmpTriggerAtMillis,_tmpLocalDateTime,_tmpTimeZoneId,_tmpRecurrence,_tmpCompleted,_tmpCreatedAtMillis,_tmpTaskId);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object markCompleted(final String id, final Continuation<? super Integer> $completion) {
    final String _sql = "UPDATE hope_reminders SET completed = 1 WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, id);
        }
        _stmt.step();
        return SQLiteConnectionUtil.getTotalChangedRows(_connection);
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object delete(final String id, final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM hope_reminders WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, id);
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
