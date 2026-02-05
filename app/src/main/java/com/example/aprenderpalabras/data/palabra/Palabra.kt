package com.example.aprenderpalabras.data.palabra

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "palabras")
data class Palabra (
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val word: String,
    val definition: String
)