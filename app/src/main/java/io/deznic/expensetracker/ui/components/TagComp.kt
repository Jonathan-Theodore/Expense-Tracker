package io.deznic.expensetracker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.deznic.expensetracker.ui.theme.CascadiaMono

/**
 * Pill-shaped badge displaying a single tag label.
 *
 * @param tag Text label rendered inside the badge.
 */
@OptIn(ExperimentalTextApi::class)
@Composable
fun TagComp(tag: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(128.dp))
            .background(Color.LightGray)
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Text(
            text = tag,
            fontFamily = CascadiaMono.weight(350),
            fontSize = 8.sp
        )
    }

}

/**
 * Compose preview for [TagComp].
 */
@Preview(showBackground = true, name = "Prototype")
@Composable
fun ProtoPreview() {
    TagComp("test")
}
