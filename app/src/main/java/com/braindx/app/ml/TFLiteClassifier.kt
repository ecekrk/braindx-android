package com.braindx.app.ml

import android.content.Context
import android.graphics.Bitmap
import com.braindx.app.data.model.BrainClasses
import com.braindx.app.utils.ImageUtils
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel

class TFLiteClassifier(context: Context) {

    private var interpreter: Interpreter? = null
    val isLoaded: Boolean get() = interpreter != null

    init {
        try {
            val model = loadModelFile(context)
            val options = Interpreter.Options().apply {
                numThreads = 4
                useNNAPI = true   // Donanım hızlandırması
            }
            interpreter = Interpreter(model, options)
        } catch (e: Exception) {
            // Model henüz eklenmemiş — çevrimiçi mod kullanılacak
            interpreter = null
        }
    }

    /** Assets klasöründen model dosyasını yükle */
    private fun loadModelFile(context: Context): MappedByteBuffer {
        val assetFd = context.assets.openFd("beyin_tumoru_resnet50_f16.tflite")
        val inputStream = FileInputStream(assetFd.fileDescriptor)
        val fileChannel = inputStream.channel
        return fileChannel.map(
            FileChannel.MapMode.READ_ONLY,
            assetFd.startOffset,
            assetFd.declaredLength
        )
    }

    /** Görüntüyü sınıflandır, olasılık haritası döndür */
    fun classify(bitmap: Bitmap): Map<String, Float>? {
        val interp = interpreter ?: return null

        // Giriş tamponu hazırla: [1, 224, 224, 3] float32
        val inputBuffer = ByteBuffer.allocateDirect(
            1 * ImageUtils.IMG_SIZE * ImageUtils.IMG_SIZE * 3 * 4
        ).apply {
            order(ByteOrder.nativeOrder())
        }

        val floatArr = ImageUtils.bitmapToFloatArray(bitmap)
        floatArr.forEach { inputBuffer.putFloat(it) }

        // Çıkış tamponu: [1, 4] float32
        val outputBuffer = Array(1) { FloatArray(BrainClasses.labels.size) }

        inputBuffer.rewind()
        interp.run(inputBuffer, outputBuffer)

        return BrainClasses.labels.zip(outputBuffer[0].toList()).toMap()
    }

    fun close() { interpreter?.close() }
}
