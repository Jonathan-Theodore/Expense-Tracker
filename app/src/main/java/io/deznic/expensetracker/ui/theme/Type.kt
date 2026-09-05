package io.deznic.expensetracker.ui.theme

import android.os.Build
import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.toFontFamily
import androidx.compose.ui.unit.sp
import com.deznic.expensetracker.R

//val provider = GoogleFont.Provider(
//    providerAuthority = "com.google.android.gms.fonts",
//    providerPackage = "com.google.android.gms",
//    certificates = R.array.com_google_android_gms_fonts_certs
//)
//
//val cascadiaMono = GoogleFont("Cascadia Mono")
@OptIn(ExperimentalTextApi::class)
object CascadiaMono {
    val fontRes = R.font.cascadia_mono_variablefont_wght
    val Family = FontFamily(
        Font(
            resId = fontRes,
            variationSettings = FontVariation.Settings(FontVariation.weight(400))
        )
    )

    fun weight(targetWeight: Int): FontFamily {
        return Font(
            resId = fontRes,
            variationSettings = FontVariation.Settings(FontVariation.weight(targetWeight))
        ).toFontFamily()
    }
}

@OptIn(ExperimentalTextApi::class)
object CascadiaMonoItalic {
    val fontRes = R.font.cascadia_mono_italic_variablefont_wght

    val Family = FontFamily(
        Font(
            resId = fontRes,
            variationSettings = FontVariation.Settings(FontVariation.weight(400))
        )
    )

    fun weight(targetWeight: Int): FontFamily {
        return Font(
            resId = fontRes,
            variationSettings = FontVariation.Settings(FontVariation.weight(targetWeight))
        ).toFontFamily()
    }
}




// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)