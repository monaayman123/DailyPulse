package com.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class IpiLocationDto(
    @SerialName("city")
    var city: String,
    @SerialName("lat")
    var lat: Double,
    @SerialName("lon")
    var lon: Double,
    @SerialName("countryCode")
    var countryCode: String,
)
