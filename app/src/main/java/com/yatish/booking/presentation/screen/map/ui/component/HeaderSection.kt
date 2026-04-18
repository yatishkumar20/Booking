package com.yatish.booking.presentation.screen.map.ui.component

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp

@Composable
fun ColumnScope.HeaderSection(airQuality: String?) {
    Text(
        text = buildAnnotatedString {
            withStyle(style = SpanStyle(color = Color.Gray, fontWeight = FontWeight.Bold)) {
                append("aqi  ")
            }
            withStyle(style = SpanStyle(color = Color.Black, fontWeight = FontWeight.Bold)) {
                append(airQuality)
            }
        },
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .height(32.dp)
            .align(Alignment.End),
    )
}
