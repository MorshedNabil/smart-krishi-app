package com.nabil.smartkrishi.features.bank

import androidx.annotation.DrawableRes

/**
 * Domain item representing a bank and its agriculture loan offering.
 */
data class BankLoanItem(
    val id: String,
    val bankName: String,
    val loanTitle: String,
    val category: String,
    val categoryType: LoanCategory = LoanCategory.ALL,
    @param:DrawableRes val bankLogoRes: Int? = null,
    val logoBgColorHex: Long = 0xFF00A3E0,
    val logoText: String = ""
)

/**
 * Categories available for filtering agricultural loans.
 */
enum class LoanCategory(val displayName: String) {
    ALL("All loans"),
    CROP("Crop loans"),
    EQUIPMENT("Equipment")
}

/**
 * UI State for the Bank / Agriculture Loans feature screen.
 */
data class BankUiState(
    val searchQuery: String = "",
    val selectedCategory: LoanCategory = LoanCategory.ALL,
    val allLoans: List<BankLoanItem> = emptyList(),
    val filteredLoans: List<BankLoanItem> = emptyList(),
    val isLoading: Boolean = false
)
