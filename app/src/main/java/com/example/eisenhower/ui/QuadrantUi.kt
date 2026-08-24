package com.example.eisenhower.ui

import com.example.eisenhower.data.Quadrant
import com.example.eisenhower.ui.theme.QuadrantColors
import com.example.eisenhower.ui.theme.QuadrantPalette
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.foundation.isSystemInDarkTheme

data class QuadrantInfo(
    val title: String,
    val subtitle: String,
    val action: String
)

fun Quadrant.info(): QuadrantInfo = when (this) {
    Quadrant.DO_FIRST -> QuadrantInfo("Do First", "Urgent · Important", "Do it now")
    Quadrant.SCHEDULE -> QuadrantInfo("Schedule", "Not Urgent · Important", "Plan a time")
    Quadrant.DELEGATE -> QuadrantInfo("Delegate", "Urgent · Not Important", "Hand it off")
    Quadrant.ELIMINATE -> QuadrantInfo("Eliminate", "Not Urgent · Not Important", "Drop it")
}

@Composable
fun rememberQuadrantColors(quadrant: Quadrant): QuadrantColors {
    val dark = isSystemInDarkTheme()
    return remember(quadrant, dark) { QuadrantPalette.colorsFor(quadrant, dark) }
}
