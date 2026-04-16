package com.yatish.booking.data.remote

import com.yatish.booking.BuildConfig
import com.yatish.booking.data.remote.dto.aqi.AqiDto
import retrofit2.http.GET
import retrofit2.http.Path

interface AqiService {

    @GET("feed/{geo}?token=${BuildConfig.AQI_TOKEN}")
    suspend fun getAqi(@Path("geo") geo: String): AqiDto

}
