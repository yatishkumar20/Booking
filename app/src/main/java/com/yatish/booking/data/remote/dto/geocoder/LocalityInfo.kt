package com.yatish.booking.data.remote.dto.geocoder

data class LocalityInfo(
    val administrative: List<Administrative>,
    val informative: List<Informative>
)