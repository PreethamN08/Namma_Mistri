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
public final class WageEntryDao_Impl implements WageEntryDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<WageEntry> __insertionAdapterOfWageEntry;

  private final EntityDeletionOrUpdateAdapter<WageEntry> __deletionAdapterOfWageEntry;

  private final EntityDeletionOrUpdateAdapter<WageEntry> __updateAdapterOfWageEntry;

  public WageEntryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWageEntry = new EntityInsertionAdapter<WageEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `wage_entries` (`id`,`workerId`,`date`,`present`,`amountPaid`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final WageEntry entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getWorkerId());
        if (entity.getDate() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDate());
        }
        final int _tmp = entity.isPresent() ? 1 : 0;
        statement.bindLong(4, _tmp);
        statement.bindDouble(5, entity.getAmountPaid());
        if (entity.getNotes() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getNotes());
        }
      }
    };
    this.__deletionAdapterOfWageEntry = new EntityDeletionOrUpdateAdapter<WageEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `wage_entries` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final WageEntry entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfWageEntry = new EntityDeletionOrUpdateAdapter<WageEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `wage_entries` SET `id` = ?,`workerId` = ?,`date` = ?,`present` = ?,`amountPaid` = ?,`notes` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final WageEntry entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getWorkerId());
        if (entity.getDate() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDate());
        }
        final int _tmp = entity.isPresent() ? 1 : 0;
        statement.bindLong(4, _tmp);
        statement.bindDouble(5, entity.getAmountPaid());
        if (entity.getNotes() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getNotes());
        }
        statement.bindLong(7, entity.getId());
      }
    };
  }

  @Override
  public long insertWageEntry(final WageEntry wageEntry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfWageEntry.insertAndReturnId(wageEntry);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteWageEntry(final WageEntry wageEntry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfWageEntry.handle(wageEntry);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateWageEntry(final WageEntry wageEntry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfWageEntry.handle(wageEntry);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<WageEntry> getEntriesForWorker(final int workerId) {
    final String _sql = "SELECT * FROM wage_entries WHERE workerId = ? ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, workerId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
      final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
      final int _cursorIndexOfPresent = CursorUtil.getColumnIndexOrThrow(_cursor, "present");
      final int _cursorIndexOfAmountPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "amountPaid");
      final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
      final List<WageEntry> _result = new ArrayList<WageEntry>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final WageEntry _item;
        final int _tmpWorkerId;
        _tmpWorkerId = _cursor.getInt(_cursorIndexOfWorkerId);
        final String _tmpDate;
        if (_cursor.isNull(_cursorIndexOfDate)) {
          _tmpDate = null;
        } else {
          _tmpDate = _cursor.getString(_cursorIndexOfDate);
        }
        final boolean _tmpPresent;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfPresent);
        _tmpPresent = _tmp != 0;
        final double _tmpAmountPaid;
        _tmpAmountPaid = _cursor.getDouble(_cursorIndexOfAmountPaid);
        final String _tmpNotes;
        if (_cursor.isNull(_cursorIndexOfNotes)) {
          _tmpNotes = null;
        } else {
          _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
        }
        _item = new WageEntry(_tmpWorkerId,_tmpDate,_tmpPresent,_tmpAmountPaid,_tmpNotes);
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
  public List<WageEntry> getAllEntries() {
    final String _sql = "SELECT * FROM wage_entries ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
      final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
      final int _cursorIndexOfPresent = CursorUtil.getColumnIndexOrThrow(_cursor, "present");
      final int _cursorIndexOfAmountPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "amountPaid");
      final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
      final List<WageEntry> _result = new ArrayList<WageEntry>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final WageEntry _item;
        final int _tmpWorkerId;
        _tmpWorkerId = _cursor.getInt(_cursorIndexOfWorkerId);
        final String _tmpDate;
        if (_cursor.isNull(_cursorIndexOfDate)) {
          _tmpDate = null;
        } else {
          _tmpDate = _cursor.getString(_cursorIndexOfDate);
        }
        final boolean _tmpPresent;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfPresent);
        _tmpPresent = _tmp != 0;
        final double _tmpAmountPaid;
        _tmpAmountPaid = _cursor.getDouble(_cursorIndexOfAmountPaid);
        final String _tmpNotes;
        if (_cursor.isNull(_cursorIndexOfNotes)) {
          _tmpNotes = null;
        } else {
          _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
        }
        _item = new WageEntry(_tmpWorkerId,_tmpDate,_tmpPresent,_tmpAmountPaid,_tmpNotes);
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
  public int getTotalDaysPresent(final int workerId) {
    final String _sql = "SELECT COUNT(*) FROM wage_entries WHERE workerId = ? AND present = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, workerId);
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

  @Override
  public double getTotalAmountPaid(final int workerId) {
    final String _sql = "SELECT COALESCE(SUM(amountPaid), 0) FROM wage_entries WHERE workerId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, workerId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final double _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getDouble(0);
      } else {
        _result = 0.0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<WageEntry> getEntriesForDateRange(final int workerId, final String startDate,
      final String endDate) {
    final String _sql = "SELECT * FROM wage_entries WHERE workerId = ? AND date BETWEEN ? AND ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, workerId);
    _argIndex = 2;
    if (startDate == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, startDate);
    }
    _argIndex = 3;
    if (endDate == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, endDate);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
      final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
      final int _cursorIndexOfPresent = CursorUtil.getColumnIndexOrThrow(_cursor, "present");
      final int _cursorIndexOfAmountPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "amountPaid");
      final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
      final List<WageEntry> _result = new ArrayList<WageEntry>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final WageEntry _item;
        final int _tmpWorkerId;
        _tmpWorkerId = _cursor.getInt(_cursorIndexOfWorkerId);
        final String _tmpDate;
        if (_cursor.isNull(_cursorIndexOfDate)) {
          _tmpDate = null;
        } else {
          _tmpDate = _cursor.getString(_cursorIndexOfDate);
        }
        final boolean _tmpPresent;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfPresent);
        _tmpPresent = _tmp != 0;
        final double _tmpAmountPaid;
        _tmpAmountPaid = _cursor.getDouble(_cursorIndexOfAmountPaid);
        final String _tmpNotes;
        if (_cursor.isNull(_cursorIndexOfNotes)) {
          _tmpNotes = null;
        } else {
          _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
        }
        _item = new WageEntry(_tmpWorkerId,_tmpDate,_tmpPresent,_tmpAmountPaid,_tmpNotes);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
