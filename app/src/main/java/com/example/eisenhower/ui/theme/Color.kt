package com.example.eisenhower.ui.theme

import androidx.compose.ui.graphics.Color
import com.example.eisenhower.data.Quadrant

data class QuadrantColors(
    val accent: Color,
    val container: Color,
    val onContainer: Color
)

object QuadrantPalette {

    fun colorsFor(quadrant: Quadrant, dark: Boolean): QuadrantColors = when (quadrant) {
        Quadrant.DO_FIRST -> if (dark) {
            QuadrantColors(accent = Color(0xFFFFB4AB), container = Color(0xFF571A16), onContainer = Color(0xFFFFDAD6))
        } else {
            QuadrantColors(accent = Color(0xFFB3261E), container = Color(0xFFFFDAD6), onContainer = Color(0xFF410002))
        }

        Quadrant.SCHEDULE -> if (dark) {
            QuadrantColors(accent = Color(0xFFBCC8FF), container = Color(0xFF11295E), onContainer = Color(0xFFDDE1FF))
        } else {
            QuadrantColors(accent = Color(0xFF3F5AA9), container = Color(0xFFDDE1FF), onContainer = Color(0xFF001651))
        }

        Quadrant.DELEGATE -> if (dark) {
            QuadrantColors(accent = Color(0xFFFFC46A), container = Color(0xFF5E3A00), onContainer = Color(0xFFFFE3B8))
        } else {
            QuadrantColors(accent = Color(0xFF9A6200), container = Color(0xFFFFE3B8), onContainer = Color(0xFF2E1B00))
        }

        Quadrant.ELIMINATE -> if (dark) {
            QuadrantColors(accent = Color(0xFF97DFB0), container = Color(0xFF00421A), onContainer = Color(0xFFB8F1C8))
        } else {
            QuadrantColors(accent = Color(0xFF2F6B3F), container = Color(0xFFB8F1C8), onContainer = Color(0xFF00210D))
        }
    }
}

val DarkColorSchemeTopBar = Color(0xFF1C1B1F)
val LightColorSchemeTopBar = Color(0xFFF0EEF6)
