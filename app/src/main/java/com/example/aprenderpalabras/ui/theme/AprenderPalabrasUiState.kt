package com.example.aprenderpalabras.ui.theme

import com.example.aprenderpalabras.data.palabra.Palabra
import com.example.aprenderpalabras.data.user.User
import com.example.aprenderpalabras.network.WordData


data class AprenderPalabrasUiState (
    val palabraActual: WordData? = null,
    val usuarioActual: User? = null,
    val palabrasAprendidas: List<Palabra> = emptyList(),
    val usuariosRegistrados: List<User> = emptyList(),
    val tamanoLetra: Int = 16,
    val error: Boolean = false,
    val errorExiste: Boolean = false,
)