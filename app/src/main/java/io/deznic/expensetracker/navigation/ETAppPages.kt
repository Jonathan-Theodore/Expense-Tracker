package io.deznic.expensetracker.navigation

import androidx.navigation3.runtime.NavKey

/**
 * Type-safe Navigation 3 destination keys for the app.
 */
sealed interface ETAppPages : NavKey {
    /** Home dashboard screen. */
    object Dashboard : ETAppPages

    /** Scrollable list of expenses. */
    object ExpensesPage : ETAppPages

    /**
     * Detail screen showing line items for a single expense.
     *
     * @property expenseItem ID of the expense to display.
     */
    data class ExpenseDetailPage(val expenseItem: String) : ETAppPages
}
