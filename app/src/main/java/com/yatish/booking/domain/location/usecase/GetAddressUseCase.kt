package com.yatish.booking.domain.location.usecase

import com.google.android.gms.maps.model.LatLng
import com.yatish.booking.domain.repository.LocationRepository
import javax.inject.Inject

class GetAddressUseCase  @Inject constructor(
    private val repository: LocationRepository
) {
    suspend operator fun invoke(latLng: LatLng) = repository.getAddress(latLng = latLng)
}