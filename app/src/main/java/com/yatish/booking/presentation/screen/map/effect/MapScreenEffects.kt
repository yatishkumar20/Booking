package com.yatish.booking.presentation.screen.map.effect

import com.yatish.booking.domain.model.book.Book
import com.yatish.booking.presentation.screen.map.state.Address
import com.yatish.booking.presentation.screen.map.state.AddressType

sealed interface MapScreenEffects {
    data class NavigateToNickNameScreen(
        val address: Address,
        val addressType: AddressType,
    ) : MapScreenEffects

    data class NavigateToBookScreen(
        val book: Book
    ) : MapScreenEffects
}
