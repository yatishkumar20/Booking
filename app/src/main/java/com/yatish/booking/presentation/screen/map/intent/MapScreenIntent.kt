package com.yatish.booking.presentation.screen.map.intent

import com.google.android.gms.maps.model.LatLng

sealed interface MapScreenIntent {
    data object OnPermissionGranted : MapScreenIntent
    data object OnPermissionDenied : MapScreenIntent
    data object OnLocationChange : MapScreenIntent
    data class OnMapDragging(val latLng: LatLng) : MapScreenIntent
    data class OnMapIdle(val latLng: LatLng) : MapScreenIntent
}
