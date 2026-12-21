---
title: DashboardScreen
tags:
  - ui
  - screen
  - dashboard
updated: 2026-12-21
---

# DashboardScreen

← Back to [[UI Overview]] | [[00 - Home (MOC)]]

**Source File:** `app/src/main/java/io/deznic/expensetracker/ui/screens/dashboard/DashboardScreen.kt`  
**Co-located Components:** `app/src/main/java/io/deznic/expensetracker/ui/screens/dashboard/DashboardComponents.kt`  
**Route Key:** `ETAppPages.Dashboard` (Start destination in [[Navigation & Routing]])

---

## Signature & Parameters

```kotlin
@Composable
fun DashboardScreen(
    navigateToExpensesHook: () -> Unit
)
```

| Parameter | Type | Description |
|---|---|---|
| `navigateToExpensesHook` | `() -> Unit` | Callback invoked when the left (red) action button is tapped; wired to `ETViewModel.navigateToExpense()` |

---

## Layout Structure

`DashboardScreen` arranges sections vertically inside a `Column(Modifier.fillMaxSize())` separated by equal `Spacer(Modifier.weight(1f))` gaps:

1. **`TopBarComp("temp")`** — Top header bar (currently displays `"temp"` placeholder title).
2. **`DateSelectorComp()`** — Date/month selector row (`"00 Month 2000"`).
3. **`DashboardChartComp()`** — Placeholder pie chart icon, `"Expense Chart"` label, and gray bar.
4. **`DashboardExpenseComp()`** — `"This Month Expense"` label and `"Rp 000000000"` monthly total display.
5. **Bottom Action `Row`** (`padding(32.dp)`):
   - **Left Button (`80.dp × 80.dp`, `Color.Red` background):** Triggers `navigateToExpensesHook` → navigates to [[ExpensesScreen]].
   - **Right Button (`80.dp × 80.dp`, `Color.Blue` background):** Empty `onClick = {}` placeholder (likely reserved for "Add Expense" or secondary action).

---

## Visual Wireframe

```text
+-----------------------------------+
|             [ temp ]              |  <- TopBarComp
+-----------------------------------+
| [Red]     00 Month 2000    [Blue] |  <- DateSelectorComp
|                                   |
|            (Pie Icon)             |  <- DashboardChartComp
|          Expense Chart            |
| [========= Gray Bar ============] |
|                                   |
|   This Month Expense              |  <- DashboardExpenseComp
|   Rp 000000000                    |
|                                   |
|   [ Red Btn ]       [ Blue Btn ]  |  <- Nav to Expenses / Placeholder
+-----------------------------------+
```

---

## Observations & TODOs

- `fun tes() {}` is an unused stub function.
- `TopBarComp("temp")` still uses a temporary title string instead of `"Dashboard"`.
- Both bottom `Button` composables apply `.background(Color.Red/Blue)` on the `Modifier` while keeping Material `Button`'s default fill inside, and have no icon/text content yet.
- `DashboardExpenseComp` and `DashboardChartComp` do not yet receive computed data from `ETExpenseList`.
- `@Preview fun ProtoPreview()` is currently empty.

---

## Related Notes
- [[Reusable Components]] (`TopBarComp`, `DateSelectorComp`, `DashboardChartComp`, `DashboardExpenseComp`)
- [[ExpensesScreen]]
- [[Navigation & Routing]]
