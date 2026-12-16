package com.eslarioo.glassora.core

import androidx.annotation.FloatRange
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Immutable configuration defining the physical optical properties and visual styling
 * of a Glassora glassmorphic surface.
 *
 * @property blurRadiusDp Gaussian blur radius applied on supported Android versions (API 31+).
 * @property tintColor Base color used for the frosted translucent glass body.
 * @property tintAlpha Alpha opacity for the body tint, clamped between 0.0 and 1.0.
 * @property borderColor Color used for the illuminated edge/bevel border.
 * @property borderAlpha Alpha opacity for the border stroke, clamped between 0.0 and 1.0.
 * @property borderWidthDp Stroke width of the glass boundary bevel.
 * @property specularAngleDeg Angle in degrees (0..360) of the incident directional light source
 * creating the specular sheen gradient across the glass pane.
 * @property specularAlpha Peak opacity of the directional specular reflection gradient.
 * @property noiseAlpha Opacity of the procedural micro-grain overlay simulating glass texture.
 * @property cornerRadiusDp Default corner radius applied when [shape] is unspecified.
 * @property shape Explicit [Shape] for the glass pane. Defaults to [RoundedCornerShape] with [cornerRadiusDp].
 * @property reducedMotionFallback When true, skips heavy GPU blur effects and applies an optimized
 * high-contrast translucent tint fallback suitable for low-power or accessibility modes.
 */
@Immutable
data class GlassSpec(
    val blurRadiusDp: Dp = 20.dp,
    val tintColor: Color = Color.White,
    @FloatRange(from = 0.0, to = 1.0) val tintAlpha: Float = 0.18f,
    val borderColor: Color = Color.White,
    @FloatRange(from = 0.0, to = 1.0) val borderAlpha: Float = 0.35f,
    val borderWidthDp: Dp = 1.dp,
    @FloatRange(from = 0.0, to = 360.0) val specularAngleDeg: Float = 45f,
    @FloatRange(from = 0.0, to = 1.0) val specularAlpha: Float = 0.40f,
    @FloatRange(from = 0.0, to = 1.0) val noiseAlpha: Float = 0.04f,
    val cornerRadiusDp: Dp = 16.dp,
    val shape: Shape? = null,
    val reducedMotionFallback: Boolean = false
) {
    init {
        require(tintAlpha in 0f..1f) { "tintAlpha must be between 0.0 and 1.0, was: $tintAlpha" }
        require(borderAlpha in 0f..1f) { "borderAlpha must be between 0.0 and 1.0, was: $borderAlpha" }
        require(specularAlpha in 0f..1f) { "specularAlpha must be between 0.0 and 1.0, was: $specularAlpha" }
        require(noiseAlpha in 0f..1f) { "noiseAlpha must be between 0.0 and 1.0, was: $noiseAlpha" }
        require(borderWidthDp >= 0.dp) { "borderWidthDp must be non-negative" }
        require(blurRadiusDp >= 0.dp) { "blurRadiusDp must be non-negative" }
    }

    /**
     * Resolves the effective shape of the glass surface.
     */
    fun resolvedShape(): Shape = shape ?: RoundedCornerShape(cornerRadiusDp)

    /**
     * Returns a copy with all values clamped into their valid safe physical domains.
     */
    fun clamped(): GlassSpec = copy(
        blurRadiusDp = maxOf(0.dp, blurRadiusDp),
        tintAlpha = tintAlpha.coerceIn(0f, 1f),
        borderAlpha = borderAlpha.coerceIn(0f, 1f),
        borderWidthDp = maxOf(0.dp, borderWidthDp),
        specularAngleDeg = ((specularAngleDeg % 360f) + 360f) % 360f,
        specularAlpha = specularAlpha.coerceIn(0f, 1f),
        noiseAlpha = noiseAlpha.coerceIn(0f, 1f),
        cornerRadiusDp = maxOf(0.dp, cornerRadiusDp)
    )
}

/**
 * Curated production-grade glassmorphic visual presets for various app surfaces.
 */
object GlassPresets {

    /**
     * Subtle, ultra-light glass pane ideal for compact chips, floating action buttons,
     * or minimal list item dividers.
     */
    val SubtleGlass = GlassSpec(
        blurRadiusDp = 12.dp,
        tintColor = Color.White,
        tintAlpha = 0.08f,
        borderColor = Color.White,
        borderAlpha = 0.22f,
        borderWidthDp = 1.dp,
        specularAngleDeg = 45f,
        specularAlpha = 0.25f,
        noiseAlpha = 0.02f,
        cornerRadiusDp = 16.dp
    )

    /**
     * Balanced, milky frosted glass pane with pronounced refraction and crisp specular sheen.
     * The standard choice for cards, app bars, and panels.
     */
    val FrostedGlass = GlassSpec(
        blurRadiusDp = 24.dp,
        tintColor = Color.White,
        tintAlpha = 0.20f,
        borderColor = Color.White,
        borderAlpha = 0.38f,
        borderWidthDp = 1.2.dp,
        specularAngleDeg = 45f,
        specularAlpha = 0.42f,
        noiseAlpha = 0.04f,
        cornerRadiusDp = 20.dp
    )

    /**
     * High-vibrancy crystalline glass pane with enhanced specular sheen and iridescent
     * light accents, perfect for hero cards and featured content.
     */
    val VibrantGlass = GlassSpec(
        blurRadiusDp = 32.dp,
        tintColor = Color(0xFFF1F5F9),
        tintAlpha = 0.26f,
        borderColor = Color(0xFFE2E8F0),
        borderAlpha = 0.55f,
        borderWidthDp = 1.5.dp,
        specularAngleDeg = 35f,
        specularAlpha = 0.58f,
        noiseAlpha = 0.05f,
        cornerRadiusDp = 24.dp
    )

    /**
     * Deep, smoky obsidian glass engineered specifically for dark theme interfaces,
     * maintaining high contrast while delivering authentic deep crystal depth.
     */
    val DarkObsidianGlass = GlassSpec(
        blurRadiusDp = 28.dp,
        tintColor = Color(0xFF0F172A),
        tintAlpha = 0.65f,
        borderColor = Color(0xFF94A3B8),
        borderAlpha = 0.32f,
        borderWidthDp = 1.dp,
        specularAngleDeg = 50f,
        specularAlpha = 0.32f,
        noiseAlpha = 0.03f,
        cornerRadiusDp = 20.dp
    )
}
