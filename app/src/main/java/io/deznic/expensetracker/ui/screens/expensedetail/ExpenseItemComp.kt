package io.deznic.expensetracker.ui.screens.expensedetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.deznic.expensetracker.data.model.ETExpenseItem
import io.deznic.expensetracker.data.model.ETags
import io.deznic.expensetracker.ui.components.TagComp
import io.deznic.expensetracker.ui.theme.ETTypography
import kotlinx.coroutines.flow.drop

/**
 * Displays a single editable line item row inside [ExpenseDetailScreen].
 *
 * @param item Line item data to display.
 * @param padding Outer padding applied around the row.
 * @param onUpdate Callback fired when the user edits the item name text field.
 */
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
                    // Skip the initial emission so onUpdate only runs on user edits.
                    .drop(1)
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

/**
 * Compose preview for [ExpenseItemComp].
 */
@Preview(showBackground = true, name = "Prototype")
@Composable
fun temp() {
    ExpenseItemComp(ETExpenseItem("temp","Rp 00000", ETags()), onUpdate = { _ -> } )
}
