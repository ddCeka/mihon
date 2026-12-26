package eu.kanade.domain.ui.model

import dev.icerock.moko.resources.StringResource
import tachiyomi.i18n.MR

enum class AppTheme(val titleRes: StringResource?) {
    DEFAULT(MR.strings.label_default),
    MONET(MR.strings.theme_monet),
    CATPPUCCIN(MR.strings.theme_catppuccin),
    CHRISTMAS(MR.strings.theme_christmas),
    GOTHAM(MR.strings.theme_gotham),
    GREEN_APPLE(MR.strings.theme_greenapple),
    GRUVBOX(MR.strings.theme_gruvbox),
    LAVENDER(MR.strings.theme_lavender),
    MIDNIGHT_DUSK(MR.strings.theme_midnightdusk),
    NORD(MR.strings.theme_nord),
    RETRO(MR.strings.theme_retro),
    SPOOKY(MR.strings.theme_spooky),
    STRAWBERRY_DAIQUIRI(MR.strings.theme_strawberrydaiquiri),
    TAKO(MR.strings.theme_tako),
    TEALTURQUOISE(MR.strings.theme_tealturquoise),
    TIDAL_WAVE(MR.strings.theme_tidalwave),
    TOKYONIGHT(MR.strings.theme_tokyonight),
    YINYANG(MR.strings.theme_yinyang),
    YOKAI(MR.strings.theme_yokai),
    YOTSUBA(MR.strings.theme_yotsuba),
    MONOCHROME(MR.strings.theme_monochrome),

    // Deprecated
    DARK_BLUE(null),
    HOT_PINK(null),
    BLUE(null),
}
