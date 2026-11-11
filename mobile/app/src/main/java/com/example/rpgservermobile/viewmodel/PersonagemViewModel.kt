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

class PersonagemViewModel : ViewModel() {
    var personagens by mutableStateOf<List<Personagem>>(emptyList())
        private set
    var racas by mutableStateOf<List<Raca>>(emptyList())
        private set
    var classes by mutableStateOf<List<Classe>>(emptyList())
        private set
    var armas by mutableStateOf<List<Arma>>(emptyList())
        private set
    var feiticos by mutableStateOf<List<Feitico>>(emptyList())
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
                    personagens = api.listarPersonagens().execute().body() ?: emptyList()
                    racas = api.listarRacas().execute().body() ?: emptyList()
                    classes = api.listarClasses().execute().body() ?: emptyList()
                    armas = api.listarArmas().execute().body() ?: emptyList()
                    feiticos = api.listarFeiticos().execute().body() ?: emptyList()
                }
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao carregar dados: ${e.message}"
            }
        }
    }

    fun criarPersonagem(
        nome: String,
        forca: Int,
        inteligencia: Int,
        destreza: Int,
        sabedoria: Int,
        carisma: Int,
        raca: String,
        classe: String,
        arma: String,
        feitico: String
    ) {
        viewModelScope.launch {
            try {
                val novo = Personagem().apply {
                    this.nome = nome
                    this.forca = forca
                    this.inteligencia = inteligencia
                    this.destreza = destreza
                    this.sabedoria = sabedoria
                    this.carisma = carisma
                    this.racaJson = raca
                    this.classeJson = classe
                    this.armaJson = arma
                    this.feiticoJson = feitico
                }
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().criarPersonagem(novo).execute()
                    if (!response.isSuccessful) {
                        val errorBody = response.errorBody()?.string() ?: "Erro desconhecido"
                        throw Exception("HTTP ${response.code()}: $errorBody")
                    }
                }
                carregarDados()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao salvar: ${e.message}"
            }
        }
    }

    fun deletarPersonagem(id: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().deletarPersonagem(id).execute()
                    if (!response.isSuccessful) {
                        val errorBody = response.errorBody()?.string() ?: "Erro desconhecido"
                        throw Exception("HTTP ${response.code()}: $errorBody")
                    }
                }
                carregarDados()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao deletar: ${e.message}"
            }
        }
    }
}
