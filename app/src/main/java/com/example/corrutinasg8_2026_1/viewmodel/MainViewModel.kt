package com.example.corrutinasg8_2026_1.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.*

class MainViewModel : ViewModel() {

    // Estados para la interfaz
    var resultState by mutableStateOf(value = "")    // Mensaje de la consulta web
        private set
    var countersState by mutableStateOf(value = "")   // Mensaje del estado de los contadores
        private set

    var countTime by mutableIntStateOf(value = 0)   // Contador general de "Realizar Consulta"
        private set

    var countTime1 by mutableIntStateOf(value = 0)   // Contador 1 independiente
        private set

    var countTime2 by mutableIntStateOf(value = 0)    // Contador 2 independiente
        private set

    private var job: Job? = null   // Para manejar la corutina de los contadores
    private var isFetching = false   // Bandera para evitar múltiples consultas simultáneas

    // Función original consulta
    fun fetchData() {
        if (isFetching) return   // Evita iniciar otra consulta si ya está corriendo

        isFetching = true
        resultState = "Realizando consulta..."

        // Corutina para simular conteo de tiempo durante la consulta
        viewModelScope.launch {
            for (i in 1..10) {
                delay(1000)
                countTime = i
            }
            isFetching = false    // Consulta finalizada, libera bandera
        }

        // Corutina para actualizar el mensaje final tras 5 segundos
        viewModelScope.launch {
            delay(5000)
            resultState = "Respuesta obtenida de la Web"
        }
    }

    // Nuevos contadores
    // FUNCIONES INTERNAS PARA CONTADORES
    private suspend fun startCounter1() {
        for (i in 1..15) {   // Cuenta de 1 a 15 segundos
            delay(1000)
            countTime1 = i
        }
    }

    private suspend fun startCounter2() {
        for (i in 1..15) {
            delay(1000)
            countTime2 = i
        }
    }

    // FUNCIÓN PÚBLICA: INICIAR CONTADORES
    fun startCounters() {
        job = viewModelScope.launch {
            countersState = "Iniciando contadores..."
            countTime1 = 0
            countTime2 = 0

            startCounter1()   // Inicia contador 1
            startCounter2()   // Inicia contador 2

            countersState = "Contadores finalizados"
        }
    }
    // FUNCIÓN PÚBLICA: CANCELAR CONTADORES
    fun cancelCounters() {
        job?.cancel()   // Cancela la corutina de los contadores
        countTime1 = 0  // Reinicia contadores
        countTime2 = 0
        countersState = "Contadores cancelados"
    }
}
