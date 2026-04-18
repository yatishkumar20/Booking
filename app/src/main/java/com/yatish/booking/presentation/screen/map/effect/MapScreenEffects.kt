package com.yatish.booking.presentation.screen.map.effect

import com.yatish.booking.presentation.screen.map.state.Address
import com.yatish.booking.presentation.screen.map.state.AddressType

sealed interface MapScreenEffects {
    data class NavigateToNickNameScreen(
        val address: Address,
        val addressType: AddressType,
    ): MapScreenEffects
}
