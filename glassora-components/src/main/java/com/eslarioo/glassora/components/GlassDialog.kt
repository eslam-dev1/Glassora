package com.eslarioo.glassora.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.eslarioo.glassora.core.GlassPresets
import com.eslarioo.glassora.core.GlassSpec

/**
 * Floating glassmorphic alert and action dialog rendered over a dimmed backdrop.
 *
 * @param onDismissRequest Callback invoked when user taps outside the dialog or presses back.
 * @param confirmButton Composable action button confirming the dialog action.
 * @param modifier Layout modifier applied to the dialog panel.
 * @param dismissButton Optional composable dismiss/cancel button.
 * @param title Optional title header slot.
 * @param text Primary message content slot.
 * @param spec Glass optical specifications. Defaults to deep [GlassPresets.FrostedGlass].
 * @param shape Corner boundary shape. Defaults to 28dp rounded rectangle.
 * @param properties Platform dialog customization properties.
 */
@Composable
fun GlassDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: (@Composable () -> Unit)? = null,
    title: (@Composable () -> Unit)? = null,
    text: (@Composable () -> Unit)? = null,
    spec: GlassSpec = GlassPresets.FrostedGlass.copy(
        blurRadiusDp = 30.dp,
        tintAlpha = 0.35f,
        borderAlpha = 0.50f,
        cornerRadiusDp = 28.dp
    ),
    shape: Shape = RoundedCornerShape(28.dp),
    properties: DialogProperties = DialogProperties(usePlatformDefaultWidth = false)
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = properties
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp)
                .testTag("glass_dialog"),
            contentAlignment = Alignment.Center
        ) {
            GlassElevatedPanel(
                modifier = modifier.fillMaxWidth(),
                spec = spec,
                elevation = 20.dp,
                shape = shape
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    if (title != null) {
                        ProvideTextStyle(
                            value = MaterialTheme.typography.headlineSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        ) {
                            title()
                        }
                    }

                    if (text != null) {
                        ProvideTextStyle(
                            value = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                                lineHeight = 20.sp
                            )
                        ) {
                            text()
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (dismissButton != null) {
                            dismissButton()
                        }
                        confirmButton()
                    }
                }
            }
        }
    }
}
