package com.example.rpgapp.ui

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rpgapp.model.Personagem
import com.example.rpgapp.ui.theme.*

@Composable
fun PersonagemScreen(
    personagens: List<Personagem>,
    onSalvar: (String, Int, Int, Int, Int, Int) -> Unit,
    onDeletar: (Int) -> Unit,
    onVoltar: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var forca by remember { mutableStateOf(0) }
    var inteligencia by remember { mutableStateOf(0) }
    var destreza by remember { mutableStateOf(0) }
    var sabedoria by remember { mutableStateOf(0) }
    var carisma by remember { mutableStateOf(0) }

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
            text = "Distribua até 20 pontos entre força, inteligência, destreza, sabedoria e carisma.",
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
                            text = "Novo registro",
                            color = Stone100,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Contador de pontos restantes (igual à web)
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
                            label = { Text("Nome", color = Stone300) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Amber400,
                                unfocusedBorderColor = Stone700,
                                focusedTextColor = Stone100,
                                unfocusedTextColor = Stone100,
                                cursorColor = Amber400
                            ),
                            modifier = Modifier.fillMaxWidth()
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

                        // Botão Salvar (Amarelo idêntico à web)
                        Button(
                            onClick = {
                                if (nome.isNotBlank() && totalAtributos <= 20) {
                                    onSalvar(nome, forca, inteligencia, destreza, sabedoria, carisma)
                                    nome = ""
                                    forca = 0; inteligencia = 0; destreza = 0; sabedoria = 0; carisma = 0
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Amber400),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Text(text = "Salvar", color = Stone950, fontWeight = FontWeight.Bold, fontSize = 16.sp)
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

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Força: ${p.forca}", color = Stone300, fontSize = 14.sp)
                        Text(text = "Inteligência: ${p.inteligencia}", color = Stone300, fontSize = 14.sp)
                        Text(text = "Destreza: ${p.destreza}", color = Stone300, fontSize = 14.sp)
                        Text(text = "Sabedoria: ${p.sabedoria}", color = Stone300, fontSize = 14.sp)
                        Text(text = "Carisma: ${p.carisma}", color = Stone300, fontSize = 14.sp)

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = { /* Ação de editar */ },
                                border = BorderStroke(1.dp, Stone700),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Stone100)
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
