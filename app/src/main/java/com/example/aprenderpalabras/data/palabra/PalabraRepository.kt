package com.example.aprenderpalabras.data.palabra

import kotlinx.coroutines.flow.Flow

interface PalabraRepository {
    fun getAllPalabrasStream() : Flow<List<Palabra>>

    suspend fun insertPalabra(palabra : Palabra)
    suspend fun deletePalabra(palabra : Palabra)
    suspend fun updatePalabra(palabra : Palabra)
    suspend fun existePalabra(nombrePalabra: String): Boolean

    suspend fun getPalabraPorNombre(word: String) : Palabra?
}