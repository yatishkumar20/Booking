package com.yatish.booking.domain.model.book

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class From(
    val aqi: Int,
    val latitude: Double,
    val longitude: Double,
    val name: String,
    val nickName: String?,
) : Parcelable