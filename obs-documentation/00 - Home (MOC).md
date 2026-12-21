---
title: ExpenseTracker Documentation Home
aliases:
  - Home
  - Index
  - ExpenseTracker MOC
tags:
  - moc
  - expensetracker
  - android
  - documentation
updated: 2026-12-21
---

# ExpenseTracker — Codebase Documentation

> [!info] Project Snapshot
> **App Name:** ExpenseTracker  
> **Platform:** Android (Kotlin + Jetpack Compose + Material 3)  
> **Navigation:** Jetpack Navigation 3 (`androidx.navigation3`)  
> **Architecture:** Single-Activity MVVM with Unidirectional Data Flow  
> **SDK Target:** `minSdk 35` | `compileSdk 37` | `targetSdk 37`  
> **Status:** Early Prototype / Active Development (in-memory sample data)

---

## Map of Content (MOC)

### 1. Architecture & Core Flow
- [[Architecture Overview]] — MVVM layout, layered package structure, and `MainActivity` bootstrap
- [[Navigation & Routing]] — Jetpack Navigation 3 (`NavDisplay`, `NavEntry`, `ETAppPages`, `AppNavigation.kt`) and back stack handling
- [[State Management & ViewModel]] — `ui/viewmodel/ETViewModel`, `StateFlow` state holders, inline item updates, and `domain/ExpensesManager`

### 2. Data Layer
- [[Data Models]] — `ETExpense`, `ETExpenseItem`, `ETags`, `ETag`, and sample fixtures (`data/model/`, `data/sample/`)
- [[Tag System]] — Priority-based base tags (Priority 0–4) vs. secondary category tags

### 3. UI Layer
- [[UI Overview]] — Compose UI architecture, screen inventory, and component hierarchy
- **Screens:**
  - [[DashboardScreen]] — Entry screen with date selector, chart placeholder, monthly total, and navigation actions
  - [[ExpensesScreen]] — Scrollable list of expenses using `LazyColumn` and `ExpenseCardComp`
  - [[ExpenseDetailScreen]] — Itemized receipt view with inline line-item name editing
- **Components & Styling:**
  - [[Reusable Components]] — Shared `ui/components/` and feature-specific `ui/screens/<feature>/` composables
  - [[Theme & Typography]] — Bundled `CascadiaMono` variable fonts (`Font.kt`), `ETTypography` (`Type.kt`), color tokens (`Color.kt`), and `ExpenseTrackerTheme` (`Theme.kt`)

### 4. Build & Maintenance
- [[Build Setup & Dependencies]] — Gradle Kotlin DSL, version catalog (`libs.versions.toml`), Manifest, and resources
- [[TODOs, Quirks & Tech Debt]] — Actionable checklist of known bugs, mismatches, placeholders, and next steps
- [[Changelog & Git History]] — Project evolution based on recent git commits

---

## System At a Glance

```mermaid
flowchart TB
    subgraph Entry["Entry Point"]
        MA["MainActivity\n(ComponentActivity + NavDisplay)"]
    end

    subgraph Nav["Navigation Layer"]
        AN["AppNavigation\n(appEntries)"]
        AP["ETAppPages\n(NavKey Sealed Interface)"]
    end

    subgraph VM["UI State (ViewModel)"]
        ETVM["ETViewModel\n- backStack (SnapshotStateList)\n- ETExpenseList (StateFlow)\n- ETSelectedExpense (StateFlow)"]
    end

    subgraph UI["UI Screens (Jetpack Compose)"]
        DS["DashboardScreen"]
        ES["ExpenseScreen"]
        EDS["ExpenseDetailScreen"]
    end

    subgraph Domain["Domain Layer"]
        EM["ExpensesManager\n(Placeholder Object)"]
    end

    subgraph Data["Data Layer"]
        DM["data.model\n(Expense, Tag)"]
        SD["data.sample\n(SampleExpenseData)"]
    end

    MA -->|"entryProvider -> appEntries(key, viewModel)"| AN
    AN -->|"collectAsStateWithLifecycle()"| ETVM
    AN --> DS
    AN --> ES
    AN --> EDS
    ETVM --> AP
    ETVM --> DM
    ETVM --> SD
    SD --> DM
    EM -.->|"Planned"| DM
```

---

## Source File Quick Index

| Package | File | Purpose | Doc Note |
|---|---|---|---|
| `io.deznic.expensetracker` | `MainActivity.kt` | Single activity entry point, `Scaffold`, `NavDisplay`, focus clearing | [[Architecture Overview]] |
| `...data.model` | `Expense.kt` | `ETExpense` and `ETExpenseItem` data classes | [[Data Models]] |
| `...data.model` | `Tag.kt` | `ETag` two-tier enum and `ETags` wrapper | [[Tag System]] |
| `...data.sample` | `SampleExpenseData.kt` | In-memory sample fixtures (`dummyETExpenseItem`, `dummyETExpenseList`) | [[Data Models]] |
| `...domain` | `ExpensesManager.kt` | Empty singleton placeholder for future business logic | [[State Management & ViewModel]] |
| `...navigation` | `ETAppPages.kt` | Type-safe `NavKey` destinations | [[Navigation & Routing]] |
| `...navigation` | `AppNavigation.kt` | `appEntries(key, viewModel)` route-to-screen mapping | [[Navigation & Routing]] |
| `...ui.viewmodel` | `ETViewModel.kt` | Navigation back stack, expense `StateFlow`, and item update logic | [[State Management & ViewModel]] |
| `...ui.components` | `TopBarComp.kt` | Shared page header bar | [[Reusable Components]] |
| `...ui.components` | `DateSelectorComp.kt` | Shared date/month switcher bar placeholder | [[Reusable Components]] |
| `...ui.components` | `TagComp.kt` | Shared pill-shaped tag badge | [[Reusable Components]] |
| `...ui.screens.dashboard` | `DashboardScreen.kt` | Home dashboard view | [[DashboardScreen]] |
| `...ui.screens.dashboard` | `DashboardComponents.kt` | `DashboardExpenseComp` and `DashboardChartComp` | [[Reusable Components]] |
| `...ui.screens.expenses` | `ExpensesScreen.kt` | Expenses list screen (`ExpenseScreen`) | [[ExpensesScreen]] |
| `...ui.screens.expenses` | `ExpenseCardComp.kt` | Clickable summary card in expense list | [[Reusable Components]] |
| `...ui.screens.expensedetail` | `ExpenseDetailScreen.kt` | Single expense & itemized breakdown screen | [[ExpenseDetailScreen]] |
| `...ui.screens.expensedetail` | `ExpenseItemComp.kt` | Editable line item row in detail view | [[Reusable Components]] |
| `...ui.theme` | `Color.kt` | Default Material 3 color palette constants | [[Theme & Typography]] |
| `...ui.theme` | `Font.kt` | Bundled variable `CascadiaMono` and `CascadiaMonoItalic` fonts | [[Theme & Typography]] |
| `...ui.theme` | `Type.kt` | `ETTypography` helper object and Material `Typography` | [[Theme & Typography]] |
| `...ui.theme` | `Theme.kt` | Dark/light color schemes and `ExpenseTrackerTheme` | [[Theme & Typography]] |
