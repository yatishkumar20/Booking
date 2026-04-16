package com.yatish.booking.data.remote.dto.aqi

data class Pm10(
    val avg: Int,
    val day: String,
    val max: Int,
    val min: Int
)