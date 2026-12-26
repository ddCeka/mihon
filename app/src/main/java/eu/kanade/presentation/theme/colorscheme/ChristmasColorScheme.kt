package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object ChristmasColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFE08B86), // Soft muted holly berry
        onPrimary = Color(0xFF2E1311),
        primaryContainer = Color(0xFF542522),
        onPrimaryContainer = Color(0xFFF5D8D6),
        secondary = Color(0xFF8DB89B), // Desaturated pine sage
        onSecondary = Color(0xFF12291B),
        secondaryContainer = Color(0xFF23422F),
        onSecondaryContainer = Color(0xFFD4EBD9),
        tertiary = Color(0xFFD4B47D), // Warm muted candlelight gold
        onTertiary = Color(0xFF2B200E),
        tertiaryContainer = Color(0xFF47361B),
        onTertiaryContainer = Color(0xFFF2E3C9),
        error = Color(0xFFE59890),
        onError = Color(0xFF331411),
        errorContainer = Color(0xFF592620),
        onErrorContainer = Color(0xFFF7DCD9),
        background = Color(0xFF141715), // Lifted deep evergreen-charcoal
        onBackground = Color(0xFFDBD7CE), // Low-glare warm snow cream
        surface = Color(0xFF1A1E1B), // Soft pine-slate surface
        onSurface = Color(0xFFDBD7CE),
        surfaceVariant = Color(0xFF29302B),
        onSurfaceVariant = Color(0xFFB0B5AC),
        outline = Color(0xFF788078),
        outlineVariant = Color(0xFF353D37),
        scrim = Color(0xFF000000),
        inverseSurface = Color(0xFFDBD7CE),
        inverseOnSurface = Color(0xFF1A1E1B),
        inversePrimary = Color(0xFF993B36),
        surfaceDim = Color(0xFF111412),
        surfaceBright = Color(0xFF313833),
        surfaceContainerLowest = Color(0xFF0F1210),
        surfaceContainerLow = Color(0xFF171B18),
        surfaceContainer = Color(0xFF1A1E1B),
        surfaceContainerHigh = Color(0xFF222723),
        surfaceContainerHighest = Color(0xFF29302B),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF993B36), // Muted cranberry red
        onPrimary = Color(0xFFFAF6EE),
        primaryContainer = Color(0xFFEED4D1),
        onPrimaryContainer = Color(0xFF3B1210),
        secondary = Color(0xFF386649), // Soft forest evergreen
        onSecondary = Color(0xFFFAF6EE),
        secondaryContainer = Color(0xFFD5E6DA),
        onSecondaryContainer = Color(0xFF11291A),
        tertiary = Color(0xFF85642B), // Warm antique brass
        onTertiary = Color(0xFFFAF6EE),
        tertiaryContainer = Color(0xFFEDE0C8),
        onTertiaryContainer = Color(0xFF2B1E08),
        error = Color(0xFFA63A32),
        onError = Color(0xFFFAF6EE),
        errorContainer = Color(0xFFF2D4D0),
        onErrorContainer = Color(0xFF3B110E),
        background = Color(0xFFEDE8DC), // Warm winter parchment
        onBackground = Color(0xFF252B27), // Deep evergreen-charcoal ink
        surface = Color(0xFFF4F0E6), // Matte cream paper
        onSurface = Color(0xFF252B27),
        surfaceVariant = Color(0xFFDFDBD0),
        onSurfaceVariant = Color(0xFF4A524C),
        outline = Color(0xFF79827B),
        outlineVariant = Color(0xFFC4C2B7),
        scrim = Color(0xFF000000),
        inverseSurface = Color(0xFF252B27),
        inverseOnSurface = Color(0xFFEDE8DC),
        inversePrimary = Color(0xFFE08B86),
        surfaceDim = Color(0xFFDDD7C8),
        surfaceBright = Color(0xFFF8F5ED),
        surfaceContainerLowest = Color(0xFFFCF9F2),
        surfaceContainerLow = Color(0xFFF4F0E6),
        surfaceContainer = Color(0xFFECE6D9),
        surfaceContainerHigh = Color(0xFFE4DEC9),
        surfaceContainerHighest = Color(0xFFDDD6C1),
    )
}
