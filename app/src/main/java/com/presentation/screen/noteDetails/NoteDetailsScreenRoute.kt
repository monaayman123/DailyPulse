package com.presentation.screen.noteDetails

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.presentation.navigation.Route

fun NavGraphBuilder.noteDetailsScreenRoute() {
    composable<Route.NoteDetails> {
        NoteDetailsScreen()
    }
}