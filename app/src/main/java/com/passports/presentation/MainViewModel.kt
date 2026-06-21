package com.passports.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.passports.data.local.dao.PassportsDao
import com.passports.data.local.entity.PlaceEntity
import com.passports.data.local.entity.PinEntity
import com.passports.data.local.entity.PlaceWithPin
import com.passports.domain.model.Rarity
import com.passports.domain.usecase.ValidateGeofenceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val dao: PassportsDao,
    private val validateGeofenceUseCase: ValidateGeofenceUseCase
) : ViewModel() {

    private val _places = MutableStateFlow<List<PlaceWithPin>>(emptyList())
    val places: StateFlow<List<PlaceWithPin>> = _places.asStateFlow()

    private val _currentLocation = MutableStateFlow<Pair<Double, Double>?>(null)
    val currentLocation: StateFlow<Pair<Double, Double>?> = _currentLocation.asStateFlow()

    private val _showLottieOverlay = MutableStateFlow(false)
    val showLottieOverlay: StateFlow<Boolean> = _showLottieOverlay.asStateFlow()

    private val _unlockedRarity = MutableStateFlow<Rarity?>(null)
    val unlockedRarity: StateFlow<Rarity?> = _unlockedRarity.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init {
        loadPlaces()
    }

    private fun loadPlaces() {
        viewModelScope.launch {
            val allPlaces = dao.getAllPlacesWithPins()
            android.util.Log.d("MainViewModel", "Loaded ${allPlaces.size} places with pins")
            _places.value = allPlaces
        }
    }

    fun onLocationUpdated(lat: Double, lon: Double, photoPath: String? = null, onValidationResult: (Boolean) -> Unit = {}) {
        _currentLocation.value = Pair(lat, lon)
        viewModelScope.launch {
            validateGeofenceUseCase(lat, lon).onSuccess { place ->
                if (!place.place.isUnlocked) {
                    dao.unlockPlace(place.place.id)
                    
                    photoPath?.let { path ->
                        savePin(place.place.id, path)
                    }

                    _unlockedRarity.value = place.place.rarity
                    _showLottieOverlay.value = true
                    loadPlaces()
                    onValidationResult(true)
                } else {
                    onValidationResult(false)
                }
            }.onFailure { error ->
                _errorMessage.value = error.message
                onValidationResult(false)
            }
        }
    }

    fun dropTestPin(lat: Double, lon: Double) {
        viewModelScope.launch {
            val testPlace = PlaceEntity(
                id = UUID.randomUUID().toString(),
                name = "Test Landmark",
                lat = lat,
                lon = lon,
                category = "Debug",
                rarity = Rarity.LEGENDARY,
                triggerRadius = 100.0,
                isUnlocked = false
            )
            dao.insertPlace(testPlace)
            loadPlaces()
        }
    }

    private fun savePin(placeId: String, photoPath: String) {
        viewModelScope.launch {
            val pin = PinEntity(
                id = UUID.randomUUID().toString(),
                placeId = placeId,
                localPhotoPath = photoPath,
                timestamp = System.currentTimeMillis()
            )
            dao.insertPin(pin)
            loadPlaces() // Reload to show the new pin on map
        }
    }

    fun dismissOverlay() {
        _showLottieOverlay.value = false
        _unlockedRarity.value = null
    }

    fun clearError() {
        _errorMessage.value = null
    }
}
