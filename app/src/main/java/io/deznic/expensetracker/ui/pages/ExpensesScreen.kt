package io.deznic.expensetracker.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.deznic.expensetracker.data.ETExpense
import io.deznic.expensetracker.data.ETag
import io.deznic.expensetracker.data.ETags
import io.deznic.expensetracker.ui.components.DateSelectorComp
import io.deznic.expensetracker.ui.components.ExpenseCardComp
import io.deznic.expensetracker.ui.components.TopBarComp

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

@Preview(showBackground = true, name = "Prototype")
@Composable
fun ExpensePreview() {
//    ExpenseScreen(listOf(
//        ETExpense("buying thing", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "10000"),
//        ETExpense("buying thing2", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "1w3123"),
//        ETExpense("buying thing4", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "98472")
//    ))
}