package com.example.rpgservermobile.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Stone950 = Color(0xFF09090B)
val Stone900 = Color(0xFF1C1917)
val Stone800 = Color(0xFF292524)
val Stone700 = Color(0xFF44403C)
val Stone300 = Color(0xFFD6D3D1)
val Stone100 = Color(0xFFF5F5F4)
val Amber400 = Color(0xFFFBBF24)
val Amber300 = Color(0xFFFDE68A)

private val RpgColorScheme = darkColorScheme(
    primary = Amber400,
    onPrimary = Stone950,
    background = Stone950,
    onBackground = Stone100,
    surface = Stone900,
    onSurface = Stone100,
    outline = Stone800
)

@Composable
fun RpgTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RpgColorScheme,
        content = content
    )
}
