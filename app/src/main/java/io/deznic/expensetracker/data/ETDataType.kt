package io.deznic.expensetracker.data

import java.util.UUID

enum class ETag {
    // Base Tags acts like priority
    NONE, // Empty Tag
    ESSENTIAL, // Non-negotiable, priority 0 items
    ACCIDENTAL, // Inevitable, priority 0 items
    DEBT, // To be paid ASAP, priority 1 items
    NECESSARY, // Required but have alternatives, priority 1 items
    LEISURE, // Not Required, priority 3 items
    INVESTMENT, // Also counts as savings, priority 4 items

    // Secondary Tags for categorization
    LAUNDRY,
    CONSUMABLES,
    TRANSPORT,
    INTERNET,
    ELECTRICITY,
    COMMODITIES,
    ELECTRONICS,
    UTILITY
}

class ETags (
    val Tags: List<ETag> = mutableListOf()
)

data class ETExpense(
    val title : String,
    val date : String,
    val tags: ETags,
    val total: String,
    val id : String = UUID.randomUUID().toString()
)

val dummyETExpenseItem = listOf<ETExpenseItem>(
    ETExpenseItem("buying thing", "0000", ETags()),
    ETExpenseItem("item 2", "00040", ETags()),
    ETExpenseItem("item 3", "02000", ETags())
)

data class ETExpenseItem(
    val name: String,
    val total: String,
    val categories: ETags,
    val id : String = UUID.randomUUID().toString()
)