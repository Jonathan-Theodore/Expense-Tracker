package io.deznic.expensetracker.data.sample

import io.deznic.expensetracker.data.model.ETExpense
import io.deznic.expensetracker.data.model.ETExpenseItem
import io.deznic.expensetracker.data.model.ETag
import io.deznic.expensetracker.data.model.ETags

/**
 * Default sample line items used as a fallback value in [ETExpense].
 */
val dummyETExpenseItem = listOf<ETExpenseItem>(
    ETExpenseItem("buying thing", "0000", ETags()),
    ETExpenseItem("item 2", "00040", ETags()),
    ETExpenseItem("item 3", "02000", ETags())
)

/**
 * In-memory sample expenses loaded by the ViewModel during prototyping.
 */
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
