package io.deznic.expensetracker.ui.components

import android.nfc.Tag
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.deznic.expensetracker.data.ETExpenseItem
import io.deznic.expensetracker.data.ETags
import io.deznic.expensetracker.ui.pages.ExpenseDetailScreen
import io.deznic.expensetracker.ui.theme.ETTypography
import kotlinx.coroutines.flow.drop
import java.util.UUID

@Composable
fun ExpenseItemComp(
    item: ETExpenseItem,
    padding: PaddingValues = PaddingValues(horizontal = 32.dp, vertical = 16.dp),
    onUpdate: (String) -> Unit
) {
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

            val textFieldState = rememberTextFieldState(initialText = item.name)

            LaunchedEffect(textFieldState) {
                snapshotFlow { textFieldState.text.toString() }
                    .drop(1) // don't fire onUpdate for the initial value
                    .collect { updatedText ->
                        onUpdate(updatedText)
                    }
            }

            TextField(
                state = textFieldState,
                textStyle = ETTypography.bodyStyle,
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Red,
                    focusedLabelColor = Color.Red,
                    focusedContainerColor = Color.White
                )
            )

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
    ExpenseItemComp(ETExpenseItem("temp","Rp 00000", ETags()), onUpdate = { _ -> } )
}