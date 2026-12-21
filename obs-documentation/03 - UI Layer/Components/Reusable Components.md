---
title: Reusable Components
tags:
  - ui
  - components
  - compose
updated: 2026-12-21
---

# UI Components

← Back to [[UI Overview]] | [[00 - Home (MOC)]]

Components are split into **shared components** (`ui/components/`) used across multiple screens and **feature-specific components** co-located inside `ui/screens/<feature>/`.

---

## Component Catalog Summary

| Composable | Location | Scope | Used In | Status |
|---|---|---|---|---|
| `TopBarComp` | `ui/components/TopBarComp.kt` | Shared | [[DashboardScreen]], [[ExpensesScreen]], [[ExpenseDetailScreen]] | Basic UI complete |
| `DateSelectorComp` | `ui/components/DateSelectorComp.kt` | Shared | [[DashboardScreen]], [[ExpensesScreen]] | Static placeholder |
| `TagComp` | `ui/components/TagComp.kt` | Shared | `ExpenseCardComp`, `ExpenseItemComp`, [[ExpenseDetailScreen]] | Single-string pill badge |
| `DashboardExpenseComp` | `ui/screens/dashboard/DashboardComponents.kt` | Feature | [[DashboardScreen]] | Static placeholder |
| `DashboardChartComp` | `ui/screens/dashboard/DashboardComponents.kt` | Feature | [[DashboardScreen]] | Static placeholder |
| `ExpenseCardComp` | `ui/screens/expenses/ExpenseCardComp.kt` | Feature | [[ExpensesScreen]] | Interactive (navigates to detail); tags stubbed |
| `ExpenseItemComp` | `ui/screens/expensedetail/ExpenseItemComp.kt` | Feature | [[ExpenseDetailScreen]] | Editable `name` via `TextField`; tag stubbed |

---

## Shared Components (`ui/components/`)

### 1. `TopBarComp`
**File:** `ui/components/TopBarComp.kt`

```kotlin
@Composable
fun TopBarComp(pageName: String)
```

- Renders a full-width centered `Box` with `#D9D9D9` light gray background and `20.dp` vertical padding.
- Displays `pageName` using `ETTypography.Header(pageName)`.
- Includes working `@Preview fun Preview()`.

---

### 2. `DateSelectorComp`
**File:** `ui/components/DateSelectorComp.kt`

```kotlin
@Composable
fun DateSelectorComp()
```

- Full-width `Row` (`padding(vertical = 16.dp, horizontal = 32.dp)`) with:
  - Left `24.dp` `Color.Red` placeholder `Box` (intended for "previous month" arrow)
  - Centered `ETTypography.Header("00 Month 2000")`
  - Right `24.dp` `Color.Blue` placeholder `Box` (intended for "next month" arrow)
- Currently stateless and non-interactive.

---

### 3. `TagComp`
**File:** `ui/components/TagComp.kt`

```kotlin
@OptIn(ExperimentalTextApi::class)
@Composable
fun TagComp(tag: String)
```

- Renders a pill-shaped badge (`RoundedCornerShape(128.dp)`, `Color.LightGray` background, `horizontal = 6.dp, vertical = 2.dp` padding).
- Text uses `CascadiaMono.weight(350)` at `8.sp`.
- Includes working `@Preview fun ProtoPreview()`.
- See [[Tag System]] for planned upgrades to support `ETag`/`ETags`.

---

## Feature-Specific Components (`ui/screens/<feature>/`)

### 4. `DashboardComponents` (`DashboardExpenseComp` & `DashboardChartComp`)
**File:** `ui/screens/dashboard/DashboardComponents.kt`

#### `DashboardExpenseComp()`
- Full-width `Column` (`padding(32.dp)`) displaying:
  - Label: `"This Month Expense"` (`16.sp`, `CascadiaMono.Family`)
  - Amount: `"Rp 000000000"` (`36.sp`, `CascadiaMono.Family`)

#### `DashboardChartComp()`
- Centered `Column` (`padding(vertical = 32.dp)`, `spacedBy(16.dp)`) displaying:
  - `Icon` loaded from `R.drawable.pie_chart_2_fill` (`80.dp`, `contentDescription = "very cool chart"`)
  - `ETTypography.Body("Expense Chart")`
  - Full-width `24.dp` tall `Color.Gray` bar placeholder (intended for a legend or proportion bar).

---

### 5. `ExpenseCardComp`
**File:** `ui/screens/expenses/ExpenseCardComp.kt`

```kotlin
@Composable
fun ExpenseCardComp(
    expenseItem: ETExpense,
    navigateToDetail: (ETExpense) -> Unit
)
```

- Material 3 clickable `Card` clipped to `RoundedCornerShape(24.dp)` with solid white container (`#FFFFFF`).
- Clicking the card invokes `navigateToDetail(expenseItem)`.
- Inner `Row` (`padding(horizontal = 32.dp, vertical = 24.dp)`, `CenterVertically`):
  - **Left `Column`** (`spacedBy(4.dp)`):
    - `ETTypography.Title(expenseItem.title)`
    - Date `Text(expenseItem.date)` styled in `CascadiaMonoItalic.weight(350)` at `10.sp`
    - `TagComp("expenseItem.Tags")` *(`TODO`: render all tags from `expenseItem.tags`)*
  - **Right `Text`:** `expenseItem.total` in `CascadiaMono.Family` at `20.sp`.

---

### 6. `ExpenseItemComp`
**File:** `ui/screens/expensedetail/ExpenseItemComp.kt`

```kotlin
@Composable
fun ExpenseItemComp(
    item: ETExpenseItem,
    padding: PaddingValues = PaddingValues(horizontal = 32.dp, vertical = 16.dp),
    onUpdate: (String) -> Unit
)
```

- Three-column equal-weight (`Modifier.weight(1f)` each) `Row` inside [[ExpenseDetailScreen]]:
  1. **Left (`CenterStart`):** Editable Material 3 `TextField` backed by `rememberTextFieldState(initialText = item.name)`. A `LaunchedEffect` observes `snapshotFlow { textFieldState.text.toString() }.drop(1)` so `onUpdate` only fires on user edits (skipping the initial emission).
  2. **Center (`Center`):** `ETTypography.Body(item.total, textAlign = TextAlign.Center)`
  3. **Right (`CenterEnd`):** `TagComp("Leisure")` *(hardcoded placeholder instead of `item.categories`)*
- Styled with `ETTypography.bodyStyle` and prototype red focus colors (`focusedIndicatorColor = Color.Red`, `focusedLabelColor = Color.Red`, `focusedContainerColor = Color.White`).
- Includes working `@Preview fun temp()`.
