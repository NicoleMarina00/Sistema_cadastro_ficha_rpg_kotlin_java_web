package com.example.rpgservermobile.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.rpgservermobile.ui.components.RpgBottomNavigationBar
import com.example.rpgservermobile.ui.components.RpgTopAppBar
import com.example.rpgservermobile.ui.navigation.ScreenRoute
import com.example.rpgservermobile.ui.screens.CatalogoScreen
import com.example.rpgservermobile.ui.screens.InventarioScreen
import com.example.rpgservermobile.ui.screens.MesaDoMestreScreen
import com.example.rpgservermobile.ui.screens.PersonagensScreen
import com.example.rpgservermobile.viewmodel.PersonagemViewModel

@Composable
fun MainAppScreen() {
    val navController = rememberNavController()
    val personagensViewModel: PersonagemViewModel = viewModel()
    val catalogoViewModel: com.example.rpgservermobile.viewmodel.CatalogoViewModel = viewModel()

    Scaffold(
        topBar = { RpgTopAppBar() },
        bottomBar = { RpgBottomNavigationBar(navController = navController) },
        containerColor = Color(0xFF131313)
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFF131313))
        ) {
            NavHost(
                navController = navController,
                startDestination = ScreenRoute.Mesa.route
            ) {
                // 1. Tela Mesa do Mestre (Dashboard)
                composable(ScreenRoute.Mesa.route) {
                    MesaDoMestreScreen(
                        onNavigateToPersonagens = {
                            navController.navigate(ScreenRoute.Personagens.route) {
                                popUpTo(ScreenRoute.Mesa.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        onNavigateToCatalogo = {
                            navController.navigate(ScreenRoute.Catalogo.route) {
                                popUpTo(ScreenRoute.Mesa.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        onNavigateToInventario = {
                            navController.navigate(ScreenRoute.Inventario.route) {
                                popUpTo(ScreenRoute.Mesa.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        catalogoViewModel = catalogoViewModel
                    )
                }

                // 2. Tela Personagens & Atributos
                composable(ScreenRoute.Personagens.route) {
                    PersonagensScreen(
                        viewModel = personagensViewModel,
                        onVoltar = {
                            navController.popBackStack()
                        }
                    )
                }

                // 3. Tela Catálogo de Itens & Regras
                composable(ScreenRoute.Catalogo.route) {
                    CatalogoScreen(viewModel = catalogoViewModel)
                }

                // 4. Tela Inventário da Party
                composable(ScreenRoute.Inventario.route) {
                    InventarioScreen()
                }
            }
        }
    }
}
