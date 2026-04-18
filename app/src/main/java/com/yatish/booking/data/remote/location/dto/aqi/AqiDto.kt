package com.yatish.booking.data.remote.location.dto.aqi

import com.yatish.booking.domain.model.location.Aqi

data class AqiDto(
    val data: Data,
    val status: String
)

fun AqiDto.toAqi(): Aqi {
    return Aqi(data.aqi.toInt().toString())
}
