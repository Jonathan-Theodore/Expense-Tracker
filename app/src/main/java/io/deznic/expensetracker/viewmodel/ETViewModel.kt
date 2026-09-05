package io.deznic.expensetracker.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.navigation3.runtime.NavEntry
import io.deznic.expensetracker.AppPages
import io.deznic.expensetracker.ui.pages.DashboardScreen

// For Changing pages general functions
class ETViewModel : ViewModel() {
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
}