package com.yatish.booking.presentation.screen.map.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yatish.booking.domain.location.GetCurrentLocationUseCase
import com.yatish.booking.presentation.screen.map.intent.MapScreenIntent
import com.yatish.booking.presentation.screen.map.state.MapUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    private val getCurrentLocationUseCase: GetCurrentLocationUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MapUiState())
    val uiState = _uiState.asStateFlow()

    fun onIntent(intent: MapScreenIntent) {
        when (intent) {
            is MapScreenIntent.OnPermissionGranted -> onPermissionGranted()
            is MapScreenIntent.OnPermissionDenied -> onPermissionDenied()
            is MapScreenIntent.OnLocationChange -> fetchLocation()
        }
    }

    private fun onPermissionGranted() {
        _uiState.update { it.copy(hasLocationPermission = true) }
        fetchLocation()
    }

    private fun onPermissionDenied() {
        _uiState.update {
            it.copy(
                hasLocationPermission = false,
                errorMessage = "Location permission denied"
            )
        }
    }

    private fun fetchLocation() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            getCurrentLocationUseCase().onSuccess { latLng ->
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

}