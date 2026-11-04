package eu.kanade.presentation.updates

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.graphics.res.animatedVectorResource
import androidx.compose.animation.graphics.res.rememberAnimatedVectorPainter
import androidx.compose.animation.graphics.vector.AnimatedImageVector
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import eu.kanade.presentation.components.relativeDateText
import eu.kanade.presentation.manga.components.ChapterAccessLabel
import eu.kanade.presentation.manga.components.ChapterDownloadAction
import eu.kanade.presentation.manga.components.ChapterDownloadIndicator
import eu.kanade.presentation.manga.components.ChapterLanguageLabel
import eu.kanade.presentation.manga.components.DotSeparatorText
import eu.kanade.presentation.manga.components.LOCKED_ALPHA
import eu.kanade.presentation.manga.components.LockedImageFilter
import eu.kanade.presentation.manga.components.MangaCover
import eu.kanade.presentation.manga.components.READ_IMAGE_ALPHA
import eu.kanade.presentation.manga.components.UnreadDot
import eu.kanade.presentation.util.relativeTimeSpanString
import eu.kanade.tachiyomi.R
import eu.kanade.tachiyomi.data.download.model.Download
import eu.kanade.tachiyomi.ui.updates.UpdatesItem
import mihon.icons.materialsymbols.MaterialSymbols
import mihon.icons.materialsymbols.roundedfilled.Bookmark
import tachiyomi.domain.updates.model.UpdatesWithRelations
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.components.ListGroupHeader
import tachiyomi.presentation.core.components.material.DISABLED_ALPHA
import tachiyomi.presentation.core.components.material.IconButtonTokens
import tachiyomi.presentation.core.components.material.SECONDARY_ALPHA
import tachiyomi.presentation.core.components.material.padding
import tachiyomi.presentation.core.i18n.stringResource
import tachiyomi.presentation.core.util.clickableNoIndication
import tachiyomi.presentation.core.util.selectedBackground
import kotlin.time.Instant

private val UpdatesCoverWidth = 59.dp

internal fun LazyListScope.updatesLastUpdatedItem(
    lastUpdated: Long,
) {
    item(key = "updates-lastUpdated") {
        UpdatesLastUpdatedHeader(
            lastUpdated = lastUpdated,
            modifier = Modifier.animateItem(fadeInSpec = null, fadeOutSpec = null),
        )
    }
}

@Composable
internal fun UpdatesLastUpdatedHeader(
    lastUpdated: Long,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .padding(horizontal = MaterialTheme.padding.medium, vertical = MaterialTheme.padding.small),
    ) {
        Text(
            text = stringResource(MR.strings.updates_last_update_info, relativeTimeSpanString(lastUpdated)),
            fontStyle = FontStyle.Italic,
        )
    }
}

