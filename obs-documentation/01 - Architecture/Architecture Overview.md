---
title: Architecture Overview
tags:
  - architecture
  - mvvm
  - compose
  - mainactivity
updated: 2026-12-21
---

# Architecture Overview

← Back to [[00 - Home (MOC)]]

## Architectural Pattern

ExpenseTracker follows a **Single-Activity MVVM (Model–View–ViewModel)** architecture built on **Jetpack Compose** with **Unidirectional Data Flow (UDF)**:

- **Single Activity Host:** `MainActivity` owns the Compose root and hosts `NavDisplay` inside a Material 3 `Scaffold`.
- **Decoupled Navigation Mapping:** `navigation/AppNavigation.kt` resolves `ETAppPages` keys to Composable screens via `appEntries(key, viewModel)`, keeping `ETViewModel` free of Composable screen references.
- **State Hoisting:** Screen composables (`DashboardScreen`, `ExpenseScreen`, `ExpenseDetailScreen`) do **not** receive `ETViewModel` directly. `appEntries()` collects `ETExpenseList` lifecycle-safely and passes plain data plus event callbacks.
- **Type-Safe Navigation:** Navigation uses **Jetpack Navigation 3** (`NavDisplay` + `NavKey` sealed interface `ETAppPages`) with ID-based detail lookup (`ExpenseDetailPage(val expenseItem: String)`).

---

## Package Structure

All Kotlin source files live under `app/src/main/java/io/deznic/expensetracker/`:

```text
io.deznic.expensetracker/
├── MainActivity.kt                        # Single Activity, edge-to-edge, NavDisplay host
├── data/
│   ├── model/
│   │   ├── Expense.kt                     # ETExpense & ETExpenseItem models
│   │   └── Tag.kt                         # ETag enum & ETags wrapper
│   └── sample/
│       └── SampleExpenseData.kt           # In-memory sample fixtures
├── domain/
│   └── ExpensesManager.kt                 # Placeholder singleton for business logic
├── navigation/
│   ├── ETAppPages.kt                      # Navigation 3 NavKey destinations
│   └── AppNavigation.kt                   # appEntries() route-to-screen mapping
└── ui/
    ├── components/                        # Shared components across screens
    │   ├── DateSelectorComp.kt
    │   ├── TagComp.kt
    │   └── TopBarComp.kt
    ├── screens/                           # Feature-grouped screens & local components
    │   ├── dashboard/
    │   │   ├── DashboardComponents.kt
    │   │   └── DashboardScreen.kt
    │   ├── expensedetail/
    │   │   ├── ExpenseDetailScreen.kt
    │   │   └── ExpenseItemComp.kt
    │   └── expenses/
    │       ├── ExpenseCardComp.kt
    │       └── ExpensesScreen.kt
    ├── theme/
    │   ├── Color.kt
    │   ├── Font.kt
    │   ├── Theme.kt
    │   └── Type.kt
    └── viewmodel/
        └── ETViewModel.kt                 # Back stack, expense StateFlows, item updates
```

> [!warning] Package vs. Namespace / Application ID Mismatch
> While Kotlin sources use package `io.deznic.expensetracker`, `app/build.gradle.kts` sets:
> - `namespace = "com.deznic.expensetracker"` (so generated `R` is imported as `com.deznic.expensetracker.R`)
> - `applicationId = "com.example.expensetracker"`
>
> See [[TODOs, Quirks & Tech Debt]] for details.

---

## Entry Point: `MainActivity`

**File:** `app/src/main/java/io/deznic/expensetracker/MainActivity.kt`

`MainActivity` extends `ComponentActivity` and performs three main tasks inside `onCreate`:

1. **ViewModel Initialization:** Instantiates `ETViewModel` via `by viewModels()` (scoped to the Activity lifecycle).
2. **Edge-to-Edge Display & Focus Management:** Calls `enableEdgeToEdge()`, reads `currentPageKey = viewModel.backStack.last()`, and clears focus in `LaunchedEffect(currentPageKey)` whenever the active destination changes (preventing lingering focus from swallowing the first tap on the new screen).
3. **Navigation Host:** Renders `NavDisplay` inside Material 3 `Scaffold`, delegating route resolution to `appEntries(key, viewModel)`.

```kotlin
Scaffold() { paddingValues ->
    NavDisplay(
        backStack = viewModel.backStack,
        modifier = Modifier.padding(paddingValues),
        entryProvider = { key ->
            appEntries(key, viewModel)
        }
    )
}
```

> [!note] Missing Theme Wrapper
> `MainActivity` currently does **not** wrap `Scaffold` inside `ExpenseTrackerTheme { ... }`. Material 3 defaults are used until `ExpenseTrackerTheme` is applied. See [[Theme & Typography]].

---

## Data Flow Diagram

```mermaid
sequenceDiagram
    actor User
    participant UI as Compose Screen
    participant Nav as AppNavigation (appEntries)
    participant MA as MainActivity (NavDisplay)
    participant VM as ETViewModel
    participant Data as SampleExpenseData

    VM->>Data: init { loadExpenses() }
    Data-->>VM: dummyETExpenseList
    MA->>Nav: appEntries(currentKey, viewModel)
    Nav->>VM: collectAsStateWithLifecycle(ETExpenseList)
    VM-->>Nav: List<ETExpense>
    Nav-->>UI: Render Screen + Callbacks

    User->>UI: Tap Expense Card
    UI->>VM: navigateToExpenseDetail(expenseItem)
    VM->>VM: backStack.add(ExpenseDetailPage(expenseItem.id))
    MA->>MA: LaunchedEffect(currentPageKey) -> clearFocus()
    MA->>Nav: appEntries(ExpenseDetailPage, viewModel)
    Nav->>Nav: expenseList.find { it.id == key.expenseItem }
    Nav-->>UI: Render ExpenseDetailScreen(currentExpense, onUpdate)

    User->>UI: Edit line item name (TextField)
    UI->>VM: updateExpenseDetail(dataId, itemId, updatedName)
    VM->>VM: _expenseList.update { ... }
```

---

## Related Notes
- [[Navigation & Routing]]
- [[State Management & ViewModel]]
- [[UI Overview]]
- [[Build Setup & Dependencies]]
