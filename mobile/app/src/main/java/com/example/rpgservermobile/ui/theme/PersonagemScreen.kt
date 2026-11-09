package com.example.rpgservermobile.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rpgservermobile.model.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonagemScreen(
    personagens: List<Personagem>,
    racas: List<Raca>,
    classes: List<Classe>,
    armas: List<Arma>,
    feiticos: List<Feitico>,
    onSalvar: (String, Int, Int, Int, Int, Int, String, String, String, String) -> Unit,
    onDeletar: (Int) -> Unit,
    onVoltar: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var racaSelecionada by remember { mutableStateOf("") }
    var classeSelecionada by remember { mutableStateOf("") }
    var armaSelecionada by remember { mutableStateOf("") }
    var feiticoSelecionado by remember { mutableStateOf("") }

    var forca by remember { mutableStateOf(0) }
    var inteligencia by remember { mutableStateOf(0) }
    var destreza by remember { mutableStateOf(0) }
    var sabedoria by remember { mutableStateOf(0) }
    var carisma by remember { mutableStateOf(0) }

    var editingId by remember { mutableStateOf<Int?>(null) }

    val totalAtributos = forca + inteligencia + destreza + sabedoria + carisma
    val pontosRestantes = 20 - totalAtributos

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Stone950)
            .padding(16.dp)
    ) {
        // Botão Voltar
        TextButton(onClick = onVoltar) {
            Text("← Voltar ao Início", color = Amber400)
        }

        Text(
            text = "Personagens",
            color = Amber300,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Distribua até 20 pontos entre os atributos e selecione raça, classe, arma e feitiço.",
            color = Stone300,
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            item {
                // Card de Novo Registro / Formulário
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Stone900),
                    border = BorderStroke(1.dp, Stone800)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = if (editingId == null) "Novo registro de Personagem" else "Editar Personagem",
                            color = Stone100,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Contador de pontos restantes
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "$pontosRestantes",
                                color = Amber400,
                                fontSize = 48.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "pontos restantes",
                                color = Stone300,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Campo Nome
                        OutlinedTextField(
                            value = nome,
                            onValueChange = { nome = it },
                            label = { Text("Nome do Personagem", color = Stone300) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Amber400,
                                unfocusedBorderColor = Stone700,
                                focusedTextColor = Stone100,
                                unfocusedTextColor = Stone100,
                                cursorColor = Amber400
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Dropdown Raça
                        RpgDropdown(
                            label = "Raça",
                            items = racas,
                            selectedItem = racaSelecionada,
                            itemToString = { it.nome ?: "" },
                            onItemSelected = { racaSelecionada = it }
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Dropdown Classe
                        RpgDropdown(
                            label = "Classe",
                            items = classes,
                            selectedItem = classeSelecionada,
                            itemToString = { it.nome ?: "" },
                            onItemSelected = { classeSelecionada = it }
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Dropdown Arma
                        RpgDropdown(
                            label = "Arma",
                            items = armas,
                            selectedItem = armaSelecionada,
                            itemToString = { "${it.nome} (${it.valorAtaque})" },
                            onItemSelected = { armaSelecionada = it }
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Dropdown Feitiço
                        RpgDropdown(
                            label = "Feitiço",
                            items = feiticos,
                            selectedItem = feiticoSelecionado,
                            itemToString = { it.nome ?: "" },
                            onItemSelected = { feiticoSelecionado = it }
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Controles de Atributos (- e +)
                        AtributoControl("Força", forca) {
                            if (it > 0 || (it > 0 && totalAtributos < 20)) forca += it
                            else if (it < 0 && forca > 0) forca += it
                        }
                        AtributoControl("Inteligência", inteligencia) {
                            if (it < 0 && inteligencia > 0 || it > 0 && totalAtributos < 20) inteligencia += it
                        }
                        AtributoControl("Destreza", destreza) {
                            if (it < 0 && destreza > 0 || it > 0 && totalAtributos < 20) destreza += it
                        }
                        AtributoControl("Sabedoria", sabedoria) {
                            if (it < 0 && sabedoria > 0 || it > 0 && totalAtributos < 20) sabedoria += it
                        }
                        AtributoControl("Carisma", carisma) {
                            if (it < 0 && carisma > 0 || it > 0 && totalAtributos < 20) carisma += it
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Botão Salvar
                        Button(
                            onClick = {
                                if (nome.isNotBlank() && totalAtributos <= 20) {
                                    if (editingId != null) {
                                        onDeletar(editingId!!)
                                    }
                                    onSalvar(
                                        nome,
                                        forca,
                                        inteligencia,
                                        destreza,
                                        sabedoria,
                                        carisma,
                                        racaSelecionada,
                                        classeSelecionada,
                                        armaSelecionada,
                                        feiticoSelecionado
                                    )
                                    nome = ""
                                    racaSelecionada = ""
                                    classeSelecionada = ""
                                    armaSelecionada = ""
                                    feiticoSelecionado = ""
                                    forca = 0; inteligencia = 0; destreza = 0; sabedoria = 0; carisma = 0
                                    editingId = null
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Amber400),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Text(text = if (editingId == null) "Salvar" else "Atualizar", color = Stone950, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                    }
                }
            }

            // Lista de Registros Existentes
            item {
                Text(
                    text = "REGISTROS",
                    color = Stone300,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            items(personagens) { p ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Stone900),
                    border = BorderStroke(1.dp, Stone800),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(text = "#${p.id}", color = Amber400, fontSize = 12.sp)
                        Text(text = p.nome, color = Stone100, fontSize = 20.sp, fontWeight = FontWeight.Bold)

                        Spacer(modifier = Modifier.height(6.dp))
                        if (!p.racaJson.isNullOrBlank()) Text(text = "Raça: ${p.racaJson}", color = Stone300, fontSize = 14.sp)
                        if (!p.classeJson.isNullOrBlank()) Text(text = "Classe: ${p.classeJson}", color = Stone300, fontSize = 14.sp)
                        if (!p.armaJson.isNullOrBlank()) Text(text = "Arma: ${p.armaJson}", color = Stone300, fontSize = 14.sp)
                        if (!p.feiticoJson.isNullOrBlank()) Text(text = "Feitiço: ${p.feiticoJson}", color = Stone300, fontSize = 14.sp)

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Força: ${p.forca} | Int: ${p.inteligencia} | Des: ${p.destreza} | Sab: ${p.sabedoria} | Car: ${p.carisma}", color = Stone300, fontSize = 13.sp)

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = {
                                    editingId = p.id
                                    nome = p.nome
                                    racaSelecionada = p.racaJson ?: ""
                                    classeSelecionada = p.classeJson ?: ""
                                    armaSelecionada = p.armaJson ?: ""
                                    feiticoSelecionado = p.feiticoJson ?: ""
                                    forca = p.forca
                                    inteligencia = p.inteligencia
                                    destreza = p.destreza
                                    sabedoria = p.sabedoria
                                    carisma = p.carisma
                                },
                                border = BorderStroke(1.dp, Amber400),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Amber400)
                            ) {
                                Text("Editar")
                            }
                            OutlinedButton(
                                onClick = { onDeletar(p.id) },
                                border = BorderStroke(1.dp, Color(0xFF7F1D1D)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFFCA5A5))
                            ) {
                                Text("Excluir")
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> RpgDropdown(
    label: String,
    items: List<T>,
    selectedItem: String,
    itemToString: (T) -> String,
    onItemSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = selectedItem.ifBlank { "Selecione..." },
            onValueChange = {},
            readOnly = true,
            label = { Text(label, color = Stone300) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Amber400,
                unfocusedBorderColor = Stone700,
                focusedTextColor = Stone100,
                unfocusedTextColor = Stone100
            ),
            modifier = Modifier.menuAnchor().fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(Stone900)
        ) {
            DropdownMenuItem(
                text = { Text("Nenhum / Selecione", color = Stone300) },
                onClick = {
                    onItemSelected("")
                    expanded = false
                }
            )
            items.forEach { item ->
                val text = itemToString(item)
                DropdownMenuItem(
                    text = { Text(text, color = Stone100) },
                    onClick = {
                        onItemSelected(text)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun AtributoControl(label: String, valor: Int, onAjuste: (Int) -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Stone950),
        border = BorderStroke(1.dp, Stone800),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = label, color = Stone300, fontSize = 14.sp)

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .border(1.dp, Stone700, CircleShape)
                        .clickable { onAjuste(-1) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "−", color = Stone100, fontSize = 18.sp)
                }

                Text(
                    text = "$valor",
                    color = Stone100,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(20.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )

                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .border(1.dp, Stone700, CircleShape)
                        .clickable { onAjuste(1) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "+", color = Stone100, fontSize = 18.sp)
                }
            }
        }
    }
}
