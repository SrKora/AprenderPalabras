package com.example.aprenderpalabras.data.palabra

import kotlinx.coroutines.flow.Flow

class OfflineRepository(private val palabraDao: PalabraDao) : PalabraRepository {
    override fun getAllPalabrasStream(): Flow<List<Palabra>> = palabraDao.getAllPalabras()

    override suspend fun insertPalabra(palabra : Palabra) = palabraDao.insert(palabra)
    override suspend fun deletePalabra(palabra : Palabra) = palabraDao.delete(palabra)
    override suspend fun updatePalabra(palabra : Palabra) = palabraDao.update(palabra)
    override suspend fun existePalabra(nombrePalabra: String): Boolean = palabraDao.existePalabra(nombrePalabra)
    override suspend fun getPalabraPorNombre(word: String): Palabra? = palabraDao.getPalabraPorNombre(word)
}