package com.eslarioo.glassora.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.eslarioo.glassora.core.GlassPresets
import com.eslarioo.glassora.core.GlassSpec
import com.eslarioo.glassora.core.glassoraSurface

/**
 * Modal bottom sheet styled with Glassora glassmorphic frosted depth,
 * rounded top corners, illuminated drag handle, and gesture dismissal.
 *
 * @param onDismissRequest Invoked when the bottom sheet should be dismissed.
 * @param modifier Layout modifier.
 * @param sheetState State governing the sheet's expansion and swipe position.
 * @param spec Glass optical properties. Defaults to high-density [GlassPresets.FrostedGlass].
 * @param shape Corner boundary shape. Defaults to 28dp top rounded corners.
 * @param dragHandle Optional custom drag handle slot.
 * @param content Slot for sheet content.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlassBottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    sheetState: SheetState = rememberModalBottomSheetState(),
    spec: GlassSpec = GlassPresets.FrostedGlass.copy(
        blurRadiusDp = 32.dp,
        tintAlpha = 0.40f,
        borderAlpha = 0.45f
    ),
    shape: Shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    dragHandle: (@Composable () -> Unit)? = { GlassSheetDragHandle() },
    content: @Composable ColumnScope.() -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        containerColor = Color.Transparent,
        scrimColor = Color.Black.copy(alpha = 0.45f),
        dragHandle = null,
        shape = shape
    ) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .testTag("glass_bottom_sheet")
                .glassoraSurface(spec = spec, shape = shape)
                .navigationBarsPadding()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (dragHandle != null) {
                    dragHandle()
                }
                content()
            }
        }
    }
}

/**
 * Centered pill drag handle for glass sheets.
 */
@Composable
fun GlassSheetDragHandle(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.35f)
) {
    Box(
        modifier = modifier
            .padding(vertical = 12.dp)
            .size(width = 36.dp, height = 4.5.dp)
            .clip(CircleShape)
            .background(color)
    )
}
