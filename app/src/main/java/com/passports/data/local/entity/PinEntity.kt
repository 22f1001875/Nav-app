package com.passports.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Pins")
data class PinEntity(
    @PrimaryKey val id: String,
    val placeId: String,
    val localPhotoPath: String,
    val timestamp: Long
)
