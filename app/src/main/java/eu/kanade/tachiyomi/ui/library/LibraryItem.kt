package eu.kanade.tachiyomi.ui.library

import tachiyomi.domain.library.model.LibraryManga

data class LibraryItem(
    val libraryManga: LibraryManga,
    val downloadCount: Int,
    val unreadCount: Long,
    val isLocal: Boolean,
    val sourceName: String,
    val language: String,
    val badges: Badges,
    val hasUpdateError: Boolean = false,
) {
    val id: Long = libraryManga.id

    data class Badges(
        val downloadCount: Int,
        val unreadCount: Long,
        val sourceId: Long?,
        val isLocal: Boolean,
        val language: String,
        val showContentRating: Boolean,
    )
}
