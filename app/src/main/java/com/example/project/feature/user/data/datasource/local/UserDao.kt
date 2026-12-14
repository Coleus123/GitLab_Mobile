package com.example.project.feature.user.data.datasource.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.project.feature.user.data.model.local.UserDbModel

@Dao
interface UserDao {
    @Query("SELECT * FROM users")
    suspend fun getUser(): UserDbModel?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserDbModel)

    @Query("DELETE FROM users")
    suspend fun deleteUser()
}
