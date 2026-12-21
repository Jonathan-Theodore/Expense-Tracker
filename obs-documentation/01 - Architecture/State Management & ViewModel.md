---
title: State Management & ViewModel
tags:
  - architecture
  - viewmodel
  - stateflow
  - domain
updated: 2026-12-21
---

# State Management & ViewModel

← Back to [[00 - Home (MOC)]] | Related: [[Architecture Overview]], [[Navigation & Routing]], [[Data Models]]

## `ETViewModel`

**File:** `app/src/main/java/io/deznic/expensetracker/ui/viewmodel/ETViewModel.kt`

`ETViewModel` extends `androidx.lifecycle.ViewModel` and acts as the single state holder for **navigation back stack state** and **in-memory expense data**. It no longer constructs Composable screens directly (route-to-screen mapping now lives in `navigation/AppNavigation.kt`).

### State Properties

| Property | Type | Visibility | Initial Value | Status |
|---|---|---|---|---|
| `backStack` | `SnapshotStateList<ETAppPages>` | `public val` | `[ETAppPages.Dashboard]` | Active — drives `NavDisplay` |
| `_expenseList` | `MutableStateFlow<List<ETExpense>>` | `private val` | `emptyList()` → populated in `init` | Active |
| `ETExpenseList` | `StateFlow<List<ETExpense>>` | `public val` | Exposed via `.asStateFlow()` | Active — collected in `AppNavigation.kt` |
| `_selectedExpense` | `MutableStateFlow<ETExpense>` | `private val` | `ETExpense()` (dummy default) | **Unused** |
| `ETSelectedExpense` | `StateFlow<ETExpense>` | `public val` | Exposed via `.asStateFlow()` | **Unused** |

### State Mutations

- **`updateExpenseDetail(dataId: String, itemId: String, updatedName: String)`**  
  Updates a single `ETExpenseItem`'s `name` immutably using `_expenseList.update { ... }`, copying only the matching parent `ETExpense` and target `ETExpenseItem`. Triggered by inline `TextField` edits inside [[Reusable Components|ExpenseItemComp]].

### Initialization & Data Loading

```kotlin
private fun loadExpenses() {
    _expenseList.value = dummyETExpenseList
}

init {
    loadExpenses()
}
```

Currently, `loadExpenses()` synchronously loads the hardcoded `dummyETExpenseList` from [[Data Models|SampleExpenseData.kt]] into memory.

### Lifecycle Integration

In `navigation/AppNavigation.kt`, `ETExpenseList` is collected lifecycle-safely inside the `ExpensesPage` and `ExpenseDetailPage` entries:

```kotlin
val expenseList by viewModel.ETExpenseList.collectAsStateWithLifecycle()
```

Using `collectAsStateWithLifecycle()` automatically pauses collection when the lifecycle drops below `STARTED`.

---

## Domain Layer: `ExpensesManager`

**File:** `app/src/main/java/io/deznic/expensetracker/domain/ExpensesManager.kt`

```kotlin
package io.deznic.expensetracker.domain

object ExpensesManager {

}
```

> [!todo] Placeholder Singleton
> `ExpensesManager` is currently an empty Kotlin `object`. Based on its package (`io.deznic.expensetracker.domain`) and naming, it is intended to house business logic such as:
> - CRUD operations (adding, updating, deleting `ETExpense` & `ETExpenseItem`)
> - Filtering expenses by date/month (`DateSelectorComp`) and tags (`ETag`)
> - Aggregating totals (monthly sum, category percentages for `DashboardChartComp`)
> - Persisting/loading data from local storage (e.g., Room database or DataStore)

---

## Architectural Notes

> [!success] Decoupled Navigation Mapping
> `appEntries()` has been extracted from `ETViewModel` into `navigation/AppNavigation.kt`, and unused imports/commented debug logs were removed from `ETViewModel.kt`.

> [!note] Remaining Dead State
> - `ETSelectedExpense` / `_selectedExpense` is still unused because `ETAppPages.ExpenseDetailPage` passes the expense ID and looks up the active item from `ETExpenseList`.
