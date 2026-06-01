package com.braindx.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val PrimaryBlue = Color(0xFF1565C0)
private val BackgroundLight = Color(0xFFF5F7FB)
private val SurfaceWhite = Color.White
private val TextSecondary = Color(0xFF6B7280)
private val DividerColor = Color(0xFFE5E7EB)
private val SuccessGreen = Color(0xFF2E7D32)

@Composable
fun AboutScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "🧠",
                    fontSize = 56.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "BrainDx",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )

                Text(
                    text = "Beyin Tümörü MRI Sınıflandırma Asistanı",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        InfoSection(title = "🩺 Sağlık Probleminin Tanımı") {
            SectionText("BrainDx, beyin MR görüntülerinden tümör sınıflandırması yapmak amacıyla geliştirilmiş bir mobil karar destek uygulamasıdır.")
            SectionText("Ele alınan problem, biyomedikal görüntü sınıflandırma kapsamında beyin tümörü tiplerinin otomatik olarak ayırt edilmesidir.")
            SectionText("Model; Glioma, Meningioma, No Tumor ve Pituitary olmak üzere 4 sınıf arasında tahmin yapmaktadır.")
            SectionText("Uygulama yalnızca eğitim ve araştırma amaçlıdır; kesin klinik tanı yerine geçmez.")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "🎯 Problemin Önemi") {
            SectionText("Beyin tümörlerinin erken ve doğru sınıflandırılması, tedavi planlaması ve klinik karar süreci açısından önemlidir.")
            SectionText("MR görüntülerinin uzmanlar tarafından yorumlanması zaman alabilir ve yoğun iş yükü altında hata riski oluşabilir.")
            SectionText("Derin öğrenme tabanlı sistemler, radyologlara ikinci görüş sağlayarak karar destek sürecine katkı sunabilir.")
            SectionText("Mobil uygulama yapısı sayesinde model çıktıları kullanıcıya hızlı, anlaşılır ve taşınabilir bir arayüz üzerinden sunulmaktadır.")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "📊 Veri Seti Kaynağı") {
            SectionText("Kaynak: Brain Tumor MRI Dataset — Kaggle")
            SectionText("Yazar: Masoud Nickparvar")
            SectionText("Veri Türü: Beyin MR görüntüleri")
            SectionText("Görev Türü: 4 sınıflı görüntü sınıflandırma")
            SectionText("Lisans: Apache 2.0")
            SectionText("Veri seti kamuya açık olarak paylaşılmıştır.")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "🔒 Etik Uygunluk") {
            SectionText("Veri seti kamuya açık ve anonimleştirilmiş görüntülerden oluştuğu için kişisel hasta bilgisi içermemektedir.")
            SectionText("Bu çalışmada herhangi bir kişisel hasta verisi toplanmamış veya işlenmemiştir.")
            SectionText("Veriler yalnızca eğitim, araştırma ve model geliştirme amacıyla kullanılmıştır.")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "📁 Veri Setinin Tanıtılması") {
            SectionText("Toplam Görüntü: 7.200")
            SectionText("Sınıf Sayısı: 4")
            SectionText("Sınıflar: Glioma, Meningioma, No Tumor, Pituitary")
            SectionText("Orijinal Eğitim Verisi: 5.600 görüntü")
            SectionText("Orijinal Test Verisi: 1.600 görüntü")
            SectionText("Her sınıfta toplam 1.800 görüntü bulunmaktadır.")
            SectionText("Veri seti dengelidir; her sınıf toplam verinin %25’ini oluşturur.")
            SectionText("Eğitim dengesizlik oranı: 1.00x")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "📈 Sınıf Dağılımı") {
            ClassDistributionRow("Glioma", "1.400", "400", "1.800")
            Divider(color = DividerColor, thickness = 0.5.dp)
            ClassDistributionRow("Meningioma", "1.400", "400", "1.800")
            Divider(color = DividerColor, thickness = 0.5.dp)
            ClassDistributionRow("No Tumor", "1.400", "400", "1.800")
            Divider(color = DividerColor, thickness = 0.5.dp)
            ClassDistributionRow("Pituitary", "1.400", "400", "1.800")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "🧪 Veri Bölme") {
            SectionText("Training klasörü: 5.600 görüntü")
            SectionText("Testing klasörü: 1.600 görüntü")
            SectionText("Validation ayrımı: Training verisinin %20’si")
            SectionText("Model eğitiminde kullanılan eğitim verisi: 4.480 görüntü")
            SectionText("Doğrulama verisi: 1.120 görüntü")
            SectionText("Test verisi: 1.600 görüntü")
            SectionText("Test seti eğitim sürecinde kullanılmamış, yalnızca nihai performans değerlendirmesi için ayrılmıştır.")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "⚙️ Veri Ön İşleme") {
            SectionText("Veri temizleme: Ek manuel veri temizleme uygulanmamıştır.")
            SectionText("Veri seti, Kaggle üzerinde hazır klasör yapısıyla kullanılmıştır.")
            SectionText("Görüntü boyutu: 224×224 piksel")
            SectionText("Giriş formatı: 3 kanallı RGB görüntü")
            SectionText("Normalizasyon: ResNet50 preprocess_input fonksiyonu kullanılmıştır.")
            SectionText("Amaç: Görüntülerin ResNet50 ve ImageNet transfer learning yapısına uygun hale getirilmesidir.")
            SectionText("Batch boyutu: 64")
            SectionText("Seed değeri: 42")
            SectionText("Model çıkışı: 4 sınıflı softmax olasılık dağılımı")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "🔄 Veri Artırma") {
            SectionText("Augmentation yalnızca eğitim verisine uygulanmıştır.")
            SectionText("Validation ve test verilerine augmentation uygulanmamıştır.")
            SectionText("Döndürme: ±20°")
            SectionText("Yatay kaydırma: ±%15")
            SectionText("Dikey kaydırma: ±%15")
            SectionText("Shear dönüşümü: %10")
            SectionText("Yakınlaştırma: ±%15")
            SectionText("Yatay çevirme: Aktif")
            SectionText("Parlaklık değişimi: 0.80–1.20")
            SectionText("Amaç: Overfitting riskini azaltmak ve modelin genelleme başarısını artırmaktır.")
        }

        Spacer(modifier = Modifier.height(18.dp))

        InfoSection(title = "🤖 Model Seçiminin Gerekçesi") {
            SectionText("Bu çalışmada tek bir model doğrudan seçilmemiş; ResNet50, DenseNet121 ve EfficientNetB3 modelleri karşılaştırılmıştır.")
            SectionText("Karşılaştırma sonucunda en yüksek accuracy, AUC ve F1-score değerlerini ResNet50 verdiği için nihai model olarak seçilmiştir.")
            SectionText("ResNet50, residual connection yapısı sayesinde derin ağlarda gradyan kaybını azaltır ve kararlı eğitim sağlar.")
            SectionText("ImageNet transfer learning yaklaşımı, sınırlı tıbbi görüntü verilerinde güçlü özellik çıkarımı sağladığı için tercih edilmiştir.")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "📊 Model Karşılaştırması") {
            ModelComparisonRow(
                modelName = "ResNet50 ⭐",
                accuracy = "0.9306",
                auc = "0.9865",
                f1 = "0.9289",
                highlight = true
            )

            Divider(color = DividerColor, thickness = 0.5.dp)

            ModelComparisonRow(
                modelName = "DenseNet121",
                accuracy = "0.9125",
                auc = "0.9793",
                f1 = "0.9102"
            )

            Divider(color = DividerColor, thickness = 0.5.dp)

            ModelComparisonRow(
                modelName = "EfficientNetB3",
                accuracy = "0.8675",
                auc = "0.9789",
                f1 = "0.8632"
            )

            Spacer(modifier = Modifier.height(8.dp))

            SectionText("Nihai seçim: En yüksek genel performansı sağladığı için ResNet50 kullanılmıştır.")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "🏗️ Model Mimarisi") {
            SectionText("Temel model: ResNet50")
            SectionText("Ağırlıklar: ImageNet üzerinde önceden eğitilmiş ağırlıklar")
            SectionText("Giriş boyutu: 224×224×3 RGB görüntü")
            SectionText("ResNet50 gövdesi: include_top=false olacak şekilde kullanılmıştır.")
            SectionText("GlobalAveragePooling2D: Özellik haritalarını vektör haline getirir.")
            SectionText("BatchNormalization: Aktivasyonları normalize ederek eğitimi kararlı hale getirir.")
            SectionText("Dense(512, ReLU): Yüksek seviye özelliklerin öğrenilmesi için kullanılmıştır.")
            SectionText("Dropout(0.40): Overfitting riskini azaltmak için eklenmiştir.")
            SectionText("Dense(256, ReLU): Ara özellik temsilini güçlendirmek için kullanılmıştır.")
            SectionText("Dropout(0.30): Genelleme başarısını artırmak için uygulanmıştır.")
            SectionText("Dense(4, Softmax): 4 sınıf için olasılık dağılımı üretir.")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "🚀 Eğitim Süreci") {
            SectionText("Framework: TensorFlow 2.19.0 / Keras")
            SectionText("Eğitim ortamı: Kaggle Notebooks")
            SectionText("Donanım: 2× Tesla T4 GPU")
            SectionText("Optimizer: Adam")
            SectionText("Loss fonksiyonu: Categorical Crossentropy")
            SectionText("Maksimum epoch: 100")
            SectionText("Gerçekleşen eğitim: 50 epoch")
            SectionText("Aşama 1: ResNet50 gövdesi donduruldu ve sınıflandırıcı baş eğitildi.")
            SectionText("Aşama 1 öğrenme hızı: 1e-3")
            SectionText("Aşama 1 epoch: 22")
            SectionText("Aşama 2: Son 30 katman açılarak fine-tuning yapıldı.")
            SectionText("Aşama 2 öğrenme hızı: 1e-5")
            SectionText("Aşama 2 epoch: 28")
            SectionText("Toplam eğitim süresi: 75.8 dakika")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "🛡️ Overfitting ile Mücadele") {
            SectionText("EarlyStopping: validation accuracy iyileşmediğinde eğitimi durdurmak için kullanılmıştır.")
            SectionText("EarlyStopping ayarı: patience=10, monitor=val_accuracy")
            SectionText("ReduceLROnPlateau: validation loss plato yaptığında öğrenme hızını düşürmek için kullanılmıştır.")
            SectionText("ReduceLROnPlateau ayarı: factor=0.5, patience=4")
            SectionText("Dropout: 0.40 ve 0.30 oranlarında uygulanmıştır.")
            SectionText("BatchNormalization: Eğitim kararlılığını artırmak için kullanılmıştır.")
            SectionText("Veri artırma: 7 farklı augmentation tekniği uygulanmıştır.")
            SectionText("ModelCheckpoint: En iyi validation accuracy değerine sahip ağırlıklar kaydedilmiştir.")
            SectionText("Bu tekniklerle modelin ezberleme eğilimi azaltılmış ve genelleme başarısı artırılmıştır.")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "💾 Model Kaydı ve Mobil Entegrasyon") {
            SectionText("Model, eğitim sonunda farklı formatlarda dışa aktarılmıştır.")
            SectionText("Mobil model formatı: beyin_tu  moru_resnet50_f16.tflite")
            SectionText("Kuantizasyon: Float16 TFLite")
            SectionText("Sunucu tarafı entegrasyon: FastAPI tabanlı REST API")
            SectionText("API dağıtımı: Render platformu üzerinden gerçekleştirilmiştir.")
            SectionText("Aktif kullanım senaryosu: Öncelikle çevrimiçi REST API üzerinden tahmin yapılır.")
            SectionText("Yedek senaryo: Çevrimiçi API başarısız olursa uygulama cihaz üzerindeki TFLite modele düşer.")
            SectionText("Model dosyası Android projesinde assets klasörü içinde tutulmaktadır.")
            SectionText("Mobil uygulama: Android + Kotlin + Jetpack Compose")
            SectionText("Çevrimdışı çıkarım motoru: TensorFlow Lite Interpreter")
            SectionText("Bu yapı sayesinde uygulama hem çevrimiçi hem de çevrimdışı senaryoları yönetebilmektedir.")
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoSection(title = "📌 Genel Değerlendirme") {
            SectionText("BrainDx, beyin MR görüntülerinden tümör sınıflandırması yapmak için geliştirilmiş eğitim ve araştırma amaçlı bir karar destek uygulamasıdır.")
            SectionText("Uygulama, veri seti bilgisi, model mimarisi, eğitim süreci ve mobil entegrasyon adımlarını anlaşılır biçimde sunar.")
            SectionText("Model performansına ait ayrıntılı sonuçlar ve grafikler Model Metrikleri ekranında gösterilmektedir.")
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun InfoSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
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

            Spacer(modifier = Modifier.height(10.dp))

            content()
        }
    }
}

@Composable
fun SectionText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = TextSecondary,
        modifier = Modifier.padding(vertical = 3.dp)
    )
}

@Composable
fun ClassDistributionRow(
    className: String,
    train: String,
    test: String,
    total: String
) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(
            text = className,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = PrimaryBlue
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = "Eğitim: $train  ·  Test: $test  ·  Toplam: $total",
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary
        )
    }
}

@Composable
fun ModelComparisonRow(
    modelName: String,
    accuracy: String,
    auc: String,
    f1: String,
    highlight: Boolean = false
) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(
            text = modelName,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = if (highlight) SuccessGreen else PrimaryBlue
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = "Accuracy: $accuracy  ·  AUC: $auc  ·  F1: $f1",
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary
        )
    }
}