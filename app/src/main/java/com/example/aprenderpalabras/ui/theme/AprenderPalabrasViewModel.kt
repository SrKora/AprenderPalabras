package com.example.aprenderpalabras.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.aprenderpalabras.data.palabra.Palabra
import com.example.aprenderpalabras.data.palabra.PalabraRepository
import com.example.aprenderpalabras.data.user.User
import com.example.aprenderpalabras.data.user.UserRepository
import com.example.aprenderpalabras.data.user_palabra.UserPalabraCrossRef
import com.example.aprenderpalabras.network.RandomWordApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


class AprenderPalabrasViewModel (
    private val palabraRepository: PalabraRepository,
    private val userRepository: UserRepository
    ) : ViewModel() {
    private val _uiState = MutableStateFlow(AprenderPalabrasUiState())

    val uiState: StateFlow<AprenderPalabrasUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            palabraRepository.getAllPalabrasStream().collect { lista ->
                _uiState.update { it.copy(palabrasAprendidas = lista) }
            }
        }

        viewModelScope.launch {
            userRepository.getAllUsersStream().collect { listaUsuarios ->
                _uiState.update { it.copy(usuariosRegistrados = listaUsuarios) }
            }
        }
    }

    fun obtenerPalabraNueva() {
        viewModelScope.launch {
            val palabraRandom = RandomWordApi.retrofitService.getRandomWord()

            val palabraBuscada = RandomWordApi.retrofitService.getFullWordDetails(palabraRandom.data.word)
            if (!comprobarPalabra(palabraBuscada.data?.word?: "")) {
                palabraRepository.insertPalabra(
                    Palabra(
                        id = 0,
                        word = palabraBuscada.data?.word ?: "",
                        definition = palabraBuscada.data?.meanings?.get(0)?.senses?.get(0)?.description ?: ""
                    )
                )
                _uiState.update { uiStateAnterior ->
                    uiStateAnterior.copy(palabraActual = palabraBuscada)
                }
            } else {
                obtenerPalabraNueva()
            }
        }
    }


    fun actulizarTamanoLetra(tamano: Int){
        _uiState.update { tamanoAnterior ->
            tamanoAnterior.copy(tamanoLetra = tamano)
        }
    }

    fun reiniciarErrores() {
        _uiState.update { errores ->
            errores.copy(error = false, errorExiste = false)
        }
    }

    fun cambiarError(error: Boolean) {
        _uiState.update { errores ->
            errores.copy(error = error)
        }
    }

    fun cambiarErrorExiste(error: Boolean) {
        _uiState.update { errores ->
            errores.copy(errorExiste = error)
        }
    }

    suspend fun comprobarPalabra(palabra: String) : Boolean {
        return palabraRepository.existePalabra(palabra)
    }

    suspend fun comprobarUsuario(usuario: String) : Boolean {
        return userRepository.existeUser(usuario)
    }

    fun anadirUsuario(usuario: String, password: String) {
        viewModelScope.launch {
            userRepository.insertUser(
                User(
                    0,
                    usuario,
                    password
                )
            )
        }
    }

    companion object {
        fun Factory(
            palabraRepository: PalabraRepository,
            userRepository: UserRepository
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return AprenderPalabrasViewModel(palabraRepository, userRepository) as T
            }
        }
    }
}