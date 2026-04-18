package com.yatish.booking.data.remote.location

import com.yatish.booking.BuildConfig
import com.yatish.booking.data.remote.location.dto.aqi.AqiDto
import retrofit2.http.GET
import retrofit2.http.Path

interface AqiService {

    @GET("feed/{geo}?token=${BuildConfig.AQI_TOKEN}")
    suspend fun getAqi(@Path("geo") geo: String): AqiDto

}