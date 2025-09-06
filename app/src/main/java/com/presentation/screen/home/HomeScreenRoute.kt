package com.presentation.screen.home

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.presentation.navigation.Route
import com.presentation.screen.noteDetails.NoteDetailsScreen

fun NavGraphBuilder.homeScreenRoute() {
    composable<Route.Home> {
      HomeScreen()
    }
}