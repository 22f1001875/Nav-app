package com.passports.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.passports.data.local.entity.PinEntity
import com.passports.data.local.entity.PlaceEntity

@Dao
interface PassportsDao {

    @androidx.room.Transaction
    @Query("SELECT * FROM Places")
    suspend fun getAllPlacesWithPins(): List<com.passports.data.local.entity.PlaceWithPin>

    @Query("SELECT * FROM Places WHERE isUnlocked = 0")
    suspend fun getLockedPlaces(): List<PlaceEntity>

    @Query("SELECT * FROM Places WHERE id = :placeId LIMIT 1")
    suspend fun getPlaceById(placeId: String): PlaceEntity?

    @Query("UPDATE Places SET isUnlocked = 1 WHERE id = :placeId")
    suspend fun unlockPlace(placeId: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPin(pin: PinEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlace(place: PlaceEntity)
    
    @Query("SELECT * FROM Pins")
    suspend fun getAllPins(): List<PinEntity>
}
