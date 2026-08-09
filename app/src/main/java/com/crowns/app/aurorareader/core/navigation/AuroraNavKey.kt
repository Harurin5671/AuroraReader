package com.crowns.app.aurorareader.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface AuroraNavKey : NavKey {

    @Serializable
    data object Library : AuroraNavKey

    @Serializable
    data class Reader(
        val bookId: String
    ) : AuroraNavKey

    @Serializable
    data object Settings : AuroraNavKey
}