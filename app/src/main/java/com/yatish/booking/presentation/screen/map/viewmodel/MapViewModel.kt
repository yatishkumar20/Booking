package com.yatish.booking.presentation.screen.map.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.maps.model.LatLng
import com.yatish.booking.domain.model.book.BookParams
import com.yatish.booking.domain.usecase.book.BookUseCase
import com.yatish.booking.domain.usecase.location.GetAddressUseCase
import com.yatish.booking.domain.usecase.location.GetAqiUseCase
import com.yatish.booking.domain.usecase.location.GetCurrentLocationUseCase
import com.yatish.booking.presentation.screen.map.effect.MapScreenEffects
import com.yatish.booking.presentation.screen.map.intent.MapScreenIntent
import com.yatish.booking.presentation.screen.map.state.Address
import com.yatish.booking.presentation.screen.map.state.AddressType
import com.yatish.booking.presentation.screen.map.state.MapUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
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
    private val bookUseCase: BookUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(MapUiState())
    val uiState = _uiState.asStateFlow()

    val effect: Flow<MapScreenEffects>
        get() = _effect
    private val _effect = MutableSharedFlow<MapScreenEffects>()

    fun onIntent(intent: MapScreenIntent) {
        when (intent) {
            is MapScreenIntent.OnPermissionGranted -> onPermissionGranted()
            is MapScreenIntent.OnPermissionDenied -> onPermissionDenied()
            is MapScreenIntent.OnLocationChange -> fetchLocation()
            is MapScreenIntent.OnMapDragging -> onMapDragging()
            is MapScreenIntent.OnMapIdle -> onMapIdle(intent.latLng)
            is MapScreenIntent.OnSelectAddress -> updateAddressState()
            is MapScreenIntent.OnBook -> onBook()
            is MapScreenIntent.OnAddressFieldClick -> onAddressFieldClick(intent.addressType)
            is MapScreenIntent.OnBackFromNickNameScreen -> updateNickName(
                intent.addressType,
                intent.nickName
            )
        }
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
                _uiState.update { it.copy(isLoading = false) }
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

    private fun onMapDragging() {
        _uiState.update { it.copy(isDragging = true) }
    }

    private fun onMapIdle(latLng: LatLng) {
        _uiState.update { it.copy(isDragging = false) }
        onLocationFetched(latLng)
    }

    private fun updateAddressState() {

        _uiState.update { state ->
            val newAddress = Address(
                location = state.currentLocation,
                airQuality = state.airQuality,
                name = state.currentAddressText
            )

            when {
                state.fromAddress == Address() -> state.copy(fromAddress = newAddress)

                state.fromAddress.name != null && state.toAddress == Address() -> state.copy(
                    toAddress = newAddress
                )

                else -> state
            }

        }
    }

    private fun onLocationFetched(latLng: LatLng) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            supervisorScope {

                val address = async { getAddressUseCase(latLng) }
                val aqi = async { getAqiUseCase(latLng) }

                val addressResult = address.await()
                val aqiResult = aqi.await()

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

    private fun onBook() {
        viewModelScope.launch {
            bookUseCase(
                BookParams(
                    fromAddress = uiState.value.fromAddress,
                    toAddress = uiState.value.toAddress
                )
            ).onSuccess { book ->
                _effect.emit(
                    MapScreenEffects.NavigateToBookScreen(
                        book = book
                    )
                )
            }.onFailure {
                // Not handled
            }
        }
    }

    private fun onAddressFieldClick(addressType: AddressType) {

        val address = when (addressType) {
            AddressType.FROM -> uiState.value.fromAddress
            AddressType.TO -> uiState.value.toAddress
        }

        viewModelScope.launch {
            _effect.emit(
                MapScreenEffects.NavigateToNickNameScreen(
                    address = address,
                    addressType = addressType
                )
            )
        }
    }

    private fun updateNickName(
        addressType: AddressType,
        nickName: String
    ) {
        _uiState.update { state ->
            when (addressType) {
                AddressType.FROM -> state.copy(
                    fromAddress = state.fromAddress.copy(nickName = nickName)
                )

                AddressType.TO -> state.copy(
                    toAddress = state.toAddress.copy(nickName = nickName)
                )
            }
        }
    }
}
