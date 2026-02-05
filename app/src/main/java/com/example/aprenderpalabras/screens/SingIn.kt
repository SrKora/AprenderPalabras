package com.example.aprenderpalabras.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.aprenderpalabras.ui.theme.AprenderPalabrasViewModel
import kotlinx.coroutines.launch

@Composable
fun SingIn(
    navController: NavHostController,
    viewModel: AprenderPalabrasViewModel
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        val scope = rememberCoroutineScope()

        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var passwordVisible by remember { mutableStateOf(false) }


        Text(
            text = "Sing In :)"
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo electrónico") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next // Muestra flecha de "Siguiente" en el teclado
            )
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done // Muestra el check de "Finalizado"
            ),
            trailingIcon = {
                val image = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(imageVector = image, contentDescription = "Toggle password visibility")
                }
            }
        )

        if (viewModel.uiState.collectAsState().value.error) {
            Text(
                text = "Por favor, rellena todos los campos"
            )
        } else if (viewModel.uiState.collectAsState().value.errorExiste) {
            Text(
                text = "Este usuario ya existe"
            )
        }

        Spacer(modifier = Modifier.padding(8.dp))

        Button(
            onClick = {

                viewModel.reiniciarErrores()

                if (email.isBlank() || password.isBlank()) {
                    viewModel.cambiarError(true)
                } else {
                    scope.launch {
                        if (viewModel.comprobarUsuario(email)) {
                            viewModel.cambiarErrorExiste(true)
                        } else {
                            viewModel.anadirUsuario(email, password)
                            navController.navigate(Screens.Login.name)
                            viewModel.reiniciarErrores()
                        }
                    }
                }

            },
        ) {
            Text("Registrate")
        }

        Text(
            modifier = Modifier
                .padding(8.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = { navController.navigate(Screens.Login.name) }
                ),
            color = Color.Blue,
            text = "Iniciar Sesión"
        )
    }
}

@Composable
@Preview
fun PreviewSingIn() {
    val navController: NavHostController = rememberNavController()
    val viewModel : AprenderPalabrasViewModel = viewModel()
    SingIn(navController, viewModel)
}