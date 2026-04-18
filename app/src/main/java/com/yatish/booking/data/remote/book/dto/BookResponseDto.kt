package com.yatish.booking.data.remote.book.dto

import com.yatish.booking.domain.model.book.Book
import com.yatish.booking.domain.model.book.From
import com.yatish.booking.domain.model.book.To

data class BookResponseDto(
    val a: A,
    val b: B,
    val price: Int
)

fun BookResponseDto.toBook(): Book {
    return Book(
        a = a.toDomainA(),
        b = b.toDomainB(),
        price = price,
    )
}

private fun A.toDomainA(): From {
    return From(
        aqi = aqi,
        latitude = latitude,
        longitude = longitude,
        name = name,
        nickName = nickName,
    )
}

private fun B.toDomainB(): To {
    return To(
        aqi = aqi,
        latitude = latitude,
        longitude = longitude,
        name = name,
        nickName = nickName,
    )
}
