package com.eslarioo.glassora.sample

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eslarioo.glassora.components.GlassBottomSheet
import com.eslarioo.glassora.components.GlassButton
import com.eslarioo.glassora.components.GlassCard
import com.eslarioo.glassora.components.GlassChip
import com.eslarioo.glassora.components.GlassDialog
import com.eslarioo.glassora.components.GlassElevatedPanel
import com.eslarioo.glassora.components.GlassIconButton
import com.eslarioo.glassora.components.GlassTextField
import com.eslarioo.glassora.core.GlassPresets
import com.eslarioo.glassora.core.GlassSpec
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun GalleryScreen(
    currentSpec: GlassSpec,
    modifier: Modifier = Modifier
) {
    var searchInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }
    var selectedChipIndex by remember { mutableStateOf(0) }
    var showDialog by remember { mutableStateOf(false) }
    var showSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("gallery_screen"),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Gallery Header
        item {
            Column(modifier = Modifier.padding(top = 16.dp)) {
                Text(
                    text = "Component Gallery",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Production-grade glassmorphic Jetpack Compose primitives",
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.75f)
                )
            }
        }

        // Section 1: Glass Cards & Elevated Panels
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionTitle(title = "Cards & Elevated Panels")

                // Metrics Analytics Card
                GlassElevatedPanel(
                    modifier = Modifier.fillMaxWidth(),
                    spec = currentSpec,
                    elevation = 14.dp,
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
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
                                Box(
                                    modifier = Modifier
                                        .size(36.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.TrendingUp,
                                        contentDescription = null,
                                        tint = Color(0xFF4ADE80),
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Column {
                                    Text(
                                        text = "Performance Metric",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "Zero frame drops at 120 FPS",
                                        fontSize = 12.sp,
                                        color = Color.White.copy(alpha = 0.75f)
                                    )
                                }
                            }

                            Text(
                                text = "+48.2%",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = Color(0xFF4ADE80)
                            )
                        }

                        LinearProgressIndicator(
                            progress = { 0.85f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp),
                            color = Color.White,
                            trackColor = Color.White.copy(alpha = 0.20f)
                        )
                    }
                }

                // Interactive Clickable Card
                GlassCard(
                    onClick = { /* clicked */ },
                    modifier = Modifier.fillMaxWidth(),
                    spec = currentSpec
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Interactive Glass Card",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp,
                                color = Color.White
                            )
                            Text(
                                text = "Tap for tactile spring feedback",
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.70f)
                            )
                        }
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        // Section 2: Buttons & Icon Buttons
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionTitle(title = "Glass Buttons & Icon Buttons")

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    GlassButton(
                        onClick = { },
                        modifier = Modifier.weight(1f),
                        spec = currentSpec,
                        leadingIcon = {
                            Icon(
                                Icons.Default.ElectricBolt,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    ) {
                        Text("Action", color = Color.White, fontSize = 14.sp)
                    }

                    GlassButton(
                        onClick = { },
                        modifier = Modifier.weight(1f),
                        spec = GlassPresets.SubtleGlass
                    ) {
                        Text("Subtle", color = Color.White, fontSize = 14.sp)
                    }
                }

                // Icon buttons row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    GlassIconButton(
                        onClick = { },
                        spec = currentSpec,
                        contentDescription = "Favorite"
                    ) {
                        Icon(Icons.Default.Favorite, contentDescription = null, tint = Color(0xFFF43F5E))
                    }

                    GlassIconButton(
                        onClick = { },
                        spec = currentSpec,
                        contentDescription = "Bookmark"
                    ) {
                        Icon(Icons.Default.Bookmark, contentDescription = null, tint = Color(0xFFFBBF24))
                    }

                    GlassIconButton(
                        onClick = { },
                        spec = currentSpec,
                        contentDescription = "Notifications"
                    ) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White)
                    }

                    GlassIconButton(
                        onClick = { },
                        spec = currentSpec,
                        contentDescription = "Share"
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, tint = Color.White)
                    }
                }
            }
        }

        // Section 3: Filter & Tag Chips
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionTitle(title = "Glass Chips & Filters")

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("All Surfaces", "Frosted", "Vibrant", "Obsidian", "Subtle").forEachIndexed { index, label ->
                        GlassChip(
                            selected = selectedChipIndex == index,
                            onClick = { selectedChipIndex = index },
                            label = label,
                            spec = currentSpec
                        )
                    }
                }
            }
        }

        // Section 4: Glass Text Inputs
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionTitle(title = "Glass Text Inputs")

                GlassTextField(
                    value = searchInput,
                    onValueChange = { searchInput = it },
                    placeholder = { Text("Search components or tokens...") },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = null, tint = Color.White)
                    },
                    trailingIcon = if (searchInput.isNotEmpty()) {
                        {
                            IconButton(onClick = { searchInput = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear", tint = Color.White)
                            }
                        }
                    } else null,
                    spec = currentSpec
                )

                GlassTextField(
                    value = passwordInput,
                    onValueChange = { passwordInput = it },
                    placeholder = { Text("Access passkey...") },
                    leadingIcon = {
                        Icon(Icons.Default.Lock, contentDescription = null, tint = Color.White)
                    },
                    spec = currentSpec
                )
            }
        }

        // Section 5: Dialog & Bottom Sheet Triggers
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionTitle(title = "Dialogs & Modal Sheets")

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    GlassButton(
                        onClick = { showDialog = true },
                        modifier = Modifier.weight(1f),
                        spec = currentSpec
                    ) {
                        Text("Trigger Dialog", color = Color.White, fontSize = 13.sp)
                    }

                    GlassButton(
                        onClick = { showSheet = true },
                        modifier = Modifier.weight(1f),
                        spec = currentSpec
                    ) {
                        Text("Open Sheet", color = Color.White, fontSize = 13.sp)
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(72.dp))
        }
    }

    // Modal Glass Dialog
    if (showDialog) {
        GlassDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Glassora Dialog") },
            text = {
                Text(
                    text = "This dialog features high-density frosted glass with specular highlight and ambient drop shadow projection.",
                    color = Color.White.copy(alpha = 0.85f)
                )
            },
            confirmButton = {
                GlassButton(
                    onClick = { showDialog = false },
                    spec = currentSpec
                ) {
                    Text("Confirm", color = Color.White)
                }
            },
            dismissButton = {
                GlassButton(
                    onClick = { showDialog = false },
                    spec = GlassPresets.SubtleGlass
                ) {
                    Text("Dismiss", color = Color.White.copy(alpha = 0.8f))
                }
            }
        )
    }

    // Modal Glass Bottom Sheet
    if (showSheet) {
        GlassBottomSheet(
            onDismissRequest = { showSheet = false },
            sheetState = sheetState,
            spec = currentSpec
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Glassora Modal Sheet",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Seamless gesture-dismissible modal sheet rendered with high-performance glassmorphic background layer.",
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.80f),
                    lineHeight = 20.sp
                )

                GlassButton(
                    onClick = {
                        scope.launch { sheetState.hide() }.invokeOnCompletion {
                            showSheet = false
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    spec = currentSpec
                ) {
                    Text("Done", color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 15.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color.White.copy(alpha = 0.90f),
        modifier = Modifier.padding(start = 4.dp, top = 6.dp)
    )
}
