package io.deznic.expensetracker.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.deznic.expensetracker.data.ETExpenseItem
import io.deznic.expensetracker.data.ETag
import io.deznic.expensetracker.data.ETags
import io.deznic.expensetracker.ui.components.DateSelectorComp
import io.deznic.expensetracker.ui.components.ExpenseCardComp
import io.deznic.expensetracker.ui.components.TagComp
import io.deznic.expensetracker.ui.components.TopBarComp
import io.deznic.expensetracker.ui.theme.CascadiaMono
import io.deznic.expensetracker.ui.theme.CascadiaMonoItalic
import io.deznic.expensetracker.ui.theme.ETTypography
import io.deznic.expensetracker.viewmodel.ETViewModel

@Composable
fun ExpenseScreen(viewModel: ETViewModel) {
    val expenseLists by viewModel.ETExpenseItemList.collectAsStateWithLifecycle()
    UIContents(expenseLists)
}

@Composable
fun UIContents(
    expenseLists: List<ETExpenseItem>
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
                items = expenseLists, key = { it.id }
            ) { expenseItem ->
                ExpenseCardComp(
                    expenseItem
                )
            }
        }
    }
}


@Preview(showBackground = true, name = "Prototype")
@Composable
fun ExpensePreview() {
    UIContents(listOf(
        ETExpenseItem("buying thing", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "10000"),
        ETExpenseItem("buying thing2", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "1w3123"),
        ETExpenseItem("buying thing4", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "98472")
    ))
}