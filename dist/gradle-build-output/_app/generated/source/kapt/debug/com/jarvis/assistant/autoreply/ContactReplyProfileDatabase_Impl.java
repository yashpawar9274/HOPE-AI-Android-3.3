package com.jarvis.assistant.autoreply;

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
public final class ContactReplyProfileDatabase_Impl extends ContactReplyProfileDatabase {
  private volatile ContactReplyProfileDao _contactReplyProfileDao;

  @Override
  @NonNull
  protected RoomOpenDelegate createOpenDelegate() {
    final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(1, "e40529f9deb818b900f4fd6c8f89ba22", "b948f8fd119e5f1ca9e1edba7be75234") {
      @Override
      public void createAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `contact_reply_profiles` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `platformPackage` TEXT NOT NULL, `identityKey` TEXT NOT NULL, `identityKind` TEXT NOT NULL, `displayName` TEXT NOT NULL, `mode` TEXT NOT NULL, `replyLanguage` TEXT NOT NULL, `tone` TEXT NOT NULL, `instructions` TEXT NOT NULL, `maxReplyCharacters` INTEGER NOT NULL, `userConfirmedAutoReply` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_contact_reply_profiles_platformPackage_identityKey` ON `contact_reply_profiles` (`platformPackage`, `identityKey`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `discovered_reply_contacts` (`discoveryKey` TEXT NOT NULL, `platformPackage` TEXT NOT NULL, `identityKey` TEXT NOT NULL, `identityKind` TEXT NOT NULL, `displayName` TEXT NOT NULL, `lastSeenAt` INTEGER NOT NULL, PRIMARY KEY(`discoveryKey`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `reply_event_metadata` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `profileId` INTEGER, `platformPackage` TEXT NOT NULL, `identityKey` TEXT NOT NULL, `eventToken` TEXT NOT NULL, `outcome` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e40529f9deb818b900f4fd6c8f89ba22')");
      }

      @Override
      public void dropAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `contact_reply_profiles`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `discovered_reply_contacts`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `reply_event_metadata`");
      }

      @Override
      public void onCreate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      public void onOpen(@NonNull final SQLiteConnection connection) {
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
        final Map<String, TableInfo.Column> _columnsContactReplyProfiles = new HashMap<String, TableInfo.Column>(12);
        _columnsContactReplyProfiles.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContactReplyProfiles.put("platformPackage", new TableInfo.Column("platformPackage", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContactReplyProfiles.put("identityKey", new TableInfo.Column("identityKey", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContactReplyProfiles.put("identityKind", new TableInfo.Column("identityKind", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContactReplyProfiles.put("displayName", new TableInfo.Column("displayName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContactReplyProfiles.put("mode", new TableInfo.Column("mode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContactReplyProfiles.put("replyLanguage", new TableInfo.Column("replyLanguage", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContactReplyProfiles.put("tone", new TableInfo.Column("tone", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContactReplyProfiles.put("instructions", new TableInfo.Column("instructions", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContactReplyProfiles.put("maxReplyCharacters", new TableInfo.Column("maxReplyCharacters", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContactReplyProfiles.put("userConfirmedAutoReply", new TableInfo.Column("userConfirmedAutoReply", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContactReplyProfiles.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysContactReplyProfiles = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesContactReplyProfiles = new HashSet<TableInfo.Index>(1);
        _indicesContactReplyProfiles.add(new TableInfo.Index("index_contact_reply_profiles_platformPackage_identityKey", true, Arrays.asList("platformPackage", "identityKey"), Arrays.asList("ASC", "ASC")));
        final TableInfo _infoContactReplyProfiles = new TableInfo("contact_reply_profiles", _columnsContactReplyProfiles, _foreignKeysContactReplyProfiles, _indicesContactReplyProfiles);
        final TableInfo _existingContactReplyProfiles = TableInfo.read(connection, "contact_reply_profiles");
        if (!_infoContactReplyProfiles.equals(_existingContactReplyProfiles)) {
          return new RoomOpenDelegate.ValidationResult(false, "contact_reply_profiles(com.jarvis.assistant.autoreply.ContactReplyProfile).\n"
                  + " Expected:\n" + _infoContactReplyProfiles + "\n"
                  + " Found:\n" + _existingContactReplyProfiles);
        }
        final Map<String, TableInfo.Column> _columnsDiscoveredReplyContacts = new HashMap<String, TableInfo.Column>(6);
        _columnsDiscoveredReplyContacts.put("discoveryKey", new TableInfo.Column("discoveryKey", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDiscoveredReplyContacts.put("platformPackage", new TableInfo.Column("platformPackage", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDiscoveredReplyContacts.put("identityKey", new TableInfo.Column("identityKey", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDiscoveredReplyContacts.put("identityKind", new TableInfo.Column("identityKind", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDiscoveredReplyContacts.put("displayName", new TableInfo.Column("displayName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDiscoveredReplyContacts.put("lastSeenAt", new TableInfo.Column("lastSeenAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysDiscoveredReplyContacts = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesDiscoveredReplyContacts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDiscoveredReplyContacts = new TableInfo("discovered_reply_contacts", _columnsDiscoveredReplyContacts, _foreignKeysDiscoveredReplyContacts, _indicesDiscoveredReplyContacts);
        final TableInfo _existingDiscoveredReplyContacts = TableInfo.read(connection, "discovered_reply_contacts");
        if (!_infoDiscoveredReplyContacts.equals(_existingDiscoveredReplyContacts)) {
          return new RoomOpenDelegate.ValidationResult(false, "discovered_reply_contacts(com.jarvis.assistant.autoreply.DiscoveredReplyContact).\n"
                  + " Expected:\n" + _infoDiscoveredReplyContacts + "\n"
                  + " Found:\n" + _existingDiscoveredReplyContacts);
        }
        final Map<String, TableInfo.Column> _columnsReplyEventMetadata = new HashMap<String, TableInfo.Column>(7);
        _columnsReplyEventMetadata.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReplyEventMetadata.put("profileId", new TableInfo.Column("profileId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReplyEventMetadata.put("platformPackage", new TableInfo.Column("platformPackage", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReplyEventMetadata.put("identityKey", new TableInfo.Column("identityKey", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReplyEventMetadata.put("eventToken", new TableInfo.Column("eventToken", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReplyEventMetadata.put("outcome", new TableInfo.Column("outcome", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReplyEventMetadata.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysReplyEventMetadata = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesReplyEventMetadata = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoReplyEventMetadata = new TableInfo("reply_event_metadata", _columnsReplyEventMetadata, _foreignKeysReplyEventMetadata, _indicesReplyEventMetadata);
        final TableInfo _existingReplyEventMetadata = TableInfo.read(connection, "reply_event_metadata");
        if (!_infoReplyEventMetadata.equals(_existingReplyEventMetadata)) {
          return new RoomOpenDelegate.ValidationResult(false, "reply_event_metadata(com.jarvis.assistant.autoreply.ReplyEventMetadata).\n"
                  + " Expected:\n" + _infoReplyEventMetadata + "\n"
                  + " Found:\n" + _existingReplyEventMetadata);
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
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "contact_reply_profiles", "discovered_reply_contacts", "reply_event_metadata");
  }

  @Override
  public void clearAllTables() {
    super.performClear(false, "contact_reply_profiles", "discovered_reply_contacts", "reply_event_metadata");
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(ContactReplyProfileDao.class, ContactReplyProfileDao_Impl.getRequiredConverters());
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
  public ContactReplyProfileDao profileDao() {
    if (_contactReplyProfileDao != null) {
      return _contactReplyProfileDao;
    } else {
      synchronized(this) {
        if(_contactReplyProfileDao == null) {
          _contactReplyProfileDao = new ContactReplyProfileDao_Impl(this);
        }
        return _contactReplyProfileDao;
      }
    }
  }
}
