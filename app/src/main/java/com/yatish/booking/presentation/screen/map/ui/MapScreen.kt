package com.yatish.booking.presentation.screen.map.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.rememberCameraPositionState
import com.yatish.booking.presentation.navigation.Screen
import com.yatish.booking.presentation.screen.map.effect.MapScreenEffects
import com.yatish.booking.presentation.screen.map.intent.MapScreenIntent
import com.yatish.booking.presentation.screen.map.state.Address
import com.yatish.booking.presentation.screen.map.state.AddressType
import com.yatish.booking.presentation.screen.map.ui.component.BottomSection
import com.yatish.booking.presentation.screen.map.ui.component.GoogleMapSection
import com.yatish.booking.presentation.screen.map.ui.component.HeaderSection
import com.yatish.booking.presentation.screen.map.viewmodel.MapViewModel

@Composable
fun MapScreen(
    navController: NavController,
    viewModel: MapViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val nickName by navController.currentBackStackEntry?.savedStateHandle
        ?.getStateFlow<String?>("nick_name", null)
        ?.collectAsStateWithLifecycle()
        ?: remember { mutableStateOf(null) }

    val addressType by navController.currentBackStackEntry?.savedStateHandle
        ?.getStateFlow<String?>("address_type", null)
        ?.collectAsStateWithLifecycle()
        ?: remember { mutableStateOf(null) }


    LaunchedEffect(nickName, addressType) {
        if (nickName != null && addressType != null) {

            val addressType = AddressType.valueOf(addressType ?: AddressType.FROM.name)

            viewModel.onIntent(
                MapScreenIntent.OnBackFromNickNameScreen(
                    addressType = addressType,
                    nickName = nickName ?: ""
                )
            )
        }
    }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is MapScreenEffects.NavigateToNickNameScreen -> {
                    navController.currentBackStackEntry?.savedStateHandle?.set(
                        "address",
                        effect.address
                    )
                    navController.navigate(Screen.NickName.createRoute(effect.addressType.name))
                }

                is MapScreenEffects.NavigateToBookScreen -> {
                    navController.currentBackStackEntry?.savedStateHandle?.set("book", effect.book)
                    navController.navigate(Screen.Book.route)
                }
            }
        }
    }

    LocationPermissionHandler(
        onDenied = { viewModel.onIntent(MapScreenIntent.OnPermissionDenied) },
        onGranted = { viewModel.onIntent(MapScreenIntent.OnPermissionGranted) },
    )

    val defaultPosition = LatLng(12.9716, 77.5946)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(defaultPosition, 5f)
    }

    LaunchedEffect(uiState.currentLocation) {
        if (uiState.currentLocation != defaultPosition && uiState.fromAddress == Address()) {
            uiState.currentLocation?.let { latLng ->
                cameraPositionState.animate(
                    update = CameraUpdateFactory.newCameraPosition(
                        CameraPosition.fromLatLngZoom(latLng, 15f)
                    ),
                    durationMs = 800
                )
            }
        }
    }

    LaunchedEffect(cameraPositionState.isMoving) {
        if (uiState.fromAddress == Address() || uiState.toAddress == Address()) {
            val center = cameraPositionState.position.target
            if (cameraPositionState.isMoving) {
                viewModel.onIntent(MapScreenIntent.OnMapDragging(center))
            } else {
                viewModel.onIntent(MapScreenIntent.OnMapIdle(center))
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        // Display air quality
        HeaderSection(uiState.airQuality)

        // Display google map
        GoogleMapSection(
            cameraPositionState = cameraPositionState,
            fromAddress = uiState.fromAddress,
            toAddress = uiState.toAddress,
            currentLocation = uiState.currentLocation
        )

        // Display text field and button
        BottomSection(
            fromAddress = uiState.fromAddress,
            toAddress = uiState.toAddress
        ) { intent ->
            viewModel.onIntent(intent)
        }
    }
}
