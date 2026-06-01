package com.braindx.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.braindx.app.R

private val PrimaryBlue = Color(0xFF1565C0)
private val BackgroundLight = Color(0xFFF5F7FB)
private val SurfaceWhite = Color.White
private val TextSecondary = Color(0xFF6B7280)
private val SuccessGreen = Color(0xFF2E7D32)
private val WarningAmber = Color(0xFFFF8F00)
private val ErrorRed = Color(0xFFD32F2F)
private val DividerColor = Color(0xFFE5E7EB)

@Composable
fun MetricsScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Sonuçlar", "Grafikler")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceWhite)
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Column {
                Text(
                    text = "📊 Model Metrikleri",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )

                Text(
                    text = "ResNet50 — Test seti performans sonuçları",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = SurfaceWhite,
            contentColor = PrimaryBlue
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            when (selectedTab) {
                0 -> ResultsTab()
                1 -> GraphsTab()
            }
        }
    }
}

@Composable
fun ResultsTab() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = PrimaryBlue.copy(alpha = 0.07f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "ResNet50 — Test Seti Sonuçları",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium,
                color = PrimaryBlue
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "22 epoch Frozen + 28 epoch Fine-tuning · 75.8 dk",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                MetricBadge("93.12%", "Accuracy")
                MetricBadge("0.9872", "AUC")
                MetricBadge("0.9296", "F1")
            }
        }
    }

    Spacer(modifier = Modifier.height(14.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Genel Performans Metrikleri",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium,
                color = PrimaryBlue
            )

            Spacer(modifier = Modifier.height(12.dp))

            val metrics = listOf(
                Triple("Accuracy", "0.9313", "Genel sınıflandırma başarısı"),
                Triple("AUC Macro", "0.9872", "Sınıfları ayırt etme gücü"),
                Triple("F1-Score", "0.9296", "Precision ve recall dengesi"),
                Triple("Precision", "0.9338", "Yanlış alarm oranı kontrolü"),
                Triple("Recall", "0.9313", "Gerçek pozitif yakalama oranı"),
                Triple("Sensitivity", "0.9313", "Hastalık tespit duyarlılığı"),
                Triple("Specificity", "0.9771", "Sağlıklı sınıfı ayırma başarısı")
            )

            metrics.forEachIndexed { index, item ->
                MetricRow(
                    title = item.first,
                    value = item.second,
                    description = item.third
                )

                if (index != metrics.lastIndex) {
                    Divider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = DividerColor,
                        thickness = 0.5.dp
                    )
                }
            }
        }
    }

    Spacer(modifier = Modifier.height(14.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Metriklerin Seçim Gerekçesi",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium,
                color = PrimaryBlue
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "• Accuracy: Dengeli test setinde genel başarıyı gösterir.\n" +
                        "• Precision: Yanlış pozitif tahminleri değerlendirmek için kullanılmıştır.\n" +
                        "• Recall / Sensitivity: Tümörlü vakaların kaçırılmaması açısından kritik öneme sahiptir.\n" +
                        "• F1-Score: Precision ve recall arasındaki dengeyi gösterir.\n" +
                        "• Specificity: Tümör olmayan görüntülerin doğru ayrılmasını değerlendirir.\n" +
                        "• AUC: Modelin sınıfları eşik bağımsız olarak ayırt etme gücünü gösterir.\n" +
                        "• Loss: Eğitim sürecinde modelin öğrenme davranışını izlemek için kullanılmıştır.",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }
    }

    Spacer(modifier = Modifier.height(14.dp))

    ClassMetricsTable()

    Spacer(modifier = Modifier.height(14.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = PrimaryBlue.copy(alpha = 0.05f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Klinik ve Teknik Yorum",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium,
                color = PrimaryBlue
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Model test setinde %93.12 accuracy, 0.9296 macro F1-score ve 0.9872 Macro AUC değeri elde etmiştir. " +
                        "Bu sonuçlar, ResNet50 tabanlı modelin beyin MR görüntülerinden tümör sınıflarını yüksek başarıyla ayırt edebildiğini göstermektedir.\n\n" +
                        "Tümör Yok ve Hipofiz Tümörü sınıflarında performans oldukça yüksektir. Glioma sınıfında recall değerinin diğer sınıflara göre daha düşük olması ise klinik açıdan önemlidir. " +
                        "Bu durum, glioma vakalarında hatalı sınıflandırma riskinin ayrıca değerlendirilmesi gerektiğini göstermektedir.\n\n" +
                        "Bu nedenle model, tek başına kesin tanı aracı olarak değil; radyologlara destek sağlayan yardımcı bir karar destek sistemi olarak değerlendirilmelidir.",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }
    }
}

