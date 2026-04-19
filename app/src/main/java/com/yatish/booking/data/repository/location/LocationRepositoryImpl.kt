package com.yatish.booking.data.repository.location

import android.annotation.SuppressLint
import android.content.Context
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.tasks.CancellationTokenSource
import com.yatish.booking.data.extension.round
import com.yatish.booking.data.remote.location.AqiService
import com.yatish.booking.data.remote.location.ReverseGeocodeService
import com.yatish.booking.data.remote.location.dto.aqi.toAqi
import com.yatish.booking.data.remote.location.dto.geocoder.toGeoAddress
import com.yatish.booking.di.network.AQIRetrofit
import com.yatish.booking.di.network.ReverseGeocoderRetrofit
import com.yatish.booking.domain.model.location.Aqi
import com.yatish.booking.domain.model.location.GeoAddress
import com.yatish.booking.domain.repository.location.LocationRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class LocationRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    @AQIRetrofit private val aqiService: AqiService,
    @ReverseGeocoderRetrofit private val geocodeService: ReverseGeocodeService,
) : LocationRepository {

    private val fusedClient = LocationServices.getFusedLocationProviderClient(context)

    @SuppressLint("MissingPermission")
    override suspend fun getCurrentLocation(): Result<LatLng> {
        return try {

            val cts = CancellationTokenSource()

            val location = fusedClient.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                cts.token
            ).await()

            if (location != null) {
                Result.success(LatLng(location.latitude.round(5), location.longitude.round(5)))
            } else {
                Result.failure(Exception("Location is null"))
            }

        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getAddress(latLng: LatLng): Result<GeoAddress> {
        return try {
            val result =
                geocodeService.getAddress(latLng.latitude.toString(), latLng.longitude.toString())
                    .toGeoAddress()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getAqi(latLng: LatLng): Result<Aqi> {
        return try {
            val result = aqiService.getAqi("geo:${latLng.latitude};${latLng.longitude}").toAqi()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
