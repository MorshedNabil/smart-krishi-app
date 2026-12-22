package com.nabil.smartkrishi.features.bank

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nabil.smartkrishi.ui.theme.BackgroundCream
import com.nabil.smartkrishi.ui.theme.DarkGreenText
import com.nabil.smartkrishi.ui.theme.KantumruyPro
import com.nabil.smartkrishi.ui.theme.LightTextColor
import com.nabil.smartkrishi.ui.theme.SmartKrishiTheme

// ============================================================================
// STATEFUL CONTAINER COMPOSABLE
// ============================================================================
@Composable
fun BankScreen(
    modifier: Modifier = Modifier,
    viewModel: BankViewModel = viewModel(),
    bottomPadding: Dp = 0.dp,
    onLoanClick: (BankLoanItem) -> Unit = {},
    onHelpClick: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    BankContent(
        modifier = modifier,
        uiState = uiState,
        bottomPadding = bottomPadding,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onCategorySelect = viewModel::onCategorySelect,
        onLoanClick = onLoanClick,
        onHelpClick = onHelpClick
    )
}

// ============================================================================
// STATELESS UI COMPOSABLE
// ============================================================================
@Composable
fun BankContent(
    modifier: Modifier = Modifier,
    uiState: BankUiState,
    bottomPadding: Dp = 0.dp,
    onSearchQueryChange: (String) -> Unit = {},
    onCategorySelect: (LoanCategory) -> Unit = {},
    onLoanClick: (BankLoanItem) -> Unit = {},
    onHelpClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundCream)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // --- Top Header Section ---
            BankTopHeader(
                onHelpClick = onHelpClick
            )

            Spacer(modifier = Modifier.height(20.dp))

            // --- Search Bar ---
            BankSearchBar(
                query = uiState.searchQuery,
                onQueryChange = onSearchQueryChange
            )

            Spacer(modifier = Modifier.height(20.dp))

            // --- Filter Chips ---
            CategoryFilterChips(
                selectedCategory = uiState.selectedCategory,
                onCategorySelect = onCategorySelect
            )

            Spacer(modifier = Modifier.height(28.dp))

            // --- Explore Banks Section Header ---
            ExploreBanksHeader(
                count = uiState.filteredLoans.size
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- Bank Loans List or Empty State ---
            if (uiState.filteredLoans.isNotEmpty()) {
                uiState.filteredLoans.forEach { loan ->
                    BankLoanCard(
                        loan = loan,
                        onClick = { onLoanClick(loan) }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            } else {
                EmptySearchState(
                    query = uiState.searchQuery,
                    onClearSearch = { onSearchQueryChange("") }
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))

            // --- Footer Info Text ---
            BankFooterInfo()

            Spacer(modifier = Modifier.height(16.dp + bottomPadding))
        }
    }
}

// ============================================================================
// SUB-COMPOSABLES
// ============================================================================

@Composable
fun BankTopHeader(
    modifier: Modifier = Modifier,
    onHelpClick: () -> Unit = {}
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Agriculture loans",
                style = TextStyle(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGreenText,
                    fontFamily = KantumruyPro
                )
            )

            Surface(
                onClick = onHelpClick,
                shape = CircleShape,
                color = Color(0xFFEEF3EA),
                modifier = Modifier.size(42.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.HelpOutline,
                        contentDescription = "Help",
                        tint = DarkGreenText,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "A little support. A season of possibilities.",
            style = TextStyle(
                fontSize = 15.sp,
                color = Color(0xFF6B7280),
                fontFamily = KantumruyPro
            )
        )
    }
}

@Composable
fun BankSearchBar(
    modifier: Modifier = Modifier,
    query: String,
    onQueryChange: (String) -> Unit
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = {
            Text(
                text = "Search banks or loan names",
                style = TextStyle(
                    color = Color(0xFF9CA3AF),
                    fontSize = 16.sp,
                    fontFamily = KantumruyPro
                )
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = "Search",
                tint = Color(0xFF6B7280)
            )
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Clear search",
                        tint = Color(0xFF6B7280)
                    )
                }
            }
        },
        singleLine = true,
        shape = RoundedCornerShape(18.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedBorderColor = DarkGreenText,
            unfocusedBorderColor = Color(0xFFE5E7EB),
            focusedTextColor = LightTextColor,
            unfocusedTextColor = LightTextColor
        ),
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Search
        ),
        keyboardActions = KeyboardActions(
            onSearch = {
                keyboardController?.hide()
            }
        ),
        textStyle = TextStyle(
            fontSize = 16.sp,
            fontFamily = KantumruyPro,
            color = LightTextColor
        ),
        modifier = modifier.fillMaxWidth()
    )
}

