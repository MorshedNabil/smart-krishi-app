package com.nabil.smartkrishi.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoanDto(
    val id: Int,
    @SerialName("bank_name")
    val bankName: String,
    @SerialName("loan_name")
    val loanName: String,
    @SerialName("loan_category")
    val loanCategory: String
)

@Serializable
data class LoanResponseDto(
    @SerialName("count")
    val count: Int,
    @SerialName("next")
    val next: String?,
    @SerialName("previous")
    val previous: String?,
    @SerialName("results")
    val results: List<LoanDto>

)