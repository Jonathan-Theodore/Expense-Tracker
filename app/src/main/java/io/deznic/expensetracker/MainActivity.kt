package io.deznic.expensetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.ui.NavDisplay
import io.deznic.expensetracker.ui.pages.DashboardScreen
import io.deznic.expensetracker.viewmodel.ETViewModel

sealed interface AppPages : NavKey {
    object Dashboard : AppPages
    data class ReceiptDetails(
        val storeName: String,
        val price: String,
        val date: String
    ) : AppPages
}

data class ReceiptItem(val store: String, val amount: String, val dateString: String)

enum class AppScreen {Dashboard, Details}
class MainActivity : ComponentActivity() {
    private val viewModel: ETViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Scaffold() { paddingValues ->
                NavDisplay(
                    backStack = viewModel.backStack,
                    modifier = Modifier.padding(paddingValues),
                    entryProvider = {key -> viewModel.appEntries(key)}
                )
            }
            DashboardScreen()
        }
    }
}
// 1. Preview for the Dashboard screen
@Preview(showBackground = true, name = "Dashboard Screen")
@Composable
fun GeneralPreview() {
    DashboardScreen()
}