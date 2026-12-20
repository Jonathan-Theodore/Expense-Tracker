---
title: TODOs, Quirks & Tech Debt
tags:
  - roadmap
  - todos
  - bugs
  - tech-debt
updated: 2026-12-19
---

# TODOs, Quirks & Tech Debt

← Back to [[00 - Home (MOC)]]

This page aggregates bugs, configuration mismatches, inline `TODO`s, and prototype placeholders identified across the codebase.

---

## Bugs & Data Quirks

- [ ] **Fix positional constructor bug in `dummyETExpenseList`** (`ETDataType.kt:48-81`): `"00-00-0000"` is passed as the 2nd positional argument (`vendor`) instead of `date` (3rd parameter). Use named arguments (`date = "00-00-0000", vendor = "..."`).
- [ ] **Sanitize dummy numeric totals** (`ETDataType.kt:63, 67, 78`): Several dummy amounts contain letters (`"1w3123"`, `"020e31"`, `"faw13"`).
- [ ] **Convert `ETags` to a `data class`** (`ETDataType.kt:26`): Currently a plain `class`, so two `ETags` instances with identical lists are not equal (`!=`), which hurts Compose recomposition skipping and testing.

---

## Configuration & Architecture Debt

- [ ] **Align `applicationId`, `namespace`, and Kotlin package**:
  - `applicationId` = `com.example.expensetracker` (`app/build.gradle.kts:13`)
  - `namespace` = `com.deznic.expensetracker` (`app/build.gradle.kts:7`)
  - Source package = `io.deznic.expensetracker`
  - Also update `ExampleInstrumentedTest.kt:22` once `applicationId` changes.
- [ ] **Apply `ExpenseTrackerTheme` in `MainActivity.kt`**: Currently `Scaffold` is rendered without wrapping in `ExpenseTrackerTheme { ... }`.
- [ ] **Decouple Compose UI from `ETViewModel`**: `ETViewModel.appEntries()` imports and builds Composable screens directly inside the `viewmodel` package. Move route-to-screen mapping into `ui/navigation/`.
- [ ] **Remove or use `ETSelectedExpense`**: `_selectedExpense` / `ETSelectedExpense` in `ETViewModel.kt:88-90` is unused since `ExpenseDetailPage` carries `ETExpense` directly.
- [ ] **Clean up dead code & unused imports**:
  - `fun tes() {}` in `DashboardScreen.kt:35`
  - Accidental `import android.nfc.Tag` in `ExpenseItemComp.kt:3`
  - Unused imports across `ETViewModel.kt`, `ExpensesScreen.kt`, `ExpenseDetailScreen.kt`, `ExpenseCardComp.kt`, `ExpenseItemComp.kt`
  - Redundant `else` branch in exhaustive `when (key)` in `ETViewModel.kt:73-79`
  - Commented-out `@Preview` composables in `MainActivity.kt`, `DashboardScreen.kt`, `ExpensesScreen.kt`, `ExpenseDetailScreen.kt`, and `ExpenseCardComp.kt`.
- [ ] **Cache `CascadiaMono.weight(...)` instances** (`Type.kt:32, 51`): Avoid rebuilding `FontFamily` objects on every recomposition.

---

## Feature & UI Roadmap (Placeholders to Replace)

### Tags & Categorization
- [ ] Update `TagComp` (or add a `TagRowComp`) to accept `ETags` and render all tags from `ETag` instead of single placeholder strings (`ExpenseCardComp.kt:69`, `ExpenseDetailScreen.kt:67`, `ExpenseItemComp.kt:49`). See [[Tag System]].

### Data Types & Persistence
- [ ] Migrate `total: String` to a numeric currency type (`Long` / `BigDecimal`) with a formatting utility (e.g., `Rp 10.000`).
- [ ] Migrate `date` and `time` strings to `java.time.LocalDate` / `LocalTime` (or timestamps).
- [ ] Implement business logic in `ExpensesManager.kt` (or introduce a Repository + Room/DataStore layer) for persistent CRUD, date filtering, and monthly/category aggregation.

### UI Polish & Missing Screens
- [ ] **Dashboard (`DashboardScreen.kt`)**:
  - Replace `TopBarComp("temp")` with `"Dashboard"`.
  - Wire `DashboardExpenseComp` and `DashboardChartComp` to real aggregated data from `ETExpenseList`.
  - Replace red/blue placeholder buttons with styled icons/labels and wire the right button (e.g., Add Expense flow).
- [ ] **Date Selector (`DateSelectorComp.kt`)**:
  - Replace red/blue `Box`es with interactive previous/next month buttons and bind selected month state in `ETViewModel`.
- [ ] **Expenses List (`ExpensesScreen.kt`)**:
  - Remove prototype `Color.Yellow` background and apply theme surface colors.
- [ ] **Expense Detail (`ExpenseDetailScreen.kt`)**:
  - Replace `pie_chart_2_fill` receipt button icon and implement receipt viewing/attachment.
  - Replace the three bottom `80.dp` red `Box`es with real actions (e.g., Edit, Delete, Back).
- [ ] **Add / Edit Expense Screen**: Not yet implemented (notice `windowSoftInputMode="adjustResize"` is already configured in `AndroidManifest.xml` in preparation).
- [ ] **Testing**: Add unit tests for `ETViewModel` navigation/state and Compose UI tests beyond template `ExampleUnitTest` / `ExampleInstrumentedTest`.
