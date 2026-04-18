package com.yatish.booking.data.remote.location.dto.aqi

data class Daily(
    val o3: List<O3>,
    val pm10: List<Pm10>,
    val pm25: List<Pm10>,
    val uvi: List<Uvi>
)