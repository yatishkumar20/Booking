package com.yatish.booking.presentation.screen.bookhistory

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.yatish.booking.presentation.navigation.Screen
import com.yatish.booking.presentation.screen.bookhistory.intent.BookHistoryScreenIntent
import com.yatish.booking.presentation.screen.bookhistory.state.BookHistoryUiState
import com.yatish.booking.presentation.screen.bookhistory.state.HistoryData
import com.yatish.booking.presentation.screen.bookhistory.viewmodel.BookHistoryViewModel

@Composable
fun BookHistoryScreen(
    navHostController: NavHostController,
    viewModel: BookHistoryViewModel = hiltViewModel()
) {

    LaunchedEffect(Unit) {
        viewModel.onIntent(BookHistoryScreenIntent.OnViewHistory)
    }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    BackHandler {
        navHostController.popBackStack(Screen.Home.route, false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
    ) {

        when (val state = uiState) {
            is BookHistoryUiState.Loading -> Unit
            is BookHistoryUiState.Success -> {
                DisplayBookingHistory(state.data)
            }

            is BookHistoryUiState.Error -> {
                Text(state.message)
            }
        }
    }

    if (uiState is BookHistoryUiState.Loading) {
        DisplayProgress()
    }
}

@Composable
fun DisplayProgress() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun DisplayBookingHistory(data: HistoryData) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Total count",
                style = TextStyle(
                    color = Color.Gray,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = data.totalCount.toString(),
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }

        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Total price",
                style = TextStyle(
                    color = Color.Gray,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = data.totalPrice.toString(),
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }

    Spacer(Modifier.height(8.dp))

    HorizontalDivider(Modifier.fillMaxWidth(), thickness = 6.dp, color = Color.LightGray)

    data.books.forEach { item ->
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)) {
            Column(modifier = Modifier.weight(0.1f)) {
                Text(
                    text = "A",
                    style = TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = "B",
                    style = TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
            Column(modifier = Modifier.weight(0.9f)) {
                Text(
                    text = item.a.name,
                    style = TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = item.b.name,
                    style = TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
        if (item != data.books.last()) {
            HorizontalDivider()
        }
    }

}
