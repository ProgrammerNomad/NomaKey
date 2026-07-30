package com.nomakey.authenticator.watch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.nomakey.authenticator.core.crypto.KeystoreManager
import com.nomakey.authenticator.core.crypto.SecretEncryption
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.watch.ui.WatchOtpScreen
import com.nomakey.authenticator.watch.ui.theme.NomaWearTheme

class MainActivity : ComponentActivity() {

    private lateinit var secretEncryption: SecretEncryption

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        secretEncryption = SecretEncryption(KeystoreManager(this))

        setContent {
            NomaWearTheme {
                var accounts by remember { mutableStateOf(secretEncryption.getAllAccounts()) }

                LaunchedEffect(Unit) {
                    accounts = secretEncryption.getAllAccounts()
                }

                WatchOtpScreen(
                    accounts = accounts,
                    modifier = Modifier.fillMaxSize(),
                    onRefresh = { accounts = secretEncryption.getAllAccounts() }
                )
            }
        }
    }
}
