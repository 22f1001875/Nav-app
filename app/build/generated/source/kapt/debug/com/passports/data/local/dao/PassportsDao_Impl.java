package com.passports.data.local.dao;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.passports.data.local.Converters;
import com.passports.data.local.entity.PinEntity;
import com.passports.data.local.entity.PlaceEntity;
import com.passports.domain.model.Rarity;
import java.lang.Class;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class PassportsDao_Impl implements PassportsDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<PinEntity> __insertAdapterOfPinEntity;

  private final Converters __converters = new Converters();

  public PassportsDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfPinEntity = new EntityInsertAdapter<PinEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `Pins` (`id`,`placeId`,`localPhotoPath`,`timestamp`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final PinEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getPlaceId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getPlaceId());
        }
        if (entity.getLocalPhotoPath() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getLocalPhotoPath());
        }
        statement.bindLong(4, entity.getTimestamp());
      }
    };
  }

  @Override
  public Object insertPin(final PinEntity pin, final Continuation<? super Unit> $completion) {
    if (pin == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfPinEntity.insert(_connection, pin);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object getAllPlaces(final Continuation<? super List<PlaceEntity>> $completion) {
    final String _sql = "SELECT * FROM Places";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfLat = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lat");
        final int _columnIndexOfLon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lon");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfRarity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rarity");
        final int _columnIndexOfTriggerRadius = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "triggerRadius");
        final int _columnIndexOfIsUnlocked = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isUnlocked");
        final List<PlaceEntity> _result = new ArrayList<PlaceEntity>();
        while (_stmt.step()) {
          final PlaceEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final double _tmpLat;
          _tmpLat = _stmt.getDouble(_columnIndexOfLat);
          final double _tmpLon;
          _tmpLon = _stmt.getDouble(_columnIndexOfLon);
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final Rarity _tmpRarity;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfRarity)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfRarity);
          }
          _tmpRarity = __converters.toRarity(_tmp);
          final double _tmpTriggerRadius;
          _tmpTriggerRadius = _stmt.getDouble(_columnIndexOfTriggerRadius);
          final boolean _tmpIsUnlocked;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfIsUnlocked));
          _tmpIsUnlocked = _tmp_1 != 0;
          _item = new PlaceEntity(_tmpId,_tmpName,_tmpLat,_tmpLon,_tmpCategory,_tmpRarity,_tmpTriggerRadius,_tmpIsUnlocked);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getLockedPlaces(final Continuation<? super List<PlaceEntity>> $completion) {
    final String _sql = "SELECT * FROM Places WHERE isUnlocked = 0";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfLat = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lat");
        final int _columnIndexOfLon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lon");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfRarity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rarity");
        final int _columnIndexOfTriggerRadius = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "triggerRadius");
        final int _columnIndexOfIsUnlocked = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isUnlocked");
        final List<PlaceEntity> _result = new ArrayList<PlaceEntity>();
        while (_stmt.step()) {
          final PlaceEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final double _tmpLat;
          _tmpLat = _stmt.getDouble(_columnIndexOfLat);
          final double _tmpLon;
          _tmpLon = _stmt.getDouble(_columnIndexOfLon);
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final Rarity _tmpRarity;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfRarity)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfRarity);
          }
          _tmpRarity = __converters.toRarity(_tmp);
          final double _tmpTriggerRadius;
          _tmpTriggerRadius = _stmt.getDouble(_columnIndexOfTriggerRadius);
          final boolean _tmpIsUnlocked;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfIsUnlocked));
          _tmpIsUnlocked = _tmp_1 != 0;
          _item = new PlaceEntity(_tmpId,_tmpName,_tmpLat,_tmpLon,_tmpCategory,_tmpRarity,_tmpTriggerRadius,_tmpIsUnlocked);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getPlaceById(final String placeId,
      final Continuation<? super PlaceEntity> $completion) {
    final String _sql = "SELECT * FROM Places WHERE id = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (placeId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, placeId);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfLat = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lat");
        final int _columnIndexOfLon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lon");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfRarity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rarity");
        final int _columnIndexOfTriggerRadius = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "triggerRadius");
        final int _columnIndexOfIsUnlocked = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isUnlocked");
        final PlaceEntity _result;
        if (_stmt.step()) {
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final double _tmpLat;
          _tmpLat = _stmt.getDouble(_columnIndexOfLat);
          final double _tmpLon;
          _tmpLon = _stmt.getDouble(_columnIndexOfLon);
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final Rarity _tmpRarity;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfRarity)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfRarity);
          }
          _tmpRarity = __converters.toRarity(_tmp);
          final double _tmpTriggerRadius;
          _tmpTriggerRadius = _stmt.getDouble(_columnIndexOfTriggerRadius);
          final boolean _tmpIsUnlocked;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfIsUnlocked));
          _tmpIsUnlocked = _tmp_1 != 0;
          _result = new PlaceEntity(_tmpId,_tmpName,_tmpLat,_tmpLon,_tmpCategory,_tmpRarity,_tmpTriggerRadius,_tmpIsUnlocked);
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
  public Object getAllPins(final Continuation<? super List<PinEntity>> $completion) {
    final String _sql = "SELECT * FROM Pins";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfPlaceId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "placeId");
        final int _columnIndexOfLocalPhotoPath = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "localPhotoPath");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final List<PinEntity> _result = new ArrayList<PinEntity>();
        while (_stmt.step()) {
          final PinEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpPlaceId;
          if (_stmt.isNull(_columnIndexOfPlaceId)) {
            _tmpPlaceId = null;
          } else {
            _tmpPlaceId = _stmt.getText(_columnIndexOfPlaceId);
          }
          final String _tmpLocalPhotoPath;
          if (_stmt.isNull(_columnIndexOfLocalPhotoPath)) {
            _tmpLocalPhotoPath = null;
          } else {
            _tmpLocalPhotoPath = _stmt.getText(_columnIndexOfLocalPhotoPath);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          _item = new PinEntity(_tmpId,_tmpPlaceId,_tmpLocalPhotoPath,_tmpTimestamp);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object unlockPlace(final String placeId, final Continuation<? super Unit> $completion) {
    final String _sql = "UPDATE Places SET isUnlocked = 1 WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (placeId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, placeId);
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
