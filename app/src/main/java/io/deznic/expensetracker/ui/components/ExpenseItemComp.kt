package io.deznic.expensetracker.ui.components

import android.nfc.Tag
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.deznic.expensetracker.data.ETExpenseItem
import io.deznic.expensetracker.data.ETags
import io.deznic.expensetracker.ui.pages.ExpenseDetailScreen
import io.deznic.expensetracker.ui.theme.ETTypography

@Composable
fun ExpenseItemComp(item: ETExpenseItem, padding: PaddingValues = PaddingValues(horizontal = 32.dp, vertical = 16.dp)) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(padding),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.CenterStart
        ) {
            ETTypography.Body(item.name)
        }
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.Center
        ) {
            ETTypography.Body(item.total,textAlign = TextAlign.Center)
        }
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.CenterEnd
        ) {
            TagComp("Leisure")
        }
    }
}

@Preview(showBackground = true, name = "Prototype")
@Composable
fun temp() {
    ExpenseItemComp(ETExpenseItem("temp","Rp 00000", ETags()))
}