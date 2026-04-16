package com.yatish.booking.domain.repository

import com.google.android.gms.maps.model.LatLng
import com.yatish.booking.domain.model.Aqi
import com.yatish.booking.domain.model.GeoAddress

interface LocationRepository {
    suspend fun getCurrentLocation(): Result<LatLng>
    suspend fun getAddress(latLng: LatLng): GeoAddress
    suspend fun getAqi(latLng: LatLng): Aqi
}