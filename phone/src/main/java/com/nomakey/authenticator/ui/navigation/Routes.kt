package com.nomakey.authenticator.ui.navigation

object Routes {
    const val LOCK = "lock"
    const val ACCOUNT_LIST = "account_list"
    const val ADD_ACCOUNT = "add_account"
    const val ACCOUNT_DETAIL = "account_detail/{accountId}"
    const val SETTINGS = "settings"

    fun accountDetail(accountId: String) = "account_detail/$accountId"
}
