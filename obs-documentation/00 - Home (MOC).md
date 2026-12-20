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
updated: 2026-12-19
---

# ExpenseTracker — Codebase Documentation

> [!info] Project Snapshot
> **App Name:** ExpenseTracker  
> **Platform:** Android (Kotlin + Jetpack Compose + Material 3)  
> **Navigation:** Jetpack Navigation 3 (`androidx.navigation3`)  
> **Architecture:** Single-Activity MVVM with Unidirectional Data Flow  
> **SDK Target:** `minSdk 35` | `compileSdk 37` | `targetSdk 37`  
> **Status:** Early Prototype / Active Development (in-memory dummy data)

---

## Map of Content (MOC)

### 1. Architecture & Core Flow
- [[Architecture Overview]] — High-level MVVM layout, package structure, and `MainActivity` bootstrap
- [[Navigation & Routing]] — Jetpack Navigation 3 (`NavDisplay`, `NavEntry`, `ETAppPages`) and back stack handling
- [[State Management & ViewModel]] — `ETViewModel`, `StateFlow` state holders, and `ExpensesManager`

### 2. Data Layer
- [[Data Models]] — `ETExpense`, `ETExpenseItem`, `ETags`, `ETag`, and dummy seed fixtures
- [[Tag System]] — Priority-based base tags (Priority 0–4) vs. secondary category tags

### 3. UI Layer
- [[UI Overview]] — Compose UI architecture, screen inventory, and component hierarchy
- **Screens:**
  - [[DashboardScreen]] — Entry screen with date selector, chart placeholder, monthly total, and navigation actions
  - [[ExpensesScreen]] — Scrollable list of expenses using `LazyColumn` and `ExpenseCardComp`
  - [[ExpenseDetailScreen]] — Itemized receipt/expense breakdown view
- **Components & Styling:**
  - [[Reusable Components]] — Full catalog of `ui/components/` composables
  - [[Theme & Typography]] — Variable `CascadiaMono` fonts, `ETTypography`, and Material 3 theme setup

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

    subgraph VM["ViewModel Layer"]
        ETVM["ETViewModel\n- backStack (SnapshotStateList)\n- ETExpenseList (StateFlow)\n- ETSelectedExpense (StateFlow)"]
    end

    subgraph UI["UI Pages (Jetpack Compose)"]
        DS["DashboardScreen"]
        ES["ExpenseScreen"]
        EDS["ExpenseDetailScreen"]
    end

    subgraph Data["Data & Logic"]
        DT["ETDataType\n(ETExpense, ETExpenseItem, ETag, ETags)"]
        AP["ETAppPages\n(NavKey Sealed Interface)"]
        EM["ExpensesManager\n(Placeholder Object)"]
    end

    MA -->|"collectAsStateWithLifecycle()"| ETVM
    MA -->|"entryProvider -> appEntries()"| ETVM
    ETVM --> DS
    ETVM --> ES
    ETVM --> EDS
    ETVM --> DT
    ETVM --> AP
    EM -.->|"Planned"| DT
```

---

## Source File Quick Index

| Package | File | Purpose | Doc Note |
|---|---|---|---|
| `io.deznic.expensetracker` | `MainActivity.kt` | Single activity entry point, `Scaffold`, `NavDisplay`, focus clearing | [[Architecture Overview]] |
| `...data` | `ETAppPages.kt` | Type-safe `NavKey` destinations | [[Navigation & Routing]] |
| `...data` | `ETDataType.kt` | Domain models (`ETag`, `ETags`, `ETExpense`, `ETExpenseItem`) & dummy data | [[Data Models]] |
| `...logic` | `ExpensesManager.kt` | Empty singleton placeholder for future business logic | [[State Management & ViewModel]] |
| `...viewmodel` | `ETViewModel.kt` | Navigation back stack, entry provider, expense `StateFlow` | [[State Management & ViewModel]] |
| `...ui.pages` | `DashboardScreen.kt` | Home dashboard view | [[DashboardScreen]] |
| `...ui.pages` | `ExpensesScreen.kt` | Expenses list screen (`ExpenseScreen`) | [[ExpensesScreen]] |
| `...ui.pages` | `ExpenseDetailScreen.kt` | Single expense & itemized breakdown screen | [[ExpenseDetailScreen]] |
| `...ui.components` | `TopBarComp.kt` | Page header bar | [[Reusable Components]] |
| `...ui.components` | `DateSelectorComp.kt` | Date/month switcher bar | [[Reusable Components]] |
| `...ui.components` | `DashboardComps.kt` | `DashboardExpenseComp` & `DashboardChartComp` | [[Reusable Components]] |
| `...ui.components` | `ExpenseCardComp.kt` | Clickable summary card in expense list | [[Reusable Components]] |
| `...ui.components` | `ExpenseItemComp.kt` | Single line item row in detail view | [[Reusable Components]] |
| `...ui.components` | `TagComp.kt` | Pill-shaped tag badge | [[Reusable Components]] |
| `...ui.theme` | `Color.kt` | Default Material 3 color palette constants | [[Theme & Typography]] |
| `...ui.theme` | `Type.kt` | Variable `CascadiaMono` / `CascadiaMonoItalic` fonts & Material `Typography` | [[Theme & Typography]] |
| `...ui.theme` | `Theme.kt` | `ETTypography` helper object & `ExpenseTrackerTheme` | [[Theme & Typography]] |