@Composable
fun GraphsTab() {
    MetricImageCard(
        title = "Accuracy / Loss Eğrileri",
        subtitle = "ResNet50 — Eğitim ve doğrulama performansı",
        imageRes = R.drawable.resnet50_egitim_egrileri,
        note = "Eğitim ve doğrulama accuracy değerleri eğitim süreci boyunca birbirine yakın ilerlemiştir. " +
                "Bu durum modelin öğrenme sürecinin kararlı olduğunu ve belirgin bir overfitting eğilimi gözlenmediğini düşündürmektedir. " +
                "Fine-tuning aşaması 22. epoch sonrasında başlamış ve doğrulama başarısı korunmuştur."
    )

    Spacer(modifier = Modifier.height(14.dp))

    MetricImageCard(
        title = "Confusion Matrix",
        subtitle = "Test seti: 1.600 görüntü · Her sınıf 400 görüntü",
        imageRes = R.drawable.resnet50_confusion_matrix,
        note = "Confusion matrix incelendiğinde Tümör Yok sınıfının 400/400 doğru sınıflandırıldığı, " +
                "Hipofiz Tümörü sınıfının ise 399/400 doğru tahmin edildiği görülmektedir. " +
                "En belirgin hata glioma sınıfında ortaya çıkmıştır; 53 glioma görüntüsü meningioma olarak sınıflandırılmıştır. " +
                "Bu karışıklık, glioma ve meningioma sınıfları arasındaki görsel benzerlikten kaynaklanabilir."
    )

    Spacer(modifier = Modifier.height(14.dp))

    MetricImageCard(
        title = "ROC Eğrileri",
        subtitle = "Sınıf bazlı ROC ve Macro Ortalama ROC",
        imageRes = R.drawable.resnet50_roc,
        note = "ROC eğrileri modelin sınıfları ayırt etme gücünü göstermektedir. " +
                "Macro AUC değerinin 0.9872 olması, modelin genel ayrım gücünün yüksek olduğunu göstermektedir. " +
                "Tümör Yok ve Hipofiz Tümörü sınıflarında AUC değerleri neredeyse maksimum seviyededir."
    )

    Spacer(modifier = Modifier.height(14.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = PrimaryBlue.copy(alpha = 0.05f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Grafiklerin Genel Değerlendirmesi",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium,
                color = PrimaryBlue
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Accuracy/loss eğrileri modelin eğitim sürecini, confusion matrix sınıf bazlı hata dağılımını, ROC eğrileri ise modelin eşik bağımsız ayrım gücünü göstermektedir. " +
                        "Bu üç görsel birlikte değerlendirildiğinde modelin genel başarısının yüksek olduğu, ancak glioma sınıfında hata analizinin klinik açıdan özellikle dikkate alınması gerektiği sonucuna ulaşılmıştır.",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }
    }
}

@Composable
fun MetricBadge(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = PrimaryBlue
        )

        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary
        )
    }
}

@Composable
fun MetricRow(
    title: String,
    value: String,
    description: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = description,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }

        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = PrimaryBlue
        )
    }
}

@Composable
fun ClassMetricsTable() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Sınıf Bazlı Performans",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium,
                color = PrimaryBlue
            )

            Spacer(modifier = Modifier.height(10.dp))

            val rows = listOf(
                listOf("Glioma", "0.972", "0.793", "0.873"),
                listOf("Meningioma", "0.874", "0.935", "0.903"),
                listOf("No Tumor", "0.939", "1.000", "0.969"),
                listOf("Pituitary", "0.950", "0.998", "0.973")
            )

            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Sınıf",
                    modifier = Modifier.weight(1.5f),
                    fontWeight = FontWeight.Bold,
                    color = TextSecondary
                )

                Text(
                    text = "Prec",
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    color = TextSecondary
                )

                Text(
                    text = "Rec",
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    color = TextSecondary
                )

                Text(
                    text = "F1",
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    color = TextSecondary
                )
            }

            Divider(
                modifier = Modifier.padding(vertical = 8.dp),
                color = DividerColor
            )

            rows.forEachIndexed { index, row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = row[0],
                        modifier = Modifier.weight(1.5f),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )

                    row.drop(1).forEach { value ->
                        val floatValue = value.toFloat()
                        val color = when {
                            floatValue >= 0.93f -> SuccessGreen
                            floatValue >= 0.85f -> WarningAmber
                            else -> ErrorRed
                        }

                        Text(
                            text = value,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = color
                        )
                    }
                }

                if (index != rows.lastIndex) {
                    Divider(color = DividerColor, thickness = 0.5.dp)
                }
            }
        }
    }
}

@Composable
fun MetricImageCard(
    title: String,
    subtitle: String,
    imageRes: Int,
    note: String? = null
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium,
                color = PrimaryBlue
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.FillWidth
            )

            if (note != null) {
                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = note,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }
        }
    }
}