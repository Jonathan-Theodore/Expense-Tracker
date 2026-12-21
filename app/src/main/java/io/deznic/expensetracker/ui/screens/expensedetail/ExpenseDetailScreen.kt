package io.deznic.expensetracker.ui.screens.expensedetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.deznic.expensetracker.R
import io.deznic.expensetracker.data.model.ETExpense
import io.deznic.expensetracker.ui.components.TagComp
import io.deznic.expensetracker.ui.components.TopBarComp
import io.deznic.expensetracker.ui.theme.CascadiaMono
import io.deznic.expensetracker.ui.theme.ETTypography

/**
 * Displays metadata and editable line items for a single expense.
 * Renders nothing if [expenseData] is null.
 *
 * @param expenseData Expense record to show, or null if not found.
 * @param onUpdate Callback invoked when a line item name changes: `(expenseId, itemId, updatedName)`.
 */
@Composable
fun ExpenseDetailScreen(
    expenseData: ETExpense?,
    onUpdate: (String,String,String) -> Unit
) {
    if (expenseData != null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            TopBarComp("Expense Detail")
            Row(
                modifier = Modifier
                    .background(Color(0xFFF0F0F0))
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.Absolute.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ETTypography.Header(expenseData.title)
                    // TODO: Render actual tags from expenseData.tags.
                    TagComp("temp")
                }
                Button(
                    onClick = {},
                    modifier = Modifier
                        .size(64.dp),
                    shape = RoundedCornerShape(24.dp),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.pie_chart_2_fill),
                        contentDescription = "show Receipt"
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
            ) {
                ETTypography.Title(
                    text = expenseData.vendor,
                    mod = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp, vertical = 16.dp),
                    textAlign = TextAlign.Center
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    ETTypography.Title(expenseData.date)
                    ETTypography.Title(expenseData.time)
                }
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding()
                ) {
                    items(
                        items = expenseData.itemList,
                        key = { it.id }
                    ) { item ->
                        ExpenseItemComp(item = item, onUpdate = {  value -> onUpdate(expenseData.id, item.id, value) })

                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    contentAlignment = Alignment.Center

                ) {
                    Text(
                        text = expenseData.total,
                        fontFamily = CascadiaMono.Family,
                        fontSize = 24.sp
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    Modifier
                        .size(80.dp)
                        .background(Color.Red)
                )
                Box(
                    Modifier
                        .size(80.dp)
                        .background(Color.Red)
                )
                Box(
                    Modifier
                        .size(80.dp)
                        .background(Color.Red)
                )
            }
        }
    }
}

/**
 * Placeholder Compose preview for [ExpenseDetailScreen].
 */
@Preview(showBackground = true, name = "Prototype")
@Composable
fun ExpenseDetailScreenPreview() {
}
