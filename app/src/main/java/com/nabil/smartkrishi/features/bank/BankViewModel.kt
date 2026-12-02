package com.nabil.smartkrishi.features.bank

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel managing search, filtering, and loan list state for the Agriculture Loans screen.
 */
class BankViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(BankUiState())
    val uiState: StateFlow<BankUiState> = _uiState.asStateFlow()

    init {
        loadBankLoans()
    }

    private fun loadBankLoans() {
        val sampleLoans = listOf(
            BankLoanItem(
                id = "1",
                bankName = "State Bank of India",
                loanTitle = "Kisan Credit Card",
                category = "Crop & working capital",
                categoryType = LoanCategory.CROP,
                logoBgColorHex = 0xFF00A3E0,
                logoText = "SBI"
            ),
            BankLoanItem(
                id = "2",
                bankName = "HDFC Bank",
                loanTitle = "Kisan Gold Card",
                category = "Flexible farming finance",
                categoryType = LoanCategory.CROP,
                logoBgColorHex = 0xFF004B8D,
                logoText = "HDFC"
            ),
            BankLoanItem(
                id = "3",
                bankName = "Bank of Baroda",
                loanTitle = "Baroda Kisan Credit Card",
                category = "Everyday farming needs",
                categoryType = LoanCategory.CROP,
                logoBgColorHex = 0xFFF26522,
                logoText = "BOB"
            ),
            BankLoanItem(
                id = "4",
                bankName = "Axis Bank",
                loanTitle = "Tractor Loan",
                category = "Farm equipment",
                categoryType = LoanCategory.EQUIPMENT,
                logoBgColorHex = 0xFF97144D,
                logoText = "AXIS"
            )
        )

        _uiState.update {
            it.copy(
                allLoans = sampleLoans,
                filteredLoans = sampleLoans
            )
        }
    }

    /**
     * Updates search query and recalculates filtered loans list.
     */
    fun onSearchQueryChange(query: String) {
        _uiState.update { currentState ->
            val newFiltered = filterLoans(
                sampleList = currentState.allLoans,
                query = query,
                category = currentState.selectedCategory
            )
            currentState.copy(
                searchQuery = query,
                filteredLoans = newFiltered
            )
        }
    }

    /**
     * Updates selected category chip filter and recalculates filtered loans list.
     */
    fun onCategorySelect(category: LoanCategory) {
        _uiState.update { currentState ->
            val newFiltered = filterLoans(
                sampleList = currentState.allLoans,
                query = currentState.searchQuery,
                category = category
            )
            currentState.copy(
                selectedCategory = category,
                filteredLoans = newFiltered
            )
        }
    }

    private fun filterLoans(
        sampleList: List<BankLoanItem>,
        query: String,
        category: LoanCategory
    ): List<BankLoanItem> {
        return sampleList.filter { item ->
            val matchesCategory = when (category) {
                LoanCategory.ALL -> true
                LoanCategory.CROP -> item.categoryType == LoanCategory.CROP
                LoanCategory.EQUIPMENT -> item.categoryType == LoanCategory.EQUIPMENT
            }
            val matchesQuery = query.isBlank() ||
                    item.bankName.contains(query, ignoreCase = true) ||
                    item.loanTitle.contains(query, ignoreCase = true) ||
                    item.category.contains(query, ignoreCase = true)

            matchesCategory && matchesQuery
        }
    }
}
