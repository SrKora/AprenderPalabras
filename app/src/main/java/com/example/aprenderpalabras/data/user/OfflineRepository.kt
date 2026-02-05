package com.example.aprenderpalabras.data.user

import kotlinx.coroutines.flow.Flow

class OfflineRepository(private val userDao: UserDao) : UserRepository {
    override fun getAllUsersStream(): Flow<List<User>> = userDao.getAllUsers()
    override suspend fun insertUser(user: User) = userDao.insert(user)
    override suspend fun deleteUser(user: User) = userDao.delete(user)
    override suspend fun updateUser(user: User) = userDao.update(user)
    override suspend fun existeUser(username: String): Boolean = userDao.existeUser(username)
    override suspend fun getUserPorUsername(username: String): User? = userDao.getUserPorUsername(username)
}