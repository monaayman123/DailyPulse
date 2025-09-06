package com.domain.useCase.location

import com.domain.model.LocationModel
import com.domain.repository.LocationRepository
import javax.inject.Inject

class GetLocationUseCase @Inject constructor(
    private val locationRepository: LocationRepository
) {
    suspend operator fun invoke(): LocationModel {
        return locationRepository.getCurrentLocation()
    }
}