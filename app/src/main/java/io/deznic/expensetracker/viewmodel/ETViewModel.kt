package io.deznic.expensetracker.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.Snapshot
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation3.runtime.NavEntry
import io.deznic.expensetracker.data.ETAppPages
import io.deznic.expensetracker.data.ETExpense
import io.deznic.expensetracker.data.ETag
import io.deznic.expensetracker.data.ETags
import io.deznic.expensetracker.data.dummyETExpenseList
import io.deznic.expensetracker.ui.pages.DashboardScreen
import io.deznic.expensetracker.ui.pages.ExpenseDetailScreen
import io.deznic.expensetracker.ui.pages.ExpenseScreen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// For Changing pages general functions
class ETViewModel : ViewModel() {

    //basic pages functions
    val backStack = mutableStateListOf<ETAppPages>(ETAppPages.Dashboard)


    fun navigateToExpense() {
        backStack.add(ETAppPages.ExpensesPage)
    }

    fun navigateToExpenseDetail(expenseItem : ETExpense) {
        backStack.add(ETAppPages.ExpenseDetailPage(expenseItem))
    }

    fun navigateBack() {
        if (backStack.size > 1) {
            backStack.removeLast()
        }
    }

    fun appEntries(
        key: ETAppPages,
        expenseList: List<ETExpense>,
//        selectedExpense: String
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
                        expenseList,
                        navigateToDetail = { expenseItem -> navigateToExpenseDetail(expenseItem) }
                    )
                }
            }

            is ETAppPages.ExpenseDetailPage -> {
                NavEntry(key) {
                    ExpenseDetailScreen(
                        expenseData = key.expenseItem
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

    private val _expenseList = MutableStateFlow<List<ETExpense>>(emptyList())
    val ETExpenseList: StateFlow<List<ETExpense>> = _expenseList.asStateFlow()

    private val _selectedExpense = MutableStateFlow(ETExpense())

    val ETSelectedExpense: StateFlow<ETExpense> = _selectedExpense.asStateFlow()



    private fun loadExpenses() {
        _expenseList.value = dummyETExpenseList
    }

    init {
        loadExpenses()
    }
}