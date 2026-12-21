package io.deznic.expensetracker.data.model

import io.deznic.expensetracker.data.sample.dummyETExpenseItem
import java.util.UUID

/**
 * Represents a single expense record or receipt.
 *
 * @property title Short display title for the expense.
 * @property vendor Merchant or store name.
 * @property date Expense date string (`DD-MM-YYYY`).
 * @property time Expense time string (`HH:MM`).
 * @property tags Priority and category tags assigned to this expense.
 * @property total Formatted total amount string.
 * @property itemList Individual line items included in this expense.
 * @property id Unique identifier used for navigation lookup and list keys.
 */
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

/**
 * Represents an individual line item within an [ETExpense].
 *
 * @property name Display name of the purchased item.
 * @property total Formatted cost or subtotal string for the item.
 * @property categories Priority and category tags assigned to this item.
 * @property id Unique identifier used for updates and list keys.
 */
data class ETExpenseItem(
    val name: String,
    val total: String,
    val categories: ETags,
    val id : String = UUID.randomUUID().toString()
)
