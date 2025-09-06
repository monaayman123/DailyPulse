package com.presentation.screen.drawingNote

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.presentation.navigation.Route

fun NavGraphBuilder. drawingNoteScreenRoute (){
    composable<Route.DrawingNote> {
        DrawingNoteScreen()
    }
}
