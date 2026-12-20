---
title: Theme & Typography
tags:
  - ui
  - theme
  - typography
  - fonts
updated: 2026-12-19
---

# Theme & Typography

← Back to [[UI Overview]] | [[00 - Home (MOC)]]

The visual styling system is located in `app/src/main/java/io/deznic/expensetracker/ui/theme/` across three files: `Type.kt`, `Theme.kt`, and `Color.kt`.

---

## Variable Fonts (`Type.kt`)

**File:** `app/src/main/java/io/deznic/expensetracker/ui/theme/Type.kt`

ExpenseTracker bundles **Cascadia Mono Variable Font** directly in `app/src/main/res/font/` (replacing an earlier commented-out Google Fonts runtime provider approach):
- `cascadia_mono_variablefont_wght.ttf` → `R.font.cascadia_mono_variablefont_wght`
- `cascadia_mono_italic_variablefont_wght.ttf` → `R.font.cascadia_mono_italic_variablefont_wght`

Two `@OptIn(ExperimentalTextApi::class)` helper singletons wrap `FontVariation.weight(...)`:

### `CascadiaMono` & `CascadiaMonoItalic`

| Member | Description |
|---|---|
| `fontRes` | Raw `R.font.*` resource ID |
| `Family` | Prebuilt `FontFamily` at variable weight `400` (Regular) |
| `weight(targetWeight: Int): FontFamily` | Dynamically constructs a `FontFamily` at any variable font weight (e.g., `CascadiaMono.weight(350)` used in `TagComp` and `ExpenseCardComp`) |

> [!tip] Performance Consideration
> Calling `CascadiaMono.weight(350)` directly inside a composable creates a new `Font`/`FontFamily` instance on every recomposition. Caching commonly used weights as `val` constants (e.g., `val Light350 = weight(350)`) avoids unnecessary allocations.

---

## Custom Text Helpers: `ETTypography` (`Theme.kt`)

**File:** `app/src/main/java/io/deznic/expensetracker/ui/theme/Theme.kt` (lines 21–93)

Instead of consuming `MaterialTheme.typography`, the UI currently uses the custom `ETTypography` object, which wraps `Text(...)` with `CascadiaMono.Family`:

| Helper | Font Size | Font Family | Default Color | Default Align |
|---|---|---|---|---|
| `ETTypography.Header(text, bold, color, textAlign, mod)` | `20.sp` | `CascadiaMono.Family` | `Color.Black` | `TextAlign.Left` |
| `ETTypography.Title(text, bold, color, textAlign, mod)` | `16.sp` | `CascadiaMono.Family` | `Color.Black` | `TextAlign.Left` |
| `ETTypography.Body(text, bold, color, textAlign, mod)` | `12.sp` | `CascadiaMono.Family` | `Color.Black` | `TextAlign.Left` |

All three delegate to private `_text(...)` and accept:
- `bold: Boolean = false` (`FontWeight.Bold` vs `FontWeight.Normal`)
- `color: Color = Color.Black`
- `textAlign: TextAlign = TextAlign.Left`
- `mod: Modifier = Modifier`

---

## Material 3 Theme & Colors (`Theme.kt` & `Color.kt`)

### Color Schemes (`Color.kt` + `Theme.kt`)
`Color.kt` currently holds Android Studio's default template palette:
- **Dark Scheme:** `Purple80` (`#D0BCFF`), `PurpleGrey80` (`#CCC2DC`), `Pink80` (`#EFB8C8`)
- **Light Scheme:** `Purple40` (`#6650A4`), `PurpleGrey40` (`#625B71`), `Pink40` (`#7D5260`)

### `ExpenseTrackerTheme`
```kotlin
@Composable
fun ExpenseTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
)
```
- Supports **Android 12+ Material You Dynamic Color** (`dynamicDarkColorScheme` / `dynamicLightColorScheme`).
- Passes `Typography` (from `Type.kt`, currently default Material `bodyLarge = 16.sp`) into `MaterialTheme`.

> [!warning] Theme Not Yet Wired in `MainActivity`
> `ExpenseTrackerTheme` is defined in `Theme.kt` but is **not currently invoked** in `MainActivity.kt`. Wrapping `Scaffold` in `ExpenseTrackerTheme { ... }` will enable consistent Material 3 theming, dark mode, and dynamic colors. Note that `ETTypography` currently hardcodes `color = Color.Black`, which will need to switch to `MaterialTheme.colorScheme.onSurface` (or `Color.Unspecified`) for dark mode readability.
