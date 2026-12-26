# Changelog

All notable changes to this repository will be documented in this file.

> [!NOTE]
> Keep in mind that the commit SHA may changed each time I do a rebase, so the tagged release may not be accurate.

The format is a modified version of [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this repository don't fucking care for [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

- `Added` - for new features.
- `Changed ` - for changes in existing functionality.
- `Improved` - for enhancement or optimization in existing functionality.
- `Removed` - for currently removed features.
- `Fixed` - for any bug fixes.
- `Other` - for technical stuff.

### Added
- Add Holiday theme
- Add setting for extensions auto-update
- Add display failed update mark badge to library
- Add a scrollbar to the download queue
- Add failed updates screen
- Add chapter search to MangaScreen and Reader
- Add autoscroll
- Add automatic webtoon detection
- Add back Download All chapters dropdown option
- Add grouped multi-chapter download notifications
- Add interactive Cloudflare challenge dialog
- Add option to skip removal confirmation dialog
- Add root silent installer option
- Add option to clear update history on the Updates page
- Add source search functionality to the migration page
- Add custom manga title
- Add Yokai inspired theme
- Add configurable position for continue reading FAB
- Add Gruvbox theme
- Add hide implementation in edit categories
- Add a custom DNS over HTTPS provider
- Add option to group multiple chapters of an entry
- Add options to delete history in time range
- Add delete temporary files action to download queue
- Add Spooky theme
- Add display chapter number in the continue reading button
- Add Retro theme
- Add mass uninstall orphaned extension button
- Add extension stores toggle switch
- Add download count library sorting
- Add notify skipped entries with manual library update
- Add display source icon in library manga cover
- Add resume history from last seen page
- Add 3 hours auto backup schedule
- Add a custom brightness toggle to the reader bottom bar
- Add retry on throttled GET requests with backoff
- Add jump to page from reader navigators
- Add backup retention setting
- Add global search history
- Add setting to hide Last Used sources section
- Add the Keiyoushi extension store by default
- Add parallel chapters download
- Add Gotham theme
- Add dynamic theme support for older android
- Add direct filesystem storage bypassing SAF picker
- Add onboarding permissions request on permissions step

### Changed
- Change default reading mode to Vertical
- Sort pages before writing CBZ files
- Change Downloaded only and Incognito mode banner to clickable
- Hide disabled sources from migration destination choices
- Show origin source and latest chapter during migration
- Change render images in descriptions default to false
- Change manga display mode default to comfortable grid
- Refactor floating bottom navigation
- Revert Remove the option to split tall images when downloading
- Suppress null-object warning in download notifications
- Changed app update check to no more than once a week
- Hide statistics screen from more tab
- Change storage root and download directory handling fallback
- Change trustExtension default to trusted
- Change the update logic to be more accurate
- Change custom brightness value watcher behaviour when disabled
- Change bookmark from reader top bar to bottom bar
- Refactor Pinned Only toggle for global search
- Revert "Show a wavy progress ring while a chapter downloads"
- Change Smart Update feature default to off
- Rebrand fork
- Update workflows

### Improved
- Improve automatic webtoon detection
- Improve backup duplicated files handling
- Improve null safety and header handling in WebViewUtil
- Improve reading position to also save for long-strip
- Improve performance by reducing unnecessary media scanning

### Removed
- Remove dead DoH Mullvad provider
- Remove authentication from content-warning preferences
- Remove unread dot indicator from chapter and updates lists
- Remove configuration options to e-ink page flashes
- Revert reader tap-zone scroll suppression
- Remove discord bloat
- Remove unused Installation Id feature
- Remove Conscrypt bloat
- Remove support us screen
- Remove updates and downloads notification warning
- Remove firebase dependencies
- Remove the WebGPU reader and go back to the old image decoder

### Fixed
- Fix snackbar offset on screens without FAB
- Fix bulk download actions not resuming paused download queue
- Fix bottom action bar flashing during exit animation
- Fix search filters reusing the previous query
- Fix settings search highlighting for duplicate preference titles
- Fix preference search highlighting when groups are hidden
- Fix queued downloads and retry stalled worker starts
- Fix rich text and glance widget compiler warning
- Fix splash lag on Android 12 and below
- Fix default category download exclusion
- Fix chapter transition preference
- Fix shizuku related installation
