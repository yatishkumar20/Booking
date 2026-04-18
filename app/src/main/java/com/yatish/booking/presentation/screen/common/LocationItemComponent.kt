package com.yatish.booking.presentation.screen.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun LocationItemComponent(
    label: String,
    name: String?,
    airQuality: Int?,
    nickname: String? = null
) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = TextStyle(fontWeight = FontWeight.Bold),
            modifier = Modifier.weight(0.1f)
        )
        Text(
            text = name ?: "NA",
            style = TextStyle(fontWeight = FontWeight.Bold),
            modifier = Modifier.weight(0.9f)
        )
    }

    Spacer(Modifier.height(16.dp))

    Row(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.weight(0.4f).padding(start = 32.dp)) {
            Text(
                text = "aqi",
                style = TextStyle(color = Color.Gray),
            )
            Spacer(Modifier.height(8.dp))
            nickname?.let {
                Text(
                    text = "nickname",
                    style = TextStyle(color = Color.Gray),
                )
            }
        }

        Column(modifier = Modifier.weight(0.6f).padding(start = 32.dp)) {
            Text(
                text = airQuality?.toString() ?: "0",
                style = TextStyle(fontWeight = FontWeight.Bold),
            )
            Spacer(Modifier.height(8.dp))
            nickname?.let {
                Text(
                    text = it,
                    style = TextStyle(fontWeight = FontWeight.Bold),
                )
            }
        }
    }

}