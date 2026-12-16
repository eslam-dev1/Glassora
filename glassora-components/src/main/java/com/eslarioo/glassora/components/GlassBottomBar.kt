package com.eslarioo.glassora.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eslarioo.glassora.core.GlassPresets
import com.eslarioo.glassora.core.GlassSpec
import com.eslarioo.glassora.core.LocalGlassSpec
import com.eslarioo.glassora.core.glassoraSurface
import com.eslarioo.glassora.core.rememberGlassHapticFeedback

/**
 * Display modes for the [GlassBottomBar].
 */
enum class GlassBottomBarMode {
    /**
     * Modern floating glass capsule detached from screen edges with rounded pill corners.
     */
    FloatingPill,

    /**
     * Edge-to-edge docked bar anchored to the bottom screen boundary, respecting navigation bar insets.
     */
    Docked
}

/**
 * Glassmorphic navigation bottom bar supporting floating pill and docked modes
 * with animated indicator selection and navigation bar window insets handling.
 *
 * @param modifier Layout modifier.
 * @param mode Display mode (floating capsule or docked edge-to-edge).
 * @param spec Glass optical properties. Defaults to [GlassPresets.FrostedGlass].
 * @param shape Corner boundary shape. If null, automatically resolves based on [mode].
 * @param content Items slot hosting [GlassBottomBarItem] elements.
 */
@Composable
fun GlassBottomBar(
    modifier: Modifier = Modifier,
    mode: GlassBottomBarMode = GlassBottomBarMode.FloatingPill,
    spec: GlassSpec = GlassPresets.FrostedGlass,
    shape: Shape? = null,
    content: @Composable RowScope.() -> Unit
) {
    val resolvedShape = shape ?: when (mode) {
        GlassBottomBarMode.FloatingPill -> RoundedCornerShape(32.dp)
        GlassBottomBarMode.Docked -> RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    }

    val barModifier = when (mode) {
        GlassBottomBarMode.FloatingPill -> modifier
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .fillMaxWidth()
            .glassoraSurface(spec = spec, shape = resolvedShape)

        GlassBottomBarMode.Docked -> modifier
            .fillMaxWidth()
            .glassoraSurface(spec = spec, shape = resolvedShape)
            .windowInsetsPadding(WindowInsets.navigationBars)
    }

    Box(
        modifier = barModifier.testTag("glass_bottom_bar"),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
            content = content
        )
    }
}

/**
 * Navigation item within [GlassBottomBar] with smooth spring animations,
 * pill indicator reveal, and haptic feedback on touch.
 *
 * @param selected Whether this item is currently selected.
 * @param onClick Invoked when item is selected.
 * @param icon Composable slot for the primary item icon.
 * @param label Text label accompanying the icon.
 * @param modifier Layout modifier.
 * @param activeColor Color applied when selected. Defaults to primary color.
 * @param inactiveColor Color applied when unselected. Defaults to on-surface with reduced alpha.
 */
@Composable
fun RowScope.GlassBottomBarItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    activeColor: Color = MaterialTheme.colorScheme.primary,
    inactiveColor: Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.60f)
) {
    val haptics = rememberGlassHapticFeedback()
    val interactionSource = remember { MutableInteractionSource() }

    val contentColor by animateColorAsState(
        targetValue = if (selected) activeColor else inactiveColor,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "glass_bottom_bar_item_color"
    )

    val scale by animateFloatAsState(
        targetValue = if (selected) 1.05f else 1.0f,
        animationSpec = spring(dampingRatio = 0.70f, stiffness = Spring.StiffnessMediumLow),
        label = "glass_bottom_bar_item_scale"
    )

    val pillAlpha by animateFloatAsState(
        targetValue = if (selected) 0.20f else 0.0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "glass_bottom_bar_pill_alpha"
    )

    Box(
        modifier = modifier
            .weight(1f)
            .testTag("glass_bottom_bar_item_$label")
            .semantics { this.selected = selected }
            .scale(scale)
            .clip(RoundedCornerShape(20.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Tab,
                onClick = {
                    if (!selected) {
                        haptics.performSelection()
                        onClick()
                    }
                }
            )
            .padding(vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        // Active indicator pill
        if (pillAlpha > 0.01f) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clip(RoundedCornerShape(20.dp))
                    .glassoraSurface(
                        spec = GlassSpec(
                            blurRadiusDp = 8.dp,
                            tintColor = activeColor,
                            tintAlpha = pillAlpha,
                            borderColor = activeColor,
                            borderAlpha = pillAlpha * 1.5f,
                            borderWidthDp = 1.dp,
                            specularAlpha = 0.25f,
                            cornerRadiusDp = 20.dp
                        )
                    )
            )
        }

        CompositionLocalProvider(LocalContentColor provides contentColor) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Box(modifier = Modifier.size(24.dp), contentAlignment = Alignment.Center) {
                    icon()
                }
                Text(
                    text = label,
                    fontSize = 11.sp,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                    maxLines = 1
                )
            }
        }
    }
}
