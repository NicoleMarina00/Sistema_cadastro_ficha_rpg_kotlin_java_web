package com.example.rpgservermobile.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rpgservermobile.model.*
import com.example.rpgservermobile.network.RpgApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class InventarioViewModel : ViewModel() {
    var inventarios by mutableStateOf<List<Inventario>>(emptyList())
        private set
    var personagens by mutableStateOf<List<Personagem>>(emptyList())
        private set
    var armas by mutableStateOf<List<Arma>>(emptyList())
        private set
    var armaduras by mutableStateOf<List<Armadura>>(emptyList())
        private set
    var escudos by mutableStateOf<List<Escudo>>(emptyList())
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        carregarDados()
    }

    fun carregarDados() {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val api = RpgApiService.Factory.getInstance()
                    inventarios = api.listarInventarios().execute().body() ?: emptyList()
                    personagens = api.listarPersonagens().execute().body() ?: emptyList()
                    armas = api.listarArmas().execute().body() ?: emptyList()
                    armaduras = api.listarArmaduras().execute().body() ?: emptyList()
                    escudos = api.listarEscudos().execute().body() ?: emptyList()
                }
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao carregar inventários: ${e.message}"
            }
        }
    }

    fun criarInventario(
        personagemId: Int,
        personagemNome: String,
        tipoItem: String,
        itemId: Int,
        nomeItem: String,
        quantidade: Int
    ) {
        viewModelScope.launch {
            try {
                val inv = Inventario().apply {
                    this.personagemId = personagemId
                    this.personagemNome = personagemNome
                    this.tipoItem = tipoItem
                    this.itemId = itemId
                    this.nome = nomeItem
                    this.quantidade = quantidade
                }
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().criarInventario(inv).execute()
                    if (!response.isSuccessful) {
                        val errorBody = response.errorBody()?.string() ?: "Erro desconhecido"
                        throw Exception("HTTP ${response.code()}: $errorBody")
                    }
                }
                carregarDados()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao salvar inventário: ${e.message}"
            }
        }
    }

    fun deletarInventario(id: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().deletarInventario(id).execute()
                    if (!response.isSuccessful) {
                        val errorBody = response.errorBody()?.string() ?: "Erro desconhecido"
                        throw Exception("HTTP ${response.code()}: $errorBody")
                    }
                }
                carregarDados()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao deletar inventário: ${e.message}"
            }
        }
    }
}
