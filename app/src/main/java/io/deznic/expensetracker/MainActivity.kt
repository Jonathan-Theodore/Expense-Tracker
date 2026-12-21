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
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.ui.NavDisplay
import io.deznic.expensetracker.navigation.appEntries
import io.deznic.expensetracker.ui.viewmodel.ETViewModel

/**
 * Single-activity entry point hosting the edge-to-edge Compose UI and Navigation 3 back stack.
 */
class MainActivity : ComponentActivity() {
    private val viewModel: ETViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val currentPageKey = viewModel.backStack.last()

            val focusManager = LocalFocusManager.current

            // Clear focus on route changes so the previous screen does not swallow the first tap.
            LaunchedEffect(currentPageKey) {
                focusManager.clearFocus()
            }

            Scaffold() { paddingValues ->
                NavDisplay(
                    backStack = viewModel.backStack,
                    modifier = Modifier.padding(paddingValues),
                    entryProvider = { key ->
                        appEntries(key, viewModel)
                    }
                )
            }
        }
    }
}
/**
 * Placeholder Compose preview for the root app screen.
 */
@Preview(showBackground = true, name = "Dashboard Screen")
@Composable
fun GeneralPreview() {
}