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
public final class SitePhotoDao_Impl implements SitePhotoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SitePhoto> __insertionAdapterOfSitePhoto;

  private final EntityDeletionOrUpdateAdapter<SitePhoto> __deletionAdapterOfSitePhoto;

  private final EntityDeletionOrUpdateAdapter<SitePhoto> __updateAdapterOfSitePhoto;

  public SitePhotoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSitePhoto = new EntityInsertionAdapter<SitePhoto>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `site_photos` (`id`,`filePath`,`caption`,`dateTaken`,`category`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final SitePhoto entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getFilePath() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getFilePath());
        }
        if (entity.getCaption() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getCaption());
        }
        if (entity.getDateTaken() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getDateTaken());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getCategory());
        }
      }
    };
    this.__deletionAdapterOfSitePhoto = new EntityDeletionOrUpdateAdapter<SitePhoto>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `site_photos` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final SitePhoto entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfSitePhoto = new EntityDeletionOrUpdateAdapter<SitePhoto>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `site_photos` SET `id` = ?,`filePath` = ?,`caption` = ?,`dateTaken` = ?,`category` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final SitePhoto entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getFilePath() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getFilePath());
        }
        if (entity.getCaption() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getCaption());
        }
        if (entity.getDateTaken() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getDateTaken());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getCategory());
        }
        statement.bindLong(6, entity.getId());
      }
    };
  }

  @Override
  public long insertPhoto(final SitePhoto photo) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfSitePhoto.insertAndReturnId(photo);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deletePhoto(final SitePhoto photo) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfSitePhoto.handle(photo);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updatePhoto(final SitePhoto photo) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfSitePhoto.handle(photo);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<SitePhoto> getAllPhotos() {
    final String _sql = "SELECT * FROM site_photos ORDER BY dateTaken DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfFilePath = CursorUtil.getColumnIndexOrThrow(_cursor, "filePath");
      final int _cursorIndexOfCaption = CursorUtil.getColumnIndexOrThrow(_cursor, "caption");
      final int _cursorIndexOfDateTaken = CursorUtil.getColumnIndexOrThrow(_cursor, "dateTaken");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final List<SitePhoto> _result = new ArrayList<SitePhoto>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final SitePhoto _item;
        final String _tmpFilePath;
        if (_cursor.isNull(_cursorIndexOfFilePath)) {
          _tmpFilePath = null;
        } else {
          _tmpFilePath = _cursor.getString(_cursorIndexOfFilePath);
        }
        final String _tmpCaption;
        if (_cursor.isNull(_cursorIndexOfCaption)) {
          _tmpCaption = null;
        } else {
          _tmpCaption = _cursor.getString(_cursorIndexOfCaption);
        }
        final String _tmpDateTaken;
        if (_cursor.isNull(_cursorIndexOfDateTaken)) {
          _tmpDateTaken = null;
        } else {
          _tmpDateTaken = _cursor.getString(_cursorIndexOfDateTaken);
        }
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _item = new SitePhoto(_tmpFilePath,_tmpCaption,_tmpDateTaken,_tmpCategory);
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
  public List<SitePhoto> getPhotosByCategory(final String category) {
    final String _sql = "SELECT * FROM site_photos WHERE category = ? ORDER BY dateTaken DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (category == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, category);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfFilePath = CursorUtil.getColumnIndexOrThrow(_cursor, "filePath");
      final int _cursorIndexOfCaption = CursorUtil.getColumnIndexOrThrow(_cursor, "caption");
      final int _cursorIndexOfDateTaken = CursorUtil.getColumnIndexOrThrow(_cursor, "dateTaken");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final List<SitePhoto> _result = new ArrayList<SitePhoto>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final SitePhoto _item;
        final String _tmpFilePath;
        if (_cursor.isNull(_cursorIndexOfFilePath)) {
          _tmpFilePath = null;
        } else {
          _tmpFilePath = _cursor.getString(_cursorIndexOfFilePath);
        }
        final String _tmpCaption;
        if (_cursor.isNull(_cursorIndexOfCaption)) {
          _tmpCaption = null;
        } else {
          _tmpCaption = _cursor.getString(_cursorIndexOfCaption);
        }
        final String _tmpDateTaken;
        if (_cursor.isNull(_cursorIndexOfDateTaken)) {
          _tmpDateTaken = null;
        } else {
          _tmpDateTaken = _cursor.getString(_cursorIndexOfDateTaken);
        }
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _item = new SitePhoto(_tmpFilePath,_tmpCaption,_tmpDateTaken,_tmpCategory);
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
  public int getPhotoCount() {
    final String _sql = "SELECT COUNT(*) FROM site_photos";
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
