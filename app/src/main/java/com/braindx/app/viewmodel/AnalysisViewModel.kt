package com.braindx.app.viewmodel

import android.app.Application
import android.util.Log
import android.graphics.Bitmap
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.braindx.app.data.model.BrainClasses
import com.braindx.app.data.model.InferenceMode
import com.braindx.app.data.model.PredictionResult
import com.braindx.app.ml.TFLiteClassifier
import com.braindx.app.utils.ImageUtils
import com.braindx.app.utils.ImageValidationUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.braindx.app.data.api.RetrofitClient
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

sealed class AnalysisUiState {
    data object Idle : AnalysisUiState()
    data object Analyzing : AnalysisUiState()
    data class Success(val result: PredictionResult) : AnalysisUiState()
    data class Error(val message: String) : AnalysisUiState()
}

class AnalysisViewModel(application: Application) : AndroidViewModel(application) {

    private val context = getApplication<Application>().applicationContext

    private val classifier: TFLiteClassifier by lazy {
        TFLiteClassifier(context)
    }

    private val _uiState = MutableStateFlow<AnalysisUiState>(AnalysisUiState.Idle)
    val uiState: StateFlow<AnalysisUiState> = _uiState

    private val _selectedImageUri = MutableStateFlow<Uri?>(null)
    val selectedImageUri: StateFlow<Uri?> = _selectedImageUri

    private val _selectedBitmap = MutableStateFlow<Bitmap?>(null)
    val selectedBitmap: StateFlow<Bitmap?> = _selectedBitmap

    fun setImage(uri: Uri) {
        _selectedImageUri.value = uri
        _uiState.value = AnalysisUiState.Idle

        viewModelScope.launch {
            val bitmap = withContext(Dispatchers.IO) {
                ImageUtils.uriToBitmap(context, uri)
            }

            if (bitmap == null) {
                _selectedBitmap.value = null
                _uiState.value = AnalysisUiState.Error(
                    "Görsel okunamadı. Lütfen farklı bir görüntü seçin."
                )
            } else {
                _selectedBitmap.value = bitmap
            }
        }
    }

    fun analyze() {
        val bitmap = _selectedBitmap.value

        if (bitmap == null) {
            _uiState.value = AnalysisUiState.Error(
                "Lütfen analiz için bir beyin MR görüntüsü seçin."
            )
            return
        }

        if (!ImageValidationUtils.isLikelyBrainMri(bitmap)) {
            _uiState.value = AnalysisUiState.Error(
                "Lütfen yalnızca beyin MR görüntüsü yükleyin. Seçilen görsel MR görüntüsü olarak algılanmadı."
            )
            return
        }

        _uiState.value = AnalysisUiState.Analyzing

        viewModelScope.launch {
            val result = analyzeOnline(bitmap) ?: analyzeOffline(bitmap)

            _uiState.value = if (result != null) {
                AnalysisUiState.Success(result)
            } else {
                AnalysisUiState.Error(
                    "Model çalıştırılamadı. Lütfen internet bağlantınızı kontrol edin veya daha sonra tekrar deneyin."                )
            }
        }
    }

    private suspend fun analyzeOffline(bitmap: Bitmap): PredictionResult? {
        return withContext(Dispatchers.Default) {
            try {
                val startTime = System.currentTimeMillis()

                val probabilities = classifier.classify(bitmap)
                    ?: return@withContext null

                val inferenceTime = System.currentTimeMillis() - startTime

                val bestPrediction = probabilities.maxByOrNull { it.value }
                    ?: return@withContext null

                PredictionResult(
                    predictedClass = bestPrediction.key,
                    displayName = BrainClasses.displayName(bestPrediction.key),
                    confidence = bestPrediction.value,
                    probabilities = probabilities,
                    inferenceTimeMs = inferenceTime,
                    mode = InferenceMode.OFFLINE,
                    emoji = BrainClasses.emoji(bestPrediction.key)
                )
            } catch (e: Exception) {
                Log.e("BrainDxOnline", "Online API hatası: ${e.message}", e)
                null
            }
        }
    }

    fun reset() {
        _uiState.value = AnalysisUiState.Idle
        _selectedImageUri.value = null
        _selectedBitmap.value = null
    }

    private suspend fun analyzeOnline(bitmap: Bitmap): PredictionResult? {
        return withContext(Dispatchers.IO) {
            try {
                val startTime = System.currentTimeMillis()

                val imageBytes = ImageUtils.bitmapToByteArray(bitmap)

                val requestBody = imageBytes.toRequestBody("image/jpeg".toMediaTypeOrNull())

                val imagePart = MultipartBody.Part.createFormData(
                    name = "file",
                    filename = "brain_mri.jpg",
                    body = requestBody
                )

                val response = RetrofitClient.apiService.predict(imagePart)

                val inferenceTime = if (response.inference_time_ms > 0) {
                    response.inference_time_ms
                } else {
                    System.currentTimeMillis() - startTime
                }

                PredictionResult(
                    predictedClass = response.predicted_class,
                    displayName = BrainClasses.displayName(response.predicted_class),
                    confidence = response.confidence,
                    probabilities = response.probabilities,
                    inferenceTimeMs = inferenceTime,
                    mode = InferenceMode.ONLINE,
                    emoji = BrainClasses.emoji(response.predicted_class)
                )
            } catch (e: Exception) {
                null
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        classifier.close()
    }
}