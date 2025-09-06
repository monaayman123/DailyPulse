package com.data.mapper

import com.data.dto.IpiLocationDto
import com.domain.model.LocationModel

fun IpiLocationDto.toLocation(): LocationModel{
    return LocationModel(
        city = this.city,
        countryCode = this.countryCode
    )
}