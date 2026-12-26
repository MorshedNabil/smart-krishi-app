package com.nabil.smartkrishi.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nabil.smartkrishi.data.local.entity.LoanEntity
import kotlinx.coroutines.flow.Flow

/**
 * Room Data Access Object (DAO) for managing cached bank loans.
 */
@Dao
interface LoanDao {

    @Query("SELECT * FROM loans ORDER BY bankName ASC, loanName ASC")
    fun getAllLoansFlow(): Flow<List<LoanEntity>>

    @Query("SELECT * FROM loans WHERE loanCategory = :category ORDER BY bankName ASC, loanName ASC")
    fun getLoansByCategoryFlow(category: String): Flow<List<LoanEntity>>

    @Query("SELECT COUNT(*) FROM loans")
    suspend fun getLoansCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLoans(loans: List<LoanEntity>)

    @Query("DELETE FROM loans")
    suspend fun clearLoans()
}
