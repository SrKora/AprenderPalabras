package com.example.aprenderpalabras.data.palabra

import android.content.Context
import com.example.aprenderpalabras.data.AppDatabase

interface AppContainer {
    val palabraRepository: PalabraRepository
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val palabraRepository: PalabraRepository by lazy {
        OfflineRepository(AppDatabase.getDatabase(context).palabraDao())
    }
}