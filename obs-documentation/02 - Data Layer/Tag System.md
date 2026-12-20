---
title: Tag System
tags:
  - data
  - tags
  - categorization
updated: 2026-12-19
---

# Tag System (`ETag` & `ETags`)

← Back to [[00 - Home (MOC)]] | Related: [[Data Models]], [[Reusable Components]]

**Source File:** `app/src/main/java/io/deznic/expensetracker/data/ETDataType.kt` (lines 5–28)

ExpenseTracker models tags using a two-tier taxonomy inside a single `enum class ETag`:
1. **Base Tags (Priority Tier)** — Express urgency / financial necessity on a priority scale.
2. **Secondary Tags (Category Tier)** — Describe what kind of spending the expense belongs to.

---

## Tier 1: Base Tags (Priority)

| Enum Value | Priority Level | Intended Meaning (from source comments) |
|---|---|---|
| `NONE` | — | Empty / unassigned tag (default in `ETags`) |
| `ESSENTIAL` | Priority 0 | Non-negotiable, mandatory items |
| `ACCIDENTAL` | Priority 0 | Inevitable / unexpected occurrences |
| `DEBT` | Priority 1 | Obligations to be paid ASAP |
| `NECESSARY` | Priority 1 | Required, but alternatives exist |
| `LEISURE` | Priority 3 | Not required / discretionary spending |
| `INVESTMENT` | Priority 4 | Also counts as savings |

> [!info] Note on Priority 2
> Priority 2 is currently skipped in the enum comments (jumps from Priority 1 to Priority 3), leaving room for an intermediate tier if needed later.

---

## Tier 2: Secondary Tags (Categorization)

| Enum Value | Domain |
|---|---|
| `LAUNDRY` | Laundry services / supplies |
| `CONSUMABLES` | Food, beverages, daily consumables |
| `TRANSPORT` | Commuting, fuel, transit |
| `INTERNET` | Data plans, Wi-Fi, ISP bills |
| `ELECTRICITY` | Power / utility tokens & bills |
| `COMMODITIES` | Everyday household goods |
| `ELECTRONICS` | Gadgets, hardware, accessories |
| `UTILITY` | General utilities |

---

## Current UI Integration Status

> [!todo] Multi-Tag Rendering Not Yet Wired
> Right now, [[Reusable Components|TagComp]] only accepts a single `tag: String` parameter. As a result, all three screens/components display hardcoded placeholder text instead of reading `ETags.Tags`:
>
> | Location | Current Code | Expected Data Source |
> |---|---|---|
> | `ExpenseCardComp.kt:69` | `TagComp("expenseItem.Tags")` | `expenseItem.tags.Tags` |
> | `ExpenseDetailScreen.kt:67` | `TagComp("temp")` | `expenseData.tags.Tags` |
> | `ExpenseItemComp.kt:49` | `TagComp("Leisure")` | `item.categories.Tags` |

### Potential Enhancements
- Add metadata properties directly to `ETag` (e.g., `displayName: String`, `isPriority: Boolean`, `priorityLevel: Int?`, `color: Color`) so badges can be styled consistently by priority or category.
- Create a `TagRowComp(tags: ETags)` using Compose `FlowRow` or `Row` to render multiple `TagComp` chips gracefully.
