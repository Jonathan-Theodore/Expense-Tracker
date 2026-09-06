package io.deznic.expensetracker.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.navigation3.runtime.NavEntry
import io.deznic.expensetracker.data.ETAppPages
import io.deznic.expensetracker.data.ETExpense
import io.deznic.expensetracker.data.ETag
import io.deznic.expensetracker.data.ETags
import io.deznic.expensetracker.ui.pages.DashboardScreen
import io.deznic.expensetracker.ui.pages.ExpenseScreen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// For Changing pages general functions
class ETViewModel : ViewModel() {

    //basic pages functions
    val backStack = mutableStateListOf<ETAppPages>(ETAppPages.Dashboard)

    fun navigateToExpense() {
        backStack.add(ETAppPages.ExpensesPage)
    }

    fun navigateToExpenseDetail() {
        backStack.add(ETAppPages.ExpenseDetailPage)
    }

    fun navigateBack() {
        if (backStack.size > 1) {
            backStack.removeLast()
        }
    }

    fun appEntries(
        key: ETAppPages,
        expenseItems: List<ETExpense>
    ): NavEntry<ETAppPages> {
        return when (key) {
            is ETAppPages.Dashboard -> {
                NavEntry(key) {
                    DashboardScreen(
                        navigateToExpensesHook = { navigateToExpense() }
                    )
                }
            }

            is ETAppPages.ExpensesPage -> {
                NavEntry(key) {
                    ExpenseScreen(
                        expenseItems,
                        navigateToDetail = { navigateToExpenseDetail() }
                    )
                }
            }

            else -> {
                NavEntry(key) {
                    DashboardScreen(
                        navigateToExpensesHook = { navigateToExpense() }
                    )
                }
            }
        }
    }

    // Expense Item Lists

    private val _expenseItems = MutableStateFlow<List<ETExpense>>(emptyList())
    val ETExpenseList: StateFlow<List<ETExpense>> = _expenseItems.asStateFlow()

    private fun loadExpenses() {
        _expenseItems.value = listOf(
            ETExpense("buying thing", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "10000"),
            ETExpense("buying thing2", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "1w3123"),
            ETExpense("buying thing4", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "98472")
        )
    }

    init {
        loadExpenses()
    }
}