package com.yatish.booking.domain.model.book

data class BookHistory(
    val books: List<Book>,
    val totalCount: Int,
    val totalPrice: Double,
)
