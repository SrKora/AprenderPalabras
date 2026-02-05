package com.example.aprenderpalabras.data.user

import android.content.Context
import com.example.aprenderpalabras.data.AppDatabase

interface AppContainer {
    val userRepository: UserRepository
}

class AppUserContainer(private val context: Context) : AppContainer {
    // Creamos la instancia única de la DB
    private val database = AppDatabase.getDatabase(context)

    override val userRepository: UserRepository by lazy {
        OfflineRepository(database.userDao())
    }

    // Si tienes un PalabraRepository, también usaría 'database.palabraDao()'
}