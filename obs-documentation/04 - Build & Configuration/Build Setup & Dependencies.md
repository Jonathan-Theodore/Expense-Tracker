---
title: Build Setup & Dependencies
tags:
  - build
  - gradle
  - dependencies
  - configuration
updated: 2026-12-19
---

# Build Setup & Dependencies

← Back to [[00 - Home (MOC)]] | Related: [[Architecture Overview]], [[TODOs, Quirks & Tech Debt]]

## Gradle & Toolchain Configuration

**Files:** `build.gradle.kts`, `app/build.gradle.kts`, `settings.gradle.kts`, `gradle/libs.versions.toml`

| Setting | Value | Notes |
|---|---|---|
| Project Name | `ExpenseTracker` | Single module (`:app`) |
| Android Gradle Plugin (AGP) | `9.3.2` | Defined in `libs.versions.toml` |
| Kotlin / Compose Plugin | `2.2.10` | `org.jetbrains.kotlin.plugin.compose` |
| Java Compatibility | `JavaVersion.VERSION_11` | `sourceCompatibility` & `targetCompatibility` |
| `compileSdk` | `37` | `version = release(37)` |
| `minSdk` | `35` | Android 15+ |
| `targetSdk` | `37` | |
| `namespace` | `com.deznic.expensetracker` | Generates `com.deznic.expensetracker.R` |
| `applicationId` | `com.example.expensetracker` | App package ID on device |
| `versionCode` / `versionName` | `1` / `"1.0"` | |
| Release R8 Optimization | `enable = false` | Custom rules stub in `app/src/main/keepRules/rules.keep` |
| Toolchain Resolver | `foojay-resolver-convention:1.0.0` | Configured in `settings.gradle.kts` |

---

## Dependencies (`gradle/libs.versions.toml`)

### Runtime & UI Libraries

| Dependency | Version / BOM | Purpose |
|---|---|---|
| `androidx.compose:compose-bom` | `2026.02.01` | Aligns Jetpack Compose UI, Material 3, Graphics, Tooling, and Icons |
| `androidx.compose.material3:material3` | *(BOM)* | Material 3 components (`Scaffold`, `Card`, `Button`, `Text`, `Icon`) |
| `androidx.compose.material:material-icons-extended` | *(BOM)* | Extended Material icon set |
| `androidx.compose.ui:ui` / `ui-graphics` / `ui-tooling-preview` | *(BOM)* | Core Compose runtime & previews |
| `androidx.activity:activity-compose` | `1.8.0` | `ComponentActivity.setContent`, `enableEdgeToEdge`, `by viewModels()` |
| `androidx.core:core-ktx` | `1.10.1` | Android KTX extensions |
| `androidx.lifecycle:lifecycle-runtime-ktx` | `2.6.1` | Lifecycle & `collectAsStateWithLifecycle()` |
| `androidx.navigation3:navigation3-runtime` | `1.1.7` | Navigation 3 `NavKey`, `NavEntry` |
| `androidx.navigation3:navigation3-ui` | `1.1.7` | Navigation 3 `NavDisplay` |
| `androidx.compose.ui:ui-text-google-fonts` | `1.12.0` | Google Fonts provider *(currently commented out in `Type.kt` in favor of bundled TTFs)* |

### Testing & Debug Dependencies
- **Unit tests:** `junit:4.13.2` (`ExampleUnitTest.kt`)
- **Instrumented tests:** `androidx.test.ext:junit:1.1.5`, `espresso-core:3.5.1`, `ui-test-junit4` (`ExampleInstrumentedTest.kt`)
- **Debug tooling:** `ui-tooling`, `ui-test-manifest`

---

## Android Manifest

**File:** `app/src/main/AndroidManifest.xml`

- **Launcher Activity:** `io.deznic.expensetracker.MainActivity` (`android:exported="true"`)
- **Theme:** `@style/Theme.ExpenseTracker` (inherits `android:Theme.Material.Light.NoActionBar`)
- **Soft Input Mode:** `android:windowSoftInputMode="adjustResize"` — prepares the layout to resize cleanly when on-screen keyboards appear (for upcoming expense input forms).
- **Backup & RTL:** `allowBackup="true"`, `supportsRtl="true"`, using `@xml/backup_rules` and `@xml/data_extraction_rules`.
- **Permissions:** None requested yet.

---

## Resources & Assets

| Resource Type | Path | Purpose |
|---|---|---|
| Vector Drawable | `res/drawable/pie_chart_2_fill.xml` | Pie chart icon (used in `DashboardChartComp` and temporarily as receipt button icon in `ExpenseDetailScreen`) |
| Raw Source SVG | `raw-assets/pie-chart-2-fill.svg` | Source SVG asset outside `app/` |
| Variable Fonts | `res/font/cascadia_mono_variablefont_wght.ttf`, `cascadia_mono_italic_variablefont_wght.ttf` | Primary monospace typography (see [[Theme & Typography]]) |
| Font Certs | `res/values/font_certs.xml` | Google Play Services font certificates (leftover from downloadable fonts setup) |
| Strings / Colors / Themes | `res/values/strings.xml`, `colors.xml`, `themes.xml` | App name `"ExpenseTracker"` and base XML styles |
| Launcher Icons | `res/mipmap-*/ic_launcher*.webp` & `ic_launcher*.xml` | Adaptive launcher icons |
