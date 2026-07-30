package com.nomakey.authenticator.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.core.otp.Base32
import com.nomakey.authenticator.core.otp.HotpGenerator
import com.nomakey.authenticator.core.otp.TotpGenerator
import com.nomakey.authenticator.security.ClipboardHelper
import com.nomakey.authenticator.ui.theme.NomaSpacing
import kotlinx.coroutines.delay

@Composable
fun NomaOTPCard(
    account: Account,
    onCopy: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var currentCode by remember(account.id) { mutableStateOf("------") }
    var remainingSeconds by remember(account.id) { mutableIntStateOf(account.period) }
    var showCopied by remember { mutableStateOf(false) }

    LaunchedEffect(account.id, account.otpType, account.period, account.counter) {
        while (true) {
            try {
                val secret = Base32.decode(account.secret)
                if (account.otpType == OtpType.TOTP) {
                    currentCode = TotpGenerator.generate(
                        secret = secret,
                        period = account.period,
                        digits = account.digits,
                        algorithm = account.algorithm.getHmacAlgorithm()
                    )
                    remainingSeconds = TotpGenerator.getRemainingSeconds(period = account.period)
                    delay(1_000)
                } else {
                    currentCode = HotpGenerator.generate(
                        secret = secret,
                        counter = account.counter,
                        digits = account.digits,
                        algorithm = account.algorithm.getHmacAlgorithm()
                    )
                    break
                }
            } catch (_: Exception) {
                currentCode = "ERROR"
                break
            }
        }
    }

    LaunchedEffect(showCopied) {
        if (showCopied) {
            delay(1_000)
            showCopied = false
        }
    }

    val issuer = account.issuer.ifBlank { account.accountName }
    val otpSpaced = currentCode.chunked(3).joinToString(" ")

    NomaCard(
        modifier = modifier.semantics {
            contentDescription = "$issuer, ${account.accountName}, code $otpSpaced, $remainingSeconds seconds remaining"
        },
        onClick = {
            ClipboardHelper.copyOtp(context, currentCode)
            onCopy()
            showCopied = true
            onClick()
        }
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            NomaAccountAvatar(account = account)
            Spacer(Modifier.width(NomaSpacing.sm))
            Column(Modifier.weight(1f)) {
                Text(text = issuer, style = MaterialTheme.typography.titleMedium)
                if (account.accountName.isNotBlank() && account.issuer.isNotBlank()) {
                    Text(
                        text = account.accountName,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        Spacer(Modifier.height(NomaSpacing.md))
        Text(
            text = if (showCopied) "Copied!" else otpSpaced,
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Bold
        )
        if (account.otpType == OtpType.TOTP) {
            Spacer(Modifier.height(NomaSpacing.sm))
            NomaCountdownTimer(
                secondsRemaining = remainingSeconds,
                period = account.period
            )
            Text(
                text = "${remainingSeconds}s",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
