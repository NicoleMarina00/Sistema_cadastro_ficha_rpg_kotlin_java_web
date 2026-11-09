package com.example.rpgservermobile.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Backpack
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.ui.graphics.vector.ImageVector

sealed class ScreenRoute(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Mesa : ScreenRoute(
        route = "mesa",
        title = "Mesa",
        icon = Icons.Outlined.Shield
    )

    object Personagens : ScreenRoute(
        route = "personagens",
        title = "Personagens",
        icon = Icons.Outlined.Group
    )

    object Catalogo : ScreenRoute(
        route = "catalogo",
        title = "Catálogo",
        icon = Icons.Outlined.AutoStories
    )

    object Inventario : ScreenRoute(
        route = "inventario",
        title = "Inventário",
        icon = Icons.Outlined.Backpack
    )

    companion object {
        val items = listOf(Mesa, Personagens, Catalogo, Inventario)
    }
}
