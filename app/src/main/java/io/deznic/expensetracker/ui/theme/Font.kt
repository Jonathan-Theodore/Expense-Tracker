package io.deznic.expensetracker.ui.theme

import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.toFontFamily
import com.deznic.expensetracker.R

/**
 * Bundled Cascadia Mono variable font helper.
 */
@OptIn(ExperimentalTextApi::class)
object CascadiaMono {
    /** Raw resource ID for the regular variable font file. */
    val fontRes = R.font.cascadia_mono_variablefont_wght

    /** Prebuilt regular (weight 400) font family. */
    val Family = FontFamily(
        Font(
            resId = fontRes,
            variationSettings = FontVariation.Settings(FontVariation.weight(400))
        )
    )

    /**
     * Builds a [FontFamily] configured with the requested variable weight.
     *
     * @param targetWeight Numeric font weight (for example, 350 or 700).
     * @return A [FontFamily] set to [targetWeight].
     */
    fun weight(targetWeight: Int): FontFamily {
        return Font(
            resId = fontRes,
            variationSettings = FontVariation.Settings(FontVariation.weight(targetWeight))
        ).toFontFamily()
    }
}

/**
 * Bundled Cascadia Mono Italic variable font helper.
 */
@OptIn(ExperimentalTextApi::class)
object CascadiaMonoItalic {
    /** Raw resource ID for the italic variable font file. */
    val fontRes = R.font.cascadia_mono_italic_variablefont_wght

    /** Prebuilt regular italic (weight 400) font family. */
    val Family = FontFamily(
        Font(
            resId = fontRes,
            variationSettings = FontVariation.Settings(FontVariation.weight(400))
        )
    )

    /**
     * Builds an italic [FontFamily] configured with the requested variable weight.
     *
     * @param targetWeight Numeric font weight (for example, 350 or 700).
     * @return An italic [FontFamily] set to [targetWeight].
     */
    fun weight(targetWeight: Int): FontFamily {
        return Font(
            resId = fontRes,
            variationSettings = FontVariation.Settings(FontVariation.weight(targetWeight))
        ).toFontFamily()
    }
}
