package com.example.aprenderpalabras.data.user_palabra

import androidx.room.ColumnInfo
import androidx.room.Entity

@Entity(
    tableName = "user_palabra_cross_ref",
    primaryKeys = ["userId", "palabraId"] // Combinación única
)
data class UserPalabraCrossRef(
    val userId: Int,    // El ID del usuario
    @ColumnInfo(index = true) // Importante para rendimiento
    val palabraId: Int  // El ID de la palabra
)