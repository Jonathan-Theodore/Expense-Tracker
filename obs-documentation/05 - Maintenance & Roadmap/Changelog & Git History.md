---
title: Changelog & Git History
tags:
  - changelog
  - git
  - history
updated: 2026-12-19
---

# Changelog & Git History

← Back to [[00 - Home (MOC)]]

Summary of repository commits (newest first) as of documentation generation:

| Commit | Summary | Key Areas Touched |
|---|---|---|
| `287ab08` | **Expense Detail items linked to `ETExpense`** — `ExpenseDetailScreen` now renders the expense's own `itemList` via `ExpenseItemComp`. | `ETDataType.kt`, `ExpenseDetailScreen.kt`, `ExpenseItemComp.kt` |
| `dccab68` | **Navigation 3 & UI Refactor** — Updated `AndroidManifest.xml` activity name to `io.deznic.expensetracker.MainActivity`; replaced old `AppPages` with `ETAppPages`; linked Dashboard → Expenses navigation; added base `ExpenseDetailScreen`; decoupled `ExpenseScreen` from `ETViewModel` (now takes `List<ETExpense>`); made `ETTypography` more flexible with `Modifier` & alignment parameters. | `AndroidManifest.xml`, `ETAppPages.kt`, `ETViewModel.kt`, `DashboardScreen.kt`, `ExpensesScreen.kt`, `ExpenseDetailScreen.kt`, `Theme.kt` |
| `63720a9` | **ExpensesScreen & In-Memory State** — Extracted `DateSelectorComp.kt`, created `ExpensesScreen.kt`, and updated `ETViewModel` to hold expenses in memory. | `DateSelectorComp.kt`, `ExpensesScreen.kt`, `ETViewModel.kt` |
| `af66bd0` | **Initial Commit** — Initialized Android Studio Jetpack Compose project on GitHub. | Project scaffold |

> [!info] Uncommitted Working Tree Note
> At the time of documentation generation, `app/src/main/java/io/deznic/expensetracker/viewmodel/ETViewModel.kt` had local uncommitted modifications (`git status: M`).