internal fun LazyListScope.updatesUiItems(
    uiModels: List<UpdatesUiModel>,
    now: Instant,
    selectionMode: Boolean,
    onUpdateSelected: (UpdatesItem, Boolean, Boolean) -> Unit,
    onClickCover: (UpdatesItem) -> Unit,
    onClickUpdate: (UpdatesItem) -> Unit,
    onShowChapterInfo: (UpdatesItem) -> Unit,
    onDownloadChapter: (List<UpdatesItem>, ChapterDownloadAction) -> Unit,
) {
    items(
        items = uiModels,
        contentType = {
            when (it) {
                is UpdatesUiModel.Header -> "header"
                is UpdatesUiModel.Item -> "item"
                is UpdatesUiModel.Group -> "group"
            }
        },
        key = {
            when (it) {
                is UpdatesUiModel.Header -> "updatesHeader-${it.hashCode()}"
                is UpdatesUiModel.Item -> "updates-${it.item.update.mangaId}-${it.item.update.chapterId}"
                is UpdatesUiModel.Group -> {
                    val firstChapterId = it.items.first().item.update.chapterId
                    "groups-${it.mangaId}-${it.groupDate}-$firstChapterId"
                }
            }
        },
    ) { item ->
        when (item) {
            is UpdatesUiModel.Header -> {
                ListGroupHeader(
                    modifier = Modifier.animateItem(),
                    text = relativeDateText(item.date),
                )
            }
            is UpdatesUiModel.Item -> {
                val updatesItem = item.item
                UpdatesUiItem(
                    modifier = Modifier.animateItem(),
                    update = updatesItem.update,
                    now = now,
                    readable = updatesItem.isReadableAt(now),
                    selected = updatesItem.selected,
                    readProgress = updatesItem.update.lastPageRead
                        .takeIf { !updatesItem.update.read && it > 0L }
                        ?.let {
                            stringResource(
                                MR.strings.chapter_progress,
                                it + 1,
                            )
                        },
                    onLongClick = {
                        onUpdateSelected(updatesItem, !updatesItem.selected, true)
                    },
                    onClick = {
                        when {
                            selectionMode -> onUpdateSelected(updatesItem, !updatesItem.selected, false)
                            updatesItem.isReadableAt() -> onClickUpdate(updatesItem)
                            else -> onShowChapterInfo(updatesItem)
                        }
                    },
                    onClickCover = { onClickCover(updatesItem) }.takeIf { !selectionMode },
                    onDownloadChapter = { action: ChapterDownloadAction ->
                        onDownloadChapter(listOf(updatesItem), action)
                    }.takeIf { !selectionMode },
                    downloadStateProvider = updatesItem.downloadStateProvider,
                    downloadProgressProvider = updatesItem.downloadProgressProvider,
                )
            }
            is UpdatesUiModel.Group -> {
                GroupedUpdatesUiItem(
                    modifier = Modifier.animateItem(),
                    updateModelItems = item.items,
                    now = now,
                    selectionMode = selectionMode,
                    onUpdateSelected = onUpdateSelected,
                    onClickCover = { onClickCover(item.items.first().item) }.takeIf { !selectionMode },
                    onClickUpdate = onClickUpdate,
                    onShowChapterInfo = onShowChapterInfo,
                    onDownloadChapter = onDownloadChapter,
                )
            }
        }
    }
}

