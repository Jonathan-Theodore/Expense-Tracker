package io.deznic.expensetracker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.deznic.expensetracker.data.ETExpense
import io.deznic.expensetracker.data.ETag
import io.deznic.expensetracker.data.ETags
import io.deznic.expensetracker.ui.theme.CascadiaMono
import io.deznic.expensetracker.ui.theme.CascadiaMonoItalic
import io.deznic.expensetracker.ui.theme.ETTypography
import kotlin.math.exp

@Composable
fun ExpenseCardComp(
    expenseItem: ETExpense,
    navigateToDetail: (ETExpense) -> Unit
) {

    Card(
        modifier = Modifier
            .clip(RoundedCornerShape(24.dp))
            .background(Color.White),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFFF)
        ),
        onClick = { navigateToDetail(expenseItem) },
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
//              modifier = Modifier.background(Color.Green),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                //title
                ETTypography.Title(expenseItem.title)

                //month
                Text(
                    text = expenseItem.date,
                    fontFamily = CascadiaMonoItalic.weight(350),
                    fontSize = 10.sp,
                )

                //tag TODO : tag comp should be able to take lists and render it accordingly
                TagComp("expenseItem.Tags")
            }
            Spacer(Modifier.weight(1f))
            //expense
            Text(
                text = expenseItem.total,
                fontFamily = CascadiaMono.Family,
                fontSize = 20.sp,
            )
        }
    }

}

@Preview(showBackground = true, name = "Prototype")
@Composable
fun CompPreview() {
//    ExpenseCardComp(ETExpense("buying thing", "00-00-0000", ETags(mutableListOf(ETag.CONSUMABLES, ETag.UTILITY)), "10000"),)
}