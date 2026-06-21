package com.passports.domain.usecase

import android.location.Location
import com.passports.data.local.dao.PassportsDao
import com.passports.data.local.entity.PlaceEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ValidateGeofenceUseCase @Inject constructor(
    private val dao: PassportsDao
) {
    suspend operator fun invoke(
        currentLat: Double,
        currentLon: Double
    ): Result<com.passports.data.local.entity.PlaceWithPin> = withContext(Dispatchers.IO) {
        val allPlaces = dao.getAllPlacesWithPins()
        val lockedPlaces = allPlaces.filter { !it.place.isUnlocked }
        
        if (lockedPlaces.isEmpty()) {
            return@withContext Result.failure(Exception("All places unlocked!"))
        }

        var nearestPlace: com.passports.data.local.entity.PlaceWithPin? = null
        var minDistance = Float.MAX_VALUE

        for (placeWithPin in lockedPlaces) {
            val place = placeWithPin.place
            val distance = calculateDistance(
                currentLat, currentLon,
                place.lat, place.lon
            )
            if (distance < minDistance) {
                minDistance = distance.toFloat()
                nearestPlace = placeWithPin
            }
        }

        nearestPlace?.let {
            if (minDistance <= it.place.triggerRadius) {
                Result.success(it)
            } else {
                Result.failure(Exception("Get closer to the location! You are ${minDistance.toInt()} meters away from ${it.place.name}."))
            }
        } ?: Result.failure(Exception("No nearby places found."))
    }

    private fun calculateDistance(
        lat1: Double, lon1: Double,
        lat2: Double, lon2: Double
    ): Double {
        val r = 6371e3 // Earth radius in meters
        val phi1 = lat1 * Math.PI / 180
        val phi2 = lat2 * Math.PI / 180
        val deltaPhi = (lat2 - lat1) * Math.PI / 180
        val deltaLambda = (lon2 - lon1) * Math.PI / 180

        val a = Math.sin(deltaPhi / 2) * Math.sin(deltaPhi / 2) +
                Math.cos(phi1) * Math.cos(phi2) *
                Math.sin(deltaLambda / 2) * Math.sin(deltaLambda / 2)
        val c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a))

        return r * c
    }
}
