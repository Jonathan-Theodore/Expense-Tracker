---
title: State Management & ViewModel
tags:
  - architecture
  - viewmodel
  - stateflow
  - logic
updated: 2026-12-19
---

# State Management & ViewModel

← Back to [[00 - Home (MOC)]] | Related: [[Architecture Overview]], [[Navigation & Routing]], [[Data Models]]

## `ETViewModel`

**File:** `app/src/main/java/io/deznic/expensetracker/viewmodel/ETViewModel.kt`

`ETViewModel` extends `androidx.lifecycle.ViewModel` and currently acts as the single centralized state holder for both **navigation** and **expense data**.

### State Properties

| Property | Type | Visibility | Initial Value | Status |
|---|---|---|---|---|
| `backStack` | `SnapshotStateList<ETAppPages>` | `public val` | `[ETAppPages.Dashboard]` | Active — drives `NavDisplay` |
| `_expenseList` | `MutableStateFlow<List<ETExpense>>` | `private val` | `emptyList()` → populated in `init` | Active |
| `ETExpenseList` | `StateFlow<List<ETExpense>>` | `public val` | Exposed via `.asStateFlow()` | Active — collected in `MainActivity` |
| `_selectedExpense` | `MutableStateFlow<ETExpense>` | `private val` | `ETExpense()` (dummy default) | **Unused** |
| `ETSelectedExpense` | `StateFlow<ETExpense>` | `public val` | Exposed via `.asStateFlow()` | **Unused** |

### Initialization & Data Loading

```kotlin
private fun loadExpenses() {
    _expenseList.value = dummyETExpenseList
}

init {
    loadExpenses()
}
```

Currently, `loadExpenses()` synchronously loads the hardcoded `dummyETExpenseList` from [[Data Models|ETDataType.kt]] into memory.

### Lifecycle Integration

In `MainActivity.kt`, `ETExpenseList` is collected lifecycle-safely:
```kotlin
val expenseLists by viewModel.ETExpenseList.collectAsStateWithLifecycle()
```
Using `collectAsStateWithLifecycle()` automatically pauses collection when the Activity enters the background.

---

## Logic Layer: `ExpensesManager`

**File:** `app/src/main/java/io/deznic/expensetracker/logic/ExpensesManager.kt`

```kotlin
package io.deznic.expensetracker.logic

object ExpensesManager {

}
```

> [!todo] Placeholder Singleton
> `ExpensesManager` is currently an empty Kotlin `object`. Based on its package (`io.deznic.expensetracker.logic`) and naming, it is intended to house domain/business logic such as:
> - CRUD operations (adding, updating, deleting `ETExpense` & `ETExpenseItem`)
> - Filtering expenses by date/month (`DateSelectorComp`) and tags (`ETag`)
> - Aggregating totals (monthly sum, category percentages for `DashboardChartComp`)
> - Persisting/loading data from local storage (e.g., Room database or JSON/DataStore)

---

## Architectural Notes & Suggestions

> [!warning] ViewModel Holds Composable References
> `ETViewModel.appEntries()` directly constructs Compose UI trees (`DashboardScreen`, `ExpenseScreen`, `ExpenseDetailScreen`) inside the `viewmodel` package. While convenient in early prototyping, moving `appEntries` into a dedicated `ui/navigation/` composable or helper function keeps `ETViewModel` decoupled from UI composables and easier to unit test.

> [!note] Unused Imports & Dead State in `ETViewModel.kt`
> - `ETSelectedExpense` / `_selectedExpense` was superseded when `ETAppPages.ExpenseDetailPage` began carrying `val expenseItem: ETExpense` directly.
> - Unused imports exist for `Snapshot`, `viewModelScope`, `ETag`, `ETags`, `update`, and `launch` (likely scaffolding for upcoming asynchronous mutations).
