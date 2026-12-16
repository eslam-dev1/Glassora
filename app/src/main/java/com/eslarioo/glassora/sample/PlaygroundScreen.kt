package com.eslarioo.glassora.sample

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.SettingsBrightness
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.Wallpaper
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eslarioo.glassora.components.GlassButton
import com.eslarioo.glassora.components.GlassCard
import com.eslarioo.glassora.components.GlassChip
import com.eslarioo.glassora.components.GlassDialog
import com.eslarioo.glassora.components.GlassElevatedPanel
import com.eslarioo.glassora.core.GlassPresets
import com.eslarioo.glassora.core.GlassSpec
import java.util.Locale

@Composable
fun PlaygroundScreen(
    state: SampleState,
    viewModel: SampleViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showCodeDialog by remember { mutableStateOf(false) }
    val currentSpec = viewModel.resolveCurrentSpec(state)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("playground_screen"),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Header
        item {
            Column(modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)) {
                Text(
                    text = "Glassora Studio",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Interactive Glassmorphism Real-Time Playground",
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.75f)
                )
            }
        }

        // Live Dynamic Preview Card
        item {
            GlassElevatedPanel(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("live_preview_card"),
                spec = currentSpec,
                elevation = 16.dp,
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Visibility,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "Live Preview",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = Color.White
                            )
                        }

                        Text(
                            text = String.format(Locale.US, "%.0f dp blur", state.blurRadiusDp),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }

                    Text(
                        text = "Authentic physical refraction, directional specular reflection, and zero-allocation hardware blur.",
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.85f),
                        lineHeight = 18.sp
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        GlassButton(
                            onClick = { showCodeDialog = true },
                            spec = currentSpec,
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Code,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        ) {
                            Text("Export Code", fontSize = 13.sp, color = Color.White)
                        }

                        GlassChip(
                            selected = true,
                            onClick = { },
                            label = "Refractive",
                            spec = currentSpec
                        )
                    }
                }
            }
        }

        // Preset Pickers
        item {
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                spec = GlassPresets.FrostedGlass.copy(tintAlpha = 0.15f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Palette,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Preset Profiles",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            color = Color.White
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        GlassChip(
                            selected = state.blurRadiusDp == GlassPresets.SubtleGlass.blurRadiusDp.value,
                            onClick = { viewModel.applyPreset(GlassPresets.SubtleGlass) },
                            label = "Subtle"
                        )
                        GlassChip(
                            selected = state.blurRadiusDp == GlassPresets.FrostedGlass.blurRadiusDp.value,
                            onClick = { viewModel.applyPreset(GlassPresets.FrostedGlass) },
                            label = "Frosted"
                        )
                        GlassChip(
                            selected = state.blurRadiusDp == GlassPresets.VibrantGlass.blurRadiusDp.value,
                            onClick = { viewModel.applyPreset(GlassPresets.VibrantGlass) },
                            label = "Vibrant"
                        )
                        GlassChip(
                            selected = state.blurRadiusDp == GlassPresets.DarkObsidianGlass.blurRadiusDp.value,
                            onClick = { viewModel.applyPreset(GlassPresets.DarkObsidianGlass) },
                            label = "Dark Obsidian"
                        )
                    }
                }
            }
        }

        // Live Optical Sliders
        item {
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                spec = GlassPresets.FrostedGlass.copy(tintAlpha = 0.15f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Physical Optical Parameters",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        color = Color.White
                    )

                    // Blur Radius Slider
                    SliderRow(
                        label = "Blur Radius",
                        valueText = String.format(Locale.US, "%.0f dp", state.blurRadiusDp),
                        value = state.blurRadiusDp,
                        range = 0f..60f,
                        onValueChange = { viewModel.setBlurRadius(it) }
                    )

                    // Tint Alpha Slider
                    SliderRow(
                        label = "Tint Opacity",
                        valueText = String.format(Locale.US, "%.2f", state.tintAlpha),
                        value = state.tintAlpha,
                        range = 0.0f..0.85f,
                        onValueChange = { viewModel.setTintAlpha(it) }
                    )

                    // Border Alpha Slider
                    SliderRow(
                        label = "Border Bevel Alpha",
                        valueText = String.format(Locale.US, "%.2f", state.borderAlpha),
                        value = state.borderAlpha,
                        range = 0.0f..1.0f,
                        onValueChange = { viewModel.setBorderAlpha(it) }
                    )

                    // Specular Light Angle Slider
                    SliderRow(
                        label = "Specular Angle",
                        valueText = String.format(Locale.US, "%.0f°", state.specularAngleDeg),
                        value = state.specularAngleDeg,
                        range = 0f..360f,
                        onValueChange = { viewModel.setSpecularAngle(it) }
                    )

                    // Specular Peak Alpha Slider
                    SliderRow(
                        label = "Specular Sheen Alpha",
                        valueText = String.format(Locale.US, "%.2f", state.specularAlpha),
                        value = state.specularAlpha,
                        range = 0.0f..1.0f,
                        onValueChange = { viewModel.setSpecularAlpha(it) }
                    )

                    // Noise Alpha Slider
                    SliderRow(
                        label = "Micro-Grain Noise",
                        valueText = String.format(Locale.US, "%.2f", state.noiseAlpha),
                        value = state.noiseAlpha,
                        range = 0.0f..0.15f,
                        onValueChange = { viewModel.setNoiseAlpha(it) }
                    )
                }
            }
        }

        // Backdrop & Theme Toggles
        item {
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                spec = GlassPresets.FrostedGlass.copy(tintAlpha = 0.15f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Wallpaper,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Backdrop Mesh & Theme",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            color = Color.White
                        )
                    }

                    // Backdrop selector
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SampleBackdrops.forEachIndexed { index, backdrop ->
                            GlassChip(
                                selected = state.backgroundIndex == index,
                                onClick = { viewModel.setBackgroundIndex(index) },
                                label = backdrop.name
                            )
                        }
                    }

                    // Theme selector
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        GlassChip(
                            selected = state.themeMode == ThemeMode.SYSTEM,
                            onClick = { viewModel.setThemeMode(ThemeMode.SYSTEM) },
                            label = "System",
                            leadingIcon = {
                                Icon(
                                    Icons.Default.SettingsBrightness,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        )
                        GlassChip(
                            selected = state.themeMode == ThemeMode.LIGHT,
                            onClick = { viewModel.setThemeMode(ThemeMode.LIGHT) },
                            label = "Light",
                            leadingIcon = {
                                Icon(
                                    Icons.Default.LightMode,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        )
                        GlassChip(
                            selected = state.themeMode == ThemeMode.DARK,
                            onClick = { viewModel.setThemeMode(ThemeMode.DARK) },
                            label = "Dark",
                            leadingIcon = {
                                Icon(
                                    Icons.Default.DarkMode,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(64.dp))
        }
    }

    // Code Snippet Export Dialog
    if (showCodeDialog) {
        val snippet = viewModel.generateCodeSnippet(state)
        GlassDialog(
            onDismissRequest = { showCodeDialog = false },
            title = { Text("Compose Snippet") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Copy this production-ready GlassSpec configuration to use directly in your Jetpack Compose screens:",
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                    GlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        spec = GlassPresets.DarkObsidianGlass.copy(tintAlpha = 0.70f)
                    ) {
                        Text(
                            text = snippet,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 11.sp,
                            color = Color(0xFFE2E8F0),
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            },
            confirmButton = {
                GlassButton(
                    onClick = {
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val clip = ClipData.newPlainText("Glassora Snippet", snippet)
                        clipboard.setPrimaryClip(clip)
                        Toast.makeText(context, "Code snippet copied to clipboard!", Toast.LENGTH_SHORT).show()
                        showCodeDialog = false
                    },
                    leadingIcon = {
                        Icon(
                            Icons.Default.ContentCopy,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                ) {
                    Text("Copy Code", color = Color.White)
                }
            },
            dismissButton = {
                GlassButton(
                    onClick = { showCodeDialog = false },
                    spec = GlassPresets.SubtleGlass
                ) {
                    Text("Close", color = Color.White.copy(alpha = 0.8f))
                }
            }
        )
    }
}

@Composable
private fun SliderRow(
    label: String,
    valueText: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = label, fontSize = 12.sp, color = Color.White.copy(alpha = 0.85f))
            Text(
                text = valueText,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = range,
            colors = SliderDefaults.colors(
                thumbColor = Color.White,
                activeTrackColor = Color.White,
                inactiveTrackColor = Color.White.copy(alpha = 0.25f)
            )
        )
    }
}
