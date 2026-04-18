package com.yatish.booking.presentation.screen.map.ui.component

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.rememberMarkerState
import com.yatish.booking.presentation.screen.map.state.Address

@Composable
fun ColumnScope.GoogleMapSection(
    cameraPositionState: CameraPositionState,
    currentLocation: LatLng?,
    fromAddress: Address,
    toAddress: Address,
) {
    GoogleMap(
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
        cameraPositionState = cameraPositionState,
        properties = MapProperties(
            mapType = MapType.NORMAL,
        ),
        uiSettings = MapUiSettings(
            zoomControlsEnabled = false,
            myLocationButtonEnabled = false,
        )
    ) {
        if (fromAddress == Address() || toAddress == Address()) {
            currentLocation?.let { latLng ->

                val markerState = rememberMarkerState()

                LaunchedEffect(latLng) {
                    markerState.position = latLng
                }

                CustomMapMarker(markerState)
            }
        }

        fromAddress.location?.let { latLng ->

            val markerState = rememberMarkerState()

            LaunchedEffect(latLng) {
                markerState.position = latLng
            }

            CustomMapMarker(markerState)
        }

        toAddress.location?.let { latLng ->

            val markerState = rememberMarkerState()

            LaunchedEffect(latLng) {
                markerState.position = latLng
            }

            CustomMapMarker(markerState)
        }
    }
}
