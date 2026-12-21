package io.deznic.expensetracker.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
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

/**
 * Displays the monthly expense summary placeholder on the dashboard.
 */
@Composable
fun DashboardExpenseComp() {
    Column(
        modifier = Modifier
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

/**
 * Displays a placeholder pie chart icon and bar for expense visualization on the dashboard.
 */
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
