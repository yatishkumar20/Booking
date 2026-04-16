package com.yatish.booking.domain.location

import com.google.android.gms.maps.model.LatLng

interface LocationRepository {
    suspend fun getCurrentLocation(): Result<LatLng>
}
