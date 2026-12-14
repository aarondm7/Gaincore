package com.aarondm.gaincore.features.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.aarondm.gaincore.core.ui.theme.Spacing

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(Spacing.md),
        verticalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        Text(text = "Bienvenido a Gaincore", style = MaterialTheme.typography.headlineMedium)
        Text(
            text = "Registra tus entrenamientos y consulta tu progreso.",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
