package com.nomakey.authenticator.watch.ui

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.material.Card
import androidx.wear.compose.material.CircularProgressIndicator
import androidx.wear.compose.material.Text
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.core.otp.Base32
import com.nomakey.authenticator.core.otp.HotpGenerator
import com.nomakey.authenticator.core.otp.TotpGenerator
import kotlinx.coroutines.delay

@Composable
fun WatchOtpScreen(
    accounts: List<Account>,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(Unit) {
        while (true) {
            delay(30_000)
            onRefresh()
        }
    }

    if (accounts.isEmpty()) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                text = "No accounts.\nSync from phone.",
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(16.dp)
            )
        }
        return
    }

    ScalingLazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(accounts, key = { it.id }) { account ->
            WatchAccountItem(account = account)
        }
    }
}

@Composable
private fun WatchAccountItem(account: Account) {
    var code by remember(account.id) { mutableStateOf("------") }
    var remaining by remember(account.id) { mutableStateOf(account.period) }

    LaunchedEffect(account.id, account.counter) {
        while (true) {
            try {
                val secret = Base32.decode(account.secret)
                if (account.otpType == OtpType.TOTP) {
                    code = TotpGenerator.generate(
                        secret = secret,
                        period = account.period,
                        digits = account.digits,
                        algorithm = account.algorithm.getHmacAlgorithm()
                    )
                    remaining = TotpGenerator.getRemainingSeconds(period = account.period)
                    delay(1_000)
                } else {
                    code = HotpGenerator.generate(
                        secret = secret,
                        counter = account.counter,
                        digits = account.digits,
                        algorithm = account.algorithm.getHmacAlgorithm()
                    )
                    break
                }
            } catch (_: Exception) {
                code = "ERR"
                break
            }
        }
    }

    Card(onClick = { }) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = account.issuer.ifBlank { account.accountName })
            Spacer(Modifier.height(4.dp))
            Text(text = code, fontWeight = FontWeight.Bold)
            if (account.otpType == OtpType.TOTP) {
                Spacer(Modifier.height(4.dp))
                CircularProgressIndicator(
                    progress = remaining.toFloat() / account.period,
                    modifier = Modifier.size(24.dp),
                    strokeWidth = 2.dp
                )
            }
        }
    }
}
