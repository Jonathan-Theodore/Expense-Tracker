package io.deznic.expensetracker.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.deznic.expensetracker.ui.components.DateSelectorComp
import io.deznic.expensetracker.ui.components.TopBarComp

/**
 * Unused placeholder function left from early prototyping.
 */
fun tes() {}

/**
 * Home dashboard screen displaying the date selector, chart placeholder, monthly total, and action buttons.
 *
 * @param navigateToExpensesHook Callback triggered when the left button is pressed to open the expenses list.
 */
@Composable
fun DashboardScreen(
    navigateToExpensesHook: () -> Unit
) {
    Column (
        modifier = Modifier
            .fillMaxSize()

    ) {
        TopBarComp("temp")
        Spacer(Modifier.weight(1f))
        DateSelectorComp()
        Spacer(Modifier.weight(1f))
        DashboardChartComp()
        Spacer(Modifier.weight(1f))
        DashboardExpenseComp()
        Spacer(Modifier.weight(1f))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp)

        ) {
            Button(
                onClick = navigateToExpensesHook,
                modifier = Modifier
                    .width(80.dp)
                    .height(80.dp)
                    .background(Color.Red)
            ) {

            }
            Spacer(Modifier.weight(1f))
            Button(
                onClick = {},
                modifier = Modifier
                    .width(80.dp)
                    .height(80.dp)
                    .background(Color.Blue)
            ) {}
        }
    }
}

/**
 * Placeholder Compose preview for [DashboardScreen].
 */
@Preview(showBackground = true, name = "Prototype")
@Composable
fun ProtoPreview() {
}
