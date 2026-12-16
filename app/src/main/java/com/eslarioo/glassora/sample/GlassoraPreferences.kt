package com.eslarioo.glassora.sample

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "glassora_prefs")

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK
}

data class SampleState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val blurRadiusDp: Float = 24f,
    val tintAlpha: Float = 0.20f,
    val borderAlpha: Float = 0.38f,
    val specularAngleDeg: Float = 45f,
    val specularAlpha: Float = 0.42f,
    val noiseAlpha: Float = 0.04f,
    val backgroundIndex: Int = 0
)

class GlassoraPreferencesRepository(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val BLUR_RADIUS = floatPreferencesKey("blur_radius")
        val TINT_ALPHA = floatPreferencesKey("tint_alpha")
        val BORDER_ALPHA = floatPreferencesKey("border_alpha")
        val SPECULAR_ANGLE = floatPreferencesKey("specular_angle")
        val SPECULAR_ALPHA = floatPreferencesKey("specular_alpha")
        val NOISE_ALPHA = floatPreferencesKey("noise_alpha")
        val BACKGROUND_INDEX = intPreferencesKey("background_index")
    }

    val stateFlow: Flow<SampleState> = context.dataStore.data.map { preferences ->
        SampleState(
            themeMode = try {
                ThemeMode.valueOf(preferences[Keys.THEME_MODE] ?: ThemeMode.SYSTEM.name)
            } catch (_: Exception) {
                ThemeMode.SYSTEM
            },
            blurRadiusDp = preferences[Keys.BLUR_RADIUS] ?: 24f,
            tintAlpha = preferences[Keys.TINT_ALPHA] ?: 0.20f,
            borderAlpha = preferences[Keys.BORDER_ALPHA] ?: 0.38f,
            specularAngleDeg = preferences[Keys.SPECULAR_ANGLE] ?: 45f,
            specularAlpha = preferences[Keys.SPECULAR_ALPHA] ?: 0.42f,
            noiseAlpha = preferences[Keys.NOISE_ALPHA] ?: 0.04f,
            backgroundIndex = preferences[Keys.BACKGROUND_INDEX] ?: 0
        )
    }

    suspend fun updateThemeMode(mode: ThemeMode) {
        context.dataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun updateBlurRadius(radius: Float) {
        context.dataStore.edit { it[Keys.BLUR_RADIUS] = radius }
    }

    suspend fun updateTintAlpha(alpha: Float) {
        context.dataStore.edit { it[Keys.TINT_ALPHA] = alpha }
    }

    suspend fun updateBorderAlpha(alpha: Float) {
        context.dataStore.edit { it[Keys.BORDER_ALPHA] = alpha }
    }

    suspend fun updateSpecularAngle(angle: Float) {
        context.dataStore.edit { it[Keys.SPECULAR_ANGLE] = angle }
    }

    suspend fun updateSpecularAlpha(alpha: Float) {
        context.dataStore.edit { it[Keys.SPECULAR_ALPHA] = alpha }
    }

    suspend fun updateNoiseAlpha(alpha: Float) {
        context.dataStore.edit { it[Keys.NOISE_ALPHA] = alpha }
    }

    suspend fun updateBackgroundIndex(index: Int) {
        context.dataStore.edit { it[Keys.BACKGROUND_INDEX] = index }
    }

    suspend fun applySpec(
        blurRadius: Float,
        tintAlpha: Float,
        borderAlpha: Float,
        specularAngle: Float,
        specularAlpha: Float,
        noiseAlpha: Float
    ) {
        context.dataStore.edit { prefs ->
            prefs[Keys.BLUR_RADIUS] = blurRadius
            prefs[Keys.TINT_ALPHA] = tintAlpha
            prefs[Keys.BORDER_ALPHA] = borderAlpha
            prefs[Keys.SPECULAR_ANGLE] = specularAngle
            prefs[Keys.SPECULAR_ALPHA] = specularAlpha
            prefs[Keys.NOISE_ALPHA] = noiseAlpha
        }
    }
}
