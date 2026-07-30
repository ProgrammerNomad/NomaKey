package com.nomakey.authenticator

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.Algorithm
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.ui.components.NomaOTPCard
import com.nomakey.authenticator.ui.screens.AccountListScreen
import com.nomakey.authenticator.ui.screens.SecurityHealthScreen
import com.nomakey.authenticator.ui.theme.NomaKeyTheme
import com.nomakey.authenticator.ui.viewmodel.SecurityCheck
import org.junit.Rule
import org.junit.Test

class AccountListScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun emptyState_showsMessage() {
        composeRule.setContent {
            NomaKeyTheme {
                AccountListScreen(
                    accounts = emptyList(),
                    searchQuery = "",
                    isLoading = false,
                    errorMessage = null,
                    onSearchQueryChange = {},
                    onAddAccountClick = {},
                    onAccountClick = {},
                    onDeleteAccount = {},
                    onUndoDelete = {},
                    onClearUndo = {},
                    onSettingsClick = {},
                    onDismissError = {}
                )
            }
        }
        composeRule.onNodeWithText("No Accounts Yet").assertIsDisplayed()
    }

    @Test
    fun searchBar_filtersPlaceholderVisible() {
        composeRule.setContent {
            NomaKeyTheme {
                AccountListScreen(
                    accounts = emptyList(),
                    searchQuery = "",
                    isLoading = false,
                    errorMessage = null,
                    onSearchQueryChange = {},
                    onAddAccountClick = {},
                    onAccountClick = {},
                    onDeleteAccount = {},
                    onUndoDelete = {},
                    onClearUndo = {},
                    onSettingsClick = {},
                    onDismissError = {}
                )
            }
        }
        composeRule.onNodeWithText("Search accounts").assertIsDisplayed()
    }

    @Test
    fun otpCard_showsIssuer() {
        composeRule.setContent {
            NomaKeyTheme {
                NomaOTPCard(
                    account = Account(
                        id = "1",
                        issuer = "GitHub",
                        accountName = "user@example.com",
                        secret = "JBSWY3DPEHPK3PXP",
                        otpType = OtpType.TOTP,
                        algorithm = Algorithm.SHA1
                    ),
                    onCopy = {},
                    onClick = {}
                )
            }
        }
        composeRule.onNodeWithText("GitHub").assertIsDisplayed()
    }

    @Test
    fun securityHealth_showsChecklist() {
        composeRule.setContent {
            NomaKeyTheme {
                SecurityHealthScreen(
                    rating = 4,
                    checks = listOf(
                        SecurityCheck("App lock enabled", true),
                        SecurityCheck("Backup enabled", false)
                    ),
                    onBack = {}
                )
            }
        }
        composeRule.onNodeWithText("Security health").assertIsDisplayed()
        composeRule.onNodeWithText("App lock enabled").assertIsDisplayed()
    }
}
