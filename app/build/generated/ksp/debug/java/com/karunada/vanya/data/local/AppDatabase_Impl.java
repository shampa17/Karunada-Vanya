package com.karunada.vanya.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile WildlifeDao _wildlifeDao;

  private volatile CachedAlertDao _cachedAlertDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `wildlife_species` (`id` TEXT NOT NULL, `category` TEXT NOT NULL, `kannadaName` TEXT NOT NULL, `englishName` TEXT NOT NULL, `scientificName` TEXT NOT NULL, `habitat` TEXT NOT NULL, `ecologicalImportance` TEXT NOT NULL, `funFactsJson` TEXT NOT NULL, `conservationStatus` TEXT NOT NULL, `imageUrl` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `cached_alerts` (`id` TEXT NOT NULL, `animalTypeKey` TEXT NOT NULL, `village` TEXT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `timestampMillis` INTEGER NOT NULL, `severityKey` TEXT NOT NULL, `imageUrl` TEXT, `description` TEXT NOT NULL, `reporterName` TEXT NOT NULL, `cachedAtMillis` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b02285b813881b5f5f04294a8e60c3bf')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `wildlife_species`");
        db.execSQL("DROP TABLE IF EXISTS `cached_alerts`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsWildlifeSpecies = new HashMap<String, TableInfo.Column>(10);
        _columnsWildlifeSpecies.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeSpecies.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeSpecies.put("kannadaName", new TableInfo.Column("kannadaName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeSpecies.put("englishName", new TableInfo.Column("englishName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeSpecies.put("scientificName", new TableInfo.Column("scientificName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeSpecies.put("habitat", new TableInfo.Column("habitat", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeSpecies.put("ecologicalImportance", new TableInfo.Column("ecologicalImportance", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeSpecies.put("funFactsJson", new TableInfo.Column("funFactsJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeSpecies.put("conservationStatus", new TableInfo.Column("conservationStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeSpecies.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWildlifeSpecies = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWildlifeSpecies = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWildlifeSpecies = new TableInfo("wildlife_species", _columnsWildlifeSpecies, _foreignKeysWildlifeSpecies, _indicesWildlifeSpecies);
        final TableInfo _existingWildlifeSpecies = TableInfo.read(db, "wildlife_species");
        if (!_infoWildlifeSpecies.equals(_existingWildlifeSpecies)) {
          return new RoomOpenHelper.ValidationResult(false, "wildlife_species(com.karunada.vanya.data.local.entity.WildlifeEntity).\n"
                  + " Expected:\n" + _infoWildlifeSpecies + "\n"
                  + " Found:\n" + _existingWildlifeSpecies);
        }
        final HashMap<String, TableInfo.Column> _columnsCachedAlerts = new HashMap<String, TableInfo.Column>(11);
        _columnsCachedAlerts.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCachedAlerts.put("animalTypeKey", new TableInfo.Column("animalTypeKey", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCachedAlerts.put("village", new TableInfo.Column("village", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCachedAlerts.put("latitude", new TableInfo.Column("latitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCachedAlerts.put("longitude", new TableInfo.Column("longitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCachedAlerts.put("timestampMillis", new TableInfo.Column("timestampMillis", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCachedAlerts.put("severityKey", new TableInfo.Column("severityKey", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCachedAlerts.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCachedAlerts.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCachedAlerts.put("reporterName", new TableInfo.Column("reporterName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCachedAlerts.put("cachedAtMillis", new TableInfo.Column("cachedAtMillis", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCachedAlerts = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCachedAlerts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCachedAlerts = new TableInfo("cached_alerts", _columnsCachedAlerts, _foreignKeysCachedAlerts, _indicesCachedAlerts);
        final TableInfo _existingCachedAlerts = TableInfo.read(db, "cached_alerts");
        if (!_infoCachedAlerts.equals(_existingCachedAlerts)) {
          return new RoomOpenHelper.ValidationResult(false, "cached_alerts(com.karunada.vanya.data.local.entity.CachedAlertEntity).\n"
                  + " Expected:\n" + _infoCachedAlerts + "\n"
                  + " Found:\n" + _existingCachedAlerts);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "b02285b813881b5f5f04294a8e60c3bf", "856ab633f0265a7cb54d9b6f9eeccdaa");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "wildlife_species","cached_alerts");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `wildlife_species`");
      _db.execSQL("DELETE FROM `cached_alerts`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(WildlifeDao.class, WildlifeDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CachedAlertDao.class, CachedAlertDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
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
  public WildlifeDao wildlifeDao() {
    if (_wildlifeDao != null) {
      return _wildlifeDao;
    } else {
      synchronized(this) {
        if(_wildlifeDao == null) {
          _wildlifeDao = new WildlifeDao_Impl(this);
        }
        return _wildlifeDao;
      }
    }
  }

  @Override
  public CachedAlertDao cachedAlertDao() {
    if (_cachedAlertDao != null) {
      return _cachedAlertDao;
    } else {
      synchronized(this) {
        if(_cachedAlertDao == null) {
          _cachedAlertDao = new CachedAlertDao_Impl(this);
        }
        return _cachedAlertDao;
      }
    }
  }
}
