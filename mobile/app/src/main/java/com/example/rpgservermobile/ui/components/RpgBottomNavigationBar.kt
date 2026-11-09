package com.example.rpgservermobile.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.rpgservermobile.ui.navigation.ScreenRoute

val AmberPrimary = Color(0xFFF59E0B)
val BottomBarBg = Color(0xFF131313)
val BorderDark = Color(0xFF232222)
val TextInactive = Color(0xFF78716C)

@Composable
fun RpgBottomNavigationBar(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(
        containerColor = BottomBarBg,
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = BorderDark),
        tonalElevation = 8.dp
    ) {
        ScreenRoute.items.forEach { screen ->
            val selected = currentRoute == screen.route

            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (currentRoute != screen.route) {
                        navController.navigate(screen.route) {
                            popUpTo(ScreenRoute.Mesa.route) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = screen.title
                    )
                },
                label = {
                    Text(
                        text = screen.title,
                        fontSize = 11.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AmberPrimary,
                    selectedTextColor = AmberPrimary,
                    indicatorColor = Color(0xFF2A2213),
                    unselectedIconColor = TextInactive,
                    unselectedTextColor = TextInactive
                )
            )
        }
    }
}
