package io.deznic.expensetracker.ui.theme

import androidx.compose.ui.text.font.FontFamily
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

object ETTypography {
    @Composable
    private fun _text(
        text : String,
        fontSize : TextUnit,
        fontFamily : FontFamily,
        color : Color,
        fontWeight : FontWeight,
        textAlign: TextAlign = TextAlign.Left,
        mod : Modifier = Modifier
    ) {
        Text(
            text = text,
            modifier = mod,
            color = color,
//            autoSize = TODO(),
            fontSize = fontSize,
//            fontStyle = TODO(),
            fontWeight = fontWeight,
            fontFamily = fontFamily,
//            letterSpacing = TODO(),
//            textDecoration = TODO(),
            textAlign = textAlign,
//            lineHeight = TODO(),
//            overflow = TODO(),
//            softWrap = TODO(),
//            maxLines = TODO(),
//            minLines = TODO(),
//            onTextLayout = TODO(),
//            style = TODO()
        )
    }


    @Composable
    fun Title(text: String, bold: Boolean = false, color: Color = Color.Black, textAlign: TextAlign = TextAlign.Left, mod : Modifier = Modifier) {
        _text(
            text,
            16.sp,
            CascadiaMono.Family,
            color = color,
            if (bold) FontWeight.Bold else FontWeight.Normal,
            textAlign = textAlign,
            mod = mod
        )
    }

    @Composable
    fun Header(text: String, bold: Boolean = false, color: Color = Color.Black, textAlign: TextAlign = TextAlign.Left, mod : Modifier = Modifier) {
        _text(
            text,
            20.sp,
            CascadiaMono.Family,
            color = color,
            if (bold) FontWeight.Bold else FontWeight.Normal,
            textAlign = textAlign,
            mod = mod
        )
    }

    @Composable
    fun Body(text: String, bold: Boolean = false, color: Color = Color.Black, textAlign: TextAlign = TextAlign.Left, mod : Modifier = Modifier) {
        _text(
            text,
            12.sp,
            CascadiaMono.Family,
            color = color,
            if (bold) FontWeight.Bold else FontWeight.Normal,
            textAlign = textAlign,
            mod = mod
        )
    }
}

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)




@Composable
fun ExpenseTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}