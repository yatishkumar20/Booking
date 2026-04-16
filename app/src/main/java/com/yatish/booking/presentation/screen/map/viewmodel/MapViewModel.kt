package com.yatish.booking.presentation.screen.map.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.maps.model.LatLng
import com.yatish.booking.domain.location.usecase.GetAddressUseCase
import com.yatish.booking.domain.location.usecase.GetAqiUseCase
import com.yatish.booking.domain.location.usecase.GetCurrentLocationUseCase
import com.yatish.booking.presentation.screen.map.intent.MapScreenIntent
import com.yatish.booking.presentation.screen.map.state.MapUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    private val getCurrentLocationUseCase: GetCurrentLocationUseCase,
    private val getAddressUseCase: GetAddressUseCase,
    private val getAqiUseCase: GetAqiUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(MapUiState())
    val uiState = _uiState.asStateFlow()

    fun onIntent(intent: MapScreenIntent) {
        when (intent) {
            is MapScreenIntent.OnPermissionGranted -> onPermissionGranted()
            is MapScreenIntent.OnPermissionDenied -> onPermissionDenied()
            is MapScreenIntent.OnLocationChange -> fetchLocation()
            is MapScreenIntent.OnMapDragging -> _uiState.update { it.copy(isDragging = true) }
            is MapScreenIntent.OnMapIdle -> onMapIdle(intent.latLng)
        }
    }

    private fun onMapIdle(latLng: LatLng) {
        onLocationFetched(latLng)
    }

    private fun onPermissionGranted() {
        fetchLocation()
    }

    private fun onPermissionDenied() {
        _uiState.update {
            it.copy(errorMessage = "Location permission denied")
        }
    }

    private fun fetchLocation() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            getCurrentLocationUseCase().onSuccess { latLng ->
                onLocationFetched(latLng)
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        currentLocation = latLng
                    )
                }
            }.onFailure {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = it.errorMessage
                    )
                }
            }
        }
    }


    private fun onLocationFetched(latLng: LatLng) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            supervisorScope {

                val address = async { getAddressUseCase(latLng) }
                val aqi = async { getAqiUseCase(latLng) }

                val addressResult = runCatching { address.await() }
                val aqiResult = runCatching { aqi.await() }

                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        currentLocation = latLng,
                        currentAddressText = addressResult.getOrNull()?.address,
                        airQuality = aqiResult.getOrNull()?.aqi
                    )
                }
            }
        }
    }

}