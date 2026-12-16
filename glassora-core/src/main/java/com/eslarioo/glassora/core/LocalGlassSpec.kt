package com.eslarioo.glassora.core

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * CompositionLocal providing the ambient [GlassSpec] across the Compose hierarchy.
 */
val LocalGlassSpec = staticCompositionLocalOf { GlassPresets.FrostedGlass }

/**
 * Root or scoping theme composable that provides a default or customized [GlassSpec]
 * to all descendant Glassora components.
 *
 * @param spec The [GlassSpec] to provide. Defaults to [GlassPresets.FrostedGlass].
 * @param content The composable content wrapped in this theme scope.
 */
@Composable
fun GlassoraTheme(
    spec: GlassSpec = GlassPresets.FrostedGlass,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalGlassSpec provides spec,
        content = content
    )
}
