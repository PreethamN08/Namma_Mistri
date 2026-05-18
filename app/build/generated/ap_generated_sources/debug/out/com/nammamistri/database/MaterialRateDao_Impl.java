package com.nammamistri.database;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class MaterialRateDao_Impl implements MaterialRateDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MaterialRate> __insertionAdapterOfMaterialRate;

  private final EntityDeletionOrUpdateAdapter<MaterialRate> __deletionAdapterOfMaterialRate;

  private final EntityDeletionOrUpdateAdapter<MaterialRate> __updateAdapterOfMaterialRate;

  public MaterialRateDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMaterialRate = new EntityInsertionAdapter<MaterialRate>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `material_rates` (`id`,`materialName`,`rate`,`unit`,`lastUpdated`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final MaterialRate entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getMaterialName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getMaterialName());
        }
        statement.bindDouble(3, entity.getRate());
        if (entity.getUnit() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getUnit());
        }
        if (entity.getLastUpdated() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getLastUpdated());
        }
      }
    };
    this.__deletionAdapterOfMaterialRate = new EntityDeletionOrUpdateAdapter<MaterialRate>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `material_rates` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final MaterialRate entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfMaterialRate = new EntityDeletionOrUpdateAdapter<MaterialRate>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `material_rates` SET `id` = ?,`materialName` = ?,`rate` = ?,`unit` = ?,`lastUpdated` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final MaterialRate entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getMaterialName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getMaterialName());
        }
        statement.bindDouble(3, entity.getRate());
        if (entity.getUnit() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getUnit());
        }
        if (entity.getLastUpdated() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getLastUpdated());
        }
        statement.bindLong(6, entity.getId());
      }
    };
  }

  @Override
  public long insertRate(final MaterialRate rate) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfMaterialRate.insertAndReturnId(rate);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteRate(final MaterialRate rate) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfMaterialRate.handle(rate);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateRate(final MaterialRate rate) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfMaterialRate.handle(rate);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<MaterialRate> getAllRates() {
    final String _sql = "SELECT * FROM material_rates ORDER BY materialName ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfMaterialName = CursorUtil.getColumnIndexOrThrow(_cursor, "materialName");
      final int _cursorIndexOfRate = CursorUtil.getColumnIndexOrThrow(_cursor, "rate");
      final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
      final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
      final List<MaterialRate> _result = new ArrayList<MaterialRate>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final MaterialRate _item;
        final String _tmpMaterialName;
        if (_cursor.isNull(_cursorIndexOfMaterialName)) {
          _tmpMaterialName = null;
        } else {
          _tmpMaterialName = _cursor.getString(_cursorIndexOfMaterialName);
        }
        final double _tmpRate;
        _tmpRate = _cursor.getDouble(_cursorIndexOfRate);
        final String _tmpUnit;
        if (_cursor.isNull(_cursorIndexOfUnit)) {
          _tmpUnit = null;
        } else {
          _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
        }
        final String _tmpLastUpdated;
        if (_cursor.isNull(_cursorIndexOfLastUpdated)) {
          _tmpLastUpdated = null;
        } else {
          _tmpLastUpdated = _cursor.getString(_cursorIndexOfLastUpdated);
        }
        _item = new MaterialRate(_tmpMaterialName,_tmpRate,_tmpUnit,_tmpLastUpdated);
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public MaterialRate getRateByName(final String name) {
    final String _sql = "SELECT * FROM material_rates WHERE materialName = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (name == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, name);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfMaterialName = CursorUtil.getColumnIndexOrThrow(_cursor, "materialName");
      final int _cursorIndexOfRate = CursorUtil.getColumnIndexOrThrow(_cursor, "rate");
      final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
      final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
      final MaterialRate _result;
      if (_cursor.moveToFirst()) {
        final String _tmpMaterialName;
        if (_cursor.isNull(_cursorIndexOfMaterialName)) {
          _tmpMaterialName = null;
        } else {
          _tmpMaterialName = _cursor.getString(_cursorIndexOfMaterialName);
        }
        final double _tmpRate;
        _tmpRate = _cursor.getDouble(_cursorIndexOfRate);
        final String _tmpUnit;
        if (_cursor.isNull(_cursorIndexOfUnit)) {
          _tmpUnit = null;
        } else {
          _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
        }
        final String _tmpLastUpdated;
        if (_cursor.isNull(_cursorIndexOfLastUpdated)) {
          _tmpLastUpdated = null;
        } else {
          _tmpLastUpdated = _cursor.getString(_cursorIndexOfLastUpdated);
        }
        _result = new MaterialRate(_tmpMaterialName,_tmpRate,_tmpUnit,_tmpLastUpdated);
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public int getRateCount() {
    final String _sql = "SELECT COUNT(*) FROM material_rates";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
