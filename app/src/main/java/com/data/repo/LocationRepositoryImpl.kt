package com.data.repo

import android.annotation.SuppressLint
import com.data.dto.IpiLocationDto
import com.data.mapper.toLocation
import com.domain.model.LocationModel
import com.domain.repository.LocationRepository
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.Json
import javax.inject.Inject

class  LocationRepositoryImpl @Inject constructor(
    private val client: HttpClient,
    private val json: Json
): LocationRepository {
    @SuppressLint("SuspiciousIndentation")
    override suspend fun getCurrentLocation(): LocationModel {
     val response = client.get("http://ip-api.com/json")
        return json.decodeFromString<IpiLocationDto>(response.bodyAsText()).toLocation()
    }
}