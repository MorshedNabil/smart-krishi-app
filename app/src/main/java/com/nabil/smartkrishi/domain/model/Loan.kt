package com.nabil.smartkrishi.domain.model

/**
 * Domain Object (DO) representing a loan in the application.
 */
data class Loan(
    val id: Int,
    val bankName: String,
    val loanName: String,
    val loanCategory: String
)
