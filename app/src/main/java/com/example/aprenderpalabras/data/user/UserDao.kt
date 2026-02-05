package com.example.aprenderpalabras.data.user

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.aprenderpalabras.data.user_palabra.UserPalabraCrossRef
import com.example.aprenderpalabras.data.user_palabra.UserWithPalabras
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(user: User)

    @Update
    suspend fun update(user: User)

    @Delete
    suspend fun delete(user: User)

    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<User>>

    @Query("SELECT EXISTS(SELECT * FROM users WHERE username = :user)")
    suspend fun existeUser(user: String): Boolean

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUserPalabraCrossRef(crossRef: UserPalabraCrossRef)

    @Transaction
    @Query("SELECT * FROM users WHERE id = :userId")
    fun getPalabrasDeUsuario(userId: Int): Flow<UserWithPalabras>

    @Query("SELECT * FROM users WHERE username = :user")
    suspend fun getUserPorUsername(user: String) : User?
}