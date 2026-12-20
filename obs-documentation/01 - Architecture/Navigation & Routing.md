---
title: Navigation & Routing
tags:
  - architecture
  - navigation3
  - routing
updated: 2026-12-19
---

# Navigation & Routing

← Back to [[00 - Home (MOC)]] | Related: [[Architecture Overview]], [[State Management & ViewModel]]

## Overview

ExpenseTracker uses **Jetpack Navigation 3** (`androidx.navigation3:navigation3-runtime:1.1.7` and `navigation3-ui:1.1.7`).  
Unlike Navigation 2, Navigation 3 lets the app **own the back stack directly** as a Compose observable list (`SnapshotStateList<ETAppPages>`), and renders destinations via `NavDisplay` + `NavEntry`.

---

## Route Definitions (`ETAppPages`)

**File:** `app/src/main/java/io/deznic/expensetracker/data/ETAppPages.kt`

```kotlin
sealed interface ETAppPages : NavKey {
    object Dashboard : ETAppPages
    object ExpensesPage : ETAppPages
    data class ExpenseDetailPage(val expenseItem: ETExpense) : ETAppPages
}
```

| Destination Key | Type | Payload | Target Composable |
|---|---|---|---|
| `ETAppPages.Dashboard` | `object` | None | [[DashboardScreen]] |
| `ETAppPages.ExpensesPage` | `object` | None | [[ExpensesScreen]] (`ExpenseScreen`) |
| `ETAppPages.ExpenseDetailPage` | `data class` | `expenseItem: ETExpense` | [[ExpenseDetailScreen]] |

> [!tip] Navigation 3 Argument Passing
> Notice that `ExpenseDetailPage` passes the entire `ETExpense` object directly inside the `NavKey`. If process-death state restoration (`rememberNavBackStack` with Kotlinx Serialization) is added later, passing only an `expenseId: String` (or making `ETExpense` `@Serializable`) will be preferable.

---

## Navigation Flow

```mermaid
flowchart LR
    D["ETAppPages.Dashboard\n(Start Destination)"]
    E["ETAppPages.ExpensesPage"]
    ED["ETAppPages.ExpenseDetailPage\n(expenseItem: ETExpense)"]

    D -->|"Red Button\nnavigateToExpense()"| E
    E -->|"Tap ExpenseCardComp\nnavigateToExpenseDetail(item)"| ED
    ED -.->|"System Back\n(NavDisplay pops backStack)"| E
    E -.->|"System Back\n(NavDisplay pops backStack)"| D
```

---

## Back Stack & Entry Provider (`ETViewModel`)

**File:** `app/src/main/java/io/deznic/expensetracker/viewmodel/ETViewModel.kt`

The back stack is initialized with `Dashboard` as the root destination:

```kotlin
val backStack = mutableStateListOf<ETAppPages>(ETAppPages.Dashboard)
```

### Navigation Actions

| Function | Behavior | Used By |
|---|---|---|
| `navigateToExpense()` | Appends `ETAppPages.ExpensesPage` to `backStack` | `DashboardScreen` (via `navigateToExpensesHook`) |
| `navigateToExpenseDetail(expenseItem: ETExpense)` | Appends `ETAppPages.ExpenseDetailPage(expenseItem)` to `backStack` | `ExpenseScreen` → `ExpenseCardComp` (via `navigateToDetail`) |
| `navigateBack()` | Calls `backStack.removeLast()` if `backStack.size > 1` | Currently unused (system back is handled by `NavDisplay`) |

### `appEntries()` Resolution

`ETViewModel.appEntries(key: ETAppPages, expenseList: List<ETExpense>): NavEntry<ETAppPages>` maps each `NavKey` to a `NavEntry`:
- `Dashboard` → `DashboardScreen(navigateToExpensesHook = { navigateToExpense() })`
- `ExpensesPage` → `ExpenseScreen(expenseList, navigateToDetail = { navigateToExpenseDetail(it) })`
- `ExpenseDetailPage` → `ExpenseDetailScreen(expenseData = key.expenseItem)`
- `else` fallback → `DashboardScreen(...)` (defensive branch; `ETAppPages` is sealed so `when` is already exhaustive).

---

## Focus Clearing Workaround

In `MainActivity.kt` (lines 29–36):

```kotlin
val currentPageKey = viewModel.backStack.last()
val focusManager = LocalFocusManager.current

// Clear focus whenever the top of the stack changes (fixing the double-tap!)
LaunchedEffect(currentPageKey) {
    focusManager.clearFocus()
}
```

> [!info] Why This Exists
> When navigating between screens, lingering focus on a previous screen's element can intercept the first tap on the new screen (causing a "double-tap required" bug). Clearing focus on every top-of-stack key change guarantees clean touch handling immediately after navigation.
