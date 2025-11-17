package com.example.clase1.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaScafold(titulo: String, pantalla: @Composable () -> Unit){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(titulo)
                }
            )
        }
    ) { padding ->
        Box (
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(all = 24.dp)
        )
        {
            pantalla()
        }
    }
}