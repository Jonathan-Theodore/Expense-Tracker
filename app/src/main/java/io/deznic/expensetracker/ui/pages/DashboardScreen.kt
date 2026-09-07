package io.deznic.expensetracker.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import io.deznic.expensetracker.ui.components.DashboardChartComp
import io.deznic.expensetracker.ui.components.DashboardExpenseComp
import io.deznic.expensetracker.ui.components.DateSelectorComp
import io.deznic.expensetracker.ui.components.TagComp
import io.deznic.expensetracker.ui.components.TopBarComp
import io.deznic.expensetracker.ui.theme.CascadiaMono
import io.deznic.expensetracker.ui.theme.CascadiaMonoItalic
import io.deznic.expensetracker.ui.theme.ETTypography

fun tes() {}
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

@Preview(showBackground = true, name = "Prototype")
@Composable
fun ProtoPreview() {
//    DashboardScreen()
}