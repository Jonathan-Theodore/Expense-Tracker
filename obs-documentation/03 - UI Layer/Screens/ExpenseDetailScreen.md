---
title: ExpenseDetailScreen
tags:
  - ui
  - screen
  - detail
updated: 2026-12-21
---

# ExpenseDetailScreen

← Back to [[UI Overview]] | [[00 - Home (MOC)]]

**Source File:** `app/src/main/java/io/deznic/expensetracker/ui/screens/expensedetail/ExpenseDetailScreen.kt`  
**Co-located Components:** `app/src/main/java/io/deznic/expensetracker/ui/screens/expensedetail/ExpenseItemComp.kt`  
**Route Key:** `ETAppPages.ExpenseDetailPage(val expenseItem: String)` (expense ID)

---

## Signature & Parameters

```kotlin
@Composable
fun ExpenseDetailScreen(
    expenseData: ETExpense?,
    onUpdate: (String, String, String) -> Unit
)
```

| Parameter | Type | Description |
|---|---|---|
| `expenseData` | `ETExpense?` | The selected expense looked up by ID from `ETExpenseList`. If `null`, renders nothing. |
| `onUpdate` | `(String, String, String) -> Unit` | Callback invoked on line-item name edits with `(expenseId, itemId, updatedName)`; wired to `ETViewModel.updateExpenseDetail`. |

---

## Layout Structure

When `expenseData != null`, renders a full-screen `Column` divided into four vertical bands:

### 1. Top Bar
- `TopBarComp("Expense Detail")`

### 2. Expense Summary Header (`#F0F0F0` background)
- `Row` (`padding(horizontal = 32.dp, vertical = 16.dp)`, `SpaceBetween`, `CenterVertically`):
  - **Left `Column`:**
    - `ETTypography.Header(expenseData.title)`
    - `TagComp("temp")` *(`TODO`: render actual tags from `expenseData.tags`)*
  - **Right Action `Button` (`64.dp`, `RoundedCornerShape(24.dp)`):**
    - Displays `R.drawable.pie_chart_2_fill` with `contentDescription = "show Receipt"`.
    - `onClick = {}` (stub for showing receipt image/view).

### 3. Receipt Body (`Modifier.weight(1f)`)
- **Vendor Name:** Centered `ETTypography.Title(expenseData.vendor)`.
- **Date & Time `Row`:** `SpaceBetween` row showing `expenseData.date` (left) and `expenseData.time` (right).
- **Itemized List (`LazyColumn`, `weight(1f)`):**
  - Renders `expenseData.itemList` keyed by `it.id` via [[Reusable Components|ExpenseItemComp]].
  - Each `ExpenseItemComp` forwards `TextField` edits to `onUpdate(expenseData.id, item.id, value)`, updating `ETExpenseList` in `ETViewModel`.
- **Total Footer (`Box`, centered):**
  - Displays `expenseData.total` in `CascadiaMono.Family` at `24.sp`.

### 4. Bottom Action Bar (`padding(32.dp)`, `SpaceBetween`)
- Three `80.dp × 80.dp` `Color.Red` placeholder `Box`es (likely reserved for edit, delete, or share/back actions).

---

## Visual Wireframe

```text
+-----------------------------------+
|        [ Expense Detail ]         |  <- TopBarComp
+-----------------------------------+
| buying thing         +---------+  |  <- #F0F0F0 Header Row
| [temp]               | Receipt |  |     (pie_chart_2_fill icon)
|                      +---------+  |
+-----------------------------------+
|              Vendor               |  <- expenseData.vendor
| 00-00-0000                  00:00 |  <- date & time
|                                   |
| [buying thing]  0000    [Leisure] |  <- LazyColumn of ExpenseItemComp
| [item 2      ]  00040   [Leisure] |     (name column is editable TextField)
| [item 3      ]  02000   [Leisure] |
|                                   |
|               10000               |  <- expenseData.total (24sp)
+-----------------------------------+
|  [ Red ]     [ Red ]     [ Red ]  |  <- 3x 80dp placeholder boxes
+-----------------------------------+
```

---

## Observations & TODOs

- `TagComp("temp")` still needs to render `expenseData.tags`.
- Receipt button `onClick = {}` is not implemented and reuses `R.drawable.pie_chart_2_fill` as a placeholder icon.
- Bottom three red `Box`es are non-interactive layout placeholders.
- Because of the positional argument bug in `dummyETExpenseList` (see [[Data Models]]), `expenseData.vendor` currently renders `"00-00-0000"` for sample items.
- `@Preview fun ExpenseDetailScreenPreview()` is currently empty.

---

## Related Notes
- [[ExpensesScreen]]
- [[Reusable Components]] (`ExpenseItemComp`, `TagComp`, `TopBarComp`)
- [[Data Models]]
