package com.nomakey.authenticator.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.nomakey.authenticator.NomaKeyApplication
import com.nomakey.authenticator.ui.screens.AccountDetailScreen
import com.nomakey.authenticator.ui.screens.AccountListScreen
import com.nomakey.authenticator.ui.screens.AddAccountScreen
import com.nomakey.authenticator.ui.screens.LockScreen
import com.nomakey.authenticator.ui.screens.SettingsScreen
import com.nomakey.authenticator.ui.viewmodel.AccountListViewModel
import com.nomakey.authenticator.ui.viewmodel.AddAccountViewModel
import com.nomakey.authenticator.ui.viewmodel.SettingsViewModel
import com.nomakey.authenticator.ui.viewmodel.ViewModelFactory

@Composable
fun NomaKeyNavHost(
    navController: NavHostController,
    startDestination: String
) {
    val factory = ViewModelFactory(NomaKeyApplication.instance.accountRepository)

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Routes.LOCK) {
            LockScreen(
                onUnlocked = {
                    navController.navigate(Routes.ACCOUNT_LIST) {
                        popUpTo(Routes.LOCK) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.ACCOUNT_LIST) {
            val viewModel: AccountListViewModel = viewModel(factory = factory)
            val uiState by viewModel.uiState.collectAsState()

            LaunchedEffect(Unit) {
                viewModel.loadAccounts()
            }

            AccountListScreen(
                accounts = uiState.accounts,
                searchQuery = uiState.searchQuery,
                isLoading = uiState.isLoading,
                errorMessage = uiState.errorMessage,
                onSearchQueryChange = viewModel::updateSearchQuery,
                onAddAccountClick = { navController.navigate(Routes.ADD_ACCOUNT) },
                onAccountClick = { account ->
                    navController.navigate(Routes.accountDetail(account.id))
                },
                onDeleteAccount = viewModel::deleteAccount,
                onSettingsClick = { navController.navigate(Routes.SETTINGS) },
                onDismissError = viewModel::clearError
            )
        }

        composable(Routes.ADD_ACCOUNT) {
            val viewModel: AddAccountViewModel = viewModel(factory = factory)

            AddAccountScreen(
                onBack = { navController.popBackStack() },
                onAccountSaved = {
                    navController.popBackStack()
                },
                onSaveFromQr = viewModel::saveFromOtpAuthUri,
                onSaveManual = viewModel::saveManual
            )
        }

        composable(
            route = Routes.ACCOUNT_DETAIL,
            arguments = listOf(navArgument("accountId") { type = NavType.StringType })
        ) { backStackEntry ->
            val accountId = backStackEntry.arguments?.getString("accountId") ?: return@composable
            val listViewModel: AccountListViewModel = viewModel(factory = factory)
            val account = listViewModel.uiState.collectAsState().value.accounts
                .find { it.id == accountId }

            if (account != null) {
                AccountDetailScreen(
                    account = account,
                    onBack = { navController.popBackStack() },
                    onDelete = {
                        listViewModel.deleteAccount(account.id)
                        navController.popBackStack()
                    },
                    onIncrementHotp = { listViewModel.incrementHotpCounter(account.id) },
                    onSendToWatch = {
                        NomaKeyApplication.instance.watchSyncManager.sendAccount(account)
                    }
                )
            }
        }

        composable(Routes.SETTINGS) {
            val viewModel: SettingsViewModel = viewModel(
                factory = ViewModelFactory(
                    NomaKeyApplication.instance.accountRepository,
                    NomaKeyApplication.instance.appLockManager,
                    NomaKeyApplication.instance.backupManager,
                    NomaKeyApplication.instance.watchSyncManager
                )
            )
            val uiState by viewModel.uiState.collectAsState()

            SettingsScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onAppLockEnabledChange = viewModel::setAppLockEnabled,
                onAutoLockTimeoutChange = viewModel::setAutoLockTimeoutMinutes,
                onScreenshotBlockChange = viewModel::setScreenshotBlockEnabled,
                onExportBackup = viewModel::exportBackup,
                onImportBackup = viewModel::importBackup
            )
        }
    }
}
