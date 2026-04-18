package com.yatish.booking.presentation.screen.map.state

import android.os.Parcelable
import com.google.android.gms.maps.model.LatLng
import kotlinx.parcelize.Parcelize

data class MapUiState(
    val isLoading: Boolean = false,
    val airQuality: String? = "NA",
    val currentLocation: LatLng? = null,
    val draggedLocation: LatLng? = null,
    val currentAddressText: String? = null,
    val fromAddress: Address = Address(),
    val toAddress: Address = Address(),
    val toLocation: LatLng? = null,
    val isDragging: Boolean = false,
    val errorMessage: String? = null,
)

@Parcelize
data class Address(
    val location: LatLng? = null,
    val name: String? = null,
    val airQuality: String? = null,
    val nickName: String? = null,
) : Parcelable

enum class AddressType {
    FROM,
    TO
}
