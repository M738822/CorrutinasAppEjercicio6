package com.example.corrutinasg8_2026_1.ui.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.corrutinasg8_2026_1.viewmodel.MainViewModel

@Composable
fun CoroutinesApp(mainViewModel: MainViewModel, modifier: Modifier = Modifier){
    // Estado local para alternar el color de un botón
    var changeColor by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Botón original - alterna entre rojo y azul al hacer clic
        Button(onClick = {
            changeColor = !changeColor
        },
            colors = ButtonDefaults.buttonColors(
                if (changeColor) Color.Blue else Color.Red
            )
        ) {
            Text(text = "Cambio de Color")
        }

        Spacer(modifier = modifier.height(1.dp))

        // Nueva modificación: Mostrar los contadores en segundos
        Text(text = "Contador 1: ${mainViewModel.countTime1} [s]")
        Text(text = "Contador 2: ${mainViewModel.countTime2} [s]")
        Text(text = mainViewModel.countersState)   // Mensaje del estado de los contadores

        Spacer(modifier = modifier.height(1.dp))

        // Consulta original - muestra un contador general y el resultado de la consulta
        Text(text = "${mainViewModel.countTime} [s]")
        Text(text = mainViewModel.resultState)

        Spacer(modifier = modifier.height(1.dp))

        // Botón que dispara una consulta (ej. petición a servidor o proceso)
        Button(onClick = {
            mainViewModel.fetchData()
        }) {
            Text(text = "Realizar Consulta")
        }

        Spacer(modifier = modifier.height(1.dp))

        // Nuevos botones para iniciar los contadores en el ViewModel
        Button(onClick = {
            mainViewModel.startCounters()
        }) {
            Text(text = "Iniciar Contadores")
        }

        Spacer(modifier = modifier.height(1.dp))

        // Botón para cancelar los contadores activos (se resalta en rojo)
        Button(onClick = {
            mainViewModel.cancelCounters()
        },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
        ) {
            Text(text = "Cancelar Contadores")
        }
    }
}








