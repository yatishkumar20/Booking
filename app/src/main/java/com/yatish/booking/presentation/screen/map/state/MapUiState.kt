package com.yatish.booking.presentation.screen.map.state

import com.google.android.gms.maps.model.LatLng

data class MapUiState(
    val isLoading: Boolean = false,
    val currentLocation: LatLng? = null,
    val fromAddress: Address = Address(),
    val toAddress: Address = Address(),
    val toLocation: LatLng? = null,
    val isDragging: Boolean = false,
    val errorMessage: String? = null,
    val hasLocationPermission: Boolean = false,
)

data class Address(
    val location: LatLng? = null,
    val addressText: String? = null,
)
