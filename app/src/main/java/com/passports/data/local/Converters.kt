package com.passports.data.local

import androidx.room.TypeConverter
import com.passports.domain.model.Rarity

class Converters {
    @TypeConverter
    fun fromRarity(rarity: Rarity): String {
        return rarity.name
    }

    @TypeConverter
    fun toRarity(rarity: String): Rarity {
        return Rarity.valueOf(rarity)
    }
}
