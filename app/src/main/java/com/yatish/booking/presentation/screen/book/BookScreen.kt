package com.yatish.booking.presentation.screen.book

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.yatish.booking.domain.model.book.Book
import com.yatish.booking.presentation.navigation.Screen
import com.yatish.booking.presentation.screen.common.LocationItemComponent

@Composable
fun BookScreen(navHostController: NavHostController) {
    val book =
        navHostController.previousBackStackEntry?.savedStateHandle?.get<Book>("book")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
    ) {

        // Display from address and air quality
        LocationItemComponent(
            label = "A",
            name = book?.a?.name,
            airQuality = book?.a?.aqi,
            nickname = book?.a?.nickName
        )

        Spacer(Modifier.height(12.dp))

        HorizontalDivider()

        Spacer(Modifier.height(12.dp))

        // Display from address and air quality
        LocationItemComponent(
            label = "B",
            name = book?.b?.name,
            airQuality = book?.b?.aqi,
            nickname = book?.b?.nickName
        )

        Spacer(modifier = Modifier.weight(1f))

        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "price",
                style = TextStyle(
                    color = Color.Gray,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                ),
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = book?.price.toString(),
                style = TextStyle(
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                ),
            )
        }

        Spacer(Modifier.height(16.dp))

        Button(
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFEFFC400)
            ),
            onClick = {
                navHostController.navigate(Screen.BookHistory.route)
            }
        ) {
            Text(
                text = "V",
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                softWrap = false,
                maxLines = 1
            )
        }
    }
}
