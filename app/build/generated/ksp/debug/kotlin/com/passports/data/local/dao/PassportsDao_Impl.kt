package com.passports.`data`.local.dao

import androidx.collection.ArrayMap
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.util.appendPlaceholders
import androidx.room.util.getColumnIndex
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.room.util.recursiveFetchArrayMap
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.SQLiteStatement
import com.passports.`data`.local.Converters
import com.passports.`data`.local.entity.PinEntity
import com.passports.`data`.local.entity.PlaceEntity
import com.passports.`data`.local.entity.PlaceWithPin
import com.passports.domain.model.Rarity
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Double
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlin.text.StringBuilder

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class PassportsDao_Impl(
  __db: RoomDatabase,
) : PassportsDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfPinEntity: EntityInsertAdapter<PinEntity>

  private val __insertAdapterOfPlaceEntity: EntityInsertAdapter<PlaceEntity>

  private val __converters: Converters = Converters()
  init {
    this.__db = __db
    this.__insertAdapterOfPinEntity = object : EntityInsertAdapter<PinEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `Pins` (`id`,`placeId`,`localPhotoPath`,`timestamp`) VALUES (?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PinEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.placeId)
        statement.bindText(3, entity.localPhotoPath)
        statement.bindLong(4, entity.timestamp)
      }
    }
    this.__insertAdapterOfPlaceEntity = object : EntityInsertAdapter<PlaceEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `Places` (`id`,`name`,`lat`,`lon`,`category`,`rarity`,`triggerRadius`,`isUnlocked`) VALUES (?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PlaceEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        statement.bindDouble(3, entity.lat)
        statement.bindDouble(4, entity.lon)
        statement.bindText(5, entity.category)
        val _tmp: String = __converters.fromRarity(entity.rarity)
        statement.bindText(6, _tmp)
        statement.bindDouble(7, entity.triggerRadius)
        val _tmp_1: Int = if (entity.isUnlocked) 1 else 0
        statement.bindLong(8, _tmp_1.toLong())
      }
    }
  }

  public override suspend fun insertPin(pin: PinEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfPinEntity.insert(_connection, pin)
  }

  public override suspend fun insertPlace(place: PlaceEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfPlaceEntity.insert(_connection, place)
  }

  public override suspend fun getAllPlacesWithPins(): List<PlaceWithPin> {
    val _sql: String = "SELECT * FROM Places"
    return performSuspending(__db, true, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfLat: Int = getColumnIndexOrThrow(_stmt, "lat")
        val _columnIndexOfLon: Int = getColumnIndexOrThrow(_stmt, "lon")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfRarity: Int = getColumnIndexOrThrow(_stmt, "rarity")
        val _columnIndexOfTriggerRadius: Int = getColumnIndexOrThrow(_stmt, "triggerRadius")
        val _columnIndexOfIsUnlocked: Int = getColumnIndexOrThrow(_stmt, "isUnlocked")
        val _collectionPin: ArrayMap<String, PinEntity?> = ArrayMap<String, PinEntity?>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          _collectionPin.put(_tmpKey, null)
        }
        _stmt.reset()
        __fetchRelationshipPinsAscomPassportsDataLocalEntityPinEntity(_connection, _collectionPin)
        val _result: MutableList<PlaceWithPin> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaceWithPin
          val _tmpPlace: PlaceEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpLat: Double
          _tmpLat = _stmt.getDouble(_columnIndexOfLat)
          val _tmpLon: Double
          _tmpLon = _stmt.getDouble(_columnIndexOfLon)
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpRarity: Rarity
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfRarity)
          _tmpRarity = __converters.toRarity(_tmp)
          val _tmpTriggerRadius: Double
          _tmpTriggerRadius = _stmt.getDouble(_columnIndexOfTriggerRadius)
          val _tmpIsUnlocked: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsUnlocked).toInt()
          _tmpIsUnlocked = _tmp_1 != 0
          _tmpPlace = PlaceEntity(_tmpId,_tmpName,_tmpLat,_tmpLon,_tmpCategory,_tmpRarity,_tmpTriggerRadius,_tmpIsUnlocked)
          val _tmpPin: PinEntity?
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          _tmpPin = _collectionPin.get(_tmpKey_1)
          _item = PlaceWithPin(_tmpPlace,_tmpPin)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getLockedPlaces(): List<PlaceEntity> {
    val _sql: String = "SELECT * FROM Places WHERE isUnlocked = 0"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfLat: Int = getColumnIndexOrThrow(_stmt, "lat")
        val _columnIndexOfLon: Int = getColumnIndexOrThrow(_stmt, "lon")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfRarity: Int = getColumnIndexOrThrow(_stmt, "rarity")
        val _columnIndexOfTriggerRadius: Int = getColumnIndexOrThrow(_stmt, "triggerRadius")
        val _columnIndexOfIsUnlocked: Int = getColumnIndexOrThrow(_stmt, "isUnlocked")
        val _result: MutableList<PlaceEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaceEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpLat: Double
          _tmpLat = _stmt.getDouble(_columnIndexOfLat)
          val _tmpLon: Double
          _tmpLon = _stmt.getDouble(_columnIndexOfLon)
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpRarity: Rarity
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfRarity)
          _tmpRarity = __converters.toRarity(_tmp)
          val _tmpTriggerRadius: Double
          _tmpTriggerRadius = _stmt.getDouble(_columnIndexOfTriggerRadius)
          val _tmpIsUnlocked: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsUnlocked).toInt()
          _tmpIsUnlocked = _tmp_1 != 0
          _item = PlaceEntity(_tmpId,_tmpName,_tmpLat,_tmpLon,_tmpCategory,_tmpRarity,_tmpTriggerRadius,_tmpIsUnlocked)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getPlaceById(placeId: String): PlaceEntity? {
    val _sql: String = "SELECT * FROM Places WHERE id = ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, placeId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfLat: Int = getColumnIndexOrThrow(_stmt, "lat")
        val _columnIndexOfLon: Int = getColumnIndexOrThrow(_stmt, "lon")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfRarity: Int = getColumnIndexOrThrow(_stmt, "rarity")
        val _columnIndexOfTriggerRadius: Int = getColumnIndexOrThrow(_stmt, "triggerRadius")
        val _columnIndexOfIsUnlocked: Int = getColumnIndexOrThrow(_stmt, "isUnlocked")
        val _result: PlaceEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpLat: Double
          _tmpLat = _stmt.getDouble(_columnIndexOfLat)
          val _tmpLon: Double
          _tmpLon = _stmt.getDouble(_columnIndexOfLon)
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpRarity: Rarity
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfRarity)
          _tmpRarity = __converters.toRarity(_tmp)
          val _tmpTriggerRadius: Double
          _tmpTriggerRadius = _stmt.getDouble(_columnIndexOfTriggerRadius)
          val _tmpIsUnlocked: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsUnlocked).toInt()
          _tmpIsUnlocked = _tmp_1 != 0
          _result = PlaceEntity(_tmpId,_tmpName,_tmpLat,_tmpLon,_tmpCategory,_tmpRarity,_tmpTriggerRadius,_tmpIsUnlocked)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getAllPins(): List<PinEntity> {
    val _sql: String = "SELECT * FROM Pins"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaceId: Int = getColumnIndexOrThrow(_stmt, "placeId")
        val _columnIndexOfLocalPhotoPath: Int = getColumnIndexOrThrow(_stmt, "localPhotoPath")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _result: MutableList<PinEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: PinEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaceId: String
          _tmpPlaceId = _stmt.getText(_columnIndexOfPlaceId)
          val _tmpLocalPhotoPath: String
          _tmpLocalPhotoPath = _stmt.getText(_columnIndexOfLocalPhotoPath)
          val _tmpTimestamp: Long
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp)
          _item = PinEntity(_tmpId,_tmpPlaceId,_tmpLocalPhotoPath,_tmpTimestamp)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun unlockPlace(placeId: String) {
    val _sql: String = "UPDATE Places SET isUnlocked = 1 WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, placeId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  private fun __fetchRelationshipPinsAscomPassportsDataLocalEntityPinEntity(_connection: SQLiteConnection, _map: ArrayMap<String, PinEntity?>) {
    val __mapKeySet: Set<String> = _map.keys
    if (__mapKeySet.isEmpty()) {
      return
    }
    if (_map.size > 999) {
      recursiveFetchArrayMap(_map, false) { _tmpMap ->
        __fetchRelationshipPinsAscomPassportsDataLocalEntityPinEntity(_connection, _tmpMap)
      }
      return
    }
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT `id`,`placeId`,`localPhotoPath`,`timestamp` FROM `Pins` WHERE `placeId` IN (")
    val _inputSize: Int = __mapKeySet.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    val _stmt: SQLiteStatement = _connection.prepare(_sql)
    var _argIndex: Int = 1
    for (_item: String in __mapKeySet) {
      _stmt.bindText(_argIndex, _item)
      _argIndex++
    }
    try {
      val _itemKeyIndex: Int = getColumnIndex(_stmt, "placeId")
      if (_itemKeyIndex == -1) {
        return
      }
      val _columnIndexOfId: Int = 0
      val _columnIndexOfPlaceId: Int = 1
      val _columnIndexOfLocalPhotoPath: Int = 2
      val _columnIndexOfTimestamp: Int = 3
      while (_stmt.step()) {
        val _tmpKey: String
        _tmpKey = _stmt.getText(_itemKeyIndex)
        if (_map.containsKey(_tmpKey)) {
          val _item_1: PinEntity?
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaceId: String
          _tmpPlaceId = _stmt.getText(_columnIndexOfPlaceId)
          val _tmpLocalPhotoPath: String
          _tmpLocalPhotoPath = _stmt.getText(_columnIndexOfLocalPhotoPath)
          val _tmpTimestamp: Long
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp)
          _item_1 = PinEntity(_tmpId,_tmpPlaceId,_tmpLocalPhotoPath,_tmpTimestamp)
          _map.put(_tmpKey, _item_1)
        }
      }
    } finally {
      _stmt.close()
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
