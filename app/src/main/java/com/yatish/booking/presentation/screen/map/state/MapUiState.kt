package com.yatish.booking.presentation.screen.map.state

import com.google.android.gms.maps.model.LatLng

data class MapUiState(
    val isLoading: Boolean = false,
    val airQuality: String? = "NA",
    val currentLocation: LatLng? = null,
    val currentAddressText: String? = null,
    val fromAddress: Address = Address(),
    val toAddress: Address = Address(),
    val toLocation: LatLng? = null,
    val isDragging: Boolean = false,
    val errorMessage: String? = null,
)

data class Address(
    val location: LatLng? = null,
    val addressText: String? = null,
)
