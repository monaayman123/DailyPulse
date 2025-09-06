package com.presentation.screen.AddNewNote

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.presentation.navigation.Route


fun NavGraphBuilder.addNewNoteScreenRoute() {
    composable<Route.AddNewNote>{
        AddNewNoteScreen()
    }
}
fun NavGraphBuilder.addNewImageNoteScreenRoute() {
    composable<Route.AddNewImageNote>{
        AddNewNoteScreen()
    }
}