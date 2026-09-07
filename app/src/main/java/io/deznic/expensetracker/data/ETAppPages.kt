package io.deznic.expensetracker.data

import androidx.navigation3.runtime.NavKey

sealed interface ETAppPages : NavKey {
    object Dashboard : ETAppPages
    object ExpensesPage : ETAppPages
    data class ExpenseDetailPage(val expenseItem: ETExpense) : ETAppPages
}