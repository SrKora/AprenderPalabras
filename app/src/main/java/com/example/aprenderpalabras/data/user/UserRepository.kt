package com.example.aprenderpalabras.data.user

import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getAllUsersStream(): Flow<List<User>> // Unificamos el nombre aquí
    suspend fun insertUser(user: User)
    suspend fun deleteUser(user: User)
    suspend fun updateUser(user: User)
    suspend fun existeUser(username: String): Boolean
    suspend fun getUserPorUsername(username: String): User?
}