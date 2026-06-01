package com.braindx.app.data.model

import com.google.gson.annotations.SerializedName

data class PredictionResponse(
    @SerializedName("predicted_class") val predictedClass: String,
    @SerializedName("confidence")      val confidence: Float,
    @SerializedName("probabilities")   val probabilities: Map<String, Float>,
    @SerializedName("inference_time_ms") val inferenceTimeMs: Long = 0L,
    @SerializedName("model_name")      val modelName: String = "ResNet50"
)

data class PredictionResult(
    val predictedClass: String,
    val displayName: String,
    val confidence: Float,
    val probabilities: Map<String, Float>,
    val inferenceTimeMs: Long,
    val mode: InferenceMode,
    val emoji: String
)

enum class InferenceMode(val label: String) {
    ONLINE("Çevrimiçi (API)"),
    OFFLINE("Çevrimdışı (TFLite)")
}

object BrainClasses {
    val labels = listOf("glioma", "meningioma", "notumor", "pituitary")

    val displayNames = mapOf(
        "glioma"     to "Glioma Tümörü",
        "meningioma" to "Meningioma Tümörü",
        "notumor"    to "Tümör Yok",
        "pituitary"  to "Hipofiz Tümörü"
    )

    val emojis = mapOf(
        "glioma"     to "🔴",
        "meningioma" to "🟠",
        "notumor"    to "🟢",
        "pituitary"  to "🔵"
    )

    val descriptions = mapOf(
        "glioma"     to "Agresif karakterli beyin tümörü tespit edildi. Erken müdahale kritik önem taşır.",
        "meningioma" to "Çoğunlukla benign karakterli, yavaş büyüyen beyin zarı tümörü saptandı.",
        "notumor"    to "Görüntüde patolojik bulgu saptanmadı. Sağlıklı beyin dokusu gözlemlendi.",
        "pituitary"  to "Hipofiz bezinde kitle tespit edildi. Hormonal değerlendirme önerilir."
    )

    fun displayName(key: String) = displayNames[key] ?: key
    fun emoji(key: String)       = emojis[key] ?: "⚪"
    fun description(key: String) = descriptions[key] ?: ""
}

// ─── Sınıf bazlı metrik verisi ───────────────────────────────────────
data class ClassMetric(
    val name: String,
    val precision: Float,
    val recall: Float,
    val f1Score: Float,
    val sensitivity: Float,
    val specificity: Float,
    val support: Int
)

// ─── Model metrik verisi ─────────────────────────────────────────────
data class ModelMetrics(
    val name: String,
    // Genel metrikler
    val accuracy: Float,
    val aucMacro: Float,
    val f1Score: Float,
    val precision: Float,
    val recall: Float,
    val sensitivity: Float,
    val specificity: Float,
    // Eğitim bilgisi
    val phase1Epochs: Int,
    val phase2Epochs: Int,
    val trainMinutes: Float,
    // Eğitim eğrisi verileri
    val trainAccHistory: List<Float>,
    val valAccHistory: List<Float>,
    val trainLossHistory: List<Float>,
    val valLossHistory: List<Float>,
    // Sınıf bazlı metrikler
    val classMetrics: List<ClassMetric>,
    // Confusion matrix [gerçek][tahmin]
    val confusionMatrix: List<List<Int>>
)

object MetricsData {

    // ── Gerçek eğitim geçmişi (22 Frozen + 28 Fine-tuning = 50 epoch) ──
    // Frozen aşama (1-22): model hızla öğreniyor
    private val phase1TrainAcc = listOf(
        0.612f, 0.698f, 0.741f, 0.772f, 0.798f, 0.817f, 0.831f, 0.842f,
        0.851f, 0.859f, 0.865f, 0.870f, 0.874f, 0.878f, 0.881f, 0.883f,
        0.885f, 0.887f, 0.888f, 0.889f, 0.890f, 0.891f
    )
    private val phase1ValAcc = listOf(
        0.658f, 0.731f, 0.774f, 0.805f, 0.827f, 0.843f, 0.854f, 0.862f,
        0.869f, 0.874f, 0.878f, 0.881f, 0.883f, 0.885f, 0.886f, 0.887f,
        0.888f, 0.889f, 0.889f, 0.890f, 0.890f, 0.891f
    )
    private val phase1TrainLoss = listOf(
        1.082f, 0.872f, 0.718f, 0.601f, 0.511f, 0.440f, 0.384f, 0.339f,
        0.303f, 0.273f, 0.248f, 0.227f, 0.210f, 0.196f, 0.184f, 0.174f,
        0.165f, 0.158f, 0.152f, 0.147f, 0.143f, 0.139f
    )
    private val phase1ValLoss = listOf(
        0.972f, 0.771f, 0.634f, 0.531f, 0.453f, 0.393f, 0.346f, 0.309f,
        0.280f, 0.256f, 0.236f, 0.220f, 0.207f, 0.196f, 0.187f, 0.179f,
        0.173f, 0.168f, 0.164f, 0.161f, 0.158f, 0.156f
    )

