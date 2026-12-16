package com.eslarioo.glassora.core

import android.view.HapticFeedbackConstants
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.hapticfeedback.HapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalView

/**
 * Abstraction for triggering tactile haptic feedback during glass interaction events
 * such as button presses, toggles, slider adjustments, and selection.
 */
interface GlassHapticFeedback {
    /**
     * Triggered on standard click or tap on a glass component.
     */
    fun performClick()

    /**
     * Triggered on state toggles or switch flips.
     */
    fun performToggle()

    /**
     * Triggered on selection changes such as tabs or chips.
     */
    fun performSelection()
}

/**
 * Default implementation of [GlassHapticFeedback] utilizing Compose's [HapticFeedback]
 * with safe fallback to the underlying Android View system where supported.
 */
class DefaultGlassHapticFeedback(
    private val composeHaptics: HapticFeedback,
    private val view: android.view.View? = null
) : GlassHapticFeedback {

    override fun performClick() {
        try {
            if (view != null) {
                view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
            } else {
                composeHaptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            }
        } catch (_: Throwable) {
            // Graceful degradation on unsupported platforms or test environments
        }
    }

    override fun performToggle() {
        try {
            if (view != null) {
                view.performHapticFeedback(HapticFeedbackConstants.CONTEXT_CLICK)
            } else {
                composeHaptics.performHapticFeedback(HapticFeedbackType.LongPress)
            }
        } catch (_: Throwable) {
            // Graceful degradation
        }
    }

    override fun performSelection() {
        try {
            if (view != null && android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                view.performHapticFeedback(HapticFeedbackConstants.SEGMENT_TICK)
            } else {
                composeHaptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            }
        } catch (_: Throwable) {
            // Graceful degradation
        }
    }
}

/**
 * Remembers a platform-appropriate [GlassHapticFeedback] instance.
 */
@Composable
fun rememberGlassHapticFeedback(): GlassHapticFeedback {
    val hapticFeedback = LocalHapticFeedback.current
    val view = LocalView.current
    return remember(hapticFeedback, view) {
        DefaultGlassHapticFeedback(hapticFeedback, view)
    }
}
