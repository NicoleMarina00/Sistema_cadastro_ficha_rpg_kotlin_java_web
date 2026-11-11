package com.example.rpgservermobile.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.rpgservermobile.viewmodel.CatalogoViewModel
import com.example.rpgservermobile.viewmodel.MesaViewModel

data class ModuloHub(val titulo: String, val subtitulo: String, val badge: String, val icon: ImageVector)

@Composable
fun MesaDoMestreScreen(
    onNavigateToPersonagens: () -> Unit,
    onNavigateToCatalogo: () -> Unit,
    onNavigateToInventario: () -> Unit,
    catalogoViewModel: CatalogoViewModel,
    viewModel: MesaViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.carregarEstatisticas()
    }

    val modulos = listOf(
        ModuloHub("Personagens", "Ficha completa e atributos", "${viewModel.totalPersonagens} fichas", Icons.Outlined.Group),
        ModuloHub("Raças", "Habilidades ancestrais", "${viewModel.totalRacas} raças", Icons.Outlined.Fingerprint),
        ModuloHub("Classes", "Descrição e arquétipos", "${viewModel.totalClasses} classes", Icons.Outlined.MilitaryTech),
        ModuloHub("Armas", "Ataque e propriedades", "${viewModel.totalArmas} armas", Icons.Outlined.FitnessCenter),
        ModuloHub("Armaduras", "Peitorais e couro", "${viewModel.totalArmaduras} defesas", Icons.Outlined.Shield),
        ModuloHub("Escudos", "Broquéis e escudos", "${viewModel.totalEscudos} escudos", Icons.Outlined.Security),
        ModuloHub("Divindades", "Pantheon sagrado", "${viewModel.totalDivindades} divindades", Icons.Outlined.Brightness7),
        ModuloHub("Perícias", "Regras e bônus", "${viewModel.totalPericias} perícias", Icons.Outlined.Casino),
        ModuloHub("Feitiços", "Arcanos e divinos", "${viewModel.totalFeiticos} feitiços", Icons.Outlined.AutoStories),
        ModuloHub("Inventário", "Mochilas da mesa", "${viewModel.totalInventarios} itens", Icons.Outlined.Backpack)
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("RPG SERVER", color = Color(0xFFF59E0B), fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text("Painel Principal", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Controle de classes e objetos", color = Color.Gray, fontSize = 13.sp)
        }

        // Métricas rápidas reais
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatCard("${viewModel.totalPersonagens}", "FICHAS", Modifier.weight(1f))
                StatCard("${viewModel.totalArmas}", "ARMAS", Modifier.weight(1f))
                StatCard("${viewModel.totalFeiticos}", "FEITIÇOS", Modifier.weight(1f))
            }
        }

        // Botão Nova Ficha
        item {
            Button(
                onClick = onNavigateToPersonagens,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF59E0B)),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, tint = Color.Black)
                Spacer(Modifier.width(8.dp))
                Text("Nova Ficha Rápida", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }

        // Título do Hub de Módulos
        item {
            Text("Hub de Módulos (10 Seções)", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        // Cards dos Módulos em Grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                modulos.chunked(2).forEach { par ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        par.forEach { modulo ->
                            ModuloCard(
                                modulo = modulo,
                                modifier = Modifier.weight(1f).clickable {
                                    when (modulo.titulo) {
                                        "Personagens" -> onNavigateToPersonagens()
                                        "Inventário" -> onNavigateToInventario()
                                        else -> {
                                            catalogoViewModel.categoriaSelecionada = modulo.titulo
                                            onNavigateToCatalogo()
                                        }
                                    }
                                }
                            )
                        }
                        if (par.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(valor: String, rotulo: String, modifier: Modifier = Modifier) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1B1B)),
        shape = RoundedCornerShape(10.dp),
        modifier = modifier.border(1.dp, Color(0xFF2C2A29), RoundedCornerShape(10.dp))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(valor, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Black)
            Text(rotulo, color = Color(0xFFF59E0B), fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun ModuloCard(modulo: ModuloHub, modifier: Modifier = Modifier) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1B1B)),
        shape = RoundedCornerShape(10.dp),
        modifier = modifier.border(1.dp, Color(0xFF2C2A29), RoundedCornerShape(10.dp))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(modulo.icon, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(20.dp))
                Spacer(Modifier.weight(1f))
                Surface(
                    color = Color(0xFF292524),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        modulo.badge,
                        color = Color(0xFFF59E0B),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(modulo.titulo, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(modulo.subtitulo, color = Color.Gray, fontSize = 11.sp, maxLines = 1)
        }
    }
}
