package com.yatish.booking.data.remote

import com.yatish.booking.BuildConfig
import com.yatish.booking.data.remote.dto.geocoder.GeoCoderDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ReverseGeocodeService {

    @GET("reverse-geocode")
    suspend fun getAddress(
        @Query("latitude") latitude: String,
        @Query("longitude") longitude: String,
        @Query("localityLanguage") localityLanguage: String = "en",
        @Query("key") key: String = BuildConfig.GC_API_KEY,
    ): GeoCoderDto
}
