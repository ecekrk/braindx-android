package com.braindx.app.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Environment
import androidx.core.content.FileProvider
import java.io.ByteArrayOutputStream
import java.io.File

private const val IMG_SIZE = 224

object ImageUtils {

    const val IMG_SIZE = 224

    /** URI'den Bitmap al, 224x224'e yeniden boyutlandır */
    fun uriToBitmap(context: Context, uri: Uri): Bitmap? {
        return try {
            val stream = context.contentResolver.openInputStream(uri) ?: return null
            val original = BitmapFactory.decodeStream(stream)
            stream.close()
            Bitmap.createScaledBitmap(original, IMG_SIZE, IMG_SIZE, true)
        } catch (e: Exception) {
            null
        }
    }

    /** Bitmap'i normalize edilmiş float array'e çevir [0,1] */
    fun bitmapToFloatArray(bitmap: Bitmap): FloatArray {
        val resized = Bitmap.createScaledBitmap(bitmap, IMG_SIZE, IMG_SIZE, true)
        val floatArray = FloatArray(1 * IMG_SIZE * IMG_SIZE * 3)
        var idx = 0

        for (y in 0 until IMG_SIZE) {
            for (x in 0 until IMG_SIZE) {
                val pixel = resized.getPixel(x, y)

                val r = ((pixel shr 16) and 0xFF).toFloat()
                val g = ((pixel shr 8) and 0xFF).toFloat()
                val b = (pixel and 0xFF).toFloat()

                // ResNet50 preprocess_input karşılığı: RGB -> BGR + ImageNet mean subtraction
                floatArray[idx++] = b - 103.939f
                floatArray[idx++] = g - 116.779f
                floatArray[idx++] = r - 123.68f
            }
        }

        return floatArray
    }

    /** Bitmap'i JPEG byte array'e çevir (API'ye göndermek için) */
    fun bitmapToByteArray(bitmap: Bitmap): ByteArray {
        val resized = Bitmap.createScaledBitmap(bitmap, IMG_SIZE, IMG_SIZE, true)
        val baos = ByteArrayOutputStream()
        resized.compress(Bitmap.CompressFormat.JPEG, 90, baos)
        return baos.toByteArray()
    }

    /** Kamera için geçici dosya URI'si oluştur */
    fun createImageUri(context: Context): Uri {
        val imgDir = File(context.externalCacheDir, "images").apply { mkdirs() }
        val file = File(imgDir, "mri_capture_${System.currentTimeMillis()}.jpg")
        return FileProvider.getUriForFile(context, "${context.packageName}.provider", file)
    }
}
