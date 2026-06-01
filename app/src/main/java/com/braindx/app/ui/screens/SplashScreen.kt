package com.braindx.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.braindx.app.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    var visible by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue   = if (visible) 1f else 0.5f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label         = "scale"
    )

    LaunchedEffect(Unit) {
        visible = true
        delay(2400)
        onFinished()
    }

    Box(
        modifier = Modifier.fillMaxSize().background(SurfaceWhite),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .scale(scale)
                    .size(110.dp)
                    .background(PrimaryBlue, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("🧠", fontSize = 52.sp)
            }

            Spacer(Modifier.height(24.dp))

            AnimatedVisibility(
                visible = visible,
                enter   = fadeIn() + slideInVertically()
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text       = "BrainDx",
                        style      = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Bold,
                        color      = PrimaryBlue
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text      = "Beyin Tümörü Teşhis Asistanı",
                        style     = MaterialTheme.typography.bodyLarge,
                        color     = TextSecondary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text  = "ResNet50 · Transfer Learning · TFLite",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary.copy(alpha = 0.65f)
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text  = "Doğruluk: %93.13 · AUC: 0.987",
                        style = MaterialTheme.typography.labelSmall,
                        color = PrimaryBlue.copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(Modifier.height(60.dp))
            CircularProgressIndicator(
                modifier    = Modifier.size(28.dp),
                color       = PrimaryBlue,
                strokeWidth = 2.dp
            )
        }
    }
}
