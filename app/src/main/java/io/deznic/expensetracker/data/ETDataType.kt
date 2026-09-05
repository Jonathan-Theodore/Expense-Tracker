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

data class ETExpenseItem(
    val Title : String,
    val Date : String,
    val Tags: ETags,
    val Total: String,
    val id : String = UUID.randomUUID().toString()
)