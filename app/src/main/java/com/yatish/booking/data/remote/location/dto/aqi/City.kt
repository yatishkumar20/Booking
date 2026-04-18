package com.yatish.booking.data.remote.location.dto.aqi

data class City(
    val geo: List<Double>,
    val location: String,
    val name: String,
    val url: String
)