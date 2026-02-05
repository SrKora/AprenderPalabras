package com.example.aprenderpalabras.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.aprenderpalabras.ui.theme.AprenderPalabrasViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.unit.sp

@Composable
fun AprenderPalabras(
    navController: NavHostController,
    viewModel: AprenderPalabrasViewModel
) {
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Aprender Palabras",
            modifier = Modifier.padding(16.dp),
            fontSize = (viewModel.uiState.collectAsState().value.tamanoLetra).sp
        )

        Text(
            text = viewModel.uiState.collectAsState().value.palabraActual?.data?.word ?: "",
            fontSize = (viewModel.uiState.collectAsState().value.tamanoLetra).sp
        )
        Text(
            text = viewModel.uiState.collectAsState().value.palabraActual?.data?.meanings?.get(0)?.senses?.get(0)?.description
                ?: "",
            fontSize = (viewModel.uiState.collectAsState().value.tamanoLetra).sp
        )

        FilledTonalButton(
            onClick = { viewModel.obtenerPalabraNueva() }
        ) {

            Text(
                "Obtener Palabra Nueva",
                fontSize = (viewModel.uiState.collectAsState().value.tamanoLetra).sp
            )
        }
    }
}

@Composable
@Preview
fun PreviewAprenderPalabras() {
    val navController: NavHostController = rememberNavController()
    val viemodel : AprenderPalabrasViewModel = viewModel()
    AprenderPalabras(navController, viemodel)
}