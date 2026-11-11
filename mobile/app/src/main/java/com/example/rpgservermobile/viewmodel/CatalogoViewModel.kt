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

class CatalogoViewModel : ViewModel() {
    var armas by mutableStateOf<List<Arma>>(emptyList())
        private set
    var armaduras by mutableStateOf<List<Armadura>>(emptyList())
        private set
    var escudos by mutableStateOf<List<Escudo>>(emptyList())
        private set
    var racas by mutableStateOf<List<Raca>>(emptyList())
        private set
    var classes by mutableStateOf<List<Classe>>(emptyList())
        private set
    var divindades by mutableStateOf<List<Divindade>>(emptyList())
        private set
    var pericias by mutableStateOf<List<Pericia>>(emptyList())
        private set
    var feiticos by mutableStateOf<List<Feitico>>(emptyList())
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var categoriaSelecionada by mutableStateOf("Armas")

    init {
        carregarTudo()
    }

    fun carregarTudo() {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val api = RpgApiService.Factory.getInstance()
                    armas = api.listarArmas().execute().body() ?: emptyList()
                    armaduras = api.listarArmaduras().execute().body() ?: emptyList()
                    escudos = api.listarEscudos().execute().body() ?: emptyList()
                    racas = api.listarRacas().execute().body() ?: emptyList()
                    classes = api.listarClasses().execute().body() ?: emptyList()
                    divindades = api.listarDivindades().execute().body() ?: emptyList()
                    pericias = api.listarPericias().execute().body() ?: emptyList()
                    feiticos = api.listarFeiticos().execute().body() ?: emptyList()
                }
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao carregar catálogo: ${e.message}"
            }
        }
    }

    private fun validateResponse(response: retrofit2.Response<*>, actionDesc: String) {
        if (!response.isSuccessful) {
            val errorBody = response.errorBody()?.string() ?: "Erro desconhecido"
            throw Exception("Falha ao $actionDesc (HTTP ${response.code()}): $errorBody")
        }
    }

    fun criarArma(nome: String, descricao: String, valorAtaque: String) {
        viewModelScope.launch {
            try {
                val item = Arma().apply {
                    this.nome = nome
                    this.descricao = descricao
                    this.valorAtaque = valorAtaque
                }
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().criarArma(item).execute()
                    validateResponse(response, "criar arma")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao criar arma: ${e.message}"
            }
        }
    }

    fun deletarArma(id: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().deletarArma(id).execute()
                    validateResponse(response, "deletar arma")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao deletar arma: ${e.message}"
            }
        }
    }

    fun criarArmadura(nome: String, descricao: String, valorDefesa: String) {
        viewModelScope.launch {
            try {
                val item = Armadura().apply {
                    this.nome = nome
                    this.descricao = descricao
                    this.valorDefesa = valorDefesa
                }
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().criarArmadura(item).execute()
                    validateResponse(response, "criar armadura")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao criar armadura: ${e.message}"
            }
        }
    }

    fun deletarArmadura(id: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().deletarArmadura(id).execute()
                    validateResponse(response, "deletar armadura")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao deletar armadura: ${e.message}"
            }
        }
    }

    fun criarEscudo(nome: String, descricao: String, valorDefesa: String) {
        viewModelScope.launch {
            try {
                val item = Escudo().apply {
                    this.nome = nome
                    this.descricao = descricao
                    this.valorDefesa = valorDefesa
                }
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().criarEscudo(item).execute()
                    validateResponse(response, "criar escudo")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao criar escudo: ${e.message}"
            }
        }
    }

    fun deletarEscudo(id: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().deletarEscudo(id).execute()
                    validateResponse(response, "deletar escudo")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao deletar escudo: ${e.message}"
            }
        }
    }

    fun criarRaca(nome: String, descricao: String, habilidade: String) {
        viewModelScope.launch {
            try {
                val item = Raca().apply {
                    this.nome = nome
                    this.descricao = descricao
                    this.habilidade = habilidade
                }
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().criarRaca(item).execute()
                    validateResponse(response, "criar raça")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao criar raça: ${e.message}"
            }
        }
    }

    fun deletarRaca(id: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().deletarRaca(id).execute()
                    validateResponse(response, "deletar raça")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao deletar raça: ${e.message}"
            }
        }
    }

    fun criarClasse(nome: String, descricao: String) {
        viewModelScope.launch {
            try {
                val item = Classe().apply {
                    this.nome = nome
                    this.descricao = descricao
                }
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().criarClasse(item).execute()
                    validateResponse(response, "criar classe")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao criar classe: ${e.message}"
            }
        }
    }

    fun deletarClasse(id: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().deletarClasse(id).execute()
                    validateResponse(response, "deletar classe")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao deletar classe: ${e.message}"
            }
        }
    }

    fun criarDivindade(nome: String, descricao: String) {
        viewModelScope.launch {
            try {
                val item = Divindade().apply {
                    this.nome = nome
                    this.descricao = descricao
                }
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().criarDivindade(item).execute()
                    validateResponse(response, "criar divindade")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao criar divindade: ${e.message}"
            }
        }
    }

    fun deletarDivindade(id: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().deletarDivindade(id).execute()
                    validateResponse(response, "deletar divindade")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao deletar divindade: ${e.message}"
            }
        }
    }

    fun criarPericia(nome: String, descricao: String) {
        viewModelScope.launch {
            try {
                val item = Pericia().apply {
                    this.nome = nome
                    this.descricao = descricao
                }
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().criarPericia(item).execute()
                    validateResponse(response, "criar perícia")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao criar perícia: ${e.message}"
            }
        }
    }

    fun deletarPericia(id: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().deletarPericia(id).execute()
                    validateResponse(response, "deletar perícia")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao deletar perícia: ${e.message}"
            }
        }
    }

    fun criarFeitico(nome: String, descricao: String) {
        viewModelScope.launch {
            try {
                val item = Feitico().apply {
                    this.nome = nome
                    this.descricao = descricao
                }
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().criarFeitico(item).execute()
                    validateResponse(response, "criar feitiço")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao criar feitiço: ${e.message}"
            }
        }
    }

    fun deletarFeitico(id: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val response = RpgApiService.Factory.getInstance().deletarFeitico(id).execute()
                    validateResponse(response, "deletar feitiço")
                }
                carregarTudo()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Erro ao deletar feitiço: ${e.message}"
            }
        }
    }
}
