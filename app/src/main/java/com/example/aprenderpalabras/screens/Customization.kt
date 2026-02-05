package com.example.aprenderpalabras.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.aprenderpalabras.ui.theme.AprenderPalabrasViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun Customization(
    navController: NavHostController,
    viewModel: AprenderPalabrasViewModel
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Personalización")
        Text("Tamaño de letra: ${viewModel.uiState.collectAsState().value.tamanoLetra}")
        OutlinedTextField(
            value = viewModel.uiState.value.tamanoLetra.toString(),
            onValueChange = { nuevoTexto ->
                val nuevoTamano = nuevoTexto.toIntOrNull()
                if (nuevoTamano != null) {
                    viewModel.actulizarTamanoLetra(nuevoTamano)
                }
            },
            label = { Text("Introduce el tamaño") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number) // Teclado numérico
        )
    }
}

@Composable
@Preview
fun PreviewCustomization() {
    val navController: NavHostController = rememberNavController()
    val viemodel : AprenderPalabrasViewModel = viewModel()
    Customization(navController, viemodel)
}
