package com.passports.`data`.local

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import com.passports.`data`.local.dao.PassportsDao
import com.passports.`data`.local.dao.PassportsDao_Impl
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class PassportsDatabase_Impl : PassportsDatabase() {
  private val _passportsDao: Lazy<PassportsDao> = lazy {
    PassportsDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(4, "dac91e0c4b705a81e6aa648cbb1bcc95", "b025576454ff1a7cc0db41b3061cb0da") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `Places` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `lat` REAL NOT NULL, `lon` REAL NOT NULL, `category` TEXT NOT NULL, `rarity` TEXT NOT NULL, `triggerRadius` REAL NOT NULL, `isUnlocked` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `Pins` (`id` TEXT NOT NULL, `placeId` TEXT NOT NULL, `localPhotoPath` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'dac91e0c4b705a81e6aa648cbb1bcc95')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `Places`")
        connection.execSQL("DROP TABLE IF EXISTS `Pins`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection): RoomOpenDelegate.ValidationResult {
        val _columnsPlaces: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPlaces.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaces.put("name", TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaces.put("lat", TableInfo.Column("lat", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaces.put("lon", TableInfo.Column("lon", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaces.put("category", TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaces.put("rarity", TableInfo.Column("rarity", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaces.put("triggerRadius", TableInfo.Column("triggerRadius", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaces.put("isUnlocked", TableInfo.Column("isUnlocked", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPlaces: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesPlaces: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoPlaces: TableInfo = TableInfo("Places", _columnsPlaces, _foreignKeysPlaces, _indicesPlaces)
        val _existingPlaces: TableInfo = read(connection, "Places")
        if (!_infoPlaces.equals(_existingPlaces)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |Places(com.passports.data.local.entity.PlaceEntity).
              | Expected:
              |""".trimMargin() + _infoPlaces + """
              |
              | Found:
              |""".trimMargin() + _existingPlaces)
        }
        val _columnsPins: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPins.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPins.put("placeId", TableInfo.Column("placeId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPins.put("localPhotoPath", TableInfo.Column("localPhotoPath", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPins.put("timestamp", TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPins: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesPins: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoPins: TableInfo = TableInfo("Pins", _columnsPins, _foreignKeysPins, _indicesPins)
        val _existingPins: TableInfo = read(connection, "Pins")
        if (!_infoPins.equals(_existingPins)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |Pins(com.passports.data.local.entity.PinEntity).
              | Expected:
              |""".trimMargin() + _infoPins + """
              |
              | Found:
              |""".trimMargin() + _existingPins)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "Places", "Pins")
  }

  public override fun clearAllTables() {
    super.performClear(false, "Places", "Pins")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(PassportsDao::class, PassportsDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>): List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun passportsDao(): PassportsDao = _passportsDao.value
}
