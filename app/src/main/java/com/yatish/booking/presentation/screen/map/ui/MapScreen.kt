package com.yatish.booking.presentation.screen.map.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberMarkerState
import com.yatish.booking.presentation.screen.map.intent.MapScreenIntent
import com.yatish.booking.presentation.screen.map.ui.component.CustomMapMarker
import com.yatish.booking.presentation.screen.map.viewmodel.MapViewModel

@Composable
fun MapScreen(
    viewModel: MapViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LocationPermissionHandler(
        onDenied = { viewModel.onIntent(MapScreenIntent.OnPermissionDenied) },
        onGranted = { viewModel.onIntent(MapScreenIntent.OnPermissionGranted) },
    )

    val defaultPosition = LatLng(12.9716, 77.5946)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(defaultPosition, 5f)
    }

    LaunchedEffect(uiState.currentLocation) {
        uiState.currentLocation?.let { latLng ->
            cameraPositionState.animate(
                update = CameraUpdateFactory.newCameraPosition(
                    CameraPosition.fromLatLngZoom(latLng, 15f)
                ),
                durationMs = 500
            )
        }
    }

    LaunchedEffect(cameraPositionState.isMoving) {
        val center = cameraPositionState.position.target
        if (cameraPositionState.isMoving) {
            viewModel.onIntent(MapScreenIntent.OnMapDragging(center))
        } else {
            viewModel.onIntent(MapScreenIntent.OnMapIdle(center))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        Text(
            text = buildAnnotatedString {
                withStyle(style = SpanStyle(color = Color.Gray, fontWeight = FontWeight.Bold)) {
                    append("aqi  ")
                }
                withStyle(style = SpanStyle(color = Color.Black, fontWeight = FontWeight.Bold)) {
                    append(uiState.airQuality)
                }
            },
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .height(32.dp)
                .align(Alignment.End),
        )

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
            uiState.currentLocation?.let { latLng ->

                val markerState = rememberMarkerState()

                LaunchedEffect(latLng) {
                    markerState.position = latLng
                }

                CustomMapMarker(markerState)
            }
        }
    }
}
