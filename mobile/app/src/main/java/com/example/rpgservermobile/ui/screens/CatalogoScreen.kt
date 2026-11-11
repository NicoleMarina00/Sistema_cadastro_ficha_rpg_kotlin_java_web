package com.example.rpgservermobile.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.rpgservermobile.viewmodel.CatalogoViewModel

@Composable
fun CatalogoScreen(viewModel: CatalogoViewModel = viewModel()) {
    val categorias = listOf("Armas", "Armaduras", "Escudos", "Raças", "Classes", "Divindades", "Perícias", "Feitiços")
    val selecionada = viewModel.categoriaSelecionada
    var showDialog by remember { mutableStateOf(false) }
    var editingId by remember { mutableStateOf<Int?>(null) }

    var nomeInput by remember { mutableStateOf("") }
    var descricaoInput by remember { mutableStateOf("") }
    var extraInput by remember { mutableStateOf("") }

    Scaffold(
        containerColor = Color(0xFF131313),
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    editingId = null
                    nomeInput = ""
                    descricaoInput = ""
                    extraInput = ""
                    showDialog = true
                },
                containerColor = Color(0xFFF59E0B),
                contentColor = Color.Black
            ) {
                Icon(Icons.Default.Add, contentDescription = "Novo Item")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text("GRIMÓRIO & COMPÊNDIO", color = Color(0xFFF59E0B), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text("Catálogos", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Controle de classes e objetos", color = Color.Gray, fontSize = 13.sp)

                if (viewModel.errorMessage != null) {
                    Spacer(Modifier.height(8.dp))
                    Text(viewModel.errorMessage!!, color = Color.Red, fontSize = 12.sp)
                }
            }

            // Chips horizontais de filtro
            item {
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categorias.forEach { cat ->
                        val ativo = cat == selecionada
                        FilterChip(
                            selected = ativo,
                            onClick = { 
                                viewModel.categoriaSelecionada = cat
                            },
                            label = { Text(cat, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFFF59E0B),
                                selectedLabelColor = Color.Black,
                                containerColor = Color(0xFF1C1B1B),
                                labelColor = Color.LightGray
                            )
                        )
                    }
                }
            }

            // Exibição baseada na categoria selecionada
            when (selecionada) {
                "Armas" -> {
                    if (viewModel.armas.isEmpty()) {
                        item { Text("Nenhuma arma cadastrada no servidor.", color = Color.Gray) }
                    } else {
                        items(viewModel.armas) { arma ->
                            ItemCatalogoCard(
                                nome = arma.nome ?: "Sem Nome",
                                tipo = "ARMA",
                                efeito = "Ataque: ${arma.valorAtaque ?: "N/D"}",
                                descricao = arma.descricao ?: "Sem descrição",
                                onEditar = {
                                    editingId = arma.id
                                    nomeInput = arma.nome ?: ""
                                    descricaoInput = arma.descricao ?: ""
                                    extraInput = arma.valorAtaque ?: ""
                                    showDialog = true
                                },
                                onDeletar = { viewModel.deletarArma(arma.id) }
                            )
                        }
                    }
                }
                "Armaduras" -> {
                    if (viewModel.armaduras.isEmpty()) {
                        item { Text("Nenhuma armadura cadastrada no servidor.", color = Color.Gray) }
                    } else {
                        items(viewModel.armaduras) { armadura ->
                            ItemCatalogoCard(
                                nome = armadura.nome ?: "Sem Nome",
                                tipo = "ARMADURA",
                                efeito = "Defesa: ${armadura.valorDefesa ?: "N/D"}",
                                descricao = armadura.descricao ?: "Sem descrição",
                                onEditar = {
                                    editingId = armadura.id
                                    nomeInput = armadura.nome ?: ""
                                    descricaoInput = armadura.descricao ?: ""
                                    extraInput = armadura.valorDefesa ?: ""
                                    showDialog = true
                                },
                                onDeletar = { viewModel.deletarArmadura(armadura.id) }
                            )
                        }
                    }
                }
                "Escudos" -> {
                    if (viewModel.escudos.isEmpty()) {
                        item { Text("Nenhum escudo cadastrado no servidor.", color = Color.Gray) }
                    } else {
                        items(viewModel.escudos) { escudo ->
                            ItemCatalogoCard(
                                nome = escudo.nome ?: "Sem Nome",
                                tipo = "ESCUDO",
                                efeito = "Defesa: ${escudo.valorDefesa ?: "N/D"}",
                                descricao = escudo.descricao ?: "Sem descrição",
                                onEditar = {
                                    editingId = escudo.id
                                    nomeInput = escudo.nome ?: ""
                                    descricaoInput = escudo.descricao ?: ""
                                    extraInput = escudo.valorDefesa ?: ""
                                    showDialog = true
                                },
                                onDeletar = { viewModel.deletarEscudo(escudo.id) }
                            )
                        }
                    }
                }
                "Raças" -> {
                    if (viewModel.racas.isEmpty()) {
                        item { Text("Nenhuma raça cadastrada no servidor.", color = Color.Gray) }
                    } else {
                        items(viewModel.racas) { raca ->
                            ItemCatalogoCard(
                                nome = raca.nome ?: "Sem Nome",
                                tipo = "RAÇA",
                                efeito = raca.habilidade ?: "Habilidade",
                                descricao = raca.descricao ?: "Sem descrição",
                                onEditar = {
                                    editingId = raca.id
                                    nomeInput = raca.nome ?: ""
                                    descricaoInput = raca.descricao ?: ""
                                    extraInput = raca.habilidade ?: ""
                                    showDialog = true
                                },
                                onDeletar = { viewModel.deletarRaca(raca.id) }
                            )
                        }
                    }
                }
                "Classes" -> {
                    if (viewModel.classes.isEmpty()) {
                        item { Text("Nenhuma classe cadastrada no servidor.", color = Color.Gray) }
                    } else {
                        items(viewModel.classes) { classe ->
                            ItemCatalogoCard(
                                nome = classe.nome ?: "Sem Nome",
                                tipo = "CLASSE",
                                efeito = "Arquétipo",
                                descricao = classe.descricao ?: "Sem descrição",
                                onEditar = {
                                    editingId = classe.id
                                    nomeInput = classe.nome ?: ""
                                    descricaoInput = classe.descricao ?: ""
                                    extraInput = ""
                                    showDialog = true
                                },
                                onDeletar = { viewModel.deletarClasse(classe.id) }
                            )
                        }
                    }
                }
                "Divindades" -> {
                    if (viewModel.divindades.isEmpty()) {
                        item { Text("Nenhuma divindade cadastrada no servidor.", color = Color.Gray) }
                    } else {
                        items(viewModel.divindades) { div ->
                            ItemCatalogoCard(
                                nome = div.nome ?: "Sem Nome",
                                tipo = "DIVINDADE",
                                efeito = "Pantheon",
                                descricao = div.descricao ?: "Sem descrição",
                                onEditar = {
                                    editingId = div.id
                                    nomeInput = div.nome ?: ""
                                    descricaoInput = div.descricao ?: ""
                                    extraInput = ""
                                    showDialog = true
                                },
                                onDeletar = { viewModel.deletarDivindade(div.id) }
                            )
                        }
                    }
                }
                "Perícias" -> {
                    if (viewModel.pericias.isEmpty()) {
                        item { Text("Nenhuma perícia cadastrada no servidor.", color = Color.Gray) }
                    } else {
                        items(viewModel.pericias) { pericia ->
                            ItemCatalogoCard(
                                nome = pericia.nome ?: "Sem Nome",
                                tipo = "PERÍCIA",
                                efeito = "Teste",
                                descricao = pericia.descricao ?: "Sem descrição",
                                onEditar = {
                                    editingId = pericia.id
                                    nomeInput = pericia.nome ?: ""
                                    descricaoInput = pericia.descricao ?: ""
                                    extraInput = ""
                                    showDialog = true
                                },
                                onDeletar = { viewModel.deletarPericia(pericia.id) }
                            )
                        }
                    }
                }
                "Feitiços" -> {
                    if (viewModel.feiticos.isEmpty()) {
                        item { Text("Nenhum feitiço cadastrado no servidor.", color = Color.Gray) }
                    } else {
                        items(viewModel.feiticos) { feitico ->
                            ItemCatalogoCard(
                                nome = feitico.nome ?: "Sem Nome",
                                tipo = "FEITIÇO",
                                efeito = "Magia",
                                descricao = feitico.descricao ?: "Sem descrição",
                                onEditar = {
                                    editingId = feitico.id
                                    nomeInput = feitico.nome ?: ""
                                    descricaoInput = feitico.descricao ?: ""
                                    extraInput = ""
                                    showDialog = true
                                },
                                onDeletar = { viewModel.deletarFeitico(feitico.id) }
                            )
                        }
                    }
                }
            }
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                containerColor = Color(0xFF1C1B1B),
                title = { Text(if (editingId == null) "Cadastrar $selecionada" else "Editar $selecionada", color = Color.White) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = nomeInput,
                            onValueChange = { nomeInput = it },
                            label = { Text("Nome", color = Color.Gray) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFFF59E0B),
                                unfocusedBorderColor = Color.DarkGray,
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White
                            )
                        )
                        OutlinedTextField(
                            value = descricaoInput,
                            onValueChange = { descricaoInput = it },
                            label = { Text("Descrição", color = Color.Gray) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFFF59E0B),
                                unfocusedBorderColor = Color.DarkGray,
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White
                            )
                        )

                        when (selecionada) {
                            "Armas" -> {
                                OutlinedTextField(
                                    value = extraInput,
                                    onValueChange = { extraInput = it },
                                    label = { Text("Valor de Ataque (ex: +4)", color = Color.Gray) },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Color(0xFFF59E0B),
                                        unfocusedBorderColor = Color.DarkGray,
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White
                                    )
                                )
                            }
                            "Armaduras", "Escudos" -> {
                                OutlinedTextField(
                                    value = extraInput,
                                    onValueChange = { extraInput = it },
                                    label = { Text("Valor de Defesa (ex: +6)", color = Color.Gray) },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Color(0xFFF59E0B),
                                        unfocusedBorderColor = Color.DarkGray,
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White
                                    )
                                )
                            }
                            "Raças" -> {
                                OutlinedTextField(
                                    value = extraInput,
                                    onValueChange = { extraInput = it },
                                    label = { Text("Habilidade Ancestral", color = Color.Gray) },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Color(0xFFF59E0B),
                                        unfocusedBorderColor = Color.DarkGray,
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White
                                    )
                                )
                            }
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (nomeInput.isNotBlank()) {
                                if (editingId != null) {
                                    when (selecionada) {
                                        "Armas" -> { viewModel.deletarArma(editingId!!); viewModel.criarArma(nomeInput, descricaoInput, extraInput) }
                                        "Armaduras" -> { viewModel.deletarArmadura(editingId!!); viewModel.criarArmadura(nomeInput, descricaoInput, extraInput) }
                                        "Escudos" -> { viewModel.deletarEscudo(editingId!!); viewModel.criarEscudo(nomeInput, descricaoInput, extraInput) }
                                        "Raças" -> { viewModel.deletarRaca(editingId!!); viewModel.criarRaca(nomeInput, descricaoInput, extraInput) }
                                        "Classes" -> { viewModel.deletarClasse(editingId!!); viewModel.criarClasse(nomeInput, descricaoInput) }
                                        "Divindades" -> { viewModel.deletarDivindade(editingId!!); viewModel.criarDivindade(nomeInput, descricaoInput) }
                                        "Perícias" -> { viewModel.deletarPericia(editingId!!); viewModel.criarPericia(nomeInput, descricaoInput) }
                                        "Feitiços" -> { viewModel.deletarFeitico(editingId!!); viewModel.criarFeitico(nomeInput, descricaoInput) }
                                    }
                                } else {
                                    when (selecionada) {
                                        "Armas" -> viewModel.criarArma(nomeInput, descricaoInput, extraInput)
                                        "Armaduras" -> viewModel.criarArmadura(nomeInput, descricaoInput, extraInput)
                                        "Escudos" -> viewModel.criarEscudo(nomeInput, descricaoInput, extraInput)
                                        "Raças" -> viewModel.criarRaca(nomeInput, descricaoInput, extraInput)
                                        "Classes" -> viewModel.criarClasse(nomeInput, descricaoInput)
                                        "Divindades" -> viewModel.criarDivindade(nomeInput, descricaoInput)
                                        "Perícias" -> viewModel.criarPericia(nomeInput, descricaoInput)
                                        "Feitiços" -> viewModel.criarFeitico(nomeInput, descricaoInput)
                                    }
                                }
                                showDialog = false
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF59E0B))
                    ) {
                        Text("Salvar", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text("Cancelar", color = Color.Gray)
                    }
                }
            )
        }
    }
}

