package com.example.rpgservermobile.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rpgservermobile.network.RpgApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MesaViewModel : ViewModel() {
    var totalPersonagens by mutableStateOf(0)
        private set
    var totalRacas by mutableStateOf(0)
        private set
    var totalClasses by mutableStateOf(0)
        private set
    var totalArmas by mutableStateOf(0)
        private set
    var totalArmaduras by mutableStateOf(0)
        private set
    var totalEscudos by mutableStateOf(0)
        private set
    var totalDivindades by mutableStateOf(0)
        private set
    var totalPericias by mutableStateOf(0)
        private set
    var totalFeiticos by mutableStateOf(0)
        private set
    var totalInventarios by mutableStateOf(0)
        private set

    init {
        carregarEstatisticas()
    }

    fun carregarEstatisticas() {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val api = RpgApiService.Factory.getInstance()
                    totalPersonagens = api.listarPersonagens().execute().body()?.size ?: 0
                    totalRacas = api.listarRacas().execute().body()?.size ?: 0
                    totalClasses = api.listarClasses().execute().body()?.size ?: 0
                    totalArmas = api.listarArmas().execute().body()?.size ?: 0
                    totalArmaduras = api.listarArmaduras().execute().body()?.size ?: 0
                    totalEscudos = api.listarEscudos().execute().body()?.size ?: 0
                    totalDivindades = api.listarDivindades().execute().body()?.size ?: 0
                    totalPericias = api.listarPericias().execute().body()?.size ?: 0
                    totalFeiticos = api.listarFeiticos().execute().body()?.size ?: 0
                    totalInventarios = api.listarInventarios().execute().body()?.size ?: 0
                }
            } catch (e: Exception) {
                // Ignore or handle
            }
        }
    }
}
