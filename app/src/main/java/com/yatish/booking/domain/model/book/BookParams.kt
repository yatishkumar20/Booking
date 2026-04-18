package com.yatish.booking.domain.model.book

import com.yatish.booking.presentation.screen.map.state.Address

data class BookParams(
    val fromAddress: Address,
    val toAddress: Address
)
