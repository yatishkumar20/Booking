package com.yatish.booking.presentation.screen.map.intent

import com.google.android.gms.maps.model.LatLng
import com.yatish.booking.presentation.screen.map.state.AddressType

sealed interface MapScreenIntent {
    data object OnPermissionGranted : MapScreenIntent
    data object OnPermissionDenied : MapScreenIntent
    data object OnLocationChange : MapScreenIntent
    data class OnMapDragging(val latLng: LatLng) : MapScreenIntent
    data class OnMapIdle(val latLng: LatLng) : MapScreenIntent
    data object OnSelectAddress : MapScreenIntent
    data class OnAddressFieldClick(val addressType: AddressType) : MapScreenIntent
    data class OnBackFromNickNameScreen(
        val addressType: AddressType,
        val nickName: String
    ) : MapScreenIntent

    data object OnBook : MapScreenIntent
}
