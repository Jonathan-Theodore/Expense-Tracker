---
title: Architecture Overview
tags:
  - architecture
  - mvvm
  - compose
  - mainactivity
updated: 2026-12-19
---

# Architecture Overview

← Back to [[00 - Home (MOC)]]

## Architectural Pattern

ExpenseTracker follows a **Single-Activity MVVM (Model–View–ViewModel)** architecture built on **Jetpack Compose** with **Unidirectional Data Flow (UDF)**:

- **Single Activity Host:** `MainActivity` owns the Compose root and delegates all state and navigation entries to `ETViewModel`.
- **State Hoisting:** Screen composables (`DashboardScreen`, `ExpenseScreen`, `ExpenseDetailScreen`) do **not** receive `ETViewModel` directly. Instead, `ETViewModel.appEntries()` injects plain state (`List<ETExpense>`, `ETExpense`) and event callbacks (`navigateToExpensesHook`, `navigateToDetail`).
- **Type-Safe Navigation:** Navigation uses **Jetpack Navigation 3** (`NavDisplay` + `NavKey` sealed interface `ETAppPages`) rather than legacy Navigation Compose string routes.

---

## Package Structure

All Kotlin source files live under `app/src/main/java/io/deznic/expensetracker/`:

```text
io.deznic.expensetracker/
├── MainActivity.kt              # Single Activity, edge-to-edge, NavDisplay host
├── data/
│   ├── ETAppPages.kt            # Navigation 3 NavKey sealed routes
│   └── ETDataType.kt            # Domain data classes, ETag enum, dummy seed data
├── logic/
│   └── ExpensesManager.kt       # Singleton stub for future business/storage logic
├── viewmodel/
│   └── ETViewModel.kt           # Holds backStack, NavEntry provider, expense StateFlows
└── ui/
    ├── pages/
    │   ├── DashboardScreen.kt
    │   ├── ExpensesScreen.kt
    │   └── ExpenseDetailScreen.kt
    ├── components/
    │   ├── DashboardComps.kt
    │   ├── DateSelectorComp.kt
    │   ├── ExpenseCardComp.kt
    │   ├── ExpenseItemComp.kt
    │   ├── TagComp.kt
    │   └── TopBarComp.kt
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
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

`MainActivity` extends `ComponentActivity` and performs four responsibilities inside `onCreate`:

1. **ViewModel Initialization:** Instantiates `ETViewModel` via `by viewModels()` (scoped to the Activity lifecycle).
2. **Edge-to-Edge Display:** Calls `enableEdgeToEdge()` so content extends behind system bars; inner padding is respected through Material 3 `Scaffold { paddingValues -> ... }`.
3. **State Observation & Focus Management:**
   - Collects `viewModel.ETExpenseList` using `collectAsStateWithLifecycle()`.
   - Reads `currentPageKey = viewModel.backStack.last()`.
   - Runs a `LaunchedEffect(currentPageKey)` that calls `focusManager.clearFocus()` whenever the active destination changes (preventing focus/double-tap issues across navigation transitions).
4. **Navigation Host:** Renders `NavDisplay` inside `Scaffold`, passing `viewModel.backStack` and delegating route resolution to `viewModel.appEntries(key, expenseLists)`.

```kotlin
Scaffold() { paddingValues ->
    NavDisplay(
        backStack = viewModel.backStack,
        modifier = Modifier.padding(paddingValues),
        entryProvider = { key ->
            viewModel.appEntries(key, expenseLists)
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
    participant MA as MainActivity (NavDisplay)
    participant VM as ETViewModel
    participant Data as ETDataType (Dummy Data)

    VM->>Data: init { loadExpenses() }
    Data-->>VM: dummyETExpenseList
    MA->>VM: collectAsStateWithLifecycle(ETExpenseList)
    VM-->>MA: List<ETExpense>
    MA->>VM: appEntries(currentKey, expenseLists)
    VM-->>UI: Render Screen + Callbacks

    User->>UI: Tap Expense Card
    UI->>VM: navigateToDetail(expenseItem)
    VM->>VM: backStack.add(ExpenseDetailPage(expenseItem))
    MA->>MA: LaunchedEffect(currentPageKey) -> clearFocus()
    MA->>VM: appEntries(ExpenseDetailPage, expenseLists)
    VM-->>UI: Render ExpenseDetailScreen(expenseItem)
```

---

## Related Notes
- [[Navigation & Routing]]
- [[State Management & ViewModel]]
- [[UI Overview]]
- [[Build Setup & Dependencies]]
