package com.yatish.booking.domain.usecase.location

import com.google.android.gms.maps.model.LatLng
import com.yatish.booking.domain.repository.location.LocationRepository
import javax.inject.Inject

class GetAddressUseCase  @Inject constructor(
    private val repository: LocationRepository
) {
    suspend operator fun invoke(latLng: LatLng) = repository.getAddress(latLng = latLng)
}