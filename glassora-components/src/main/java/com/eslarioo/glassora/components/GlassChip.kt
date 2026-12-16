package com.eslarioo.glassora.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eslarioo.glassora.core.GlassSpec
import com.eslarioo.glassora.core.LocalGlassSpec
import com.eslarioo.glassora.core.glassoraSurface
import com.eslarioo.glassora.core.rememberGlassHapticFeedback

/**
 * Interactive glassmorphic chip component supporting filter, suggestion, and action states
 * with animated selection illumination and tactile feedback.
 *
 * @param selected Whether the chip is in an active selected state.
 * @param onClick Invoked when tapped.
 * @param label Text content rendered inside the chip.
 * @param modifier Layout modifier.
 * @param spec Glass optical specifications. Defaults to [LocalGlassSpec].
 * @param shape Corner boundary shape. Defaults to rounded pill shape.
 * @param leadingIcon Optional leading icon or avatar slot.
 * @param trailingIcon Optional trailing icon or close button slot.
 * @param enabled Whether interaction is enabled.
 */
@Composable
fun GlassChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    spec: GlassSpec = LocalGlassSpec.current,
    shape: Shape = RoundedCornerShape(16.dp),
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    enabled: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val haptics = rememberGlassHapticFeedback()

    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.94f else 1.0f,
        animationSpec = spring(dampingRatio = 0.70f, stiffness = 800f),
        label = "glass_chip_scale"
    )

    val activeColor = MaterialTheme.colorScheme.primary

    val contentColor by animateColorAsState(
        targetValue = when {
            !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
            selected -> activeColor
            else -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)
        },
        animationSpec = spring(),
        label = "glass_chip_content_color"
    )

    val effectiveSpec = remember(spec, selected, isPressed) {
        if (selected) {
            spec.copy(
                tintColor = activeColor,
                tintAlpha = (spec.tintAlpha + 0.16f).coerceAtMost(0.40f),
                borderColor = activeColor,
                borderAlpha = (spec.borderAlpha + 0.35f).coerceAtMost(0.85f),
                specularAlpha = (spec.specularAlpha + 0.20f).coerceAtMost(0.80f)
            )
        } else if (isPressed) {
            spec.copy(
                tintAlpha = (spec.tintAlpha + 0.10f).coerceAtMost(0.60f),
                borderAlpha = (spec.borderAlpha + 0.15f).coerceAtMost(0.60f)
            )
        } else {
            spec
        }
    }

    Box(
        modifier = modifier
            .testTag("glass_chip_$label")
            .minimumInteractiveComponentSize()
            .scale(scale)
            .semantics { this.selected = selected }
            .glassoraSurface(spec = effectiveSpec, shape = shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                role = Role.Checkbox,
                onClick = {
                    haptics.performToggle()
                    onClick()
                }
            )
            .padding(horizontal = 14.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        CompositionLocalProvider(LocalContentColor provides contentColor) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                leadingIcon?.invoke()
                Text(
                    text = label,
                    fontSize = 13.sp,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium
                )
                trailingIcon?.invoke()
            }
        }
    }
}
