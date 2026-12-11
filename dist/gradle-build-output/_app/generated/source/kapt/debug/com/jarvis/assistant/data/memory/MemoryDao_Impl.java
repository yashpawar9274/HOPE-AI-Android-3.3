package com.jarvis.assistant.data.memory;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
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
public final class MemoryDao_Impl implements MemoryDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<MemoryEntity> __insertAdapterOfMemoryEntity;

  private final EntityDeleteOrUpdateAdapter<MemoryEntity> __deleteAdapterOfMemoryEntity;

  private final EntityDeleteOrUpdateAdapter<MemoryEntity> __updateAdapterOfMemoryEntity;

  public MemoryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfMemoryEntity = new EntityInsertAdapter<MemoryEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `memories` (`id`,`category`,`key`,`value`,`rawText`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final MemoryEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getCategory() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getCategory());
        }
        if (entity.getKey() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getKey());
        }
        if (entity.getValue() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getValue());
        }
        if (entity.getRawText() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getRawText());
        }
        statement.bindLong(6, entity.getTimestamp());
      }
    };
    this.__deleteAdapterOfMemoryEntity = new EntityDeleteOrUpdateAdapter<MemoryEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `memories` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final MemoryEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfMemoryEntity = new EntityDeleteOrUpdateAdapter<MemoryEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `memories` SET `id` = ?,`category` = ?,`key` = ?,`value` = ?,`rawText` = ?,`timestamp` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final MemoryEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getCategory() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getCategory());
        }
        if (entity.getKey() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getKey());
        }
        if (entity.getValue() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getValue());
        }
        if (entity.getRawText() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getRawText());
        }
        statement.bindLong(6, entity.getTimestamp());
        statement.bindLong(7, entity.getId());
      }
    };
  }

  @Override
  public Object insertMemory(final MemoryEntity memory,
      final Continuation<? super Long> $completion) {
    if (memory == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfMemoryEntity.insertAndReturnId(_connection, memory);
    }, $completion);
  }

  @Override
  public Object deleteMemory(final MemoryEntity memory,
      final Continuation<? super Unit> $completion) {
    if (memory == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfMemoryEntity.handle(_connection, memory);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object updateMemory(final MemoryEntity memory,
      final Continuation<? super Unit> $completion) {
    if (memory == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfMemoryEntity.handle(_connection, memory);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<MemoryEntity>> getAllMemoriesFlow() {
    final String _sql = "SELECT * FROM memories ORDER BY timestamp DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"memories"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfKey = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "key");
        final int _columnIndexOfValue = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "value");
        final int _columnIndexOfRawText = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawText");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final List<MemoryEntity> _result = new ArrayList<MemoryEntity>();
        while (_stmt.step()) {
          final MemoryEntity _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final String _tmpKey;
          if (_stmt.isNull(_columnIndexOfKey)) {
            _tmpKey = null;
          } else {
            _tmpKey = _stmt.getText(_columnIndexOfKey);
          }
          final String _tmpValue;
          if (_stmt.isNull(_columnIndexOfValue)) {
            _tmpValue = null;
          } else {
            _tmpValue = _stmt.getText(_columnIndexOfValue);
          }
          final String _tmpRawText;
          if (_stmt.isNull(_columnIndexOfRawText)) {
            _tmpRawText = null;
          } else {
            _tmpRawText = _stmt.getText(_columnIndexOfRawText);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          _item = new MemoryEntity(_tmpId,_tmpCategory,_tmpKey,_tmpValue,_tmpRawText,_tmpTimestamp);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getAllMemories(final Continuation<? super List<MemoryEntity>> $completion) {
    final String _sql = "SELECT * FROM memories ORDER BY timestamp DESC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfKey = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "key");
        final int _columnIndexOfValue = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "value");
        final int _columnIndexOfRawText = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawText");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final List<MemoryEntity> _result = new ArrayList<MemoryEntity>();
        while (_stmt.step()) {
          final MemoryEntity _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final String _tmpKey;
          if (_stmt.isNull(_columnIndexOfKey)) {
            _tmpKey = null;
          } else {
            _tmpKey = _stmt.getText(_columnIndexOfKey);
          }
          final String _tmpValue;
          if (_stmt.isNull(_columnIndexOfValue)) {
            _tmpValue = null;
          } else {
            _tmpValue = _stmt.getText(_columnIndexOfValue);
          }
          final String _tmpRawText;
          if (_stmt.isNull(_columnIndexOfRawText)) {
            _tmpRawText = null;
          } else {
            _tmpRawText = _stmt.getText(_columnIndexOfRawText);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          _item = new MemoryEntity(_tmpId,_tmpCategory,_tmpKey,_tmpValue,_tmpRawText,_tmpTimestamp);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Flow<List<MemoryEntity>> getMemoriesByCategoryFlow(final String category) {
    final String _sql = "SELECT * FROM memories WHERE category = ? ORDER BY timestamp DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"memories"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (category == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, category);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfKey = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "key");
        final int _columnIndexOfValue = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "value");
        final int _columnIndexOfRawText = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawText");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final List<MemoryEntity> _result = new ArrayList<MemoryEntity>();
        while (_stmt.step()) {
          final MemoryEntity _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final String _tmpKey;
          if (_stmt.isNull(_columnIndexOfKey)) {
            _tmpKey = null;
          } else {
            _tmpKey = _stmt.getText(_columnIndexOfKey);
          }
          final String _tmpValue;
          if (_stmt.isNull(_columnIndexOfValue)) {
            _tmpValue = null;
          } else {
            _tmpValue = _stmt.getText(_columnIndexOfValue);
          }
          final String _tmpRawText;
          if (_stmt.isNull(_columnIndexOfRawText)) {
            _tmpRawText = null;
          } else {
            _tmpRawText = _stmt.getText(_columnIndexOfRawText);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          _item = new MemoryEntity(_tmpId,_tmpCategory,_tmpKey,_tmpValue,_tmpRawText,_tmpTimestamp);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<MemoryEntity>> searchMemoriesFlow(final String query) {
    final String _sql = "SELECT * FROM memories WHERE rawText LIKE '%' || ? || '%' OR `key` LIKE '%' || ? || '%' OR `value` LIKE '%' || ? || '%' ORDER BY timestamp DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"memories"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (query == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, query);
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
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfKey = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "key");
        final int _columnIndexOfValue = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "value");
        final int _columnIndexOfRawText = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawText");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final List<MemoryEntity> _result = new ArrayList<MemoryEntity>();
        while (_stmt.step()) {
          final MemoryEntity _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final String _tmpKey;
          if (_stmt.isNull(_columnIndexOfKey)) {
            _tmpKey = null;
          } else {
            _tmpKey = _stmt.getText(_columnIndexOfKey);
          }
          final String _tmpValue;
          if (_stmt.isNull(_columnIndexOfValue)) {
            _tmpValue = null;
          } else {
            _tmpValue = _stmt.getText(_columnIndexOfValue);
          }
          final String _tmpRawText;
          if (_stmt.isNull(_columnIndexOfRawText)) {
            _tmpRawText = null;
          } else {
            _tmpRawText = _stmt.getText(_columnIndexOfRawText);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          _item = new MemoryEntity(_tmpId,_tmpCategory,_tmpKey,_tmpValue,_tmpRawText,_tmpTimestamp);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object searchMemories(final String query,
      final Continuation<? super List<MemoryEntity>> $completion) {
    final String _sql = "SELECT * FROM memories WHERE rawText LIKE '%' || ? || '%' OR `key` LIKE '%' || ? || '%' OR `value` LIKE '%' || ? || '%' ORDER BY timestamp DESC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (query == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, query);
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
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfKey = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "key");
        final int _columnIndexOfValue = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "value");
        final int _columnIndexOfRawText = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawText");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final List<MemoryEntity> _result = new ArrayList<MemoryEntity>();
        while (_stmt.step()) {
          final MemoryEntity _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final String _tmpKey;
          if (_stmt.isNull(_columnIndexOfKey)) {
            _tmpKey = null;
          } else {
            _tmpKey = _stmt.getText(_columnIndexOfKey);
          }
          final String _tmpValue;
          if (_stmt.isNull(_columnIndexOfValue)) {
            _tmpValue = null;
          } else {
            _tmpValue = _stmt.getText(_columnIndexOfValue);
          }
          final String _tmpRawText;
          if (_stmt.isNull(_columnIndexOfRawText)) {
            _tmpRawText = null;
          } else {
            _tmpRawText = _stmt.getText(_columnIndexOfRawText);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          _item = new MemoryEntity(_tmpId,_tmpCategory,_tmpKey,_tmpValue,_tmpRawText,_tmpTimestamp);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteMemoryById(final long id, final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM memories WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteMemoriesByKeyword(final String keyword,
      final Continuation<? super Integer> $completion) {
    final String _sql = "DELETE FROM memories WHERE rawText LIKE '%' || ? || '%' OR `key` LIKE '%' || ? || '%' OR `value` LIKE '%' || ? || '%'";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (keyword == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, keyword);
        }
        _argIndex = 2;
        if (keyword == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, keyword);
        }
        _argIndex = 3;
        if (keyword == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, keyword);
        }
        _stmt.step();
        return SQLiteConnectionUtil.getTotalChangedRows(_connection);
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object clearAllMemories(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM memories";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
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
