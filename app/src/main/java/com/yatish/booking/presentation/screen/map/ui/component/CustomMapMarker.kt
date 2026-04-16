package com.yatish.booking.presentation.screen.map.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.MarkerComposable
import com.google.maps.android.compose.MarkerState
import com.yatish.booking.R

@Composable
fun CustomMapMarker(
    location: LatLng,
) {
    val markerState = remember { MarkerState(position = location) }
    MarkerComposable(
        state = markerState,
    ) {
        Image(
            painter = painterResource(R.drawable.location_pin),
            contentDescription = "",
            modifier = Modifier
                .height(54.dp)
                .width(32.dp)
        )
    }
}