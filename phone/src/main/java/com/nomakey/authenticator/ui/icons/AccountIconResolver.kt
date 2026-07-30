package com.nomakey.authenticator.ui.icons

import com.nomakey.authenticator.core.model.Account

/**
 * Maps accounts to display icon keys for common services.
 */
object AccountIconResolver {

    private val serviceIcons = mapOf(
        "google" to "google",
        "github" to "github",
        "microsoft" to "microsoft",
        "amazon" to "amazon",
        "aws" to "amazon"
    )

    fun resolve(account: Account): String {
        account.iconKey?.let { return it }
        val key = account.issuer.lowercase()
        serviceIcons.entries.forEach { (pattern, icon) ->
            if (key.contains(pattern)) return icon
        }
        return "default"
    }
}
