package com.aarondm.gaincore.features.routines

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.aarondm.gaincore.core.ui.components.RoutineCard
import com.aarondm.gaincore.core.ui.theme.Spacing

private data class Routine(val name: String, val detail: String)

// Datos de ejemplo: en la Actividad 2 pasarán a un modelo con persistencia.
private val sampleRoutines = listOf(
    Routine("Empuje (pecho, hombro, tríceps)", "5 ejercicios · 60 min"),
    Routine("Tirón (espalda, bíceps)", "5 ejercicios · 55 min"),
    Routine("Pierna", "6 ejercicios · 70 min")
)

@Composable
fun RoutinesScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(Spacing.md),
        verticalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        items(sampleRoutines) { routine ->
            RoutineCard(title = routine.name, subtitle = routine.detail)
        }
    }
}
