package com.yatish.booking.domain.usecase.location

import com.yatish.booking.domain.repository.location.LocationRepository
import javax.inject.Inject

class GetCurrentLocationUseCase @Inject constructor(
    private val repository: LocationRepository
) {
    suspend operator fun invoke() = repository.getCurrentLocation()
}