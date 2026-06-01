    package com.braindx.app.utils

    import android.graphics.Bitmap
    import kotlin.math.abs
    import kotlin.math.max
    import kotlin.math.min
    import kotlin.math.sqrt

    object ImageValidationUtils {

        fun isLikelyBrainMri(bitmap: Bitmap): Boolean {
            val resized = Bitmap.createScaledBitmap(bitmap, 160, 160, true)

            var totalPixels = 0
            var darkPixels = 0
            var brightPixels = 0
            var veryBrightPixels = 0

            var colorDiffSum = 0.0
            var luminanceSum = 0.0
            var luminanceSqSum = 0.0

            var centerContentPixels = 0
            var borderDarkPixels = 0
            var borderPixels = 0

            val width = resized.width
            val height = resized.height

            for (y in 0 until height step 2) {
                for (x in 0 until width step 2) {
                    val pixel = resized.getPixel(x, y)

                    val r = (pixel shr 16) and 0xFF
                    val g = (pixel shr 8) and 0xFF
                    val b = pixel and 0xFF

                    val maxRgb = max(r, max(g, b))
                    val minRgb = min(r, min(g, b))
                    val colorDiff = (maxRgb - minRgb) / 255.0

                    val luminance = 0.299 * r + 0.587 * g + 0.114 * b

                    colorDiffSum += colorDiff
                    luminanceSum += luminance
                    luminanceSqSum += luminance * luminance

                    if (luminance < 35) darkPixels++
                    if (luminance > 45) brightPixels++
                    if (luminance > 210) veryBrightPixels++

                    val isBorder = x < width * 0.12 || x > width * 0.88 || y < height * 0.12 || y > height * 0.88
                    if (isBorder) {
                        borderPixels++
                        if (luminance < 45) borderDarkPixels++
                    }

                    val isCenter =
                        x > width * 0.22 && x < width * 0.78 &&
                                y > height * 0.18 && y < height * 0.82

                    if (isCenter && luminance > 45) {
                        centerContentPixels++
                    }

                    totalPixels++
                }
            }

            val averageColorDiff = colorDiffSum / totalPixels
            val darkRatio = darkPixels.toDouble() / totalPixels
            val brightRatio = brightPixels.toDouble() / totalPixels
            val veryBrightRatio = veryBrightPixels.toDouble() / totalPixels

            val borderDarkRatio = if (borderPixels > 0) {
                borderDarkPixels.toDouble() / borderPixels
            } else {
                0.0
            }

            val centerContentRatio = centerContentPixels.toDouble() / totalPixels

            val mean = luminanceSum / totalPixels
            val variance = (luminanceSqSum / totalPixels) - (mean * mean)
            val contrast = sqrt(max(variance, 0.0))

            val mostlyGray = averageColorDiff < 0.10
            val hasDarkBackground = darkRatio > 0.25
            val borderMostlyDark = borderDarkRatio > 0.45
            val hasBrainLikeCenterContent = centerContentRatio > 0.10
            val hasEnoughBrightness = brightRatio > 0.08
            val notTooWhite = veryBrightRatio < 0.12
            val hasEnoughContrast = contrast > 22.0

            return mostlyGray &&
                    hasDarkBackground &&
                    borderMostlyDark &&
                    hasBrainLikeCenterContent &&
                    hasEnoughBrightness &&
                    notTooWhite &&
                    hasEnoughContrast
        }
    }