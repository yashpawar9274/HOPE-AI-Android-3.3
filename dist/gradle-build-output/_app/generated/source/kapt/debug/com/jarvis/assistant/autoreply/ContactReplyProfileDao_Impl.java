package com.jarvis.assistant.autoreply;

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
public final class ContactReplyProfileDao_Impl implements ContactReplyProfileDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<ContactReplyProfile> __insertAdapterOfContactReplyProfile;

  private final EntityInsertAdapter<DiscoveredReplyContact> __insertAdapterOfDiscoveredReplyContact;

  private final EntityInsertAdapter<ReplyEventMetadata> __insertAdapterOfReplyEventMetadata;

  public ContactReplyProfileDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfContactReplyProfile = new EntityInsertAdapter<ContactReplyProfile>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `contact_reply_profiles` (`id`,`platformPackage`,`identityKey`,`identityKind`,`displayName`,`mode`,`replyLanguage`,`tone`,`instructions`,`maxReplyCharacters`,`userConfirmedAutoReply`,`updatedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final ContactReplyProfile entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getPlatformPackage() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getPlatformPackage());
        }
        if (entity.getIdentityKey() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getIdentityKey());
        }
        if (entity.getIdentityKind() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getIdentityKind());
        }
        if (entity.getDisplayName() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getDisplayName());
        }
        if (entity.getMode() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getMode());
        }
        if (entity.getReplyLanguage() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getReplyLanguage());
        }
        if (entity.getTone() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getTone());
        }
        if (entity.getInstructions() == null) {
          statement.bindNull(9);
        } else {
          statement.bindText(9, entity.getInstructions());
        }
        statement.bindLong(10, entity.getMaxReplyCharacters());
        final int _tmp = entity.getUserConfirmedAutoReply() ? 1 : 0;
        statement.bindLong(11, _tmp);
        statement.bindLong(12, entity.getUpdatedAt());
      }
    };
    this.__insertAdapterOfDiscoveredReplyContact = new EntityInsertAdapter<DiscoveredReplyContact>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `discovered_reply_contacts` (`discoveryKey`,`platformPackage`,`identityKey`,`identityKind`,`displayName`,`lastSeenAt`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final DiscoveredReplyContact entity) {
        if (entity.getDiscoveryKey() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getDiscoveryKey());
        }
        if (entity.getPlatformPackage() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getPlatformPackage());
        }
        if (entity.getIdentityKey() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getIdentityKey());
        }
        if (entity.getIdentityKind() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getIdentityKind());
        }
        if (entity.getDisplayName() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getDisplayName());
        }
        statement.bindLong(6, entity.getLastSeenAt());
      }
    };
    this.__insertAdapterOfReplyEventMetadata = new EntityInsertAdapter<ReplyEventMetadata>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `reply_event_metadata` (`id`,`profileId`,`platformPackage`,`identityKey`,`eventToken`,`outcome`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final ReplyEventMetadata entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getProfileId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.getProfileId());
        }
        if (entity.getPlatformPackage() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getPlatformPackage());
        }
        if (entity.getIdentityKey() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getIdentityKey());
        }
        if (entity.getEventToken() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getEventToken());
        }
        if (entity.getOutcome() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getOutcome());
        }
        statement.bindLong(7, entity.getCreatedAt());
      }
    };
  }

  @Override
  public Object saveProfile(final ContactReplyProfile profile,
      final Continuation<? super Long> $completion) {
    if (profile == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfContactReplyProfile.insertAndReturnId(_connection, profile);
    }, $completion);
  }

  @Override
  public Object recordDiscoveredContact(final DiscoveredReplyContact contact,
      final Continuation<? super Unit> $completion) {
    if (contact == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfDiscoveredReplyContact.insert(_connection, contact);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object recordReplyEvent(final ReplyEventMetadata event,
      final Continuation<? super Unit> $completion) {
    if (event == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfReplyEventMetadata.insert(_connection, event);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<ContactReplyProfile>> observeProfiles() {
    final String _sql = "SELECT * FROM contact_reply_profiles ORDER BY displayName COLLATE NOCASE";
    return FlowUtil.createFlow(__db, false, new String[] {"contact_reply_profiles"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfPlatformPackage = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "platformPackage");
        final int _columnIndexOfIdentityKey = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "identityKey");
        final int _columnIndexOfIdentityKind = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "identityKind");
        final int _columnIndexOfDisplayName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "displayName");
        final int _columnIndexOfMode = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "mode");
        final int _columnIndexOfReplyLanguage = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "replyLanguage");
        final int _columnIndexOfTone = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "tone");
        final int _columnIndexOfInstructions = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "instructions");
        final int _columnIndexOfMaxReplyCharacters = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "maxReplyCharacters");
        final int _columnIndexOfUserConfirmedAutoReply = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userConfirmedAutoReply");
        final int _columnIndexOfUpdatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAt");
        final List<ContactReplyProfile> _result = new ArrayList<ContactReplyProfile>();
        while (_stmt.step()) {
          final ContactReplyProfile _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpPlatformPackage;
          if (_stmt.isNull(_columnIndexOfPlatformPackage)) {
            _tmpPlatformPackage = null;
          } else {
            _tmpPlatformPackage = _stmt.getText(_columnIndexOfPlatformPackage);
          }
          final String _tmpIdentityKey;
          if (_stmt.isNull(_columnIndexOfIdentityKey)) {
            _tmpIdentityKey = null;
          } else {
            _tmpIdentityKey = _stmt.getText(_columnIndexOfIdentityKey);
          }
          final String _tmpIdentityKind;
          if (_stmt.isNull(_columnIndexOfIdentityKind)) {
            _tmpIdentityKind = null;
          } else {
            _tmpIdentityKind = _stmt.getText(_columnIndexOfIdentityKind);
          }
          final String _tmpDisplayName;
          if (_stmt.isNull(_columnIndexOfDisplayName)) {
            _tmpDisplayName = null;
          } else {
            _tmpDisplayName = _stmt.getText(_columnIndexOfDisplayName);
          }
          final String _tmpMode;
          if (_stmt.isNull(_columnIndexOfMode)) {
            _tmpMode = null;
          } else {
            _tmpMode = _stmt.getText(_columnIndexOfMode);
          }
          final String _tmpReplyLanguage;
          if (_stmt.isNull(_columnIndexOfReplyLanguage)) {
            _tmpReplyLanguage = null;
          } else {
            _tmpReplyLanguage = _stmt.getText(_columnIndexOfReplyLanguage);
          }
          final String _tmpTone;
          if (_stmt.isNull(_columnIndexOfTone)) {
            _tmpTone = null;
          } else {
            _tmpTone = _stmt.getText(_columnIndexOfTone);
          }
          final String _tmpInstructions;
          if (_stmt.isNull(_columnIndexOfInstructions)) {
            _tmpInstructions = null;
          } else {
            _tmpInstructions = _stmt.getText(_columnIndexOfInstructions);
          }
          final int _tmpMaxReplyCharacters;
          _tmpMaxReplyCharacters = (int) (_stmt.getLong(_columnIndexOfMaxReplyCharacters));
          final boolean _tmpUserConfirmedAutoReply;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfUserConfirmedAutoReply));
          _tmpUserConfirmedAutoReply = _tmp != 0;
          final long _tmpUpdatedAt;
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt);
          _item = new ContactReplyProfile(_tmpId,_tmpPlatformPackage,_tmpIdentityKey,_tmpIdentityKind,_tmpDisplayName,_tmpMode,_tmpReplyLanguage,_tmpTone,_tmpInstructions,_tmpMaxReplyCharacters,_tmpUserConfirmedAutoReply,_tmpUpdatedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object findProfile(final String platformPackage, final String identityKey,
      final Continuation<? super ContactReplyProfile> $completion) {
    final String _sql = "SELECT * FROM contact_reply_profiles WHERE platformPackage = ? AND identityKey = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (platformPackage == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, platformPackage);
        }
        _argIndex = 2;
        if (identityKey == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, identityKey);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfPlatformPackage = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "platformPackage");
        final int _columnIndexOfIdentityKey = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "identityKey");
        final int _columnIndexOfIdentityKind = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "identityKind");
        final int _columnIndexOfDisplayName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "displayName");
        final int _columnIndexOfMode = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "mode");
        final int _columnIndexOfReplyLanguage = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "replyLanguage");
        final int _columnIndexOfTone = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "tone");
        final int _columnIndexOfInstructions = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "instructions");
        final int _columnIndexOfMaxReplyCharacters = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "maxReplyCharacters");
        final int _columnIndexOfUserConfirmedAutoReply = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userConfirmedAutoReply");
        final int _columnIndexOfUpdatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAt");
        final ContactReplyProfile _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpPlatformPackage;
          if (_stmt.isNull(_columnIndexOfPlatformPackage)) {
            _tmpPlatformPackage = null;
          } else {
            _tmpPlatformPackage = _stmt.getText(_columnIndexOfPlatformPackage);
          }
          final String _tmpIdentityKey;
          if (_stmt.isNull(_columnIndexOfIdentityKey)) {
            _tmpIdentityKey = null;
          } else {
            _tmpIdentityKey = _stmt.getText(_columnIndexOfIdentityKey);
          }
          final String _tmpIdentityKind;
          if (_stmt.isNull(_columnIndexOfIdentityKind)) {
            _tmpIdentityKind = null;
          } else {
            _tmpIdentityKind = _stmt.getText(_columnIndexOfIdentityKind);
          }
          final String _tmpDisplayName;
          if (_stmt.isNull(_columnIndexOfDisplayName)) {
            _tmpDisplayName = null;
          } else {
            _tmpDisplayName = _stmt.getText(_columnIndexOfDisplayName);
          }
          final String _tmpMode;
          if (_stmt.isNull(_columnIndexOfMode)) {
            _tmpMode = null;
          } else {
            _tmpMode = _stmt.getText(_columnIndexOfMode);
          }
          final String _tmpReplyLanguage;
          if (_stmt.isNull(_columnIndexOfReplyLanguage)) {
            _tmpReplyLanguage = null;
          } else {
            _tmpReplyLanguage = _stmt.getText(_columnIndexOfReplyLanguage);
          }
          final String _tmpTone;
          if (_stmt.isNull(_columnIndexOfTone)) {
            _tmpTone = null;
          } else {
            _tmpTone = _stmt.getText(_columnIndexOfTone);
          }
          final String _tmpInstructions;
          if (_stmt.isNull(_columnIndexOfInstructions)) {
            _tmpInstructions = null;
          } else {
            _tmpInstructions = _stmt.getText(_columnIndexOfInstructions);
          }
          final int _tmpMaxReplyCharacters;
          _tmpMaxReplyCharacters = (int) (_stmt.getLong(_columnIndexOfMaxReplyCharacters));
          final boolean _tmpUserConfirmedAutoReply;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfUserConfirmedAutoReply));
          _tmpUserConfirmedAutoReply = _tmp != 0;
          final long _tmpUpdatedAt;
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt);
          _result = new ContactReplyProfile(_tmpId,_tmpPlatformPackage,_tmpIdentityKey,_tmpIdentityKind,_tmpDisplayName,_tmpMode,_tmpReplyLanguage,_tmpTone,_tmpInstructions,_tmpMaxReplyCharacters,_tmpUserConfirmedAutoReply,_tmpUpdatedAt);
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
  public Flow<List<DiscoveredReplyContact>> observeDiscoveredContacts() {
    final String _sql = "SELECT * FROM discovered_reply_contacts ORDER BY lastSeenAt DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"discovered_reply_contacts"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfDiscoveryKey = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "discoveryKey");
        final int _columnIndexOfPlatformPackage = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "platformPackage");
        final int _columnIndexOfIdentityKey = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "identityKey");
        final int _columnIndexOfIdentityKind = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "identityKind");
        final int _columnIndexOfDisplayName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "displayName");
        final int _columnIndexOfLastSeenAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lastSeenAt");
        final List<DiscoveredReplyContact> _result = new ArrayList<DiscoveredReplyContact>();
        while (_stmt.step()) {
          final DiscoveredReplyContact _item;
          final String _tmpDiscoveryKey;
          if (_stmt.isNull(_columnIndexOfDiscoveryKey)) {
            _tmpDiscoveryKey = null;
          } else {
            _tmpDiscoveryKey = _stmt.getText(_columnIndexOfDiscoveryKey);
          }
          final String _tmpPlatformPackage;
          if (_stmt.isNull(_columnIndexOfPlatformPackage)) {
            _tmpPlatformPackage = null;
          } else {
            _tmpPlatformPackage = _stmt.getText(_columnIndexOfPlatformPackage);
          }
          final String _tmpIdentityKey;
          if (_stmt.isNull(_columnIndexOfIdentityKey)) {
            _tmpIdentityKey = null;
          } else {
            _tmpIdentityKey = _stmt.getText(_columnIndexOfIdentityKey);
          }
          final String _tmpIdentityKind;
          if (_stmt.isNull(_columnIndexOfIdentityKind)) {
            _tmpIdentityKind = null;
          } else {
            _tmpIdentityKind = _stmt.getText(_columnIndexOfIdentityKind);
          }
          final String _tmpDisplayName;
          if (_stmt.isNull(_columnIndexOfDisplayName)) {
            _tmpDisplayName = null;
          } else {
            _tmpDisplayName = _stmt.getText(_columnIndexOfDisplayName);
          }
          final long _tmpLastSeenAt;
          _tmpLastSeenAt = _stmt.getLong(_columnIndexOfLastSeenAt);
          _item = new DiscoveredReplyContact(_tmpDiscoveryKey,_tmpPlatformPackage,_tmpIdentityKey,_tmpIdentityKind,_tmpDisplayName,_tmpLastSeenAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object deleteProfile(final long profileId, final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM contact_reply_profiles WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, profileId);
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteReplyEventsBefore(final long before,
      final Continuation<? super Integer> $completion) {
    final String _sql = "DELETE FROM reply_event_metadata WHERE createdAt < ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, before);
        _stmt.step();
        return SQLiteConnectionUtil.getTotalChangedRows(_connection);
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object clearProfiles(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM contact_reply_profiles";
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

  @Override
  public Object clearDiscoveredContacts(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM discovered_reply_contacts";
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

  @Override
  public Object clearReplyEvents(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM reply_event_metadata";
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
