package com.passports.domain.usecase

import com.passports.data.local.dao.PassportsDao
import com.passports.data.local.entity.PinEntity
import com.passports.data.local.entity.PlaceEntity
import com.passports.data.local.entity.PlaceWithPin
import com.passports.domain.model.Rarity
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidateGeofenceUseCaseTest {

    private val mockDao = object : PassportsDao {
        override suspend fun getAllPlacesWithPins(): List<PlaceWithPin> = listOf(
            PlaceWithPin(
                PlaceEntity("1", "Fort Kochi", 9.9658, 76.2415, "Beach", Rarity.COMMON, 100.0),
                null
            )
        )
        override suspend fun getLockedPlaces(): List<PlaceEntity> = emptyList()
        override suspend fun getPlaceById(placeId: String): PlaceEntity? = null
        override suspend fun unlockPlace(placeId: String) {}
        override suspend fun insertPin(pin: PinEntity) {}
        override suspend fun insertPlace(place: PlaceEntity) {}
        override suspend fun getAllPins(): List<PinEntity> = emptyList()
    }

    private val useCase = ValidateGeofenceUseCase(mockDao)

    @Test
    fun `test user within range returns success`() = runBlocking {
        val result = useCase(9.9658, 76.2415)
        assertTrue(result.isSuccess)
        assertEquals("Fort Kochi", result.getOrNull()?.place?.name)
    }

    @Test
    fun `test user out of range returns failure`() = runBlocking {
        val result = useCase(10.0, 77.0)
        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull()?.message?.contains("Get closer") == true)
    }
}
