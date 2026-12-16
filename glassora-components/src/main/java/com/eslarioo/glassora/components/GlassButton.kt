package com.eslarioo.glassora.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.eslarioo.glassora.core.GlassSpec
import com.eslarioo.glassora.core.LocalGlassSpec
import com.eslarioo.glassora.core.glassoraSurface
import com.eslarioo.glassora.core.rememberGlassHapticFeedback

/**
 * Modern glassmorphic button with refractive frosted styling, spring press physics,
 * tactile haptics, and accessible 48dp minimum touch target.
 *
 * @param onClick Callback triggered on click.
 * @param modifier Layout modifier.
 * @param spec Optical specifications for the glass surface.
 * @param enabled Whether the button is enabled and clickable.
 * @param shape Corner boundary shape. Defaults to rounded pill shape.
 * @param contentPadding Padding applied around content inside the button.
 * @param leadingIcon Optional leading icon slot.
 * @param content Composable slot for button label and content.
 */
@Composable
fun GlassButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    spec: GlassSpec = LocalGlassSpec.current,
    enabled: Boolean = true,
    shape: Shape? = null,
    contentPadding: PaddingValues = PaddingValues(horizontal = 24.dp, vertical = 12.dp),
    leadingIcon: (@Composable () -> Unit)? = null,
    content: @Composable RowScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val haptics = rememberGlassHapticFeedback()

    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.96f else 1.0f,
        animationSpec = spring(dampingRatio = 0.70f, stiffness = 800f),
        label = "glass_button_scale"
    )

    val resolvedShape = shape ?: RoundedCornerShape(24.dp)

    val effectiveSpec = remember(spec, isPressed) {
        if (isPressed) {
            spec.copy(
                tintAlpha = (spec.tintAlpha + 0.12f).coerceAtMost(1f),
                borderAlpha = (spec.borderAlpha + 0.20f).coerceAtMost(1f),
                specularAlpha = (spec.specularAlpha + 0.20f).coerceAtMost(1f)
            )
        } else {
            spec
        }
    }

    Box(
        modifier = modifier
            .testTag("glass_button")
            .minimumInteractiveComponentSize()
            .scale(scale)
            .glassoraSurface(spec = effectiveSpec, shape = resolvedShape)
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
            .padding(contentPadding),
        contentAlignment = Alignment.Center
    ) {
        CompositionLocalProvider(
            LocalContentColor provides if (enabled) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f)
            }
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                leadingIcon?.invoke()
                content()
            }
        }
    }
}

/**
 * Circular or rounded glass icon button tailored for toolbars, floating actions, and media controls.
 *
 * @param onClick Invoked when tapped.
 * @param modifier Layout modifier.
 * @param spec Glass optical parameters.
 * @param enabled Whether interaction is enabled.
 * @param shape Button shape. Defaults to [CircleShape].
 * @param contentDescription Accessibility description for TalkBack screen readers.
 * @param content Composable icon slot.
 */
@Composable
fun GlassIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    spec: GlassSpec = LocalGlassSpec.current,
    enabled: Boolean = true,
    shape: Shape = CircleShape,
    contentDescription: String? = null,
    content: @Composable () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val haptics = rememberGlassHapticFeedback()

    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.92f else 1.0f,
        animationSpec = spring(dampingRatio = 0.70f, stiffness = 800f),
        label = "glass_icon_button_scale"
    )

    val effectiveSpec = remember(spec, isPressed) {
        if (isPressed) {
            spec.copy(
                tintAlpha = (spec.tintAlpha + 0.15f).coerceAtMost(1f),
                borderAlpha = (spec.borderAlpha + 0.25f).coerceAtMost(1f)
            )
        } else {
            spec
        }
    }

    Box(
        modifier = modifier
            .testTag("glass_icon_button")
            .minimumInteractiveComponentSize()
            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
            .scale(scale)
            .then(
                if (contentDescription != null) {
                    Modifier.semantics { this.contentDescription = contentDescription }
                } else {
                    Modifier
                }
            )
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
            ),
        contentAlignment = Alignment.Center
    ) {
        CompositionLocalProvider(
            LocalContentColor provides if (enabled) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f)
            }
        ) {
            content()
        }
    }
}
