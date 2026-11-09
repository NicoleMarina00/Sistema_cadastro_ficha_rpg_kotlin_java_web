package com.example.rpgservermobile.ui.screens

import androidx.compose.runtime.Composable
import com.example.rpgservermobile.ui.theme.PersonagemScreen
import com.example.rpgservermobile.viewmodel.PersonagemViewModel

@Composable
fun PersonagensScreen(viewModel: PersonagemViewModel, onVoltar: () -> Unit) {
    PersonagemScreen(
        personagens = viewModel.personagens,
        racas = viewModel.racas,
        classes = viewModel.classes,
        armas = viewModel.armas,
        feiticos = viewModel.feiticos,
        onSalvar = { nome, forca, inteligencia, destreza, sabedoria, carisma, raca, classe, arma, feitico ->
            viewModel.criarPersonagem(nome, forca, inteligencia, destreza, sabedoria, carisma, raca, classe, arma, feitico)
        },
        onDeletar = { id ->
            viewModel.deletarPersonagem(id)
        },
        onVoltar = onVoltar
    )
}
