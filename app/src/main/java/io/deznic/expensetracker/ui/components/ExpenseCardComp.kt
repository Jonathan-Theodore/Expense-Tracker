package io.deznic.expensetracker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.deznic.expensetracker.data.ETExpenseItem
import io.deznic.expensetracker.ui.theme.CascadiaMono
import io.deznic.expensetracker.ui.theme.CascadiaMonoItalic
import io.deznic.expensetracker.ui.theme.ETTypography

@Composable
fun ExpenseCardComp(expenseItem: ETExpenseItem) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(24.dp))
            .fillMaxWidth()
            .background(Color.White)
            .padding(
                horizontal = 24.dp,
                vertical = 32.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
//                modifier = Modifier.background(Color.Green),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            //title
            ETTypography.Title(expenseItem.Title)

            //month
            Text(
                text = expenseItem.Date,
                fontFamily = CascadiaMonoItalic.weight(350),
                fontSize = 10.sp,
            )

            //tag TODO : tag comp should be able to take lists and render it accordingly
            TagComp("expenseItem.Tags")
        }
        Spacer(Modifier.weight(1f))
        //expense
        Text(
            text = expenseItem.Total,
            fontFamily = CascadiaMono.Family,
            fontSize = 20.sp,
        )
    }
}