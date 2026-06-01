package com.braindx.app.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.braindx.app.viewmodel.AnalysisUiState
import com.braindx.app.viewmodel.AnalysisViewModel

private val PrimaryBlue = Color(0xFF1565C0)
private val BackgroundLight = Color(0xFFF5F7FB)
private val SurfaceWhite = Color.White
private val TextSecondary = Color(0xFF6B7280)
private val SuccessGreen = Color(0xFF2E7D32)
private val WarningAmber = Color(0xFFFF8F00)
private val ErrorRed = Color(0xFFD32F2F)

private val classLabels = listOf("glioma", "meningioma", "notumor", "pituitary")

private fun displayName(key: String): String {
    return when (key) {
        "glioma" -> "Glioma Tümörü"
        "meningioma" -> "Meningioma Tümörü"
        "notumor" -> "Tümör Yok"
        "pituitary" -> "Hipofiz Tümörü"
        else -> key
    }
}

private fun classEmoji(key: String): String {
    return when (key) {
        "glioma" -> "🔴"
        "meningioma" -> "🟠"
        "notumor" -> "🟢"
        "pituitary" -> "🔵"
        else -> "⚪"
    }
}

private fun classDescription(key: String): String {
    return when (key) {
        "glioma" -> "Glioma sınıfı için tahmin üretilmiştir. Klinik yorum için uzman değerlendirmesi gereklidir."
        "meningioma" -> "Meningioma sınıfı için tahmin üretilmiştir. Sonuç karar destek amacıyla değerlendirilmelidir."
        "notumor" -> "Model, görüntüyü tümör yok sınıfına en yakın olasılıkla değerlendirmiştir. Klinik doğrulama gereklidir."
        "pituitary" -> "Hipofiz tümörü sınıfı için tahmin üretilmiştir. Klinik doğrulama uzman tarafından yapılmalıdır."
        else -> "Model bu sınıf için tahmin üretmiştir."
    }
}

private fun classColor(key: String): Color {
    return when (key) {
        "glioma" -> ErrorRed
        "meningioma" -> WarningAmber
        "notumor" -> SuccessGreen
        "pituitary" -> PrimaryBlue
        else -> TextSecondary
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    viewModel: AnalysisViewModel,
    onNewAnalysis: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val imageUri by viewModel.selectedImageUri.collectAsState()
    val result = (uiState as? AnalysisUiState.Success)?.result ?: return

    val predictedClass = result.predictedClass
    val resultColor = classColor(predictedClass)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Analiz Sonucu",
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNewAnalysis) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Geri"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SurfaceWhite
                )
            )
        },
        containerColor = BackgroundLight
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            imageUri?.let {
                AsyncImage(
                    model = it,
                    contentDescription = "Analiz edilen MR görüntüsü",
                    modifier = Modifier
                        .size(170.dp)
                        .clip(RoundedCornerShape(18.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = resultColor.copy(alpha = 0.10f)
                ),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(
                    width = 2.dp,
                    color = resultColor.copy(alpha = 0.40f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = classEmoji(predictedClass),
                        fontSize = 48.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = displayName(predictedClass),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = resultColor,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Güven Skoru: %${"%.1f".format(result.confidence * 100)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextSecondary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    LinearProgressIndicator(
                        progress = { result.confidence },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(CircleShape),
                        color = resultColor,
                        trackColor = resultColor.copy(alpha = 0.20f)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = classDescription(predictedClass),
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Sınıf Olasılıkları",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium,
                        color = PrimaryBlue
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    classLabels
                        .sortedByDescending { result.probabilities[it] ?: 0f }
                        .forEach { classKey ->
                            val probability = result.probabilities[classKey] ?: 0f
                            val color = classColor(classKey)
                            val animatedProbability by animateFloatAsState(
                                targetValue = probability,
                                label = classKey
                            )

                            ProbabilityRow(
                                emoji = classEmoji(classKey),
                                name = displayName(classKey),
                                probability = probability,
                                animatedProbability = animatedProbability,
                                color = color,
                                isPredicted = classKey == predictedClass
                            )
                        }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoChip(
                    icon = if (result.mode.label.contains("Çevrimiçi")) "🌐" else "📵",
                    label = result.mode.label,
                    modifier = Modifier.weight(1f)
                )

                InfoChip(
                    icon = "⏱",
                    label = "${result.inferenceTimeMs} ms",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = PrimaryBlue.copy(alpha = 0.06f)
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Sonuç Yorumu",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleSmall,
                        color = PrimaryBlue
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Bu ekranda modelin tahmin ettiği sınıf, güven skoru, sınıf olasılıkları, çalışma modu ve tahmin süresi gösterilmektedir. Sonuçlar karar destek amacıyla sunulur.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onNewAnalysis,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryBlue
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Yeni Analiz",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "⚠️ Bu uygulama yalnızca eğitim ve araştırma amaçlıdır. Klinik tanı için uzman doktora başvurulmalıdır.",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary.copy(alpha = 0.75f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    }
}

@Composable
fun ProbabilityRow(
    emoji: String,
    name: String,
    probability: Float,
    animatedProbability: Float,
    color: Color,
    isPredicted: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = emoji,
            fontSize = 16.sp,
            modifier = Modifier.width(28.dp)
        )

        Text(
            text = name,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.width(132.dp),
            color = if (isPredicted) color else TextSecondary,
            fontWeight = if (isPredicted) FontWeight.Bold else FontWeight.Normal
        )

        LinearProgressIndicator(
            progress = { animatedProbability },
            modifier = Modifier
                .weight(1f)
                .height(8.dp)
                .clip(CircleShape),
            color = color,
            trackColor = color.copy(alpha = 0.15f)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = "%${"%.1f".format(probability * 100)}",
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.width(44.dp),
            color = if (isPredicted) color else TextSecondary,
            fontWeight = if (isPredicted) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun InfoChip(
    icon: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = PrimaryBlue.copy(alpha = 0.07f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = icon,
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = PrimaryBlue,
                fontWeight = FontWeight.Medium
            )
        }
    }
}