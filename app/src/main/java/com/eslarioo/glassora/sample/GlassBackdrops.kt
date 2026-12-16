package com.eslarioo.glassora.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

data class BackdropTheme(
    val name: String,
    val colors: List<Color>,
    val angleDeg: Float
)

val SampleBackdrops = listOf(
    BackdropTheme(
        name = "Aurora",
        colors = listOf(
            Color(0xFF0D1B2A),
            Color(0xFF1B4965),
            Color(0xFF2B9348),
            Color(0xFF55A630),
            Color(0xFF70E000)
        ),
        angleDeg = 45f
    ),
    BackdropTheme(
        name = "Sunset",
        colors = listOf(
            Color(0xFF2B0938),
            Color(0xFF5B1865),
            Color(0xFFB5179E),
            Color(0xFFF72585),
            Color(0xFFFF9E00)
        ),
        angleDeg = 135f
    ),
    BackdropTheme(
        name = "Cosmic",
        colors = listOf(
            Color(0xFF03071E),
            Color(0xFF0F172A),
            Color(0xFF1E1B4B),
            Color(0xFF4338CA),
            Color(0xFF06B6D4)
        ),
        angleDeg = 60f
    ),
    BackdropTheme(
        name = "Cyberpunk",
        colors = listOf(
            Color(0xFF120024),
            Color(0xFF38040E),
            Color(0xFF641220),
            Color(0xFFE01E37),
            Color(0xFF00F5D4)
        ),
        angleDeg = 90f
    )
)

@Composable
fun GlassBackdropSurface(
    backdropIndex: Int,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val backdrop = SampleBackdrops[backdropIndex.coerceIn(0, SampleBackdrops.size - 1)]

    val brush = remember(backdrop) {
        Brush.linearGradient(
            colors = backdrop.colors,
            start = Offset(0f, 0f),
            end = Offset(1200f, 1800f)
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(brush)
    ) {
        content()
    }
}
