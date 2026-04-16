package com.yatish.booking.data.remote.dto.geocoder

import com.yatish.booking.domain.model.GeoAddress

data class GeoCoderDto(
    val city: String,
    val continent: String,
    val continentCode: String,
    val countryCode: String,
    val countryName: String,
    val latitude: Double,
    val locality: String,
    val localityInfo: LocalityInfo,
    val localityLanguageRequested: String,
    val longitude: Double,
    val plusCode: String,
    val postcode: String,
    val principalSubdivision: String,
    val principalSubdivisionCode: String
)

fun GeoCoderDto.toGeoAddress(): GeoAddress {
    val addressParts = listOfNotNull(
        locality,
        city,
        principalSubdivision,
        postcode,
        countryName
    )
    return GeoAddress(buildString { appendLine(addressParts.joinToString(", ")) })
}