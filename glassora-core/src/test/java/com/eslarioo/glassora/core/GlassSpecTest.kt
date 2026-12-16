package com.eslarioo.glassora.core

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GlassSpecTest {

    @Test
    fun glassSpec_defaults_areValid() {
        val spec = GlassSpec()
        assertEquals(20.dp, spec.blurRadiusDp)
        assertEquals(Color.White, spec.tintColor)
        assertEquals(0.18f, spec.tintAlpha, 0.001f)
        assertEquals(Color.White, spec.borderColor)
        assertEquals(0.35f, spec.borderAlpha, 0.001f)
        assertEquals(1.dp, spec.borderWidthDp)
        assertEquals(45f, spec.specularAngleDeg, 0.001f)
        assertEquals(0.40f, spec.specularAlpha, 0.001f)
        assertEquals(0.04f, spec.noiseAlpha, 0.001f)
        assertEquals(16.dp, spec.cornerRadiusDp)
        assertFalse(spec.reducedMotionFallback)
    }

    @Test
    fun glassSpec_clamped_boundsAllValues() {
        val highSpec = GlassSpec(
            blurRadiusDp = 10.dp,
            tintAlpha = 1.5f,
            borderAlpha = 1.8f,
            specularAngleDeg = 450f, // > 360
            specularAlpha = 1.4f,
            noiseAlpha = 2.0f
        ).clamped()

        assertEquals(90f, highSpec.specularAngleDeg, 0.001f)
        assertEquals(1.0f, highSpec.tintAlpha, 0.001f)
        assertEquals(1.0f, highSpec.borderAlpha, 0.001f)
        assertEquals(1.0f, highSpec.specularAlpha, 0.001f)
        assertEquals(1.0f, highSpec.noiseAlpha, 0.001f)

        val lowSpec = GlassSpec(
            blurRadiusDp = (-8).dp,
            tintAlpha = -0.2f,
            borderAlpha = -0.5f,
            borderWidthDp = (-2).dp,
            specularAngleDeg = -45f,
            specularAlpha = -0.1f,
            noiseAlpha = -0.3f,
            cornerRadiusDp = (-4).dp
        ).clamped()

        assertEquals(0.dp, lowSpec.blurRadiusDp)
        assertEquals(0.0f, lowSpec.tintAlpha, 0.001f)
        assertEquals(0.0f, lowSpec.borderAlpha, 0.001f)
        assertEquals(0.dp, lowSpec.borderWidthDp)
        assertEquals(315f, lowSpec.specularAngleDeg, 0.001f)
        assertEquals(0.0f, lowSpec.specularAlpha, 0.001f)
        assertEquals(0.0f, lowSpec.noiseAlpha, 0.001f)
        assertEquals(0.dp, lowSpec.cornerRadiusDp)

        val tinyNegativeAngleSpec = GlassSpec(specularAngleDeg = -1e-9f).clamped()
        assertEquals(0.0f, tinyNegativeAngleSpec.specularAngleDeg, 0.001f)
    }

    @Test
    fun glassPresets_verifyProfiles() {
        val subtle = GlassPresets.SubtleGlass
        assertEquals(12.dp, subtle.blurRadiusDp)
        assertEquals(0.08f, subtle.tintAlpha, 0.001f)

        val frosted = GlassPresets.FrostedGlass
        assertEquals(24.dp, frosted.blurRadiusDp)
        assertEquals(0.20f, frosted.tintAlpha, 0.001f)

        val vibrant = GlassPresets.VibrantGlass
        assertEquals(32.dp, vibrant.blurRadiusDp)
        assertEquals(0.26f, vibrant.tintAlpha, 0.001f)

        val obsidian = GlassPresets.DarkObsidianGlass
        assertEquals(28.dp, obsidian.blurRadiusDp)
        assertEquals(Color(0xFF0F172A), obsidian.tintColor)
        assertEquals(0.65f, obsidian.tintAlpha, 0.001f)
    }

    @Test
    fun glassSurfaceState_interactiveAdjustments() {
        val state = GlassSurfaceState(GlassPresets.FrostedGlass)
        val initialSpec = state.resolvedInteractiveSpec()
        assertEquals(GlassPresets.FrostedGlass.tintAlpha, initialSpec.tintAlpha, 0.001f)

        // Simulate touch press
        state.isPressed = true
        val pressedSpec = state.resolvedInteractiveSpec()
        assertTrue("Pressed tintAlpha should be elevated", pressedSpec.tintAlpha > initialSpec.tintAlpha)
        assertTrue("Pressed borderAlpha should be elevated", pressedSpec.borderAlpha > initialSpec.borderAlpha)

        // Reset press and simulate focus
        state.isPressed = false
        state.isFocused = true
        val focusedSpec = state.resolvedInteractiveSpec()
        assertTrue("Focused borderAlpha should be elevated", focusedSpec.borderAlpha > initialSpec.borderAlpha)
    }
}
