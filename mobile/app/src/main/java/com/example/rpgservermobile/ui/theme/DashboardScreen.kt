package com.example.rpgservermobile.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class CatalogItem(val title: String, val description: String, val count: String)

@Composable
fun DashboardScreen(onSelectCategory: (String) -> Unit) {
    val categorias = listOf(
        CatalogItem("Personagens", "Ficha completa, atributos e escolhas.", "1 registro"),
        CatalogItem("Raças", "Nome, descrição e habilidade.", "1 registro"),
        CatalogItem("Classes", "Nome e descrição da classe.", "1 registro"),
        CatalogItem("Armas", "Ataque, nome e descrição.", "1 registro"),
        CatalogItem("Armaduras", "Defesa, nome e descrição.", "0 registros"),
        CatalogItem("Escudos", "Defesa, nome e descrição.", "0 registros"),
        CatalogItem("Divindades", "Nome e descrição.", "0 registros"),
        CatalogItem("Perícias", "Nome e descrição.", "0 registros"),
        CatalogItem("Feitiços", "Nome e descrição.", "0 registros"),
        CatalogItem("Inventário", "Itens e quantidades por personagem.", "0 registros")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Stone950)
            .padding(16.dp)
    ) {
        // Título do app
        Text(
            text = "RpgServer",
            color = Amber300,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Barra de navegação horizontal (pills)
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val tabs = listOf("Início", "Personagens", "Raças", "Classes", "Armas", "Armaduras", "Escudos", "Divindades", "Perícias", "Feitiços", "Inventário")
            tabs.forEachIndexed { index, tab ->
                val isSelected = index == 0
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(if (isSelected) Amber400 else Stone900)
                        .border(1.dp, if (isSelected) Amber400 else Stone800, RoundedCornerShape(50))
                        .clickable { if (tab != "Início") onSelectCategory(tab) }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = tab,
                        color = if (isSelected) Stone950 else Stone300,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        // Seção "Mesa do Mestre"
        Text(
            text = "Mesa do mestre",
            color = Amber300,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Cadastre raças, classes, equipamento e personagens. Tudo aqui fala com a API do servidor.",
            color = Stone300,
            fontSize = 14.sp,
            modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
        )

        // Grid de Cartões (igual à web)
        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(categorias) { item ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Stone900),
                    border = BorderStroke(1.dp, Stone800),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectCategory(item.title) }
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = item.count.uppercase(),
                            color = Amber400,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.title,
                            color = Stone100,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.description,
                            color = Stone300,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}
