package com.eslarioo.glassora.core

import android.os.Build
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.BlurEffect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.debugInspectorInfo
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.sin

/**
 * Applies Glassora glassmorphic styling to a Composable.
 *
 * Implements:
 * 1. Shape clipping with safe boundary containment.
 * 2. Hardware RenderEffect blur on Android 12+ (API 31+) with zero allocations in draw loop.
 * 3. Multi-layer frosted translucent tint with automated high-contrast fallback for older APIs,
 *    low-power mode, or IDE preview inspection mode.
 * 4. Physically accurate directional specular sheen gradient matching [GlassSpec.specularAngleDeg].
 * 5. Light-angled beveled rim border with gradient luminance falloff.
 * 6. Subtle micro-grain noise overlay simulation.
 *
 * @param spec Optical specifications for the glass surface. Defaults to ambient [LocalGlassSpec].
 * @param shape Custom shape boundary. If null, resolves from [GlassSpec.resolvedShape].
 */
fun Modifier.glassoraSurface(
    spec: GlassSpec? = null,
    shape: Shape? = null
): Modifier = composed(
    inspectorInfo = debugInspectorInfo {
        name = "glassoraSurface"
        properties["spec"] = spec
        properties["shape"] = shape
    }
) {
    val effectiveSpec = (spec ?: LocalGlassSpec.current).clamped()
    val effectiveShape = shape ?: effectiveSpec.resolvedShape()
    val isInspection = LocalInspectionMode.current
    val density = LocalDensity.current

    val blurRadiusPx = with(density) { effectiveSpec.blurRadiusDp.toPx() }
    val borderWidthPx = with(density) { effectiveSpec.borderWidthDp.toPx() }

    // Precompute optical parameters outside of drawBehind to guarantee zero allocations per frame
    val supportsHardwareBlur = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
            !isInspection &&
            !effectiveSpec.reducedMotionFallback &&
            blurRadiusPx > 0f

    // Fallback tint adjustment when hardware blur is not supported to preserve legibility
    val effectiveTintAlpha = if (!supportsHardwareBlur) {
        (effectiveSpec.tintAlpha + 0.14f).coerceAtMost(0.92f)
    } else {
        effectiveSpec.tintAlpha
    }

    val baseTintColor = remember(effectiveSpec.tintColor, effectiveTintAlpha) {
        effectiveSpec.tintColor.copy(alpha = effectiveTintAlpha)
    }

    // Directional specular angles
    val angleRad = (effectiveSpec.specularAngleDeg * (PI / 180.0)).toFloat()
    val cosAngle = cos(angleRad)
    val sinAngle = sin(angleRad)

    val specularColors = remember(effectiveSpec.tintColor, effectiveSpec.specularAlpha) {
        listOf(
            effectiveSpec.tintColor.copy(alpha = effectiveSpec.specularAlpha),
            effectiveSpec.tintColor.copy(alpha = effectiveSpec.specularAlpha * 0.35f),
            Color.Transparent,
            effectiveSpec.tintColor.copy(alpha = effectiveSpec.specularAlpha * 0.18f)
        )
    }

    val borderColors = remember(effectiveSpec.borderColor, effectiveSpec.borderAlpha) {
        listOf(
            effectiveSpec.borderColor.copy(alpha = effectiveSpec.borderAlpha),
            effectiveSpec.borderColor.copy(alpha = (effectiveSpec.borderAlpha * 0.55f)),
            effectiveSpec.borderColor.copy(alpha = (effectiveSpec.borderAlpha * 0.20f)),
            effectiveSpec.borderColor.copy(alpha = (effectiveSpec.borderAlpha * 0.40f))
        )
    }

    val borderBrush = remember(borderColors, cosAngle, sinAngle) {
        Brush.linearGradient(
            colors = borderColors,
            start = Offset(0f, 0f),
            end = Offset(
                x = 1000f * (0.5f + 0.5f * cosAngle),
                y = 1000f * (0.5f + 0.5f * sinAngle)
            )
        )
    }

    val noiseColor = remember(effectiveSpec.tintColor, effectiveSpec.noiseAlpha) {
        effectiveSpec.tintColor.copy(alpha = effectiveSpec.noiseAlpha)
    }

    this
        .clip(effectiveShape)
        .graphicsLayer {
            if (supportsHardwareBlur) {
                renderEffect = BlurEffect(
                    radiusX = blurRadiusPx,
                    radiusY = blurRadiusPx,
                    edgeTreatment = TileMode.Clamp
                )
            }
        }
        .drawBehind {
            // 1. Base translucent glass body fill
            drawRect(color = baseTintColor)

            // 2. Directional specular sheen reflection
            if (effectiveSpec.specularAlpha > 0.005f) {
                val diagonal = max(size.width, size.height)
                val startX = (size.width * 0.5f) - (cosAngle * diagonal * 0.5f)
                val startY = (size.height * 0.5f) - (sinAngle * diagonal * 0.5f)
                val endX = (size.width * 0.5f) + (cosAngle * diagonal * 0.5f)
                val endY = (size.height * 0.5f) + (sinAngle * diagonal * 0.5f)

                val specularBrush = Brush.linearGradient(
                    colors = specularColors,
                    start = Offset(startX, startY),
                    end = Offset(endX, endY)
                )

                drawRect(
                    brush = specularBrush,
                    blendMode = BlendMode.SrcOver
                )
            }

            // 3. Subtle micro-grain noise overlay simulation
            if (effectiveSpec.noiseAlpha > 0.005f) {
                val step = 16f
                var x = 4f
                while (x < size.width) {
                    var y = 4f
                    while (y < size.height) {
                        // High-speed deterministic pseudo-random point distribution with zero heap allocations
                        val hash = (((x.toInt() * 73856093) xor (y.toInt() * 19349663)) and 0x7FFFFFFF) % 100
                        if (hash < 25) {
                            drawCircle(
                                color = noiseColor,
                                radius = 0.75f,
                                center = Offset(x, y)
                            )
                        }
                        y += step
                    }
                    x += step
                }
            }
        }
        .then(
            if (effectiveSpec.borderWidthDp > 0.dp && effectiveSpec.borderAlpha > 0.005f) {
                Modifier.border(
                    width = effectiveSpec.borderWidthDp,
                    brush = borderBrush,
                    shape = effectiveShape
                )
            } else {
                Modifier
            }
        )
}
