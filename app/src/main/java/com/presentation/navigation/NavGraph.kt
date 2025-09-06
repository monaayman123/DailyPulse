package com.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.presentation.screen.AddNewNote.addNewImageNoteScreenRoute
import com.presentation.screen.AddNewNote.addNewNoteScreenRoute
import com.presentation.screen.drawingNote.drawingNoteScreenRoute
import com.presentation.screen.home.homeScreenRoute
import com.presentation.screen.noteDetails.noteDetailsScreenRoute

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: Route = Route.Home,
) {
    NavHost(navController = navController, startDestination = startDestination){
        addNewNoteScreenRoute()
        homeScreenRoute()
        noteDetailsScreenRoute()
        drawingNoteScreenRoute()
        addNewImageNoteScreenRoute()


    }
}