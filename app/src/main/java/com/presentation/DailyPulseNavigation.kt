package com.presentation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.presentation.navigation.NavGraph

@SuppressLint("SuspiciousIndentation")
@Composable
fun AppContent() {
    val navController = rememberNavController()

        CompositionLocalProvider(LocalNavController provides navController) {
            NavGraph(navController = navController)
        }
}

val LocalNavController = staticCompositionLocalOf<NavHostController> {
    error("NavController not provided")
}
