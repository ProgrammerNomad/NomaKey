package com.nomakey.authenticator.ui.navigation

object Routes {
    const val LOCK = "lock"
    const val ONBOARDING = "onboarding"
    const val ACCOUNT_LIST = "account_list"
    const val ADD_ACCOUNT = "add_account"
    const val SCANNER_PREVIEW = "scanner_preview"
    const val IMPORT_PREVIEW = "import_preview"
    const val IMPORT_SUMMARY = "import_summary/{imported}/{skipped}"

    fun importSummary(imported: Int, skipped: Int) = "import_summary/$imported/$skipped"
    const val ACCOUNT_DETAIL = "account_detail/{accountId}"
    const val SETTINGS = "settings"
    const val EXPORT_SELECTION = "export_selection"
    const val EXPORT_QR = "export_qr"
    const val BACKUP_RESTORE = "backup_restore"
    const val SECURITY_HEALTH = "security_health"
    const val DEVICES = "devices"
    const val ABOUT_DIAGNOSTICS = "about_diagnostics"

    fun accountDetail(accountId: String) = "account_detail/$accountId"
}
