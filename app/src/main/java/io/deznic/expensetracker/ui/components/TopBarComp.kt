package io.deznic.expensetracker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.deznic.expensetracker.ui.theme.ETTypography

/**
 * Shared header bar displaying the current screen title.
 *
 * @param pageName Title text centered inside the bar.
 */
@Composable
fun TopBarComp(pageName: String) {
    Box(
        modifier = Modifier
            .background(Color(0xFFD9D9D9))
            .fillMaxWidth()
            .padding(vertical = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        ETTypography.Header(pageName)
    }
}

/**
 * Compose preview for [TopBarComp].
 */
@Preview(showBackground = true, name = "Prototype")
@Composable
fun Preview() {
    TopBarComp("dashboard")
}
