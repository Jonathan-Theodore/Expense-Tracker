---
title: Navigation & Routing
tags:
  - architecture
  - navigation3
  - routing
updated: 2026-12-21
---

# Navigation & Routing

← Back to [[00 - Home (MOC)]] | Related: [[Architecture Overview]], [[State Management & ViewModel]]

## Overview

ExpenseTracker uses **Jetpack Navigation 3** (`androidx.navigation3:navigation3-runtime:1.1.7` and `navigation3-ui:1.1.7`).  
Unlike Navigation 2, Navigation 3 lets the app **own the back stack directly** as a Compose observable list (`SnapshotStateList<ETAppPages>`), and renders destinations via `NavDisplay` + `NavEntry`.

---

## Route Definitions (`ETAppPages`)

**File:** `app/src/main/java/io/deznic/expensetracker/navigation/ETAppPages.kt`

```kotlin
sealed interface ETAppPages : NavKey {
    object Dashboard : ETAppPages
    object ExpensesPage : ETAppPages
    data class ExpenseDetailPage(val expenseItem: String) : ETAppPages
}
```

| Destination Key | Type | Payload | Target Composable |
|---|---|---|---|
| `ETAppPages.Dashboard` | `object` | None | [[DashboardScreen]] |
| `ETAppPages.ExpensesPage` | `object` | None | [[ExpensesScreen]] (`ExpenseScreen`) |
| `ETAppPages.ExpenseDetailPage` | `data class` | `expenseItem: String` (expense ID) | [[ExpenseDetailScreen]] |

> [!tip] ID-Based Route Payload
> `ExpenseDetailPage` passes only the expense ID (`String`) rather than the full `ETExpense` object. `AppNavigation.kt` looks up the latest `ETExpense` from `ETExpenseList`, so edits made on [[ExpenseDetailScreen]] stay reactive and in sync with the source of truth.

---

## Navigation Flow

```mermaid
flowchart LR
    D["ETAppPages.Dashboard\n(Start Destination)"]
    E["ETAppPages.ExpensesPage"]
    ED["ETAppPages.ExpenseDetailPage\n(expenseItem: String ID)"]

    D -->|"Red Button\nnavigateToExpense()"| E
    E -->|"Tap ExpenseCardComp\nnavigateToExpenseDetail(item)"| ED
    ED -.->|"System Back\n(NavDisplay pops backStack)"| E
    E -.->|"System Back\n(NavDisplay pops backStack)"| D
```

---

## Back Stack & Entry Provider

### Back Stack & Actions (`ui/viewmodel/ETViewModel.kt`)

**File:** `app/src/main/java/io/deznic/expensetracker/ui/viewmodel/ETViewModel.kt`

The back stack starts with `Dashboard` as the root destination:

```kotlin
val backStack = mutableStateListOf<ETAppPages>(ETAppPages.Dashboard)
```

| Function | Behavior | Used By |
|---|---|---|
| `navigateToExpense()` | Appends `ETAppPages.ExpensesPage` to `backStack` | `DashboardScreen` (via `navigateToExpensesHook`) |
| `navigateToExpenseDetail(expenseItem: ETExpense)` | Appends `ETAppPages.ExpenseDetailPage(expenseItem.id)` to `backStack` | `ExpenseScreen` → `ExpenseCardComp` (via `navigateToDetail`) |
| `navigateBack()` | Calls `backStack.removeLast()` if `backStack.size > 1` | Currently unused (system back is handled by `NavDisplay`) |

### `appEntries()` Mapping (`navigation/AppNavigation.kt`)

**File:** `app/src/main/java/io/deznic/expensetracker/navigation/AppNavigation.kt`

`appEntries(key: ETAppPages, viewModel: ETViewModel): NavEntry<ETAppPages>` maps each `NavKey` to a `NavEntry`:
- `Dashboard` → `DashboardScreen(navigateToExpensesHook = { viewModel.navigateToExpense() })`
- `ExpensesPage` → Collects `viewModel.ETExpenseList.collectAsStateWithLifecycle()` and renders `ExpenseScreen`
- `ExpenseDetailPage` → Collects `viewModel.ETExpenseList.collectAsStateWithLifecycle()`, finds `currentExpense` by `key.expenseItem` ID, and renders `ExpenseDetailScreen` with `onUpdate`
- `else` fallback → `DashboardScreen(...)` (redundant branch; `ETAppPages` is sealed so `when` is already exhaustive)

---

## Focus Clearing Workaround

In `MainActivity.kt`:

```kotlin
val currentPageKey = viewModel.backStack.last()
val focusManager = LocalFocusManager.current

// Clear focus on route changes so the previous screen does not swallow the first tap.
LaunchedEffect(currentPageKey) {
    focusManager.clearFocus()
}
```

> [!info] Why This Exists
> When navigating between screens, lingering focus on a previous screen's element can intercept the first tap on the new screen (causing a "double-tap required" bug). Clearing focus on every top-of-stack key change keeps touch handling clean right after navigation.
