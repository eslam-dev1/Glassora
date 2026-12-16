package com.eslarioo.glassora.sample

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.eslarioo.glassora.components.GlassBottomBar
import com.eslarioo.glassora.components.GlassBottomBarItem
import com.eslarioo.glassora.components.GlassBottomBarMode
import com.eslarioo.glassora.core.GlassoraTheme

enum class SampleTab {
    PLAYGROUND,
    GALLERY
}

@Composable
fun GlassoraSampleApp(
    viewModel: SampleViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var currentTab by remember { mutableStateOf(SampleTab.PLAYGROUND) }

    val systemDark = isSystemInDarkTheme()
    val isDark = when (state.themeMode) {
        ThemeMode.SYSTEM -> systemDark
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val colorScheme = if (isDark) {
        darkColorScheme(
            primary = Color(0xFF67E8F9),
            secondary = Color(0xFFA78BFA),
            background = Color.Transparent,
            surface = Color.Transparent,
            onSurface = Color.White
        )
    } else {
        lightColorScheme(
            primary = Color(0xFF0284C7),
            secondary = Color(0xFF7C3AED),
            background = Color.Transparent,
            surface = Color.Transparent,
            onSurface = Color.White
        )
    }

    val currentSpec = viewModel.resolveCurrentSpec(state)

    MaterialTheme(colorScheme = colorScheme) {
        GlassoraTheme(spec = currentSpec) {
            GlassBackdropSurface(backdropIndex = state.backgroundIndex) {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.Transparent,
                    bottomBar = {
                        GlassBottomBar(
                            mode = GlassBottomBarMode.FloatingPill,
                            spec = currentSpec
                        ) {
                            GlassBottomBarItem(
                                selected = currentTab == SampleTab.PLAYGROUND,
                                onClick = { currentTab = SampleTab.PLAYGROUND },
                                icon = {
                                    Icon(Icons.Default.Tune, contentDescription = "Playground")
                                },
                                label = "Playground",
                                activeColor = MaterialTheme.colorScheme.primary
                            )
                            GlassBottomBarItem(
                                selected = currentTab == SampleTab.GALLERY,
                                onClick = { currentTab = SampleTab.GALLERY },
                                icon = {
                                    Icon(Icons.Default.Widgets, contentDescription = "Gallery")
                                },
                                label = "Gallery",
                                activeColor = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .statusBarsPadding()
                    ) {
                        when (currentTab) {
                            SampleTab.PLAYGROUND -> PlaygroundScreen(
                                state = state,
                                viewModel = viewModel
                            )
                            SampleTab.GALLERY -> GalleryScreen(
                                currentSpec = currentSpec
                            )
                        }
                    }
                }
            }
        }
    }
}
