package com.example

import androidx.compose.ui.unit.dp
import com.eslarioo.glassora.core.GlassPresets
import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun glassora_subtlePreset_hasCorrectRadius() {
        val subtle = GlassPresets.SubtleGlass
        assertEquals(12.dp, subtle.blurRadiusDp)
    }
}
