# trial3lib

trial3lib is an Android Jetpack Compose library for square-edged interfaces. Thin lines separate panels that would otherwise use shadows. It provides 12 palettes, each with a light and dark variant. The Zero palette goes all the way to pure white or pure black.

The library builds on Compose UI, Foundation and Animation without a Material or Material 3 dependency.

## Quick start

Copy the [`trial3lib/`](trial3lib/) module into the root of your Android Compose project. The module supports Android 10 (API 29) and up. This repository builds with JDK 17, Android SDK 35, Gradle 8.13, AGP 8.9.1 and Kotlin 2.0.21. If you embed the module in an existing build, make the Android library, Kotlin Android and Kotlin Compose plugins available at the root and keep plugin versions consistent across modules.

In your root `settings.gradle.kts`:

```kotlin
include(":trial3lib")
```

In your app’s `build.gradle.kts`:

```kotlin
dependencies {
    implementation(project(":trial3lib"))
}
```

In an activity that already uses Compose:

```kotlin
import androidx.activity.compose.setContent
import dev.trial3lib.ui.Trial3Theme
import dev.trial3lib.ui.component.Trial3Block
import dev.trial3lib.ui.component.Trial3Button
import dev.trial3lib.ui.component.Trial3Scaffold
import dev.trial3lib.ui.component.Trial3Text
import dev.trial3lib.ui.component.Trial3TopBar
import dev.trial3lib.ui.token.trial3PaletteSpec

// Inside the activity's onCreate:
setContent {
    Trial3Theme(palette = trial3PaletteSpec("ink").dark) {
        Trial3Scaffold(topBar = { Trial3TopBar(title = "Today") }) {
            Trial3Block {
                Trial3Text("Ready for a review?")
                Trial3Button(label = "Continue", onClick = { /* Start a review */ })
            }
        }
    }
}
```

Use `.light` for the light version of the same palette. For more components in context, see [`Gallery.kt`](trial3lib/src/main/kotlin/dev/trial3lib/ui/Gallery.kt).

## Theme tokens

Use `Trial3` inside `Trial3Theme` to read the current theme:

| Token | Use it for |
| --- | --- |
| `Trial3.colors.background`, `panel` | Page and panel backgrounds. A panel mixes 7% of the ink colour into the background. |
| `Trial3.colors.ink`, `muted` | Primary and secondary text. The palette tests check at least 3:1 for muted text on the background. |
| `Trial3.colors.line` | Dividers and borders. |
| `Trial3.colors.accent`, `onAccent` | The accent and foreground content drawn over it. |
| `Trial3.colors.danger` | Destructive actions, with a hue guard to keep warnings distinct from the accent. |
| `Trial3.typography` | 15 text styles with line heights. |
| `Trial3.palette`, `Trial3.motionEnabled` | The active palette variant and whether motion is enabled. |
| `Space`, `Stroke`, `Alpha`, `Motion`, `Trial3Shape.square` | Shared spacing, strokes, opacity, motion and square corners. For example, `Space.sm` is 8 dp. |

## Palette names

The light and dark colours are defined separately. The [palette tests](trial3lib/src/test/kotlin/dev/trial3lib/ui/PaletteContrastTest.kt) cover both variants.

Palette names are English by default. To localize the names, provide a lookup via `LocalTrial3PaletteNamer`:

```kotlin
import androidx.compose.runtime.CompositionLocalProvider
import dev.trial3lib.ui.token.LocalTrial3PaletteNamer

// Inside a composable, with translations: Map<String, String>:
CompositionLocalProvider(
    LocalTrial3PaletteNamer provides { id -> translations[id] },
) {
    // Place the palette picker here.
}
```

A missing translation falls back to the palette’s English name.

## Moving an existing screen from Material

The `dev.trial3lib.ui.compat` package offers familiar names such as `Text`, `Card` and `Scaffold` while drawing trial3lib components. Start with one screen and check its call sites as you change the imports. For new UI, use the `Trial3*` components directly.

## Development

For the source map and quick checks, see [the project guide](AGENTS.md).

Run the source checks without the Android SDK:

```sh
python3 tools/check-design.py
python3 tools/check-tests.py
python3 tools/dump-api.py --check
```

With JDK 17, Gradle 8.13 and Android SDK 35 installed, run the same tests and build as [CI](.github/workflows/build.yml):

```sh
gradle :trial3lib:testReleaseUnitTest --no-daemon
gradle :trial3lib:assembleRelease --no-daemon
```

The AAR is written to `trial3lib/build/outputs/aar/trial3lib-release.aar`. If you change the public API, regenerate the [API snapshot](trial3lib/api/trial3lib.api) with `python3 tools/dump-api.py` and review the diff.

[MIT License](LICENSE)