@Composable
fun EmptySearchState(
    modifier: Modifier = Modifier,
    query: String,
    onClearSearch: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = null,
                tint = Color(0xFF9CA3AF),
                modifier = Modifier.size(48.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = if (query.isNotBlank()) "No loans found for \"$query\"" else "No loans available in this category",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = LightTextColor,
                    fontFamily = KantumruyPro,
                    textAlign = TextAlign.Center
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Try searching for a different bank name or loan title.",
                style = TextStyle(
                    fontSize = 14.sp,
                    color = Color(0xFF6B7280),
                    fontFamily = KantumruyPro,
                    textAlign = TextAlign.Center
                )
            )

            if (query.isNotBlank()) {
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedButton(
                    onClick = onClearSearch,
                    shape = CircleShape
                ) {
                    Text(
                        text = "Clear search",
                        style = TextStyle(
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkGreenText,
                            fontFamily = KantumruyPro
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun CategoryFilterChips(
    modifier: Modifier = Modifier,
    selectedCategory: LoanCategory,
    onCategorySelect: (LoanCategory) -> Unit
) {
    val categories = LoanCategory.entries

    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(categories) { category ->
            val isSelected = category == selectedCategory
            Surface(
                onClick = { onCategorySelect(category) },
                shape = RoundedCornerShape(20.dp),
                color = if (isSelected) DarkGreenText else Color(0xFFE9EFE6),
                modifier = Modifier.height(42.dp)
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = category.displayName,
                        style = TextStyle(
                            fontSize = 15.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color.White else DarkGreenText,
                            fontFamily = KantumruyPro
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun ExploreBanksHeader(
    modifier: Modifier = Modifier,
    count: Int
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Explore banks",
            style = TextStyle(
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = DarkGreenText,
                fontFamily = KantumruyPro
            )
        )

        Text(
            text = "$count banks",
            style = TextStyle(
                fontSize = 14.sp,
                color = Color(0xFF6B7280),
                fontFamily = KantumruyPro
            )
        )
    }
}

@Composable
fun BankLoanCard(
    modifier: Modifier = Modifier,
    loan: BankLoanItem,
    onClick: () -> Unit = {}
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 0.5.dp,
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFFEEEEEE), RoundedCornerShape(20.dp))
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            // Top Section: Logo + Bank & Loan Title
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Bank Logo Badge
                BankLogoBadge(
                    bankName = loan.bankName,
                    bgColorHex = loan.logoBgColorHex,
                    logoText = loan.logoText
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = loan.bankName,
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = Color(0xFF6B7280),
                            fontFamily = KantumruyPro
                        )
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = loan.loanTitle,
                        style = TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = LightTextColor,
                            fontFamily = KantumruyPro
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider(
                color = Color(0xFFF3F4F6),
                thickness = 1.dp
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Bottom Section: Category Subtitle + "View loan >"
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = loan.category,
                    style = TextStyle(
                        fontSize = 14.sp,
                        color = Color(0xFF6B7280),
                        fontFamily = KantumruyPro
                    )
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { onClick() }
                ) {
                    Text(
                        text = "View loan",
                        style = TextStyle(
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkGreenText,
                            fontFamily = KantumruyPro
                        )
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = "View details",
                        tint = DarkGreenText,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun BankLogoBadge(
    modifier: Modifier = Modifier,
    bankName: String,
    bgColorHex: Long,
    logoText: String
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(Color(bgColorHex)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = logoText.ifBlank { bankName.take(2).uppercase() },
            style = TextStyle(
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        )
    }
}

@Composable
fun BankFooterInfo(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Outlined.Info,
            contentDescription = null,
            tint = Color(0xFF6B7280),
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Find the right support for your next harvest.",
            style = TextStyle(
                fontSize = 14.sp,
                color = Color(0xFF6B7280),
                fontFamily = KantumruyPro
            )
        )
    }
}

// ============================================================================
// PREVIEWS
// ============================================================================
@Preview(showBackground = true)
@Composable
private fun BankScreenPreview() {
    SmartKrishiTheme {
        BankContent(
            uiState = BankUiState(
                filteredLoans = listOf(
                    BankLoanItem(
                        id = "1",
                        bankName = "State Bank of India",
                        loanTitle = "Kisan Credit Card",
                        category = "Crop & working capital",
                        logoBgColorHex = 0xFF00A3E0,
                        logoText = "SBI"
                    ),
                    BankLoanItem(
                        id = "2",
                        bankName = "HDFC Bank",
                        loanTitle = "Kisan Gold Card",
                        category = "Flexible farming finance",
                        logoBgColorHex = 0xFF004B8D,
                        logoText = "HDFC"
                    ),
                    BankLoanItem(
                        id = "3",
                        bankName = "Bank of Baroda",
                        loanTitle = "Baroda Kisan Credit Card",
                        category = "Everyday farming needs",
                        logoBgColorHex = 0xFFF26522,
                        logoText = "BOB"
                    ),
                    BankLoanItem(
                        id = "4",
                        bankName = "Axis Bank",
                        loanTitle = "Tractor Loan",
                        category = "Farm equipment",
                        logoBgColorHex = 0xFF97144D,
                        logoText = "AXIS"
                    )
                )
            )
        )
    }
}
