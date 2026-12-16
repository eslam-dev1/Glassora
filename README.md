# Glassora
- Repository: https://github.com/eslam-dev1/Glassora
- Release `v1.0.0`: https://github.com/eslam-dev1/Glassora/releases/tag/v1.0.0
- Clone: `git clone https://github.com/eslam-dev1/Glassora.git`

> Production-ready, high-performance glassmorphism UI library and showcase sample app for Android, built with Kotlin, Jetpack Compose, and Material 3.
[![CI](https://github.com/eslam-dev1/Glassora/actions/workflows/ci.yml/badge.svg)](https://github.com/eslam-dev1/Glassora/actions/workflows/ci.yml)
[![CI](https://github.com/eslarioo/glassora/actions/workflows/ci.yml/badge.svg)](https://github.com/eslarioo/glassora/actions/workflows/ci.yml)
[![License](https://img.shields.io/badge/License-Apache_2.0-blue.svg)](LICENSE)
[![Maven Central](https://img.shields.io/badge/JitPack-v1.0.0-green.svg)](https://jitpack.io/#eslarioo/glassora)

Glassora delivers physically accurate optical glassmorphism for Jetpack Compose: hardware-accelerated blur on Android 12+ (API 31+), directional specular sheen reflections, beveled perimeter strokes, and graceful high-contrast fallbacks for older OS versions with zero allocations in draw loops.

---

## Architecture

```mermaid
graph TD
    App[":sample / :app"] --> Components[":glassora-components"]
    Components --> Core[":glassora-core"]
    Core --> Compose[Jetpack Compose Runtime & UI Graphics]

    subgraph ":glassora-core"
        Spec[GlassSpec & Presets]
        State[GlassSurfaceState]
        Modifier[Modifier.glassoraSurface]
        Haptics[GlassHapticFeedback]
    end

    subgraph ":glassora-components"
        Cards[GlassCard & GlassElevatedPanel]
        Buttons[GlassButton & GlassIconButton]
        Nav[GlassBottomBar]
        Inputs[GlassTextField & GlassChip]
        Modals[GlassDialog & GlassBottomSheet]
    end
```

---

## Quickstart

Add JitPack repository in your `settings.gradle.kts`:
```kotlin
dependencyResolutionManagement {
    repositories {
        maven { url = java.net.URI("https://jitpack.io") }
    }
}
```

Add dependencies to your module's `build.gradle.kts`:
```kotlin
dependencies {
    implementation("com.github.eslarioo.glassora:glassora-core:1.0.0")
    implementation("com.github.eslarioo.glassora:glassora-components:1.0.0")
}
```

Apply glassmorphic styling in 5 lines:
```kotlin
Box(
    modifier = Modifier
        .size(260.dp, 160.dp)
        .glassoraSurface(GlassPresets.FrostedGlass)
        .padding(16.dp)
) {
    Text("Glassora Surface", color = Color.White)
}
```

---

## Component Suite

| Component | Description | Touch Target |
| :--- | :--- | :--- |
| `Modifier.glassoraSurface` | Core modifier with blur, specular angle gradient, beveled border, and noise | Adaptive |
| `GlassCard` | Standard and clickable frosted glass container with spring press scale | Yes (48dp+) |
| `GlassElevatedPanel` | Deep layered panel with ambient shadow projection and rim highlight | Adaptive |
| `GlassButton` | Translucent frosted button with tactile haptics and press animation | Min 48dp |
| `GlassIconButton` | Circular/rounded glass icon button with ripple and accessibility semantics | Min 48dp |
| `GlassBottomBar` | Floating pill capsule and docked modes with animated tab indicator | Navigation bar aware |
| `GlassTextField` | Input field with focus illumination and custom leading/trailing icons | Min 52dp |
| `GlassChip` | Filter and action chips with illuminated selected state | Min 48dp |
| `GlassDialog` | Alert and action dialog with high-density frosted blur over backdrop | Modal |
| `GlassBottomSheet` | Modal sheet with frosted panel, drag handle, and swipe-to-dismiss | Gesture aware |

---

## Presets

- **`GlassPresets.SubtleGlass`**: Lightweight glass pane for chips, FABs, and subtle dividers (`blur = 12.dp`, `tintAlpha = 0.08f`).
- **`GlassPresets.FrostedGlass`**: Standard frosted pane with balanced refraction and crisp specular reflection (`blur = 24.dp`, `tintAlpha = 0.20f`).
- **`GlassPresets.VibrantGlass`**: High-vibrancy crystalline glass pane with iridescent borders for hero items (`blur = 32.dp`, `tintAlpha = 0.26f`).
- **`GlassPresets.DarkObsidianGlass`**: Deep smoky obsidian glass tuned for dark themes (`blur = 28.dp`, `tintAlpha = 0.65f`).

---## Preview

UI screenshots and Playground captures for **Glassora** will be added in an upcoming release update. In the meantime, you can inspect the live Compose implementation in the `:app` showcase module or see the glass aesthetic in action via **GlassCalc** (`com.eslarioo.glasscalc`).


## Screenshots & Gallery

| Playground Studio | Component Showcase | Dark Obsidian |
| :---: | :---: | :---: |
| *(Interactive sliders & live code export)* | *(Cards, buttons, chips & dialogs)* | *(Smoky dark mode finish)* |

---

## Releases & Changelog

See [GitHub Releases](https://github.com/eslarioo/glassora/releases) for release notes, changelogs, and published artifacts.
