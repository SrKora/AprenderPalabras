package com.example.aprenderpalabras.data.user_palabra

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import com.example.aprenderpalabras.data.palabra.Palabra
import com.example.aprenderpalabras.data.user.User

data class UserWithPalabras(
    @Embedded val user: User,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = UserPalabraCrossRef::class,
            parentColumn = "userId",
            entityColumn = "palabraId"
        )
    )
    val palabras: List<Palabra>
)