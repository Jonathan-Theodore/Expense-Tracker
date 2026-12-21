---
title: UI Overview
aliases:
  - UI MOC
tags:
  - ui
  - compose
  - moc
updated: 2026-12-21
---

# UI Layer Overview

← Back to [[00 - Home (MOC)]]

The UI layer is written in **Jetpack Compose** with **Material 3** (`androidx.compose.material3`), organized into four subpackages under `io.deznic.expensetracker.ui`:

1. **`ui.screens`** — Feature-grouped destinations (`dashboard`, `expenses`, `expensedetail`) with co-located feature components.
2. **`ui.components`** — Shared UI building blocks reused across multiple screens (`TopBarComp`, `DateSelectorComp`, `TagComp`).
3. **`ui.theme`** — Color palette (`Color.kt`), bundled `CascadiaMono` fonts (`Font.kt`), typography helpers (`Type.kt`), and `ExpenseTrackerTheme` (`Theme.kt`).
4. **`ui.viewmodel`** — `ETViewModel` state holder for the back stack and expense data.

---

## Screen Inventory

| Screen Note | Composable Name | Route Key (`ETAppPages`) | Purpose |
|---|---|---|---|
| [[DashboardScreen]] | `DashboardScreen` | `ETAppPages.Dashboard` | Overview dashboard with date selector, chart placeholder, monthly total, and nav buttons |
| [[ExpensesScreen]] | `ExpenseScreen` | `ETAppPages.ExpensesPage` | Vertical scrolling list of expense summary cards |
| [[ExpenseDetailScreen]] | `ExpenseDetailScreen` | `ETAppPages.ExpenseDetailPage` | Detailed view of a single expense with editable line-item names |

---

## Component Composition Map

```mermaid
flowchart TD
    subgraph Screens["Screens (ui.screens.*)"]
        DS["dashboard/DashboardScreen"]
        ES["expenses/ExpenseScreen"]
        EDS["expensedetail/ExpenseDetailScreen"]
    end

    subgraph Shared["Shared Components (ui.components)"]
        TB["TopBarComp"]
        DT["DateSelectorComp"]
        TG["TagComp"]
    end

    subgraph Feature["Feature Components (ui.screens.*)"]
        DC["dashboard/DashboardChartComp"]
        DE["dashboard/DashboardExpenseComp"]
        EC["expenses/ExpenseCardComp"]
        EI["expensedetail/ExpenseItemComp"]
    end

    subgraph Theme["Theme (ui.theme)"]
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
