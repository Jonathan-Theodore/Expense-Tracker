---
title: Data Models
tags:
  - data
  - models
  - schema
updated: 2026-12-19
---

# Data Models

← Back to [[00 - Home (MOC)]] | Related: [[Tag System]], [[State Management & ViewModel]]

**Source File:** `app/src/main/java/io/deznic/expensetracker/data/ETDataType.kt`

All core domain models for ExpenseTracker are defined in `ETDataType.kt` using an `ET` (ExpenseTracker) naming prefix.

---

## Entity Relationship Diagram

```mermaid
classDiagram
    class ETExpense {
        +String id
        +String title
        +String vendor
        +String date
        +String time
        +ETags tags
        +String total
        +List~ETExpenseItem~ itemList
    }

    class ETExpenseItem {
        +String id
        +String name
        +String total
        +ETags categories
    }

    class ETags {
        +List~ETag~ Tags
    }

    class ETag {
        <<enumeration>>
        NONE
        ESSENTIAL
        ACCIDENTAL
        DEBT
        NECESSARY
        LEISURE
        INVESTMENT
        LAUNDRY
        CONSUMABLES
        TRANSPORT
        INTERNET
        ELECTRICITY
        COMMODITIES
        ELECTRONICS
        UTILITY
    }

    ETExpense "1" *-- "0..*" ETExpenseItem : contains
    ETExpense "1" --> "1" ETags : tagged with
    ETExpenseItem "1" --> "1" ETags : categorized by
    ETags "1" --> "1..*" ETag : wraps
```

---

## Model Specifications

### `ETExpense`
Represents a single expense record or receipt (e.g., a shopping trip or bill payment).

| Field | Type | Default Value | Description |
|---|---|---|---|
| `title` | `String` | `"Dummy"` | Display title of the expense |
| `vendor` | `String` | `"Vendor"` | Merchant / store name |
| `date` | `String` | `"00-00-0000"` | Expense date (`DD-MM-YYYY` convention) |
| `time` | `String` | `"00:00"` | Expense time (`HH:MM` convention) |
| `tags` | `ETags` | `ETags()` (`[ETag.NONE]`) | Assigned priority & category tags |
| `total` | `String` | `"Rp 00000"` | Total expense amount (Indonesian Rupiah format) |
| `itemList` | `List<ETExpenseItem>` | `dummyETExpenseItem` | Itemized breakdown of line items |
| `id` | `String` | `UUID.randomUUID().toString()` | Unique identifier (used as `LazyColumn` key) |

---

### `ETExpenseItem`
Represents an individual line item inside an `ETExpense`.

| Field | Type | Default Value | Description |
|---|---|---|---|
| `name` | `String` | *(required)* | Name of the purchased item |
| `total` | `String` | *(required)* | Line item cost/subtotal |
| `categories` | `ETags` | *(required)* | Category/priority tags for this item |
| `id` | `String` | `UUID.randomUUID().toString()` | Unique identifier (used as `LazyColumn` key in [[ExpenseDetailScreen]]) |

---

### `ETags`
Wrapper class around a `List<ETag>`:

```kotlin
class ETags(
    val Tags: List<ETag> = mutableListOf(ETag.NONE)
)
```

> [!note] Class vs. Data Class
> `ETags` is a regular `class` (not a `data class`), meaning structural equality (`==`) compares object references rather than the underlying list of tags. Making it a `data class` (or a `@JvmInline value class`) would improve Compose stability and equality checks.

See [[Tag System]] for the complete breakdown of the `ETag` enum.

---

## Dummy Seed Data

`ETDataType.kt` provides two top-level test fixtures currently used by [[State Management & ViewModel|ETViewModel]]:

1. **`dummyETExpenseItem`**: A default 3-item list (`"buying thing"`, `"item 2"`, `"item 3"`).
2. **`dummyETExpenseList`**: A list of 3 `ETExpense` records (`"buying thing"`, `"buying thing2"`, `"buying thing4"`), each with 3 sub-items and tags `[ETag.CONSUMABLES, ETag.UTILITY]`.

> [!bug] Positional Constructor Bug in `dummyETExpenseList`
> In `ETDataType.kt` (lines 48–81), `dummyETExpenseList` passes `"00-00-0000"` as the **second** positional argument:
> ```kotlin
> ETExpense(
>     "buying thing",   // title
>     "00-00-0000",     // <-- actually sets `vendor`, NOT `date`!
>     tags = ETags(...),
>     total = "10000",
>     ...
> )
> ```
> Because `vendor` is the 2nd parameter of `ETExpense` and `date` is the 3rd, `vendor` ends up displaying `"00-00-0000"` in [[ExpenseDetailScreen]], while `date` silently uses its default `"00-00-0000"`.
>
> Additionally, some dummy `total` strings contain non-numeric characters (`"1w3123"`, `"020e31"`, `"faw13"`).

> [!warning] Monetary & Temporal Types Stored as `String`
> `total`, `date`, and `time` are currently `String`. Before implementing sum calculations, charts, or month filtering, consider migrating to:
> - `Long` (or `BigDecimal`) for currency amounts (Rupiah whole units fit cleanly in `Long`)
> - `java.time.LocalDate` / `LocalTime` (or epoch millis) for dates/times (fully supported since `minSdk = 35`).
