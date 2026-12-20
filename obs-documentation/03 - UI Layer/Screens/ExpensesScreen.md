---
title: ExpensesScreen
aliases:
  - ExpenseScreen
tags:
  - ui
  - screen
  - expenses
updated: 2026-12-19
---

# ExpensesScreen (`ExpenseScreen`)

← Back to [[UI Overview]] | [[00 - Home (MOC)]]

**Source File:** `app/src/main/java/io/deznic/expensetracker/ui/pages/ExpensesScreen.kt`  
**Route Key:** `ETAppPages.ExpensesPage`

> [!note] File vs. Composable Naming
> The file is named `ExpensesScreen.kt` (plural), while the composable function inside is named `ExpenseScreen` (singular).

---

## Signature & Parameters

```kotlin
@Composable
fun ExpenseScreen(
    expenseLists: List<ETExpense>,
    navigateToDetail: (ETExpense) -> Unit
)
```

| Parameter | Type | Description |
|---|---|---|
| `expenseLists` | `List<ETExpense>` | Reactive list of expenses hoisted from `ETViewModel.ETExpenseList` |
| `navigateToDetail` | `(ETExpense) -> Unit` | Callback fired when a user taps an expense card; wired to `ETViewModel.navigateToExpenseDetail(item)` |

---

## Layout Structure

`ExpenseScreen` uses a full-screen `Column` with a prototype `Color.Yellow` background:

1. **`TopBarComp("Expenses")`** — Page header bar.
2. **`DateSelectorComp()`** — Date/month filter header (not yet filtering `expenseLists`).
3. **`LazyColumn`** (`fillMaxSize()`, `padding(16.dp)`, `verticalArrangement = Arrangement.spacedBy(16.dp)`):
   - Iterates over `expenseLists` using `key = { it.id }` for stable Compose list identity and recycling.
   - Renders an [[Reusable Components|ExpenseCardComp]] for each `ETExpense`, forwarding `navigateToDetail`.

---

## Visual Wireframe

```text
+-----------------------------------+
|           [ Expenses ]            |  <- TopBarComp
+-----------------------------------+
| [Red]     00 Month 2000    [Blue] |  <- DateSelectorComp
+-----------------------------------+
| +-------------------------------+ |
| | buying thing            10000 | |  <- ExpenseCardComp (clickable)
| | 00-00-0000                    | |
| | [expenseItem.Tags]            | |
| +-------------------------------+ |
| +-------------------------------+ |
| | buying thing2          1w3123 | |  <- ExpenseCardComp (clickable)
| | 00-00-0000                    | |
| | [expenseItem.Tags]            | |
| +-------------------------------+ |
|                ...                |  <- LazyColumn (Yellow bg)
+-----------------------------------+
```

---

## Observations & TODOs

- Root `Column` has a debug/prototype `.background(Color.Yellow)` to contrast against white `ExpenseCardComp` cards.
- Unused imports (`detectTapGestures`, `LaunchedEffect`, `pointerInput`, `LocalFocusManager`, `ETag`, `ETags`) remain from earlier focus-handling experiments (focus clearing was moved to `MainActivity.kt`).
- `DateSelectorComp()` is visual-only; selecting a month does not yet filter `expenseLists`.
- `@Preview fun ExpensePreview()` is commented out.

---

## Related Notes
- [[DashboardScreen]]
- [[ExpenseDetailScreen]]
- [[Reusable Components]] (`ExpenseCardComp`, `TopBarComp`, `DateSelectorComp`)
- [[Data Models]]
