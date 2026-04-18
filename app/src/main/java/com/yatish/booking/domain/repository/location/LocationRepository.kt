package com.yatish.booking.domain.repository.location

import com.google.android.gms.maps.model.LatLng
import com.yatish.booking.domain.model.location.Aqi
import com.yatish.booking.domain.model.location.GeoAddress

interface LocationRepository {
    suspend fun getCurrentLocation(): Result<LatLng>
    suspend fun getAddress(latLng: LatLng): Result<GeoAddress>
    suspend fun getAqi(latLng: LatLng): Result<Aqi>
}