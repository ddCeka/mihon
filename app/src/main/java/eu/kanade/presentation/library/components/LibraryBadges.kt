package eu.kanade.presentation.library.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import eu.kanade.presentation.manga.components.colors
import eu.kanade.presentation.manga.components.labelRes
import eu.kanade.presentation.manga.components.symbolRes
import eu.kanade.presentation.theme.TachiyomiPreviewTheme
import eu.kanade.tachiyomi.R
import eu.kanade.tachiyomi.data.coil.InstalledSourceIcon
import eu.kanade.tachiyomi.ui.library.LibraryItem
import mihon.icons.materialsymbols.MaterialSymbols
import mihon.icons.materialsymbols.rounded.Folder
import mihon.icons.materialsymbols.roundedfilled.Warning
import tachiyomi.domain.manga.model.ContentRating
import tachiyomi.presentation.core.components.Badge
import tachiyomi.presentation.core.i18n.stringResource

@Composable
internal fun DownloadsBadge(count: Int) {
    if (count > 0) {
        Badge(
            text = "$count",
            color = MaterialTheme.colorScheme.tertiary,
            textColor = MaterialTheme.colorScheme.onTertiary,
        )
    }
}

@Composable
internal fun UnreadBadge(count: Long) {
    if (count > 0) {
        Badge(text = "$count")
    }
}

@Composable
internal fun SourceIconBadge(sourceId: Long?) {
    if (sourceId == null) return

    val defaultIcon = painterResource(R.mipmap.ic_default_source)
    val iconSize = with(LocalDensity.current) { MaterialTheme.typography.bodySmall.lineHeight.toDp() }
    AsyncImage(
        model = InstalledSourceIcon(sourceId),
        contentDescription = null,
        placeholder = defaultIcon,
        error = defaultIcon,
        modifier = Modifier
            .background(MaterialTheme.colorScheme.secondary)
            .padding(1.dp)
            .size(iconSize),
    )
}

@Composable
internal fun LibraryEndBadges(
    item: LibraryItem,
    showUpdateErrors: Boolean,
) {
    if (showUpdateErrors && item.hasUpdateError) {
        Badge(
            imageVector = MaterialSymbols.RoundedFilled.Warning,
            color = MaterialTheme.colorScheme.error,
            iconColor = MaterialTheme.colorScheme.onError,
        )
    }
    if (item.badges.showContentRating) {
        ContentRatingBadge(contentRating = item.libraryManga.manga.contentRating)
    } else {
        LanguageBadge(
            isLocal = item.badges.isLocal,
            language = item.badges.language,
        )
    }
}

@Composable
internal fun LanguageBadge(
    isLocal: Boolean,
    language: String,
) {
    if (isLocal) {
        Badge(
            imageVector = MaterialSymbols.Rounded.Folder,
            color = MaterialTheme.colorScheme.tertiary,
            iconColor = MaterialTheme.colorScheme.onTertiary,
        )
    } else if (language.isNotEmpty()) {
        Badge(
            text = language.uppercase(),
            color = MaterialTheme.colorScheme.tertiary,
            textColor = MaterialTheme.colorScheme.onTertiary,
        )
    }
}

@Composable
internal fun ContentRatingBadge(contentRating: ContentRating?) {
    if (contentRating == null || contentRating == ContentRating.Everyone) return
    val label = stringResource(contentRating.labelRes)
    val (color, textColor) = contentRating.colors
    Badge(
        text = stringResource(contentRating.symbolRes),
        modifier = Modifier.clearAndSetSemantics { contentDescription = label },
        color = color,
        textColor = textColor,
    )
}

@PreviewLightDark
@Composable
private fun BadgePreview() {
    TachiyomiPreviewTheme {
        Column {
            DownloadsBadge(count = 10)
            UnreadBadge(count = 10)
            LanguageBadge(isLocal = true, language = "EN")
            LanguageBadge(isLocal = false, language = "EN")
            ContentRatingBadge(contentRating = ContentRating.Teen)
        }
    }
}
