package com.passports.data.local.dao;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.passports.data.local.entity.PinEntity;
import com.passports.data.local.entity.PlaceEntity;
import java.lang.Class;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PassportsDao_Impl implements PassportsDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PinEntity> __insertionAdapterOfPinEntity;

  public PassportsDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPinEntity = new EntityInsertionAdapter<PinEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `Pins` (`id`,`placeId`,`localPhotoPath`,`timestamp`) VALUES (?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, PinEntity value) {
        if (value.getId() == null) {
          stmt.bindNull(1);
        } else {
          stmt.bindString(1, value.getId());
        }
        if (value.getPlaceId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getPlaceId());
        }
        if (value.getLocalPhotoPath() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getLocalPhotoPath());
        }
        stmt.bindLong(4, value.getTimestamp());
      }
    };
  }

  @Override
  public Object insertPin(final PinEntity pin, final Continuation<? super Unit> $completion) {
    __db.assertNotSuspendingTransaction();
  }

  @Override
  public Object getAllPlaces(final Continuation<? super List<PlaceEntity>> $completion) {
    final String _sql = "SELECT * FROM Places";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    int _argIndex = 1;
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final Object _result;
      if(_cursor.moveToFirst()) {
        _result = new Object();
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
  public Object getLockedPlaces(final Continuation<? super List<PlaceEntity>> $completion) {
    final String _sql = "SELECT * FROM Places WHERE isUnlocked = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    int _argIndex = 1;
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final Object _result;
      if(_cursor.moveToFirst()) {
        _result = new Object();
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
  public Object getPlaceById(final String placeId,
      final Continuation<? super PlaceEntity> $completion) {
    final String _sql = "SELECT * FROM Places WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (placeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, placeId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final Object _result;
      if(_cursor.moveToFirst()) {
        _result = new Object();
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
  public Object getAllPins(final Continuation<? super List<PinEntity>> $completion) {
    final String _sql = "SELECT * FROM Pins";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    int _argIndex = 1;
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final Object _result;
      if(_cursor.moveToFirst()) {
        _result = new Object();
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
  public Object unlockPlace(final String placeId, final Continuation<? super Unit> $completion) {
    __db.assertNotSuspendingTransaction();
  }

  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
