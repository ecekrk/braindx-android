package com.braindx.app.ui.theme

import androidx.compose.ui.graphics.Color

// ─── Ana renkler (Klinik mavi-beyaz tema) ───────────────────────────
val PrimaryBlue      = Color(0xFF1565C0)
val PrimaryBlueDark  = Color(0xFF003C8F)
val PrimaryBlueLight = Color(0xFF5E92F3)
val SecondaryTeal    = Color(0xFF00897B)
val BackgroundLight  = Color(0xFFF5F7FA)
val SurfaceWhite     = Color(0xFFFFFFFF)
val TextPrimary      = Color(0xFF1A1A2E)
val TextSecondary    = Color(0xFF6B7280)
val DividerColor     = Color(0xFFE5E7EB)
val ErrorRed         = Color(0xFFD32F2F)
val SuccessGreen     = Color(0xFF388E3C)
val WarningAmber     = Color(0xFFF57F17)

// ─── Tümör sınıf renkleri ─────────────────────────────────────────
val GliomaColor      = Color(0xFFEF5350)
val MeningiomaColor  = Color(0xFFFFA726)
val NoTumorColor     = Color(0xFF66BB6A)
val PituitaryColor   = Color(0xFF42A5F5)

fun classColor(key: String) = when (key) {
    "glioma"     -> GliomaColor
    "meningioma" -> MeningiomaColor
    "notumor"    -> NoTumorColor
    "pituitary"  -> PituitaryColor
    else         -> PrimaryBlue
}
