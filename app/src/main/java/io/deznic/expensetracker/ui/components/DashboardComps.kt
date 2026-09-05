package io.deznic.expensetracker.ui.components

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
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.deznic.expensetracker.R
import io.deznic.expensetracker.ui.theme.CascadiaMono
import io.deznic.expensetracker.ui.theme.ETTypography

@Composable
fun DashboardExpenseComp() {
    Column(
        modifier = Modifier
//            .background(Color.Blue)
            .fillMaxWidth()
            .padding(32.dp)
    ) {
        Text(
            text = "This Month Expense",
            fontSize = 16.sp,
            fontFamily = CascadiaMono.Family
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Rp 000000000",
            fontSize = 36.sp,
            fontFamily = CascadiaMono.Family
        )
    }
}

@Composable
fun DashboardChartComp() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.pie_chart_2_fill),
            contentDescription = "very cool chart",
            modifier = Modifier.size(80.dp)
        )
        ETTypography.Body("Expense Chart")
        Box(
            modifier = Modifier.background(Color.Gray).fillMaxWidth().height(24.dp)

        )
    }
}

@Composable
fun DashboardDateComp() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp, horizontal = 32.dp)
    ) {
        Box(Modifier.background(Color.Red).size(24.dp))
        Spacer(Modifier.weight(1f))
        ETTypography.Header("00 Month 2000")
        Spacer(Modifier.weight(1f))
        Box(Modifier.background(Color.Blue).size(24.dp))
    }
}