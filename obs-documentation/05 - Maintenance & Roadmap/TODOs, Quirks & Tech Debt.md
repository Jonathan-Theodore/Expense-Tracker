---
title: TODOs, Quirks & Tech Debt
tags:
  - roadmap
  - todos
  - bugs
  - tech-debt
updated: 2026-12-21
---

# TODOs, Quirks & Tech Debt

← Back to [[00 - Home (MOC)]]

This page aggregates bugs, configuration mismatches, inline `TODO`s, and prototype placeholders identified across the codebase.

---

## Bugs & Data Quirks

- [ ] **Fix positional constructor bug in `dummyETExpenseList`** (`data/sample/SampleExpenseData.kt`): `"00-00-0000"` is passed as the 2nd positional argument (`vendor`) instead of `date` (3rd parameter). Use named arguments (`date = "00-00-0000", vendor = "..."`).
- [ ] **Sanitize sample numeric totals** (`data/sample/SampleExpenseData.kt`): Several sample amounts contain letters (`"1w3123"`, `"020e31"`, `"faw13"`).
- [ ] **Convert `ETags` to a `data class`** (`data/model/Tag.kt`): Currently a plain `class`, so two `ETags` instances with identical lists are not equal (`!=`), which hurts Compose recomposition skipping and testing.

---

## Configuration & Architecture Debt

- [ ] **Align `applicationId`, `namespace`, and Kotlin package**:
  - `applicationId` = `com.example.expensetracker` (`app/build.gradle.kts:13`)
  - `namespace` = `com.deznic.expensetracker` (`app/build.gradle.kts:7`)
  - Source package = `io.deznic.expensetracker`
  - Also update `ExampleInstrumentedTest.kt:22` once `applicationId` changes.
- [ ] **Apply `ExpenseTrackerTheme` in `MainActivity.kt`**: Currently `Scaffold` is rendered without wrapping in `ExpenseTrackerTheme { ... }`.
- [x] **Decouple Compose UI from `ETViewModel`**: `appEntries()` was extracted from `ETViewModel` into `navigation/AppNavigation.kt`.
- [x] **Clean up unused imports and noisy/commented-out code**: Removed unused imports, commented debug logs, and commented previews across the Kotlin source files and added structured KDoc.
- [ ] **Remove or use `ETSelectedExpense`**: `_selectedExpense` / `ETSelectedExpense` in `ui/viewmodel/ETViewModel.kt` is unused since `ExpenseDetailPage` passes the expense ID and looks up the item from `ETExpenseList`.
- [ ] **Remove remaining unused stubs & compiler warnings**:
  - `fun tes() {}` in `ui/screens/dashboard/DashboardScreen.kt`
  - `private fun _textField(...)` in `ui/theme/Type.kt`
  - Redundant `else` branch in exhaustive `when (key)` in `navigation/AppNavigation.kt`
- [ ] **Cache `CascadiaMono.weight(...)` instances** (`ui/theme/Font.kt`): Avoid rebuilding `FontFamily` objects on every recomposition.

---

## Feature & UI Roadmap (Placeholders to Replace)

### Tags & Categorization
- [ ] Update `TagComp` (or add a `TagRowComp`) to accept `ETags` and render all tags from `ETag` instead of single placeholder strings (`ui/screens/expenses/ExpenseCardComp.kt`, `ui/screens/expensedetail/ExpenseDetailScreen.kt`, `ui/screens/expensedetail/ExpenseItemComp.kt`). See [[Tag System]].

### Data Types & Persistence
- [ ] Migrate `total: String` to a numeric currency type (`Long` / `BigDecimal`) with a formatting utility (e.g., `Rp 10.000`).
- [ ] Migrate `date` and `time` strings to `java.time.LocalDate` / `LocalTime` (or timestamps).
- [ ] Implement business logic in `domain/ExpensesManager.kt` (or introduce a Repository + Room/DataStore layer) for persistent CRUD, date filtering, and monthly/category aggregation.

### UI Polish & Missing Screens
- [ ] **Dashboard (`ui/screens/dashboard/DashboardScreen.kt`)**:
  - Replace `TopBarComp("temp")` with `"Dashboard"`.
  - Wire `DashboardExpenseComp` and `DashboardChartComp` to real aggregated data from `ETExpenseList`.
  - Replace red/blue placeholder buttons with styled icons/labels and wire the right button (e.g., Add Expense flow).
- [ ] **Date Selector (`ui/components/DateSelectorComp.kt`)**:
  - Replace red/blue `Box`es with interactive previous/next month buttons and bind selected month state in `ETViewModel`.
- [ ] **Expenses List (`ui/screens/expenses/ExpensesScreen.kt`)**:
  - Remove prototype `Color.Yellow` background and apply theme surface colors.
- [ ] **Expense Detail (`ui/screens/expensedetail/ExpenseDetailScreen.kt`)**:
  - Replace `pie_chart_2_fill` receipt button icon and implement receipt viewing/attachment.
  - Replace the three bottom `80.dp` red `Box`es with real actions (e.g., Edit, Delete, Back).
  - Support editing item totals and tags in addition to item names (`ExpenseItemComp`).
- [ ] **Add / Edit Expense Screen**: Not yet implemented (notice `windowSoftInputMode="adjustResize"` is already configured in `AndroidManifest.xml` in preparation).
- [ ] **Testing**: Add unit tests for `ETViewModel` navigation/state and Compose UI tests beyond template `ExampleUnitTest` / `ExampleInstrumentedTest`.
