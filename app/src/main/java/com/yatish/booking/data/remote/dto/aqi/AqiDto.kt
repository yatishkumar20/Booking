package com.yatish.booking.data.remote.dto.aqi

import com.yatish.booking.domain.model.Aqi

data class AqiDto(
    val data: Data,
    val status: String
)

fun AqiDto.toAqi(): Aqi {
    return Aqi(data.aqi.toInt().toString())
}
