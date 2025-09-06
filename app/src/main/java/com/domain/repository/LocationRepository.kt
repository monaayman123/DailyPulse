package com.domain.repository

import com.domain.model.LocationModel

interface LocationRepository {
    suspend fun getCurrentLocation(): LocationModel
}