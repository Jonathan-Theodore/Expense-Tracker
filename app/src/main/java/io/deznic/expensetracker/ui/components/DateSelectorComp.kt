package io.deznic.expensetracker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.deznic.expensetracker.ui.theme.ETTypography

/**
 * Placeholder month selector bar with colored boxes standing in for previous/next controls.
 */
@Composable
fun DateSelectorComp() {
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
