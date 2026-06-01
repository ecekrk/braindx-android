# BrainDx — Mobil Uygulama ve Model Entegrasyonu

Bu paket, BrainDx Android mobil uygulamasının temiz proje klasörüdür. Android Studio’da doğrudan `BrainDx` klasörü açılmalıdır.

## Çalıştırma

1. Android Studio > Open ile `BrainDx` klasörünü seçin.
2. Gradle Sync işleminin bitmesini bekleyin.
3. Telefonu USB hata ayıklama açık şekilde bağlayın.
4. Üstte `app` modülünü ve bağlı telefonu seçip Run butonuna basın.

## SDK / Gradle

- compileSdk: 35
- minSdk: 26
- targetSdk: 35
- Kotlin: 2.0.21
- Android Gradle Plugin: 8.7.3

## Model entegrasyonu

Uygulamada iki çalışma modu vardır:

- Çevrimiçi mod: REST API üzerinden tahmin yapılır.
- Çevrimdışı mod: `app/src/main/assets/beyin_tumoru_resnet50_f16.tflite` dosyası üzerinden TFLite tahmini yapılır.

Eğitilmiş TFLite modeli bu pakete eklenmediyse, ilgili `.tflite` dosyasını `app/src/main/assets/` klasörüne aynı adla ekleyin.

## Backend

`backend/` klasörü FastAPI servis dosyalarını içerir. Sunucu üzerinde çalıştırmak için `.h5` model dosyası backend klasörüne eklenmeli veya `MODEL_PATH` ortam değişkeni ayarlanmalıdır.

## Not

Bu paket içinde eksik launcher icon hatası giderilmiştir. Android Studio’da daha önce alınan `mipmap/ic_launcher not found` hatasının çözülmesi için gerekli ikon kaynakları eklenmiştir.
