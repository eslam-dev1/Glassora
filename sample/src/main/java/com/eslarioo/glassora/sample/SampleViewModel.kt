package com.eslarioo.glassora.sample

import android.app.Application
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.eslarioo.glassora.core.GlassPresets
import com.eslarioo.glassora.core.GlassSpec
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Locale

class SampleViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = GlassoraPreferencesRepository(application)

    val uiState: StateFlow<SampleState> = repository.stateFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = SampleState()
    )

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { repository.updateThemeMode(mode) }
    }

    fun setBlurRadius(radius: Float) {
        viewModelScope.launch { repository.updateBlurRadius(radius) }
    }

    fun setTintAlpha(alpha: Float) {
        viewModelScope.launch { repository.updateTintAlpha(alpha) }
    }

    fun setBorderAlpha(alpha: Float) {
        viewModelScope.launch { repository.updateBorderAlpha(alpha) }
    }

    fun setSpecularAngle(angle: Float) {
        viewModelScope.launch { repository.updateSpecularAngle(angle) }
    }

    fun setSpecularAlpha(alpha: Float) {
        viewModelScope.launch { repository.updateSpecularAlpha(alpha) }
    }

    fun setNoiseAlpha(alpha: Float) {
        viewModelScope.launch { repository.updateNoiseAlpha(alpha) }
    }

    fun setBackgroundIndex(index: Int) {
        viewModelScope.launch { repository.updateBackgroundIndex(index) }
    }

    fun applyPreset(preset: GlassSpec) {
        viewModelScope.launch {
            repository.applySpec(
                blurRadius = preset.blurRadiusDp.value,
                tintAlpha = preset.tintAlpha,
                borderAlpha = preset.borderAlpha,
                specularAngle = preset.specularAngleDeg,
                specularAlpha = preset.specularAlpha,
                noiseAlpha = preset.noiseAlpha
            )
        }
    }

    fun resolveCurrentSpec(state: SampleState): GlassSpec {
        return GlassSpec(
            blurRadiusDp = state.blurRadiusDp.dp,
            tintColor = Color.White,
            tintAlpha = state.tintAlpha,
            borderColor = Color.White,
            borderAlpha = state.borderAlpha,
            borderWidthDp = 1.2.dp,
            specularAngleDeg = state.specularAngleDeg,
            specularAlpha = state.specularAlpha,
            noiseAlpha = state.noiseAlpha,
            cornerRadiusDp = 20.dp
        )
    }

    fun generateCodeSnippet(state: SampleState): String {
        return String.format(
            Locale.US,
            """
            // Generated Glassora Compose Spec
            val customGlassSpec = GlassSpec(
                blurRadiusDp = %.1f.dp,
                tintColor = Color.White,
                tintAlpha = %.2ff,
                borderColor = Color.White,
                borderAlpha = %.2ff,
                borderWidthDp = 1.2.dp,
                specularAngleDeg = %.0ff,
                specularAlpha = %.2ff,
                noiseAlpha = %.2ff,
                cornerRadiusDp = 20.dp
            )

            // Usage with Modifier:
            Box(
                modifier = Modifier
                    .size(240.dp, 140.dp)
                    .glassoraSurface(customGlassSpec)
                    .padding(16.dp)
            ) {
                Text("Glassora Surface", color = Color.White)
            }

            // Or with GlassCard:
            GlassCard(spec = customGlassSpec) {
                Text("Frosted Glass Content", color = Color.White)
            }
            """.trimIndent(),
            state.blurRadiusDp,
            state.tintAlpha,
            state.borderAlpha,
            state.specularAngleDeg,
            state.specularAlpha,
            state.noiseAlpha
        )
    }
}
