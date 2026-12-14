package com.aarondm.gaincore.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.aarondm.gaincore.features.about.AboutScreen
import com.aarondm.gaincore.features.home.HomeScreen
import com.aarondm.gaincore.features.routines.RoutinesScreen

@Composable
fun GaincoreNavHost(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Destination.Home.route,
        modifier = modifier
    ) {
        composable(Destination.Home.route) { HomeScreen() }
        composable(Destination.Routines.route) { RoutinesScreen() }
        composable(Destination.About.route) { AboutScreen() }
    }
}
