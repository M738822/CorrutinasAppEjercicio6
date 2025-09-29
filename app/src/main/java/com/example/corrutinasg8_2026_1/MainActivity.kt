package com.example.corrutinasg8_2026_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.corrutinasg8_2026_1.ui.main.CoroutinesApp
import com.example.corrutinasg8_2026_1.ui.theme.CorrutinasG820261Theme
import com.example.corrutinasg8_2026_1.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val mainViewModel: MainViewModel by viewModels()

        enableEdgeToEdge()
        setContent {
            CorrutinasG820261Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    CoroutinesApp(mainViewModel,  modifier = Modifier.padding(innerPadding))

                }
            }
        }
    }
}

