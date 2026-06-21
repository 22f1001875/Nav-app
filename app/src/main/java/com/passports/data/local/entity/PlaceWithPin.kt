package com.passports.data.local.entity

import androidx.room.Embedded
import androidx.room.Relation

data class PlaceWithPin(
    @Embedded val place: PlaceEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "placeId"
    )
    val pin: PinEntity?
)
