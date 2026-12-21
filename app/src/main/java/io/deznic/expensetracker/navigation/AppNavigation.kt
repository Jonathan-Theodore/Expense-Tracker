package io.deznic.expensetracker.navigation

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavEntry
import io.deznic.expensetracker.ui.screens.dashboard.DashboardScreen
import io.deznic.expensetracker.ui.screens.expensedetail.ExpenseDetailScreen
import io.deznic.expensetracker.ui.screens.expenses.ExpenseScreen
import io.deznic.expensetracker.ui.viewmodel.ETViewModel

/**
 * Maps an [ETAppPages] navigation key to its composable [NavEntry].
 *
 * @param key Destination key from the Navigation 3 back stack.
 * @param viewModel Shared ViewModel providing state flows and action callbacks.
 * @return The [NavEntry] that renders the matching screen.
 */
fun appEntries(
    key: ETAppPages,
    viewModel: ETViewModel
): NavEntry<ETAppPages> {
    return when (key) {
        is ETAppPages.Dashboard -> {
            NavEntry(key) {
                DashboardScreen(
                    navigateToExpensesHook = { viewModel.navigateToExpense() }
                )
            }
        }

        is ETAppPages.ExpensesPage -> {
            NavEntry(key) {
                val expenseList by viewModel.ETExpenseList.collectAsStateWithLifecycle()
                ExpenseScreen(
                    expenseList,
                    navigateToDetail = { expenseItem -> viewModel.navigateToExpenseDetail(expenseItem) }
                )
            }
        }

        is ETAppPages.ExpenseDetailPage -> {
            NavEntry(key) {
                val expenseList by viewModel.ETExpenseList.collectAsStateWithLifecycle()
                val currentExpense = expenseList.find { it.id == key.expenseItem }
                ExpenseDetailScreen(
                    expenseData = currentExpense,
                    onUpdate = { dataId, itemId, updatedName -> viewModel.updateExpenseDetail(dataId, itemId, updatedName) }
                )
            }
        }

        else -> {
            NavEntry(key) {
                DashboardScreen(
                    navigateToExpensesHook = { viewModel.navigateToExpense() }
                )
            }
        }
    }
}
