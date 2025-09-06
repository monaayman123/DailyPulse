package com.presentation.navigation

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    data object Home : Route

    @Serializable
    data class AddNewImageNote(
        val noteImagePath: String = ""
    ) : Route

    @Serializable
    data object AddNewNote : Route

    @Serializable
    data object NoteDetails : Route

    @Serializable
    data object ImageNote : Route

    @Serializable
    data object AudioNote : Route

    @Serializable
    data object DrawingNote : Route


}