package com.nomakey.authenticator.ui.navigation

import androidx.activity.ComponentActivity
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.nomakey.authenticator.NomaKeyApplication
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.ui.screens.*
import com.nomakey.authenticator.ui.theme.NomaMotion
import com.nomakey.authenticator.ui.viewmodel.AccountListViewModel
import com.nomakey.authenticator.ui.viewmodel.AddAccountViewModel
import com.nomakey.authenticator.ui.viewmodel.SecurityHealthViewModel
import com.nomakey.authenticator.ui.viewmodel.SettingsViewModel
import com.nomakey.authenticator.ui.viewmodel.ViewModelFactory

@Composable
fun NomaKeyNavHost(
    navController: NavHostController,
    startDestination: String
) {
    val app = NomaKeyApplication.instance
    val activity = LocalContext.current as ComponentActivity

    val basicFactory = ViewModelFactory(app.accountRepository)
    val fullFactory = ViewModelFactory(
        app.accountRepository,
        app.appLockManager,
        app.backupManager,
        app.watchSyncManager
    )

    val addAccountViewModel: AddAccountViewModel = viewModel(activity, factory = basicFactory)

    NavHost(
        navController = navController,
        startDestination = startDestination,
        enterTransition = { fadeIn(animationSpec = tween(NomaMotion.Medium)) },
        exitTransition = { fadeOut(animationSpec = tween(NomaMotion.Fast)) },
        popEnterTransition = { fadeIn(animationSpec = tween(NomaMotion.Medium)) },
        popExitTransition = { fadeOut(animationSpec = tween(NomaMotion.Fast)) }
    ) {
        composable(Routes.ONBOARDING) {
            OnboardingScreen(
                onComplete = {
                    val lockNeeded = app.appLockManager.isAppLockEnabled() &&
                        (app.appLockManager.shouldShowLock() || !app.appLockManager.hasPin())
                    navController.navigate(if (lockNeeded) Routes.LOCK else Routes.ACCOUNT_LIST) {
                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                    }
                }
            )
        }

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
            val viewModel: AccountListViewModel = viewModel(factory = basicFactory)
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
                onUndoDelete = viewModel::undoDelete,
                onClearUndo = viewModel::clearUndoBuffer,
                onSettingsClick = { navController.navigate(Routes.SETTINGS) },
                onDismissError = viewModel::clearError
            )
        }

        composable(Routes.ADD_ACCOUNT) {
            val uiState by addAccountViewModel.uiState.collectAsState()
            var previewNavigated by remember { mutableStateOf(false) }

            LaunchedEffect(uiState.pendingAccount, uiState.pendingImport) {
                if (previewNavigated) return@LaunchedEffect
                when {
                    uiState.pendingAccount != null -> {
                        previewNavigated = true
                        navController.navigate(Routes.SCANNER_PREVIEW)
                    }
                    uiState.pendingImport.isNotEmpty() -> {
                        previewNavigated = true
                        navController.navigate(Routes.IMPORT_PREVIEW)
                    }
                }
            }

            LaunchedEffect(uiState.pendingAccount, uiState.pendingImport) {
                if (uiState.pendingAccount == null && uiState.pendingImport.isEmpty()) {
                    previewNavigated = false
                }
            }

            AddAccountScreen(
                isSaving = uiState.isSaving,
                errorMessage = uiState.errorMessage,
                onBack = { navController.popBackStack() },
                onQrScanned = { uri ->
                    addAccountViewModel.parseQrForPreview(uri)
                },
                onSaveManual = addAccountViewModel::saveManual,
                onAccountSaved = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.SCANNER_PREVIEW) {
            val uiState by addAccountViewModel.uiState.collectAsState()

            ScannerPreviewScreen(
                pendingAccount = uiState.pendingAccount,
                duplicateAccount = uiState.duplicateAccount,
                isSaving = uiState.isSaving,
                errorMessage = uiState.errorMessage,
                onBack = {
                    addAccountViewModel.clearPending()
                    navController.popBackStack()
                },
                onCancel = {
                    addAccountViewModel.clearPending()
                    navController.popBackStack()
                },
                onSave = { replaceDuplicate ->
                    addAccountViewModel.savePendingAccount(replaceDuplicate = replaceDuplicate) {
                        addAccountViewModel.clearPending()
                        navController.popBackStack(Routes.ADD_ACCOUNT, inclusive = true)
                    }
                }
            )
        }

        composable(Routes.IMPORT_PREVIEW) {
            val uiState by addAccountViewModel.uiState.collectAsState()
            val duplicateKeys = findDuplicateKeys(uiState.pendingImport, app.accountRepository)

            ImportPreviewScreen(
                pendingImport = uiState.pendingImport,
                duplicateIssuers = duplicateKeys,
                isSaving = uiState.isSaving,
                errorMessage = uiState.errorMessage,
                onBack = { navController.popBackStack() },
                onCancel = {
                    addAccountViewModel.clearPending()
                    navController.popBackStack()
                },
                onImport = {
                    addAccountViewModel.importPending { imported, skipped ->
                        navController.navigate(Routes.importSummary(imported, skipped)) {
                            popUpTo(Routes.IMPORT_PREVIEW) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable(
            route = Routes.IMPORT_SUMMARY,
            arguments = listOf(
                navArgument("imported") { type = NavType.IntType },
                navArgument("skipped") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val imported = backStackEntry.arguments?.getInt("imported") ?: 0
            val skipped = backStackEntry.arguments?.getInt("skipped") ?: 0

            ImportSummaryScreen(
                importedCount = imported,
                skippedCount = skipped,
                onDone = {
                    addAccountViewModel.clearPending()
                    navController.popBackStack(Routes.ACCOUNT_LIST, inclusive = false)
                }
            )
        }

        composable(
            route = Routes.ACCOUNT_DETAIL,
            arguments = listOf(navArgument("accountId") { type = NavType.StringType })
        ) { backStackEntry ->
            val accountId = backStackEntry.arguments?.getString("accountId") ?: return@composable
            val listViewModel: AccountListViewModel = viewModel(factory = basicFactory)
            val uiState by listViewModel.uiState.collectAsState()

            LaunchedEffect(Unit) {
                if (uiState.accounts.isEmpty()) {
                    listViewModel.loadAccounts()
                }
            }

            val account = uiState.accounts.find { it.id == accountId }
            if (account != null) {
                AccountDetailScreen(
                    account = account,
                    onBack = { navController.popBackStack() },
                    onDelete = {
                        listViewModel.deleteAccount(account.id)
                        navController.popBackStack()
                    },
                    onIncrementHotp = { listViewModel.incrementHotpCounter(account.id) },
                    onSendToWatch = { app.watchSyncManager.sendAccount(account) }
                )
            }
        }

        composable(Routes.SETTINGS) {
            val viewModel: SettingsViewModel = viewModel(factory = fullFactory)
            val uiState by viewModel.uiState.collectAsState()

            SettingsScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onAppLockEnabledChange = viewModel::setAppLockEnabled,
                onAutoLockTimeoutChange = viewModel::setAutoLockTimeoutMinutes,
                onScreenshotBlockChange = viewModel::setScreenshotBlockEnabled,
                onNavigateBackup = { navController.navigate(Routes.BACKUP_RESTORE) },
                onNavigateExport = { navController.navigate(Routes.EXPORT_SELECTION) },
                onNavigateSecurityHealth = { navController.navigate(Routes.SECURITY_HEALTH) },
                onNavigateDevices = { navController.navigate(Routes.DEVICES) },
                onNavigateAbout = { navController.navigate(Routes.ABOUT_DIAGNOSTICS) },
                onNavigateImport = { navController.navigate(Routes.BACKUP_RESTORE) }
            )
        }

        composable(Routes.EXPORT_SELECTION) {
            val viewModel: SettingsViewModel = viewModel(factory = fullFactory)
            val uiState by viewModel.uiState.collectAsState()

            ExportSelectionScreen(
                exportMessage = uiState.exportMessage,
                onBack = { navController.popBackStack() },
                onExport = viewModel::exportBackup,
                onExportComplete = { navController.navigate(Routes.EXPORT_QR) }
            )
        }

        composable(Routes.EXPORT_QR) {
            val viewModel: SettingsViewModel = viewModel(factory = fullFactory)
            val uiState by viewModel.uiState.collectAsState()

            ExportQrScreen(
                exportMessage = uiState.exportMessage,
                onBack = { navController.popBackStack() },
                onDone = {
                    navController.popBackStack(Routes.SETTINGS, inclusive = false)
                }
            )
        }

        composable(Routes.BACKUP_RESTORE) {
            val viewModel: SettingsViewModel = viewModel(factory = fullFactory)
            val uiState by viewModel.uiState.collectAsState()
            val addState by addAccountViewModel.uiState.collectAsState()
            var importNavigated by remember { mutableStateOf(false) }

            BackupRestoreScreen(
                backupAvailable = uiState.backupAvailable,
                backupMessage = uiState.backupMessage,
                importMessage = uiState.importMessage,
                onBack = { navController.popBackStack() },
                onNavigateExport = { navController.navigate(Routes.EXPORT_SELECTION) },
                onParseMigrationImport = { text ->
                    addAccountViewModel.parseImportText(text)
                },
                onImportBackup = viewModel::importBackup
            )

            LaunchedEffect(addState.pendingImport) {
                if (addState.pendingImport.isNotEmpty() && !importNavigated) {
                    importNavigated = true
                    navController.navigate(Routes.IMPORT_PREVIEW)
                }
                if (addState.pendingImport.isEmpty()) {
                    importNavigated = false
                }
            }
        }

        composable(Routes.SECURITY_HEALTH) {
            val viewModel: SecurityHealthViewModel = viewModel(factory = fullFactory)
            val uiState by viewModel.uiState.collectAsState()

            LaunchedEffect(Unit) { viewModel.refresh() }

            SecurityHealthScreen(
                rating = uiState.rating,
                checks = uiState.checks,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.DEVICES) {
            val viewModel: SettingsViewModel = viewModel(factory = fullFactory)
            val uiState by viewModel.uiState.collectAsState()

            DevicesScreen(
                lastSyncMessage = uiState.lastSyncMessage,
                onBack = { navController.popBackStack() },
                onSyncNow = viewModel::syncNow
            )
        }

        composable(Routes.ABOUT_DIAGNOSTICS) {
            val viewModel: SettingsViewModel = viewModel(factory = fullFactory)

            AboutDiagnosticsScreen(
                diagnosticsText = viewModel.getDiagnosticsText(),
                onBack = { navController.popBackStack() }
            )
        }
    }
}

private fun findDuplicateKeys(
    pending: List<Account>,
    repository: com.nomakey.authenticator.core.data.AccountRepository
): Set<String> {
    val existing = repository.getAllAccounts().getOrNull() ?: return emptySet()
    return pending.mapNotNull { account ->
        val key = "${account.issuer.lowercase()}|${account.accountName.lowercase()}"
        if (existing.any {
                it.issuer.equals(account.issuer, ignoreCase = true) &&
                    it.accountName.equals(account.accountName, ignoreCase = true)
            }
        ) key else null
    }.toSet()
}
