package com.aarondm.gaincore.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.ui.graphics.vector.ImageVector

enum class Destination(val route: String, val label: String, val icon: ImageVector) {
    Home("home", "Inicio", Icons.Filled.Home),
    Routines("routines", "Rutinas", Icons.AutoMirrored.Filled.List),
    About("about", "Acerca de", Icons.Filled.Info)
}
