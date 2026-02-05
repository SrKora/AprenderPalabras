package com.example.aprenderpalabras.data.user_palabra

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface UserPalabraDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUserPalabraCrossRef(crossRef: UserPalabraCrossRef)

    @Transaction
    @Query("SELECT * FROM users WHERE username = :username")
    fun getPalabrasDeUsuario(username: String): Flow<List<UserWithPalabras>>
}