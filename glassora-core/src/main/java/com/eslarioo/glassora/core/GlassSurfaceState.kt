package com.eslarioo.glassora.core

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/**
 * State holder managing dynamic interactive properties of a glass surface,
 * including press, focus, and animated glass spec transitions.
 */
@Stable
class GlassSurfaceState(
    initialSpec: GlassSpec = GlassPresets.FrostedGlass
) {
    /**
     * The active [GlassSpec] configuration governing the visual characteristics of the surface.
     */
    var spec: GlassSpec by mutableStateOf(initialSpec)

    /**
     * Whether the glass surface is currently being pressed by a touch pointer.
     */
    var isPressed: Boolean by mutableStateOf(false)

    /**
     * Whether the glass surface has input focus.
     */
    var isFocused: Boolean by mutableStateOf(false)

    /**
     * Returns an adjusted [GlassSpec] accounting for current press and focus interaction states.
     */
    fun resolvedInteractiveSpec(): GlassSpec {
        if (!isPressed && !isFocused) return spec

        return spec.copy(
            tintAlpha = if (isPressed) {
                (spec.tintAlpha + 0.12f).coerceAtMost(1f)
            } else if (isFocused) {
                (spec.tintAlpha + 0.06f).coerceAtMost(1f)
            } else {
                spec.tintAlpha
            },
            borderAlpha = if (isFocused) {
                (spec.borderAlpha + 0.25f).coerceAtMost(1f)
            } else if (isPressed) {
                (spec.borderAlpha + 0.15f).coerceAtMost(1f)
            } else {
                spec.borderAlpha
            },
            specularAlpha = if (isPressed) {
                (spec.specularAlpha + 0.15f).coerceAtMost(1f)
            } else {
                spec.specularAlpha
            }
        )
    }
}

/**
 * Remembers a [GlassSurfaceState] across recompositions with the provided [spec].
 */
@Composable
fun rememberGlassSurfaceState(
    spec: GlassSpec = LocalGlassSpec.current
): GlassSurfaceState {
    return remember(spec) { GlassSurfaceState(spec) }
}
