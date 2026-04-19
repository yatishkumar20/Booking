package com.yatish.booking.domain.model.book

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Book(
    val a: From,
    val b: To,
    val price: Int
) : Parcelable