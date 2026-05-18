package com.nammamistri.database;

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
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile WorkerDao _workerDao;

  private volatile WageEntryDao _wageEntryDao;

  private volatile MaterialRateDao _materialRateDao;

  private volatile SitePhotoDao _sitePhotoDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `workers` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `dailyWage` REAL NOT NULL, `phone` TEXT, `role` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `wage_entries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workerId` INTEGER NOT NULL, `date` TEXT, `present` INTEGER NOT NULL, `amountPaid` REAL NOT NULL, `notes` TEXT, FOREIGN KEY(`workerId`) REFERENCES `workers`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_wage_entries_workerId` ON `wage_entries` (`workerId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `material_rates` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `materialName` TEXT, `rate` REAL NOT NULL, `unit` TEXT, `lastUpdated` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `site_photos` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `filePath` TEXT, `caption` TEXT, `dateTaken` TEXT, `category` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0794011fbcb8f0cba57f0b8af0144492')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `workers`");
        db.execSQL("DROP TABLE IF EXISTS `wage_entries`");
        db.execSQL("DROP TABLE IF EXISTS `material_rates`");
        db.execSQL("DROP TABLE IF EXISTS `site_photos`");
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
        db.execSQL("PRAGMA foreign_keys = ON");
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
        final HashMap<String, TableInfo.Column> _columnsWorkers = new HashMap<String, TableInfo.Column>(5);
        _columnsWorkers.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("dailyWage", new TableInfo.Column("dailyWage", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("phone", new TableInfo.Column("phone", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("role", new TableInfo.Column("role", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWorkers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWorkers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWorkers = new TableInfo("workers", _columnsWorkers, _foreignKeysWorkers, _indicesWorkers);
        final TableInfo _existingWorkers = TableInfo.read(db, "workers");
        if (!_infoWorkers.equals(_existingWorkers)) {
          return new RoomOpenHelper.ValidationResult(false, "workers(com.nammamistri.database.Worker).\n"
                  + " Expected:\n" + _infoWorkers + "\n"
                  + " Found:\n" + _existingWorkers);
        }
        final HashMap<String, TableInfo.Column> _columnsWageEntries = new HashMap<String, TableInfo.Column>(6);
        _columnsWageEntries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWageEntries.put("workerId", new TableInfo.Column("workerId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWageEntries.put("date", new TableInfo.Column("date", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWageEntries.put("present", new TableInfo.Column("present", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWageEntries.put("amountPaid", new TableInfo.Column("amountPaid", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWageEntries.put("notes", new TableInfo.Column("notes", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWageEntries = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysWageEntries.add(new TableInfo.ForeignKey("workers", "CASCADE", "NO ACTION", Arrays.asList("workerId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesWageEntries = new HashSet<TableInfo.Index>(1);
        _indicesWageEntries.add(new TableInfo.Index("index_wage_entries_workerId", false, Arrays.asList("workerId"), Arrays.asList("ASC")));
        final TableInfo _infoWageEntries = new TableInfo("wage_entries", _columnsWageEntries, _foreignKeysWageEntries, _indicesWageEntries);
        final TableInfo _existingWageEntries = TableInfo.read(db, "wage_entries");
        if (!_infoWageEntries.equals(_existingWageEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "wage_entries(com.nammamistri.database.WageEntry).\n"
                  + " Expected:\n" + _infoWageEntries + "\n"
                  + " Found:\n" + _existingWageEntries);
        }
        final HashMap<String, TableInfo.Column> _columnsMaterialRates = new HashMap<String, TableInfo.Column>(5);
        _columnsMaterialRates.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMaterialRates.put("materialName", new TableInfo.Column("materialName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMaterialRates.put("rate", new TableInfo.Column("rate", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMaterialRates.put("unit", new TableInfo.Column("unit", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMaterialRates.put("lastUpdated", new TableInfo.Column("lastUpdated", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMaterialRates = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMaterialRates = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMaterialRates = new TableInfo("material_rates", _columnsMaterialRates, _foreignKeysMaterialRates, _indicesMaterialRates);
        final TableInfo _existingMaterialRates = TableInfo.read(db, "material_rates");
        if (!_infoMaterialRates.equals(_existingMaterialRates)) {
          return new RoomOpenHelper.ValidationResult(false, "material_rates(com.nammamistri.database.MaterialRate).\n"
                  + " Expected:\n" + _infoMaterialRates + "\n"
                  + " Found:\n" + _existingMaterialRates);
        }
        final HashMap<String, TableInfo.Column> _columnsSitePhotos = new HashMap<String, TableInfo.Column>(5);
        _columnsSitePhotos.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSitePhotos.put("filePath", new TableInfo.Column("filePath", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSitePhotos.put("caption", new TableInfo.Column("caption", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSitePhotos.put("dateTaken", new TableInfo.Column("dateTaken", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSitePhotos.put("category", new TableInfo.Column("category", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSitePhotos = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSitePhotos = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSitePhotos = new TableInfo("site_photos", _columnsSitePhotos, _foreignKeysSitePhotos, _indicesSitePhotos);
        final TableInfo _existingSitePhotos = TableInfo.read(db, "site_photos");
        if (!_infoSitePhotos.equals(_existingSitePhotos)) {
          return new RoomOpenHelper.ValidationResult(false, "site_photos(com.nammamistri.database.SitePhoto).\n"
                  + " Expected:\n" + _infoSitePhotos + "\n"
                  + " Found:\n" + _existingSitePhotos);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "0794011fbcb8f0cba57f0b8af0144492", "52a2c80ef2b41ce51a8b6a4b27c24bb0");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "workers","wage_entries","material_rates","site_photos");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `workers`");
      _db.execSQL("DELETE FROM `wage_entries`");
      _db.execSQL("DELETE FROM `material_rates`");
      _db.execSQL("DELETE FROM `site_photos`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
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
    _typeConvertersMap.put(WorkerDao.class, WorkerDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(WageEntryDao.class, WageEntryDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MaterialRateDao.class, MaterialRateDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SitePhotoDao.class, SitePhotoDao_Impl.getRequiredConverters());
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
  public WorkerDao workerDao() {
    if (_workerDao != null) {
      return _workerDao;
    } else {
      synchronized(this) {
        if(_workerDao == null) {
          _workerDao = new WorkerDao_Impl(this);
        }
        return _workerDao;
      }
    }
  }

  @Override
  public WageEntryDao wageEntryDao() {
    if (_wageEntryDao != null) {
      return _wageEntryDao;
    } else {
      synchronized(this) {
        if(_wageEntryDao == null) {
          _wageEntryDao = new WageEntryDao_Impl(this);
        }
        return _wageEntryDao;
      }
    }
  }

  @Override
  public MaterialRateDao materialRateDao() {
    if (_materialRateDao != null) {
      return _materialRateDao;
    } else {
      synchronized(this) {
        if(_materialRateDao == null) {
          _materialRateDao = new MaterialRateDao_Impl(this);
        }
        return _materialRateDao;
      }
    }
  }

  @Override
  public SitePhotoDao sitePhotoDao() {
    if (_sitePhotoDao != null) {
      return _sitePhotoDao;
    } else {
      synchronized(this) {
        if(_sitePhotoDao == null) {
          _sitePhotoDao = new SitePhotoDao_Impl(this);
        }
        return _sitePhotoDao;
      }
    }
  }
}
