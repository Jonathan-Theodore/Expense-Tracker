package io.deznic.expensetracker.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import io.deznic.expensetracker.data.model.ETExpense
import io.deznic.expensetracker.data.sample.dummyETExpenseList
import io.deznic.expensetracker.navigation.ETAppPages
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Shared state holder managing the Navigation 3 back stack and in-memory expense data.
 */
class ETViewModel : ViewModel() {

    /** Observable navigation back stack starting at [ETAppPages.Dashboard]. */
    val backStack = mutableStateListOf<ETAppPages>(ETAppPages.Dashboard)

    /** Navigates to the expenses list screen. */
    fun navigateToExpense() {
        backStack.add(ETAppPages.ExpensesPage)
    }

    /**
     * Navigates to the detail screen for the given expense.
     *
     * @param expenseItem Expense whose ID is pushed onto [backStack].
     */
    fun navigateToExpenseDetail(expenseItem : ETExpense) {
        backStack.add(ETAppPages.ExpenseDetailPage(expenseItem.id))
    }

    /**
     * Updates the name of a single line item inside an expense immutably.
     *
     * @param dataId ID of the parent [ETExpense].
     * @param itemId ID of the target line item.
     * @param updatedName New name entered by the user.
     */
    fun updateExpenseDetail(dataId: String, itemId: String, updatedName: String) {
        _expenseList.update {
            list -> list.map {
                parent ->
                    if (parent.id == dataId) {

                        parent.copy(
                            itemList = parent.itemList.map {
                                sub -> if (sub.id == itemId) {
                                    sub.copy(name = updatedName)
                            }
                            else sub }
                        )
                    }
                else parent
            }
        }
    }

    /** Removes the top navigation entry while keeping the root destination. */
    fun navigateBack() {
        if (backStack.size > 1) {
            backStack.removeLast()
        }
    }

    private val _expenseList = MutableStateFlow<List<ETExpense>>(emptyList())

    /** Read-only stream of all loaded expenses. */
    val ETExpenseList: StateFlow<List<ETExpense>> = _expenseList.asStateFlow()

    private val _selectedExpense = MutableStateFlow(ETExpense())

    /** Currently unused stream reserved for a selected expense. */
    val ETSelectedExpense: StateFlow<ETExpense> = _selectedExpense.asStateFlow()

    /** Populates [_expenseList] with sample data during initialization. */
    private fun loadExpenses() {
        _expenseList.value = dummyETExpenseList
    }

    init {
        loadExpenses()
    }
}
