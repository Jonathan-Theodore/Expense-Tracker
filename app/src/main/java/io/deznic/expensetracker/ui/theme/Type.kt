package io.deznic.expensetracker.ui.theme

import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

/**
 * Custom typography styles and helper composables using [CascadiaMono].
 */
object ETTypography {

    /** Unused internal helper kept from early typography experiments. */
    @Composable
    private fun _textField(
        text : String,
        fontSize : TextUnit,
        fontFamily : FontFamily,
        color : Color,
        fontWeight : FontWeight,
        textAlign: TextAlign = TextAlign.Left,
        mod : Modifier = Modifier
    ) {
        TextStyle(
            color = color,
            fontSize = fontSize,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            textAlign = textAlign
        )
    }

    /** Text style for titles (`16.sp`). */
    val titleStyle = TextStyle(
        fontSize = 16.sp,
        fontFamily = CascadiaMono.Family,
        fontWeight = FontWeight.Normal
    )

    /** Text style for headers (`20.sp`). */
    val headerStyle = TextStyle(
        fontSize = 20.sp,
        fontFamily = CascadiaMono.Family,
        fontWeight = FontWeight.Normal
    )

    /** Text style for body text (`12.sp`). */
    val bodyStyle = TextStyle(
        fontSize = 12.sp,
        fontFamily = CascadiaMono.Family,
        fontWeight = FontWeight.Normal
    )

    /**
     * Renders text with [titleStyle].
     *
     * @param text Text content to display.
     * @param bold Whether to use [FontWeight.Bold].
     * @param color Text color.
     * @param textAlign Horizontal text alignment.
     * @param mod Modifier applied to the underlying [Text].
     */
    @Composable
    fun Title(text: String, bold: Boolean = false, color: Color = Color.Black, textAlign: TextAlign = TextAlign.Left, mod : Modifier = Modifier) {
        Text(
            style = titleStyle,
            text = text,
            color = color,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            textAlign = textAlign,
            modifier = mod
        )
    }

    /**
     * Renders text with [headerStyle].
     *
     * @param text Text content to display.
     * @param bold Whether to use [FontWeight.Bold].
     * @param color Text color.
     * @param textAlign Horizontal text alignment.
     * @param mod Modifier applied to the underlying [Text].
     */
    @Composable
    fun Header(text: String, bold: Boolean = false, color: Color = Color.Black, textAlign: TextAlign = TextAlign.Left, mod : Modifier = Modifier) {
        Text(
            text = text,
            style = headerStyle,
            color = color,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            textAlign = textAlign,
            modifier = mod
        )
    }

    /**
     * Renders text with [bodyStyle].
     *
     * @param text Text content to display.
     * @param bold Whether to use [FontWeight.Bold].
     * @param color Text color.
     * @param textAlign Horizontal text alignment.
     * @param mod Modifier applied to the underlying [Text].
     */
    @Composable
    fun Body(text: String, bold: Boolean = false, color: Color = Color.Black, textAlign: TextAlign = TextAlign.Left, mod : Modifier = Modifier) {
        Text(
            text = text,
            style = bodyStyle,
            color = color,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            textAlign = textAlign,
            modifier = mod
        )
    }
}

/**
 * Default Material 3 typography definitions passed into [ExpenseTrackerTheme].
 */
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
)
