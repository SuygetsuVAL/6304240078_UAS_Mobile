package com.example.a6304240078_uas_mobile.data.api

import com.example.a6304240078_uas_mobile.data.model.SeminarsResponse
import retrofit2.http.GET

interface SeminarApiService {
    @GET("api/seminars")
    suspend fun getSeminars(): SeminarsResponse
}
