package com.passports.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.passports.data.local.dao.PassportsDao
import com.passports.data.local.entity.PinEntity
import com.passports.data.local.entity.PlaceEntity

@Database(entities = [PlaceEntity::class, PinEntity::class], version = 4, exportSchema = false)
@TypeConverters(Converters::class)
abstract class PassportsDatabase : RoomDatabase() {

    abstract fun passportsDao(): PassportsDao

    companion object {
        @Volatile
        private var INSTANCE: PassportsDatabase? = null

        fun getDatabase(context: Context): PassportsDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PassportsDatabase::class.java,
                    "passports_db_v4"
                )
                .addCallback(object : RoomDatabase.Callback() {
                    override fun onCreate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                        super.onCreate(db)
                        // Seed data for Kochi, Kerala
                        db.execSQL("INSERT INTO Places (id, name, lat, lon, category, rarity, triggerRadius, isUnlocked) VALUES ('1', 'Fort Kochi Beach', 9.9658, 76.2415, 'Beach', 'COMMON', 100.0, 0)")
                        db.execSQL("INSERT INTO Places (id, name, lat, lon, category, rarity, triggerRadius, isUnlocked) VALUES ('2', 'Mattancherry Palace', 9.9582, 76.2594, 'Museum', 'RARE', 50.0, 0)")
                        db.execSQL("INSERT INTO Places (id, name, lat, lon, category, rarity, triggerRadius, isUnlocked) VALUES ('3', 'Chinese Fishing Nets', 9.9675, 76.2427, 'Historic Monument', 'LEGENDARY', 30.0, 0)")
                    }
                })
                .fallbackToDestructiveMigration(true)
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
