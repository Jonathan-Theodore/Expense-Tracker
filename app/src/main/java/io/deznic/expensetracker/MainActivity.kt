package io.deznic.expensetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.ui.NavDisplay
import io.deznic.expensetracker.viewmodel.ETViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: ETViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val expenseLists by viewModel.ETExpenseList.collectAsStateWithLifecycle()
            val currentPageKey = viewModel.backStack.last()

            val focusManager = LocalFocusManager.current

            // 2. Clear focus whenever the top of the stack changes (fixing the double-tap!)
            LaunchedEffect(currentPageKey) {
                focusManager.clearFocus()
            }

            Scaffold() { paddingValues ->
                NavDisplay(
                    backStack = viewModel.backStack,
                    modifier = Modifier.padding(paddingValues),
                    entryProvider = {key -> viewModel.appEntries(
                        key,
                        expenseLists
                    )}
                )
            }
        }
    }
}
// 1. Preview for the Dashboard screen
@Preview(showBackground = true, name = "Dashboard Screen")
@Composable
fun GeneralPreview() {
//    DashboardScreen()
}