---
title: UI Overview
aliases:
  - UI MOC
tags:
  - ui
  - compose
  - moc
updated: 2026-12-19
---

# UI Layer Overview

← Back to [[00 - Home (MOC)]]

The entire UI is written in **Jetpack Compose** with **Material 3** (`androidx.compose.material3`), organized into three subpackages under `io.deznic.expensetracker.ui`:

1. **`ui.pages`** — Full-screen destinations rendered by `NavDisplay`.
2. **`ui.components`** — Reusable UI building blocks shared across pages.
3. **`ui.theme`** — Color palette, variable `CascadiaMono` typography, and `ExpenseTrackerTheme`.

---

## Screen Inventory

| Screen Note | Composable Name | Route Key (`ETAppPages`) | Purpose |
|---|---|---|---|
| [[DashboardScreen]] | `DashboardScreen` | `ETAppPages.Dashboard` | Overview dashboard with date selector, chart, monthly total, and nav buttons |
| [[ExpensesScreen]] | `ExpenseScreen` | `ETAppPages.ExpensesPage` | Vertical scrolling list of expense summary cards |
| [[ExpenseDetailScreen]] | `ExpenseDetailScreen` | `ETAppPages.ExpenseDetailPage` | Detailed view of a single expense and its line items |

---

## Component Composition Map

```mermaid
flowchart TD
    subgraph Screens
        DS["DashboardScreen"]
        ES["ExpenseScreen"]
        EDS["ExpenseDetailScreen"]
    end

    subgraph Components
        TB["TopBarComp"]
        DT["DateSelectorComp"]
        DC["DashboardChartComp"]
        DE["DashboardExpenseComp"]
        EC["ExpenseCardComp"]
        EI["ExpenseItemComp"]
        TG["TagComp"]
    end

    subgraph Theme
        TY["ETTypography\n(Header / Title / Body)"]
        CM["CascadiaMono &\nCascadiaMonoItalic"]
    end

    DS --> TB
    DS --> DT
    DS --> DC
    DS --> DE

    ES --> TB
    ES --> DT
    ES --> EC

    EDS --> TB
    EDS --> TG
    EDS --> EI

    EC --> TG
    EI --> TG

    TB --> TY
    DT --> TY
    DC --> TY
    DE --> CM
    EC --> TY
    EC --> CM
    EI --> TY
    TG --> CM
    TY --> CM
```

---

## Deep Dives
- [[DashboardScreen]]
- [[ExpensesScreen]]
- [[ExpenseDetailScreen]]
- [[Reusable Components]]
- [[Theme & Typography]]