@Composable
fun UpdatesUiItem(
    update: UpdatesWithRelations,
    now: Instant,
    readable: Boolean,
    selected: Boolean,
    readProgress: String?,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    onClickCover: (() -> Unit)?,
    onDownloadChapter: ((ChapterDownloadAction) -> Unit)?,
    // Download Indicator
    downloadStateProvider: () -> Download.State,
    downloadProgressProvider: () -> Int,
    modifier: Modifier = Modifier,
) {
    val haptic = LocalHapticFeedback.current
    val textAlpha = when {
        update.read -> DISABLED_ALPHA
        !readable -> LOCKED_ALPHA
        else -> 1f
    }
    val secondaryTextAlpha = textAlpha.coerceAtMost(SECONDARY_ALPHA)

    ElevatedCard(
        modifier = modifier
            .padding(horizontal = MaterialTheme.padding.medium, vertical = MaterialTheme.padding.small)
            .combinedClickable(
                onClick = onClick,
                onLongClick = {
                    onLongClick()
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                },
            ),
    ) {
        Row(
            modifier = Modifier
                .selectedBackground(selected)
                .padding(MaterialTheme.padding.medium),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            MangaCover.Book(
                modifier = Modifier.width(UpdatesCoverWidth),
                data = update.coverData,
                alpha = if (update.read) READ_IMAGE_ALPHA else 1f,
                colorFilter = LockedImageFilter.takeIf { !update.read && !readable },
                onClick = onClickCover,
            )

            Column(
                modifier = Modifier
                    .padding(horizontal = MaterialTheme.padding.medium)
                    .weight(1f),
            ) {
                Text(
                    text = update.mangaTitle,
                    maxLines = 2,
                    style = MaterialTheme.typography.bodyMedium,
                    color = LocalContentColor.current.copy(alpha = textAlpha),
                    overflow = TextOverflow.Ellipsis,
                )

                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        var textHeight by remember { mutableIntStateOf(0) }
                        if (!update.read) UnreadDot(readable = readable)
                        if (update.bookmark) {
                            Icon(
                                imageVector = MaterialSymbols.RoundedFilled.Bookmark,
                                contentDescription = stringResource(MR.strings.action_filter_bookmarked),
                                modifier = Modifier.sizeIn(
                                    maxHeight = with(LocalDensity.current) {
                                        textHeight.toDp() - 2.dp
                                    },
                                ),
                                tint = MaterialTheme.colorScheme.primary,
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                        }
                        val labelModifier = Modifier
                            .padding(end = 4.dp)
                            .then(if (update.read) Modifier.alpha(DISABLED_ALPHA) else Modifier)
                        ChapterAccessLabel(
                            contentAccess = update.contentAccess,
                            now = now,
                            isShort = true,
                            modifier = labelModifier,
                        )
                        update.chapterLanguage?.let {
                            ChapterLanguageLabel(language = it, modifier = labelModifier)
                        }
                        Text(
                            text = update.chapterName,
                            maxLines = 1,
                            style = MaterialTheme.typography.bodyMedium,
                            color = LocalContentColor.current.copy(alpha = textAlpha),
                            overflow = TextOverflow.Ellipsis,
                            onTextLayout = { textHeight = it.size.height },
                            modifier = Modifier.weight(weight = 1f, fill = false),
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = relativeDateText(update.dateUpload),
                            maxLines = 1,
                            color = LocalContentColor.current.copy(alpha = secondaryTextAlpha),
                        )
                        if (readProgress != null) {
                            DotSeparatorText(modifier = Modifier.alpha(secondaryTextAlpha))
                            Text(
                                text = readProgress,
                                maxLines = 1,
                                color = LocalContentColor.current.copy(alpha = DISABLED_ALPHA),
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        update.scanlator?.let {
                            DotSeparatorText(modifier = Modifier.alpha(secondaryTextAlpha))
                            Text(
                                text = it,
                                maxLines = 1,
                                color = LocalContentColor.current.copy(alpha = secondaryTextAlpha),
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }

            if (readable || downloadStateProvider() != Download.State.NOT_DOWNLOADED) {
                ChapterDownloadIndicator(
                    enabled = onDownloadChapter != null,
                    modifier = Modifier.padding(start = 4.dp),
                    downloadStateProvider = downloadStateProvider,
                    downloadProgressProvider = downloadProgressProvider,
                    onClick = { onDownloadChapter?.invoke(it) },
                )
            } else {
                Spacer(
                    modifier = Modifier
                        .padding(start = 4.dp)
                        .size(IconButtonTokens.StateLayerSize),
                )
            }
        }
    }
}

@Composable
fun GroupedUpdatesUiItem(
    modifier: Modifier = Modifier,
    updateModelItems: List<UpdatesUiModel.Item>,
    now: Instant,
    selectionMode: Boolean,
    onUpdateSelected: (UpdatesItem, Boolean, Boolean) -> Unit,
    onClickCover: (() -> Unit)?,
    onClickUpdate: (UpdatesItem) -> Unit,
    onShowChapterInfo: (UpdatesItem) -> Unit,
    onDownloadChapter: (List<UpdatesItem>, ChapterDownloadAction) -> Unit,
) {
    val haptic = LocalHapticFeedback.current
    val allRead = updateModelItems.all { it.item.update.read }
    val anyReadable = updateModelItems.any { it.item.isReadableAt(now) }
    val textAlpha = when {
        allRead -> DISABLED_ALPHA
        !anyReadable -> LOCKED_ALPHA
        else -> 1f
    }

    var expanded by rememberSaveable { mutableStateOf(false) }
    val isExpandable = updateModelItems.size > 2

    val firstItem = updateModelItems.first().item
    val firstUpdate = firstItem.update

    val chapterItem: @Composable (UpdatesUiModel.Item) -> Unit = { modelItem ->
        val item = modelItem.item
        val readable = item.isReadableAt(now)
        GroupedChapterItem(
            update = item.update,
            now = now,
            readable = readable,
            selected = item.selected,
            readProgress = item.update.lastPageRead.takeIf { !item.update.read && it > 0L }
                ?.let { stringResource(MR.strings.chapter_progress, it + 1) },
            onClick = {
                when {
                    selectionMode -> onUpdateSelected(item, !item.selected, false)
                    item.isReadableAt() -> onClickUpdate(item)
                    else -> onShowChapterInfo(item)
                }
            },
            onLongClick = { onUpdateSelected(item, !item.selected, true) },
            onDownloadChapter = { action: ChapterDownloadAction ->
                onDownloadChapter(listOf(item), action)
            }.takeIf { !selectionMode },
            downloadStateProvider = item.downloadStateProvider,
            downloadProgressProvider = item.downloadProgressProvider,
        )
    }

    val divider: @Composable (Dp) -> Unit = { padding ->
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = padding),
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = SECONDARY_ALPHA),
        )
    }

    ElevatedCard(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = MaterialTheme.padding.medium, vertical = MaterialTheme.padding.small)
            .combinedClickable(
                onClick = { if (isExpandable) expanded = !expanded },
                onLongClick = {
                    updateModelItems.forEach {
                        onUpdateSelected(it.item, !it.item.selected, true)
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    }
                    if (isExpandable) expanded = true
                },
            ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = MaterialTheme.padding.medium, bottom = MaterialTheme.padding.small),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = MaterialTheme.padding.medium),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                MangaCover.Book(
                    modifier = Modifier.width(UpdatesCoverWidth),
                    data = firstUpdate.coverData,
                    alpha = if (allRead) READ_IMAGE_ALPHA else 1f,
                    colorFilter = LockedImageFilter.takeIf { !allRead && !anyReadable },
                    onClick = onClickCover,
                )
                Column(
                    modifier = Modifier
                        .padding(start = MaterialTheme.padding.medium)
                        .weight(1f),
                ) {
                    Text(
                        text = firstUpdate.mangaTitle,
                        maxLines = 2,
                        style = MaterialTheme.typography.bodyMedium,
                        color = LocalContentColor.current.copy(alpha = textAlpha),
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = stringResource(MR.strings.new_chapters_count, updateModelItems.size),
                        maxLines = 1,
                        style = MaterialTheme.typography.bodySmall,
                        color = LocalContentColor.current.copy(alpha = textAlpha.coerceAtMost(SECONDARY_ALPHA)),
                    )
                }
            }

            Spacer(modifier = Modifier.height(MaterialTheme.padding.small))
            chapterItem(updateModelItems.first())

            val remainingItems = updateModelItems.drop(1)
            if (remainingItems.size > 1) {
                AnimatedContent(
                    targetState = expanded,
                    transitionSpec = {
                        if (targetState) {
                            (fadeIn() + expandVertically()) togetherWith (fadeOut())
                        } else {
                            fadeIn() togetherWith (fadeOut() + shrinkVertically())
                        } using SizeTransform(clip = false)
                    },
                ) { isExpanded ->
                    if (isExpanded) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            remainingItems.forEach {
                                divider(12.dp)
                                chapterItem(it)
                            }

                            divider(0.dp)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(
                                        horizontal = MaterialTheme.padding.medium,
                                        vertical = MaterialTheme.padding.small,
                                    )
                                    .clickableNoIndication { expanded = false },
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                val offset by animateDpAsState(
                                    targetValue = (-4).dp,
                                )
                                val painter = rememberAnimatedVectorPainter(
                                    AnimatedImageVector.animatedVectorResource(R.drawable.animated_caret_flip),
                                    false,
                                )
                                Icon(
                                    painter = painter,
                                    tint = MaterialTheme.colorScheme.primary.copy(alpha = SECONDARY_ALPHA),
                                    contentDescription = stringResource(MR.strings.action_collapse),
                                    modifier = Modifier.offset { IntOffset(x = 0, y = offset.roundToPx()) },
                                )
                                Spacer(modifier = Modifier.width(MaterialTheme.padding.extraSmall))
                                Text(
                                    text = stringResource(MR.strings.action_collapse),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary.copy(
                                        alpha = SECONDARY_ALPHA,
                                    ),
                                )
                            }
                        }
                    } else {
                        divider(0.dp)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = MaterialTheme.padding.medium,
                                    vertical = MaterialTheme.padding.small,
                                )
                                .clickableNoIndication { expanded = true },
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            val offset by animateDpAsState(
                                targetValue = 0.dp,
                            )
                            val painter = rememberAnimatedVectorPainter(
                                AnimatedImageVector.animatedVectorResource(R.drawable.animated_caret_flip),
                                true,
                            )
                            Icon(
                                painter = painter,
                                tint = MaterialTheme.colorScheme.primary.copy(alpha = SECONDARY_ALPHA),
                                contentDescription = stringResource(MR.strings.action_expand),
                                modifier = Modifier.offset { IntOffset(x = 0, y = offset.roundToPx()) },
                            )
                            Spacer(modifier = Modifier.width(MaterialTheme.padding.extraSmall))
                            Text(
                                text = stringResource(MR.strings.action_expand),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary.copy(
                                    alpha = SECONDARY_ALPHA,
                                ),
                            )
                        }
                    }
                }
            } else {
                remainingItems.first().let {
                    divider(12.dp)
                    chapterItem(it)
                }
            }
        }
    }
}

