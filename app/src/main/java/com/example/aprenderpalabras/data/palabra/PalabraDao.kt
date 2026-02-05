package com.example.aprenderpalabras.data.palabra

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PalabraDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(palabra: Palabra)

    @Update
    suspend fun update(palabra: Palabra)

    @Delete
    suspend fun delete(palabra: Palabra)

    @Query("SELECT * FROM palabras")
    fun getAllPalabras(): Flow<List<Palabra>>

    @Query("SELECT EXISTS(SELECT * FROM palabras WHERE word = :nombrePalabra)")
    suspend fun existePalabra(nombrePalabra: String): Boolean

    @Query("SELECT * FROM palabras WHERE word = :word LIMIT 1")
    suspend fun getPalabraPorNombre(word: String): Palabra?
}