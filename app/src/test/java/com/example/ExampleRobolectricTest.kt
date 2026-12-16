package com.example

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.eslarioo.glassora.core.GlassPresets
import com.eslarioo.glassora.core.GlassSpec
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class ExampleRobolectricTest {

    @Test
    fun glassora_presets_areConfiguredProperly() {
        val preset = GlassPresets.FrostedGlass
        assertNotNull(preset)
        assertEquals(24.dp, preset.blurRadiusDp)
        assertEquals(Color.White, preset.tintColor)
    }

    @Test
    fun glassora_spec_clampingKeepsValuesInRange() {
        val spec = GlassSpec(tintAlpha = 1.0f).clamped()
        assertEquals(1.0f, spec.tintAlpha, 0.001f)
    }
}
