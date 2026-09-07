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
    val Tags: List<ETag> = mutableListOf(ETag.NONE)
)

data class ETExpense(
    val title : String = "Dummy",
    val vendor : String = "Vendor",
    val date : String = "00-00-0000",
    val time : String = "00:00",
    val tags: ETags = ETags(),
    val total: String = "Rp 00000",
    val itemList: List<ETExpenseItem> = dummyETExpenseItem,
    val id : String = UUID.randomUUID().toString()
)

val dummyETExpenseItem = listOf<ETExpenseItem>(
    ETExpenseItem("buying thing", "0000", ETags()),
    ETExpenseItem("item 2", "00040", ETags()),
    ETExpenseItem("item 3", "02000", ETags())
)

val dummyETExpenseList = listOf(
    ETExpense(
        "buying thing",
        "00-00-0000",
        tags = ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)),
        total = "10000",
        itemList = listOf(
            ETExpenseItem("buying thing", "0000", ETags()),
            ETExpenseItem("item 2", "00040", ETags()),
            ETExpenseItem("item 3", "02000", ETags())
        )
    ),
    ETExpense(
        "buying thing2",
        "00-00-0000",
        tags = ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)),
        total = "1w3123",
        itemList = listOf(
            ETExpenseItem("item 02-01", "11223", ETags()),
            ETExpenseItem("item 02-02", "00321", ETags()),
            ETExpenseItem("item 02-03", "020e31", ETags())
        )
    ),
    ETExpense(
        "buying thing4",
        "00-00-0000",
        tags = ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)),
        total = "98472",
        itemList = listOf(
            ETExpenseItem("item 03-01", "78953", ETags()),
            ETExpenseItem("item 03-02", "77843", ETags()),
            ETExpenseItem("item 03-03", "faw13", ETags())
        )
    )
)

data class ETExpenseItem(
    val name: String,
    val total: String,
    val categories: ETags,
    val id : String = UUID.randomUUID().toString()
)