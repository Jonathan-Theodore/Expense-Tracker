---
title: Tag System
tags:
  - data
  - tags
  - categorization
updated: 2026-12-21
---

# Tag System (`ETag` & `ETags`)

← Back to [[00 - Home (MOC)]] | Related: [[Data Models]], [[Reusable Components]]

**Source File:** `app/src/main/java/io/deznic/expensetracker/data/model/Tag.kt`

ExpenseTracker models tags using a two-tier taxonomy inside a single `enum class ETag`:
1. **Base Tags (Priority Tier)** — Express urgency / financial necessity on a priority scale.
2. **Secondary Tags (Category Tier)** — Describe what kind of spending the expense belongs to.

---

## Tier 1: Base Tags (Priority)

| Enum Value | Priority Level | Meaning |
|---|---|---|
| `NONE` | — | Empty / unassigned tag (default in `ETags`) |
| `ESSENTIAL` | Priority 0 | Non-negotiable, mandatory spending |
| `ACCIDENTAL` | Priority 0 | Unavoidable or unexpected spending |
| `DEBT` | Priority 1 | Debt obligation to be paid ASAP |
| `NECESSARY` | Priority 1 | Required spending with available alternatives |
| `LEISURE` | Priority 3 | Optional, discretionary spending |
| `INVESTMENT` | Priority 4 | Investment or savings contribution |

> [!info] Note on Priority 2
> Priority 2 is currently skipped (jumps from Priority 1 to Priority 3), leaving room for an intermediate tier if needed later.

---

## Tier 2: Secondary Tags (Categorization)

| Enum Value | Domain |
|---|---|
| `LAUNDRY` | Laundry services or supplies |
| `CONSUMABLES` | Daily consumables such as food and beverages |
| `TRANSPORT` | Commuting, fuel, and transit costs |
| `INTERNET` | Internet, Wi-Fi, or mobile data plans |
| `ELECTRICITY` | Electricity bills or power tokens |
| `COMMODITIES` | Everyday household goods |
| `ELECTRONICS` | Gadgets, hardware, and accessories |
| `UTILITY` | General utility services |

---

## Current UI Integration Status

> [!todo] Multi-Tag Rendering Not Yet Wired
> Right now, [[Reusable Components|TagComp]] only accepts a single `tag: String` parameter. All three callers display placeholder text instead of reading `ETags.Tags`:
>
> | Location | Current Code | Expected Data Source |
> |---|---|---|
> | `ui/screens/expenses/ExpenseCardComp.kt` | `TagComp("expenseItem.Tags")` | `expenseItem.tags.Tags` |
> | `ui/screens/expensedetail/ExpenseDetailScreen.kt` | `TagComp("temp")` | `expenseData.tags.Tags` |
> | `ui/screens/expensedetail/ExpenseItemComp.kt` | `TagComp("Leisure")` | `item.categories.Tags` |

### Potential Enhancements
- Add metadata properties directly to `ETag` (e.g., `displayName: String`, `isPriority: Boolean`, `priorityLevel: Int?`, `color: Color`) so badges can be styled consistently by priority or category.
- Create a `TagRowComp(tags: ETags)` using Compose `FlowRow` or `Row` to render multiple `TagComp` chips gracefully.
