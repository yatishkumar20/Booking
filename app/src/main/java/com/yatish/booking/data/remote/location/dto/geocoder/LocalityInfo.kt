package com.yatish.booking.data.remote.location.dto.geocoder

data class LocalityInfo(
    val administrative: List<Administrative>,
    val informative: List<Informative>
)