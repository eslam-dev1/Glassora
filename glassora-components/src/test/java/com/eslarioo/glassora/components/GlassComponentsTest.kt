package com.eslarioo.glassora.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.eslarioo.glassora.core.GlassPresets
import com.eslarioo.glassora.core.GlassSpec
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class GlassComponentsTest {

    @Test
    fun glassBottomBarMode_hasExpectedVariants() {
        val modes = GlassBottomBarMode.values()
        assertEquals(2, modes.size)
        assertEquals(GlassBottomBarMode.FloatingPill, modes[0])
        assertEquals(GlassBottomBarMode.Docked, modes[1])
    }

    @Test
    fun glassComponents_presetResolution() {
        val spec = GlassPresets.SubtleGlass
        assertNotNull(spec)
        assertEquals(12.dp, spec.blurRadiusDp)
        assertEquals(Color.White, spec.tintColor)
    }
}
