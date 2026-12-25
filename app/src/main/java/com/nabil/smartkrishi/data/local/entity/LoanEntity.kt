package com.nabil.smartkrishi.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

/**
 * Room Entity representing a bank loan cached locally for offline access.
 */
@Entity(tableName = "loans")
@Serializable
data class LoanEntity(
    @PrimaryKey
    val id: Int,
    val bankName: String,
    val loanName: String,
    val loanCategory: String
)
