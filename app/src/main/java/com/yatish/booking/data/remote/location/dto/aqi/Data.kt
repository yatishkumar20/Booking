package com.yatish.booking.data.remote.location.dto.aqi

data class Data(
    val aqi: Double,
    val attributions: List<Attribution>,
    val city: City,
    val debug: Debug,
    val dominentpol: String,
    val forecast: Forecast,
    val iaqi: Iaqi,
    val idx: Double,
    val time: Time
)