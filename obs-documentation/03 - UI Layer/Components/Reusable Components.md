---
title: Reusable Components
tags:
  - ui
  - components
  - compose
updated: 2026-12-19
---

# Reusable UI Components

← Back to [[UI Overview]] | [[00 - Home (MOC)]]

All reusable components live under `app/src/main/java/io/deznic/expensetracker/ui/components/`.

---

## Component Catalog Summary

| Composable | File | Used In | Status |
|---|---|---|---|
| `TopBarComp` | `TopBarComp.kt` | [[DashboardScreen]], [[ExpensesScreen]], [[ExpenseDetailScreen]] | Basic UI complete |
| `DateSelectorComp` | `DateSelectorComp.kt` | [[DashboardScreen]], [[ExpensesScreen]] | Static placeholder |
| `DashboardExpenseComp` | `DashboardComps.kt` | [[DashboardScreen]] | Static placeholder |
| `DashboardChartComp` | `DashboardComps.kt` | [[DashboardScreen]] | Static placeholder |
| `ExpenseCardComp` | `ExpenseCardComp.kt` | [[ExpensesScreen]] | Interactive (navigates to detail); tags stubbed |
| `ExpenseItemComp` | `ExpenseItemComp.kt` | [[ExpenseDetailScreen]] | Displays `name`/`total`; tag stubbed |
| `TagComp` | `TagComp.kt` | `ExpenseCardComp`, `ExpenseItemComp`, [[ExpenseDetailScreen]] | Single-string pill badge |

---

## 1. `TopBarComp`
**File:** `ui/components/TopBarComp.kt`

```kotlin
@Composable
fun TopBarComp(pageName: String)
```

- Renders a full-width centered `Box` with `#D9D9D9` light gray background and `20.dp` vertical padding.
- Displays `pageName` using `ETTypography.Header(pageName)`.
- Includes working `@Preview fun Preview()`.

---

## 2. `DateSelectorComp`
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

## 3. `DashboardComps` (`DashboardExpenseComp` & `DashboardChartComp`)
**File:** `ui/components/DashboardComps.kt`

### `DashboardExpenseComp()`
- Full-width `Column` (`padding(32.dp)`) displaying:
  - Label: `"This Month Expense"` (`16.sp`, `CascadiaMono.Family`)
  - Amount: `"Rp 000000000"` (`36.sp`, `CascadiaMono.Family`)

### `DashboardChartComp()`
- Centered `Column` (`padding(vertical = 32.dp)`, `spacedBy(16.dp)`) displaying:
  - `Icon` loaded from `R.drawable.pie_chart_2_fill` (`80.dp`, `contentDescription = "very cool chart"`)
  - `ETTypography.Body("Expense Chart")`
  - Full-width `24.dp` tall `Color.Gray` bar placeholder (likely intended for a legend or stacked proportion bar).

---

## 4. `ExpenseCardComp`
**File:** `ui/components/ExpenseCardComp.kt`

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
    - `TagComp("expenseItem.Tags")` *(inline `TODO`: should accept `ETags` list and render multiple tags)*
  - **Right `Text`:** `expenseItem.total` in `CascadiaMono.Family` at `20.sp`.

---

## 5. `ExpenseItemComp`
**File:** `ui/components/ExpenseItemComp.kt`

```kotlin
@Composable
fun ExpenseItemComp(
    item: ETExpenseItem,
    padding: PaddingValues = PaddingValues(horizontal = 32.dp, vertical = 16.dp)
)
```

- Three-column equal-weight (`Modifier.weight(1f)` each) `Row` inside [[ExpenseDetailScreen]]:
  1. **Left (`CenterStart`):** `ETTypography.Body(item.name)`
  2. **Center (`Center`):** `ETTypography.Body(item.total, textAlign = TextAlign.Center)`
  3. **Right (`CenterEnd`):** `TagComp("Leisure")` *(hardcoded placeholder instead of `item.categories`)*
- Includes working `@Preview fun temp()`.

> [!note] Unused Imports in `ExpenseItemComp.kt`
> Contains an accidental `import android.nfc.Tag` along with unused `LazyVerticalGrid`, `GridCells`, `fillMaxSize`, and `ExpenseDetailScreen` imports.

---

## 6. `TagComp`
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
