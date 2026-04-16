package com.yatish.booking.presentation.screen.map.intent

sealed interface MapScreenIntent {
    data object OnPermissionGranted : MapScreenIntent
    data object OnPermissionDenied : MapScreenIntent
    data object OnLocationChange : MapScreenIntent
}