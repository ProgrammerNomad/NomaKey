package com.nomakey.authenticator

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.nomakey.authenticator.ui.screens.AccountListScreen
import com.nomakey.authenticator.ui.theme.NomaKeyTheme
import org.junit.Rule
import org.junit.Test

class AccountListScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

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
                    onSettingsClick = {},
                    onDismissError = {}
                )
            }
        }
        composeRule.onNodeWithText("No Accounts Yet").assertIsDisplayed()
    }
}
