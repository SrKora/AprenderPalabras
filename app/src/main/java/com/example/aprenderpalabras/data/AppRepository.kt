package com.example.aprenderpalabras.data

import com.example.aprenderpalabras.data.palabra.Palabra
import com.example.aprenderpalabras.data.palabra.PalabraDao
import com.example.aprenderpalabras.data.user.User
import com.example.aprenderpalabras.data.user.UserDao
import com.example.aprenderpalabras.data.user_palabra.UserPalabraCrossRef
import com.example.aprenderpalabras.data.user_palabra.UserWithPalabras
import kotlinx.coroutines.flow.Flow

class AppRepository(
    private val userDao: UserDao,
    private val palabraDao: PalabraDao
) {
    // Usuarios
    suspend fun insertUser(user: User) = userDao.insert(user)
    suspend fun existeUsuario(email: String) = userDao.existeUser(email)

    // Palabras
    fun getAllPalabrasStream() = palabraDao.getAllPalabras()
    suspend fun insertPalabra(palabra: Palabra) = palabraDao.insert(palabra)
    suspend fun existePalabra(word: String) = palabraDao.existePalabra(word)

    // Relaciones (Aprender)
    suspend fun aprenderPalabra(userId: Int, palabraId: Int) {
        userDao.insertUserPalabraCrossRef(UserPalabraCrossRef(userId, palabraId))
    }

    fun getPalabrasDeUsuarioStream(userId: Int): Flow<UserWithPalabras> {
        return userDao.getPalabrasDeUsuario(userId)
    }

    suspend fun getUsuarioPorEmail(username: String): User? {
        return userDao.getUserPorUsername(username)
    }

}