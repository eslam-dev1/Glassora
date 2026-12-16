package com.eslarioo.glassora.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eslarioo.glassora.core.GlassSpec
import com.eslarioo.glassora.core.LocalGlassSpec
import com.eslarioo.glassora.core.glassoraSurface

/**
 * Modern glassmorphic text input field with translucent frosted container,
 * dynamic focus illumination, and customizable icons.
 *
 * @param value The input text string to be shown.
 * @param onValueChange Callback invoked when the input text changes.
 * @param modifier Layout modifier.
 * @param spec Glass optical specifications. Defaults to [LocalGlassSpec].
 * @param shape Corner boundary shape. Defaults to rounded rectangle with 16dp corners.
 * @param enabled Whether input editing is enabled.
 * @param readOnly Controls the editable status of the text field.
 * @param placeholder Composable slot for the hint placeholder text when [value] is empty.
 * @param leadingIcon Optional leading icon composable slot.
 * @param trailingIcon Optional trailing icon composable slot.
 * @param isError Indicates if the text field's current value is in error.
 * @param visualTransformation Transforms the visual representation of the input text.
 * @param keyboardOptions Software keyboard configuration options.
 * @param keyboardActions Callbacks triggered by keyboard action buttons.
 * @param singleLine When set to true, this text field becomes a single horizontally scrolling line.
 * @param textStyle Typography styling applied to the text field content.
 */
@Composable
fun GlassTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    spec: GlassSpec = LocalGlassSpec.current,
    shape: Shape = RoundedCornerShape(16.dp),
    enabled: Boolean = true,
    readOnly: Boolean = false,
    placeholder: (@Composable () -> Unit)? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    isError: Boolean = false,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = true,
    textStyle: TextStyle = LocalTextStyle.current.copy(
        fontSize = 15.sp,
        color = MaterialTheme.colorScheme.onSurface
    )
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    val focusBorderColor by animateColorAsState(
        targetValue = when {
            isError -> MaterialTheme.colorScheme.error
            isFocused -> MaterialTheme.colorScheme.primary
            else -> spec.borderColor
        },
        animationSpec = spring(),
        label = "glass_text_field_border_color"
    )

    val focusBorderAlpha by animateFloatAsState(
        targetValue = if (isFocused || isError) 0.85f else spec.borderAlpha,
        animationSpec = spring(),
        label = "glass_text_field_border_alpha"
    )

    val effectiveSpec = remember(spec, focusBorderColor, focusBorderAlpha, isFocused) {
        spec.copy(
            borderColor = focusBorderColor,
            borderAlpha = focusBorderAlpha,
            borderWidthDp = if (isFocused) 1.5.dp else spec.borderWidthDp,
            tintAlpha = if (isFocused) (spec.tintAlpha + 0.08f).coerceAtMost(0.9f) else spec.tintAlpha
        )
    }

    Box(
        modifier = modifier
            .testTag("glass_text_field")
            .fillMaxWidth()
            .defaultMinSize(minHeight = 52.dp)
            .glassoraSurface(spec = effectiveSpec, shape = shape)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (leadingIcon != null) {
                CompositionLocalProvider(
                    LocalContentColor provides if (isFocused) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f)
                ) {
                    leadingIcon()
                }
                Spacer(modifier = Modifier.width(12.dp))
            }

            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
            ) {
                if (value.isEmpty() && placeholder != null) {
                    CompositionLocalProvider(
                        LocalContentColor provides MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)
                    ) {
                        placeholder()
                    }
                }

                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = enabled,
                    readOnly = readOnly,
                    textStyle = textStyle,
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                    visualTransformation = visualTransformation,
                    keyboardOptions = keyboardOptions,
                    keyboardActions = keyboardActions,
                    interactionSource = interactionSource,
                    singleLine = singleLine
                )
            }

            if (trailingIcon != null) {
                Spacer(modifier = Modifier.width(12.dp))
                CompositionLocalProvider(
                    LocalContentColor provides MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f)
                ) {
                    trailingIcon()
                }
            }
        }
    }
}
