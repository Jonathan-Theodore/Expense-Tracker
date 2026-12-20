package io.deznic.expensetracker.viewmodel

import android.util.Log
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.Snapshot
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
        backStack.add(ETAppPages.ExpenseDetailPage(expenseItem.id))
    }

    fun updateExpenseDetail(dataId: String, itemId: String, updatedName: String) {
//        Log.d("expense-debug", "update")
        _expenseList.update {
            list -> list.map {
                parent ->
                    if (parent.id == dataId) {

                        parent.copy(
                            itemList = parent.itemList.map {
                                sub -> if (sub.id == itemId) {

//                                    Log.d("expense-debug", "Previous: " + sub.name)
//                                    Log.d("expense-debug", "Updated: $updatedName")

                                    sub.copy(name = updatedName)


                            }
                            else sub }
                        )
                    }
                else parent
            }
        }
    }

    fun navigateBack() {
        if (backStack.size > 1) {
            backStack.removeLast()
        }
    }

    fun appEntries(
        key: ETAppPages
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
                    val expenseList by ETExpenseList.collectAsStateWithLifecycle()
                    ExpenseScreen(
                        expenseList,
                        navigateToDetail = { expenseItem -> navigateToExpenseDetail(expenseItem) }
                    )
                }
            }

            is ETAppPages.ExpenseDetailPage -> {
                NavEntry(key) {
                    val expenseList by ETExpenseList.collectAsStateWithLifecycle()
                    val currentExpense = expenseList.find {it.id == key.expenseItem}
                    ExpenseDetailScreen(
                        expenseData = currentExpense,
                        onUpdate = { dataId, itemId, updatedName -> updateExpenseDetail(dataId, itemId, updatedName) }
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