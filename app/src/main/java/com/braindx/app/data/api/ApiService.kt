package com.braindx.app.data.api

import okhttp3.MultipartBody
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

data class PredictionResponse(
    val predicted_class: String,
    val confidence: Float,
    val probabilities: Map<String, Float>,
    val inference_time_ms: Long = 0L,
    val model_name: String = "ResNet50"
)

interface ApiService {
    @Multipart
    @POST("predict")
    suspend fun predict(
        @Part image: MultipartBody.Part
    ): PredictionResponse
}