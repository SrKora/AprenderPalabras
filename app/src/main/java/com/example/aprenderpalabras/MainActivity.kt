package com.example.aprenderpalabras

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aprenderpalabras.data.palabra.AppDataContainer
import com.example.aprenderpalabras.data.user.AppUserContainer
import com.example.aprenderpalabras.screens.AprenderPalabras
import com.example.aprenderpalabras.screens.Customization
import com.example.aprenderpalabras.screens.LogIn
import com.example.aprenderpalabras.screens.PalabrasAprendidas
import com.example.aprenderpalabras.ui.theme.AprenderPalabrasTheme
import com.example.aprenderpalabras.screens.Screens
import com.example.aprenderpalabras.screens.SingIn
import com.example.aprenderpalabras.ui.theme.AprenderPalabrasViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
            val navController: NavHostController = rememberNavController()
            val palabraContainer = AppDataContainer(this)
            val userContainer = AppUserContainer(this)
            val viewModel : AprenderPalabrasViewModel = viewModel(
                factory = AprenderPalabrasViewModel.Factory(
                    palabraContainer.palabraRepository,
                    userContainer.userRepository
                )
            )


            ModalNavigationDrawer (
                drawerState = drawerState,
                drawerContent = {

                    ModalDrawerSheet {
                        Column(
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                                .verticalScroll(rememberScrollState())
                        ) {
                            Spacer(Modifier.height(12.dp))

                            Text("Selection Generation", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge)

                            HorizontalDivider()

                            NavigationDrawerItem(
                                label = {
                                    Text("Log In")
                                },
                                selected = false,
                                onClick = {
                                    navController.navigate(Screens.Login.name)
                                }
                            )
                            NavigationDrawerItem(
                                label = {
                                    Text("Sing In")
                                },
                                selected = false,
                                onClick = {
                                    navController.navigate(Screens.Singin.name)
                                }
                            )
                            NavigationDrawerItem(
                                label = {
                                    Text("Aprender Palabras")
                                },
                                selected = false,
                                onClick = {
                                    navController.navigate(Screens.AprendrePalabras.name)
                                }
                            )
                            NavigationDrawerItem(
                                label = {
                                    Text("Palabras Aprendidas")
                                },
                                selected = false,
                                onClick = {
                                    navController.navigate(Screens.PalabrasAprendidas.name)
                                }
                            )
                            NavigationDrawerItem(
                                label = {
                                    Text("Personalización")
                                },
                                selected = false,
                                onClick = {
                                    navController.navigate(Screens.Customization.name)
                                }
                            )
                        }
                    }
                }
            ) {
                AprenderPalabrasTheme {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        NavHost(
                            navController = navController,
                            startDestination = Screens.Login.name,
                            modifier = Modifier.padding(innerPadding)
                        ) {
                            composable(Screens.Login.name) {
                                LogIn(navController, viewModel)
                            }
                            composable(Screens.Singin.name) {
                                SingIn(navController, viewModel)
                            }
                            composable(Screens.Customization.name) {
                                Customization(navController, viewModel)
                            }
                            composable(Screens.AprendrePalabras.name) {
                                AprenderPalabras(navController, viewModel)
                            }
                            composable(Screens.PalabrasAprendidas.name) {
                                PalabrasAprendidas(navController, viewModel)
                            }
                        }
                    }
                }
            }
        }
    }
}
