package com.yatish.booking.presentation.screen.common

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yatish.booking.presentation.screen.map.state.Address

@Composable
fun LocationItemComponent(
    label: String,
    address: Address?
) {
    Row {

        Text(label, style = TextStyle(fontWeight = FontWeight.Bold))
        Spacer(Modifier.width(16.dp))
        address?.let {
            Text(text = it.name ?: "NA", style = TextStyle(fontWeight = FontWeight.Bold))
        }
    }

    Spacer(Modifier.height(16.dp))

    Row(modifier = Modifier.padding(start = 32.dp)) {
        Text("aqi", style = TextStyle(color = Color.Gray))
        Spacer(Modifier.width(48.dp))
        address?.let {
            Text(text = it.airQuality ?: "0", style = TextStyle(fontWeight = FontWeight.Bold))
        }

    }
}