@Composable
private fun GroupedChapterItem(
    update: UpdatesWithRelations,
    now: Instant,
    readable: Boolean,
    selected: Boolean,
    readProgress: String?,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    onDownloadChapter: ((ChapterDownloadAction) -> Unit)?,
    // Download Indicator
    downloadStateProvider: () -> Download.State,
    downloadProgressProvider: () -> Int,
    modifier: Modifier = Modifier,
) {
    val haptic = LocalHapticFeedback.current
    val textAlpha = when {
        update.read -> DISABLED_ALPHA
        !readable -> LOCKED_ALPHA
        else -> 1f
    }
    val secondaryTextAlpha = textAlpha.coerceAtMost(SECONDARY_ALPHA)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .selectedBackground(selected)
            .combinedClickable(
                onClick = onClick,
                onLongClick = {
                    onLongClick()
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                },
            )
            .padding(horizontal = MaterialTheme.padding.medium, vertical = MaterialTheme.padding.small),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    var textHeight by remember { mutableIntStateOf(0) }
                    if (!update.read) UnreadDot(readable = readable)
                    if (update.bookmark) {
                        Icon(
                            imageVector = MaterialSymbols.RoundedFilled.Bookmark,
                            contentDescription = stringResource(MR.strings.action_filter_bookmarked),
                            modifier = Modifier.sizeIn(
                                maxHeight = with(LocalDensity.current) {
                                    textHeight.toDp() - 2.dp
                                },
                            ),
                            tint = MaterialTheme.colorScheme.primary,
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                    }
                    val labelModifier = Modifier
                        .padding(end = 4.dp)
                        .then(if (update.read) Modifier.alpha(DISABLED_ALPHA) else Modifier)
                    ChapterAccessLabel(
                        contentAccess = update.contentAccess,
                        now = now,
                        isShort = true,
                        modifier = labelModifier,
                    )
                    update.chapterLanguage?.let {
                        ChapterLanguageLabel(language = it, modifier = labelModifier)
                    }
                    Text(
                        text = update.chapterName,
                        maxLines = 1,
                        style = MaterialTheme.typography.bodyMedium,
                        color = LocalContentColor.current.copy(alpha = textAlpha),
                        overflow = TextOverflow.Ellipsis,
                        onTextLayout = { textHeight = it.size.height },
                        modifier = Modifier.weight(weight = 1f, fill = false),
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = relativeDateText(update.dateUpload),
                        maxLines = 1,
                        color = LocalContentColor.current.copy(alpha = secondaryTextAlpha),
                    )
                    if (readProgress != null) {
                        DotSeparatorText(modifier = Modifier.alpha(secondaryTextAlpha))
                        Text(
                            text = readProgress,
                            maxLines = 1,
                            color = LocalContentColor.current.copy(alpha = DISABLED_ALPHA),
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    update.scanlator?.let {
                        DotSeparatorText(modifier = Modifier.alpha(secondaryTextAlpha))
                        Text(
                            text = it,
                            maxLines = 1,
                            color = LocalContentColor.current.copy(alpha = secondaryTextAlpha),
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }

        if (readable || downloadStateProvider() != Download.State.NOT_DOWNLOADED) {
            ChapterDownloadIndicator(
                enabled = onDownloadChapter != null,
                downloadStateProvider = downloadStateProvider,
                downloadProgressProvider = downloadProgressProvider,
                onClick = { onDownloadChapter?.invoke(it) },
            )
        } else {
            Spacer(
                modifier = Modifier.size(IconButtonTokens.StateLayerSize),
            )
        }
    }
}