@Composable
fun ItemCatalogoCard(
    nome: String,
    tipo: String,
    efeito: String,
    descricao: String,
    onEditar: () -> Unit,
    onDeletar: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1B1B)),
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.fillMaxWidth().border(1.dp, Color(0xFF2C2A29), RoundedCornerShape(10.dp))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(nome, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.weight(1f))
                Surface(color = Color(0xFF2A2213), shape = RoundedCornerShape(4.dp)) {
                    Text(tipo, color = Color(0xFFF59E0B), fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                }
                Spacer(Modifier.width(6.dp))
                Surface(color = Color(0xFF1E3A8A), shape = RoundedCornerShape(4.dp)) {
                    Text(efeito, color = Color(0xFF93C5FD), fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                }
            }
            Spacer(Modifier.height(6.dp))
            Text(descricao, color = Color.Gray, fontSize = 13.sp)

            Spacer(Modifier.height(10.dp))
            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = onEditar,
                        border = BorderStroke(1.dp, Color(0xFFF59E0B)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFF59E0B))
                    ) {
                        Text("Editar", fontSize = 12.sp)
                    }
                    OutlinedButton(
                        onClick = onDeletar,
                        border = BorderStroke(1.dp, Color(0xFF7F1D1D)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFFCA5A5))
                    ) {
                        Text("Excluir", fontSize = 12.sp)
                    }
                }
            }
        }
    }
}
