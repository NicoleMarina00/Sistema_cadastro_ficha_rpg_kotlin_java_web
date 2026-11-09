package com.example.rpgservermobile.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.rpgservermobile.model.Personagem
import com.example.rpgservermobile.viewmodel.InventarioViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventarioScreen(viewModel: InventarioViewModel = viewModel()) {
    var tipoItem by remember { mutableStateOf("ARMA") }
    var selectedArmaName by remember { mutableStateOf("") }
    var selectedArmaId by remember { mutableStateOf(0) }

    var selectedArmaduraName by remember { mutableStateOf("") }
    var selectedArmaduraId by remember { mutableStateOf(0) }

    var selectedEscudoName by remember { mutableStateOf("") }
    var selectedEscudoId by remember { mutableStateOf(0) }

    var quantidadeStr by remember { mutableStateOf("1") }
    var personagemSelecionado by remember { mutableStateOf<Personagem?>(null) }

    var expandedTipo by remember { mutableStateOf(false) }
    var expandedItem by remember { mutableStateOf(false) }
    var expandedPersonagem by remember { mutableStateOf(false) }

    val tiposItem = listOf("ARMA", "ARMADURA", "ESCUDO")

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("INVENTÁRIO", color = Color(0xFFF59E0B), fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text("Inventário da Party", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Associe armas, armaduras ou escudos existentes no banco de dados a um personagem.", color = Color.Gray, fontSize = 13.sp)

            if (viewModel.errorMessage != null) {
                Spacer(Modifier.height(8.dp))
                Text(viewModel.errorMessage!!, color = Color.Red, fontSize = 12.sp)
            }
        }

        // Card de Novo Registro / Formulário de Inventário
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1B1B)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().border(1.dp, Color(0xFF2C2A29), RoundedCornerShape(12.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Novo registro", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)

                    // Dropdown Tipo de Item
                    ExposedDropdownMenuBox(
                        expanded = expandedTipo,
                        onExpandedChange = { expandedTipo = !expandedTipo },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedTextField(
                            value = tipoItem,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Tipo de item", color = Color.Gray) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedTipo) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFFF59E0B),
                                unfocusedBorderColor = Color.DarkGray,
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White
                            ),
                            modifier = Modifier.menuAnchor().fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = expandedTipo,
                            onDismissRequest = { expandedTipo = false },
                            modifier = Modifier.background(Color(0xFF252424))
                        ) {
                            tiposItem.forEach { tipo ->
                                DropdownMenuItem(
                                    text = { Text(tipo, color = Color.White) },
                                    onClick = {
                                        tipoItem = tipo
                                        expandedTipo = false
                                        selectedArmaName = ""
                                        selectedArmaduraName = ""
                                        selectedEscudoName = ""
                                    }
                                )
                            }
                        }
                    }

                    // Dropdown Item do Banco de Dados conforme o tipo selecionado
                    val itemNameDisplay = when (tipoItem) {
                        "ARMA" -> if (selectedArmaName.isNotBlank()) selectedArmaName else "Selecione a Arma"
                        "ARMADURA" -> if (selectedArmaduraName.isNotBlank()) selectedArmaduraName else "Selecione a Armadura"
                        else -> if (selectedEscudoName.isNotBlank()) selectedEscudoName else "Selecione o Escudo"
                    }

                    ExposedDropdownMenuBox(
                        expanded = expandedItem,
                        onExpandedChange = { expandedItem = !expandedItem },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedTextField(
                            value = itemNameDisplay,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Item do Catálogo", color = Color.Gray) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedItem) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFFF59E0B),
                                unfocusedBorderColor = Color.DarkGray,
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White
                            ),
                            modifier = Modifier.menuAnchor().fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = expandedItem,
                            onDismissRequest = { expandedItem = false },
                            modifier = Modifier.background(Color(0xFF252424))
                        ) {
                            when (tipoItem) {
                                "ARMA" -> {
                                    if (viewModel.armas.isEmpty()) {
                                        DropdownMenuItem(text = { Text("Nenhuma arma cadastrada no catálogo", color = Color.Gray) }, onClick = { expandedItem = false })
                                    } else {
                                        viewModel.armas.forEach { arma ->
                                            DropdownMenuItem(
                                                text = { Text("${arma.nome} (Ataque: ${arma.valorAtaque})", color = Color.White) },
                                                onClick = {
                                                    selectedArmaName = arma.nome
                                                    selectedArmaId = arma.id
                                                    expandedItem = false
                                                }
                                            )
                                        }
                                    }
                                }
                                "ARMADURA" -> {
                                    if (viewModel.armaduras.isEmpty()) {
                                        DropdownMenuItem(text = { Text("Nenhuma armadura cadastrada no catálogo", color = Color.Gray) }, onClick = { expandedItem = false })
                                    } else {
                                        viewModel.armaduras.forEach { armadura ->
                                            DropdownMenuItem(
                                                text = { Text("${armadura.nome} (Defesa: ${armadura.valorDefesa})", color = Color.White) },
                                                onClick = {
                                                    selectedArmaduraName = armadura.nome
                                                    selectedArmaduraId = armadura.id
                                                    expandedItem = false
                                                }
                                            )
                                        }
                                    }
                                }
                                "ESCUDO" -> {
                                    if (viewModel.escudos.isEmpty()) {
                                        DropdownMenuItem(text = { Text("Nenhum escudo cadastrado no catálogo", color = Color.Gray) }, onClick = { expandedItem = false })
                                    } else {
                                        viewModel.escudos.forEach { escudo ->
                                            DropdownMenuItem(
                                                text = { Text("${escudo.nome} (Defesa: ${escudo.valorDefesa})", color = Color.White) },
                                                onClick = {
                                                    selectedEscudoName = escudo.nome
                                                    selectedEscudoId = escudo.id
                                                    expandedItem = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Quantidade
                    OutlinedTextField(
                        value = quantidadeStr,
                        onValueChange = { quantidadeStr = it },
                        label = { Text("Quantidade", color = Color.Gray) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFF59E0B),
                            unfocusedBorderColor = Color.DarkGray,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Dropdown Personagem
                    val persDisplay = personagemSelecionado?.nome ?: "Selecione o Personagem"

                    ExposedDropdownMenuBox(
                        expanded = expandedPersonagem,
                        onExpandedChange = { expandedPersonagem = !expandedPersonagem },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedTextField(
                            value = persDisplay,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Personagem", color = Color.Gray) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedPersonagem) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFFF59E0B),
                                unfocusedBorderColor = Color.DarkGray,
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White
                            ),
                            modifier = Modifier.menuAnchor().fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = expandedPersonagem,
                            onDismissRequest = { expandedPersonagem = false },
                            modifier = Modifier.background(Color(0xFF252424))
                        ) {
                            if (viewModel.personagens.isEmpty()) {
                                DropdownMenuItem(
                                    text = { Text("Nenhum personagem cadastrado", color = Color.Gray) },
                                    onClick = { expandedPersonagem = false }
                                )
                            } else {
                                viewModel.personagens.forEach { pers ->
                                    DropdownMenuItem(
                                        text = { Text(pers.nome, color = Color.White) },
                                        onClick = {
                                            personagemSelecionado = pers
                                            expandedPersonagem = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(4.dp))

                    Button(
                        onClick = {
                            val qtd = quantidadeStr.toIntOrNull() ?: 1
                            if (personagemSelecionado == null) {
                                return@Button
                            }

                            val itemId: Int
                            val itemName: String
                            when (tipoItem) {
                                "ARMA" -> {
                                    itemId = selectedArmaId
                                    itemName = selectedArmaName
                                }
                                "ARMADURA" -> {
                                    itemId = selectedArmaduraId
                                    itemName = selectedArmaduraName
                                }
                                else -> {
                                    itemId = selectedEscudoId
                                    itemName = selectedEscudoName
                                }
                            }

                            if (itemId > 0 && itemName.isNotBlank()) {
                                viewModel.criarInventario(
                                    personagemSelecionado!!.id,
                                    personagemSelecionado!!.nome,
                                    tipoItem,
                                    itemId,
                                    itemName,
                                    qtd
                                )
                                quantidadeStr = "1"
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF59E0B)),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) {
                        Text("Salvar no Inventário", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        item {
            Text("ITENS NO INVENTÁRIO", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        if (viewModel.inventarios.isEmpty()) {
            item {
                Text("Nenhum item no inventário encontrado no servidor.", color = Color.Gray, fontSize = 13.sp)
            }
        } else {
            items(viewModel.inventarios) { inv ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1B1B)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth().border(1.dp, Color(0xFF2C2A29), RoundedCornerShape(10.dp))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Text(inv.nome ?: "Item", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.weight(1f))
                            Surface(color = Color(0xFF2A2213), shape = RoundedCornerShape(4.dp)) {
                                Text("Tipo: ${inv.tipoItem} | Qtd: ${inv.quantidade}", color = Color(0xFFF59E0B), fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        Text("Personagem: ${inv.personagemNome ?: "Desconhecido"} (ID Item: ${inv.itemId})", color = Color.Gray, fontSize = 13.sp)

                        Spacer(Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                            OutlinedButton(
                                onClick = { viewModel.deletarInventario(inv.id) },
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
    }
}