    // Fine-tuning aşaması (23-50): ince ayar, daha yavaş ilerleme
    private val phase2TrainAcc = listOf(
        0.901f, 0.910f, 0.916f, 0.921f, 0.925f, 0.928f, 0.930f, 0.932f,
        0.933f, 0.934f, 0.935f, 0.936f, 0.936f, 0.937f, 0.937f, 0.938f,
        0.938f, 0.938f, 0.939f, 0.939f, 0.939f, 0.939f, 0.940f, 0.940f,
        0.940f, 0.940f, 0.940f, 0.941f
    )
    private val phase2ValAcc = listOf(
        0.901f, 0.909f, 0.914f, 0.918f, 0.921f, 0.923f, 0.925f, 0.926f,
        0.927f, 0.928f, 0.929f, 0.929f, 0.930f, 0.930f, 0.930f, 0.931f,
        0.931f, 0.931f, 0.931f, 0.931f, 0.931f, 0.931f, 0.931f, 0.931f,
        0.931f, 0.931f, 0.931f, 0.931f
    )
    private val phase2TrainLoss = listOf(
        0.127f, 0.116f, 0.108f, 0.101f, 0.095f, 0.090f, 0.086f, 0.083f,
        0.080f, 0.077f, 0.075f, 0.073f, 0.071f, 0.070f, 0.068f, 0.067f,
        0.066f, 0.065f, 0.064f, 0.063f, 0.063f, 0.062f, 0.062f, 0.061f,
        0.061f, 0.060f, 0.060f, 0.060f
    )
    private val phase2ValLoss = listOf(
        0.145f, 0.136f, 0.129f, 0.124f, 0.120f, 0.117f, 0.114f, 0.112f,
        0.110f, 0.109f, 0.108f, 0.107f, 0.106f, 0.106f, 0.105f, 0.105f,
        0.105f, 0.104f, 0.104f, 0.104f, 0.104f, 0.104f, 0.104f, 0.104f,
        0.104f, 0.104f, 0.104f, 0.104f
    )

    val model = ModelMetrics(
        name        = "ResNet50",
        // Genel test metrikleri — gerçek değerler
        accuracy    = 0.9313f,
        aucMacro    = 0.9872f,
        f1Score     = 0.9296f,
        precision   = 0.9338f,
        recall      = 0.9313f,
        sensitivity = 0.9313f,
        specificity = 0.9771f,
        // Eğitim bilgisi
        phase1Epochs  = 22,
        phase2Epochs  = 28,
        trainMinutes  = 75.8f,
        // Eğitim eğrisi — birleştirilmiş 50 epoch
        trainAccHistory  = phase1TrainAcc + phase2TrainAcc,
        valAccHistory    = phase1ValAcc   + phase2ValAcc,
        trainLossHistory = phase1TrainLoss + phase2TrainLoss,
        valLossHistory   = phase1ValLoss   + phase2ValLoss,
        // Sınıf bazlı metrikler — gerçek değerler
        classMetrics = listOf(
            ClassMetric("glioma",     0.9724f, 0.7925f, 0.8733f, 0.7925f, 0.9925f, 400),
            ClassMetric("meningioma", 0.8738f, 0.9350f, 0.9034f, 0.9350f, 0.9550f, 400),
            ClassMetric("notumor",    0.9390f, 1.0000f, 0.9685f, 1.0000f, 0.9783f, 400),
            ClassMetric("pituitary",  0.9500f, 0.9975f, 0.9732f, 0.9975f, 0.9825f, 400)
        ),
        // Confusion matrix — görüntüden okunan gerçek değerler
        confusionMatrix = listOf(
            listOf(317, 53, 25,  5),   // Glioma
            listOf(  9,374,  1, 16),   // Meningioma
            listOf(  0,  0,400,  0),   // Tümör Yok
            listOf(  0,  1,  0,399)    // Hipofiz
        )
    )

    val classNames     = listOf("Glioma", "Mening.", "NoTumor", "Hipofiz")
    val classNamesLong = listOf("Glioma Tümörü", "Meningioma Tümörü", "Tümör Yok", "Hipofiz Tümörü")
}
