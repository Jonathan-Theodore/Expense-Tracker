package io.deznic.expensetracker.ui.screens.expenses

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.deznic.expensetracker.data.model.ETExpense
import io.deznic.expensetracker.ui.components.DateSelectorComp
import io.deznic.expensetracker.ui.components.TopBarComp

/**
 * Displays a scrollable list of expenses with a top bar and date selector header.
 *
 * @param expenseLists Expenses to render in the list.
 * @param navigateToDetail Callback invoked with the selected [ETExpense] when a card is tapped.
 */
@Composable
fun ExpenseScreen(
    expenseLists: List<ETExpense>,
    navigateToDetail: (ETExpense) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Yellow)
    ) {
        TopBarComp("Expenses")
        DateSelectorComp()
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = expenseLists,
                key = { it.id }
            ) { expenseItem ->
                ExpenseCardComp(
                    expenseItem,
                    navigateToDetail
                )
            }
        }
    }
}

/**
 * Placeholder Compose preview for [ExpenseScreen].
 */
@Preview(showBackground = true, name = "Prototype")
@Composable
fun ExpensePreview() {
}
