package com.crowns.app.aurorareader.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.crowns.app.aurorareader.feature.library.LibraryScreen
import com.crowns.app.aurorareader.feature.reader.ReaderScreen
import com.crowns.app.aurorareader.feature.settings.SettingsScreen

@Composable
fun AuroraNavHost() {
    val backStack = rememberNavBackStack(AuroraNavKey.Library)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeAt(backStack.size - 1) },
        entryProvider = entryProvider {
            entry<AuroraNavKey.Library> {
                LibraryScreen(
                    onNavigateToReader = { bookId ->
                        backStack.add(AuroraNavKey.Reader(bookId))
                    },
                    onNavigateToSettings = {
                        backStack.add(AuroraNavKey.Settings)
                    }
                )
            }
            entry<AuroraNavKey.Reader> { key ->
                ReaderScreen(
                    bookId = key.bookId,
                    onBack = { backStack.removeAt(backStack.size - 1) }
                )
            }
            entry<AuroraNavKey.Settings> {
                SettingsScreen(
                    onBack = { backStack.removeAt(backStack.size - 1) }
                )
            }
        }
    )
}

