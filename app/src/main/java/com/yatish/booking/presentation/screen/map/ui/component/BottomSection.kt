package com.yatish.booking.presentation.screen.map.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yatish.booking.presentation.screen.map.intent.MapScreenIntent
import com.yatish.booking.presentation.screen.map.state.Address
import com.yatish.booking.presentation.screen.map.state.AddressType

@Composable
fun BottomSection(
    fromAddress: Address,
    toAddress: Address,
    onClick: (MapScreenIntent) -> Unit,
) {
    Row(
        modifier = Modifier
            .height(IntrinsicSize.Min)
            .padding(
                start = 12.dp,
                end = 12.dp,
                top = 12.dp,
                bottom = 16.dp,
            )
    ) {

        Column(modifier = Modifier.weight(8f)) {

            Box {
                TextField(
                    value = fromAddress.nickName ?: fromAddress.name ?: "A",
                    onValueChange = { },
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true,
                    readOnly = true,
                    textStyle = TextStyle(fontWeight = FontWeight.Bold),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                    ),
                )

                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable {
                            if (fromAddress != Address()) {
                                onClick(MapScreenIntent.OnAddressFieldClick(AddressType.FROM))
                            }
                        }
                )
            }


            Spacer(Modifier.height(8.dp))

            Box {
                TextField(
                    value = toAddress.nickName ?: toAddress.name ?: "B",
                    onValueChange = { },
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true,
                    readOnly = true,
                    textStyle = TextStyle(fontWeight = FontWeight.Bold),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                    )
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable {
                            if (toAddress != Address()) {
                                onClick(MapScreenIntent.OnAddressFieldClick(AddressType.TO))
                            }
                        }
                )
            }

        }

        Spacer(Modifier.width(8.dp))

        val buttonLabel = if (fromAddress.name == null) {
            "Set A"
        } else if (toAddress.name == null) {
            "Set B"
        } else {
            "Book"
        }

        Button(
            modifier = Modifier
                .fillMaxHeight()
                .weight(3f),
            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFEFFC400)
            ),
            onClick = {
                if (buttonLabel == "Book") {
                    onClick(MapScreenIntent.OnBook)
                } else {
                    onClick(MapScreenIntent.OnSelectAddress)
                }
            }
        ) {
            Text(
                text = buttonLabel,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                softWrap = false,
                maxLines = 1
            )
        }

    }
}