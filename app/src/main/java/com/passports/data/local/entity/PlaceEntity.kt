package com.passports.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.passports.domain.model.Rarity

@Entity(tableName = "Places")
data class PlaceEntity(
    @PrimaryKey val id: String,
    val name: String,
    val lat: Double,
    val lon: Double,
    val category: String,
    val rarity: Rarity,
    val triggerRadius: Double,
    @androidx.room.ColumnInfo(defaultValue = "0")
    val isUnlocked: Boolean = false
)
