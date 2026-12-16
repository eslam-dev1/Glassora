package com.eslarioo.glassora.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.eslarioo.glassora.core.GlassPresets
import com.eslarioo.glassora.core.GlassSpec
import com.eslarioo.glassora.core.LocalGlassSpec
import com.eslarioo.glassora.core.glassoraSurface
import com.eslarioo.glassora.core.rememberGlassHapticFeedback

/**
 * Standard glassmorphic container card with frosted blur, specular sheen, and beveled edge.
 *
 * @param modifier The modifier to be applied to the card layout.
 * @param spec Optical specifications for the glass surface. Defaults to [LocalGlassSpec].
 * @param shape Corner boundary shape. If null, resolves from [GlassSpec.resolvedShape].
 * @param contentColor Text/icon color inside the card. Defaults to ambient on-surface color.
 * @param content Slot for the composable content hosted inside the card.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    spec: GlassSpec = LocalGlassSpec.current,
    shape: Shape? = null,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .testTag("glass_card")
            .glassoraSurface(spec = spec, shape = shape)
    ) {
        CompositionLocalProvider(LocalContentColor provides contentColor) {
            content()
        }
    }
}

/**
 * Interactive clickable glassmorphic card with subtle spring press-scale physics and tactile feedback.
 *
 * @param onClick Invoked when this card is tapped.
 * @param modifier The modifier to be applied to the card layout.
 * @param spec Optical specifications for the glass surface. Defaults to [LocalGlassSpec].
 * @param shape Corner boundary shape. If null, resolves from [GlassSpec.resolvedShape].
 * @param enabled Whether the card is responsive to user clicks.
 * @param contentColor Text/icon color inside the card.
 * @param content Slot for the composable content hosted inside the card.
 */
@Composable
fun GlassCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    spec: GlassSpec = LocalGlassSpec.current,
    shape: Shape? = null,
    enabled: Boolean = true,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    content: @Composable BoxScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val haptics = rememberGlassHapticFeedback()

    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.98f else 1.0f,
        animationSpec = spring(dampingRatio = 0.75f, stiffness = 600f),
        label = "glass_card_press_scale"
    )

    val effectiveSpec = remember(spec, isPressed) {
        if (isPressed) {
            spec.copy(
                tintAlpha = (spec.tintAlpha + 0.08f).coerceAtMost(1f),
                borderAlpha = (spec.borderAlpha + 0.15f).coerceAtMost(1f)
            )
        } else {
            spec
        }
    }

    Box(
        modifier = modifier
            .testTag("clickable_glass_card")
            .scale(scale)
            .glassoraSurface(spec = effectiveSpec, shape = shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                role = Role.Button,
                onClick = {
                    haptics.performClick()
                    onClick()
                }
            )
    ) {
        CompositionLocalProvider(
            LocalContentColor provides if (enabled) contentColor else contentColor.copy(alpha = 0.5f)
        ) {
            content()
        }
    }
}

/**
 * High-depth elevated glass panel featuring ambient shadow projection and accentuated edge highlights.
 * Designed for modal panels, floating side-sheets, or prominent dashboard modules.
 *
 * @param modifier Modifier applied to the panel.
 * @param spec Glass optical specifications. Defaults to [GlassPresets.FrostedGlass].
 * @param elevation Elevation depth casting subtle atmospheric shadow.
 * @param shape Corner boundary shape.
 * @param contentColor Content tint color.
 * @param content Inner composable content.
 */
@Composable
fun GlassElevatedPanel(
    modifier: Modifier = Modifier,
    spec: GlassSpec = GlassPresets.FrostedGlass,
    elevation: Dp = 12.dp,
    shape: Shape? = null,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    content: @Composable BoxScope.() -> Unit
) {
    val resolvedShape = shape ?: spec.resolvedShape()

    Box(
        modifier = modifier
            .testTag("glass_elevated_panel")
            .shadow(
                elevation = elevation,
                shape = resolvedShape,
                ambientColor = Color.Black.copy(alpha = 0.35f),
                spotColor = Color.Black.copy(alpha = 0.45f)
            )
            .glassoraSurface(spec = spec, shape = resolvedShape)
    ) {
        CompositionLocalProvider(LocalContentColor provides contentColor) {
            content()
        }
    }
}
