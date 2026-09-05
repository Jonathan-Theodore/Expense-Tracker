package io.deznic.expensetracker.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.navigation3.runtime.NavEntry
import io.deznic.expensetracker.AppPages
import io.deznic.expensetracker.data.ETExpenseItem
import io.deznic.expensetracker.data.ETag
import io.deznic.expensetracker.data.ETags
import io.deznic.expensetracker.ui.pages.DashboardScreen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// For Changing pages general functions
class ETViewModel : ViewModel() {

    //basic pages functions
    val backStack = mutableStateListOf<AppPages>(AppPages.Dashboard)

    fun navigateToDetails(store: String, price: String, date: String) {
        backStack.add(AppPages.ReceiptDetails(store, price, date))
    }

    fun navigateBack() {
        if (backStack.size > 1) {
            backStack.removeLast()
        }
    }

    fun appEntries(
        key: AppPages
    ): NavEntry<AppPages> {
        return when (key) {
            is AppPages.Dashboard -> {
                NavEntry(key) {
                    DashboardScreen(

                    )
                }
            }

            else -> {
                NavEntry(key) {
                    DashboardScreen(

                    )
                }
            }
        }
    }

    // Expense Item Lists

    private val _expenseItems = MutableStateFlow<List<ETExpenseItem>>(emptyList())
    val ETExpenseItemList: StateFlow<List<ETExpenseItem>> = _expenseItems.asStateFlow()

    private fun loadExpenses() {
        _expenseItems.value = listOf(
            ETExpenseItem("buying thing", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "10000"),
            ETExpenseItem("buying thing2", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "1w3123"),
            ETExpenseItem("buying thing4", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "98472")
        )
    }

    init {
        loadExpenses()
    }
}