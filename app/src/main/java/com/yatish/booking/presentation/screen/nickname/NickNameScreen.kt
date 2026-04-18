package com.yatish.booking.presentation.screen.nickname

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.yatish.booking.presentation.screen.common.LocationItemComponent
import com.yatish.booking.presentation.screen.map.state.Address
import com.yatish.booking.presentation.screen.map.state.AddressType

@Composable
fun NickNameScreen(
    navHostController: NavHostController,
    addressType: String,
) {
    val address =
        navHostController.previousBackStackEntry?.savedStateHandle?.get<Address>("address")

    val label = if (addressType == AddressType.FROM.name) {
        "A"
    } else {
        "B"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
    ) {

        // Display address and air quality
        LocationItemComponent(
            label = label,
            name = address?.name,
            airQuality = address?.airQuality?.toInt()
        )

        Spacer(modifier = Modifier.weight(1f))

        var nickName by remember { mutableStateOf(address?.nickName ?: "") }

        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = nickName,
            onValueChange = { if (it.length <= 20) nickName = it },
            shape = RoundedCornerShape(8.dp),
            placeholder = { Text("nickname", style = TextStyle(fontWeight = FontWeight.Bold)) },
            singleLine = true,
            textStyle = TextStyle(fontWeight = FontWeight.Bold),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
            ),
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFEFFC400)
            ),
            onClick = {
                if (nickName.isNotEmpty()) {
                    navHostController.previousBackStackEntry?.savedStateHandle?.set(
                        "nick_name",
                        nickName
                    )
                }
                navHostController.previousBackStackEntry?.savedStateHandle?.set(
                    "address_type",
                    addressType
                )
                navHostController.popBackStack()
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
