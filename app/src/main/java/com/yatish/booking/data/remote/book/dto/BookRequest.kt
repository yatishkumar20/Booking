package com.yatish.booking.data.remote.book.dto

import com.yatish.booking.domain.model.book.BookParams

data class BookRequest(
    val a: A,
    val b: B
)

fun BookParams.toBookRequest() : BookRequest {
    return BookRequest(
        a = A(
            aqi = fromAddress.airQuality?.toInt() ?: 0,
            latitude = fromAddress.location?.latitude ?: 0.0,
            longitude = fromAddress.location?.longitude ?: 0.0,
            name = fromAddress.name ?: "",
            nickName = fromAddress.nickName ?: "",
        ),
        b = B(
            aqi = toAddress.airQuality?.toInt() ?: 0,
            latitude = toAddress.location?.latitude ?: 0.0,
            longitude = toAddress.location?.longitude ?: 0.0,
            name = toAddress.name ?: "",
            nickName = toAddress.nickName ?: "",
        )
    )
}