package com.nabil.smartkrishi.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.nabil.smartkrishi.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

/**
 * Room Data Access Object (DAO) for managing User data.
 */
@Dao
interface UserDao {

    @Query("SELECT * FROM users LIMIT 1")
    fun getUserFlow(): Flow<UserEntity?>

    @Query("SELECT v.name || ', ' || v.districtName FROM users u INNER JOIN villages v ON u.village_id = v.id LIMIT 1")
    fun getUserLocationFlow(): Flow<String?>

    @Query("SELECT * FROM users LIMIT 1")
    suspend fun getUser(): UserEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity): Long

    @Update
    suspend fun updateUser(user: UserEntity)

    @Query("DELETE FROM users")
    suspend fun clearUsers()
}
