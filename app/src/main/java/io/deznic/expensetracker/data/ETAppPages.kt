package io.deznic.expensetracker.data

import androidx.navigation3.runtime.NavKey

sealed interface ETAppPages : NavKey {
    object Dashboard : ETAppPages
    data class ExpensesPage(
        val title : String,
        val dateTime : String,
        val tags : ETags,
        val expense : String
    ) : ETAppPages
}