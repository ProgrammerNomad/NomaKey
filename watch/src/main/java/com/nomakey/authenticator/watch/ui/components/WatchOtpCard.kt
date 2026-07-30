package com.nomakey.authenticator.watch.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Card
import androidx.wear.compose.material.Text
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.watch.ui.theme.WearTypography

@Composable
fun WatchOtpCard(
    account: Account,
    otp: String,
    secondsRemaining: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(onClick = onClick, modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = account.issuer.ifBlank { account.accountName },
                style = WearTypography.issuer,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = otp.chunked(3).joinToString(" "),
                style = WearTypography.otpDisplay(),
                fontWeight = FontWeight.Bold
            )
            if (account.otpType == OtpType.TOTP) {
                Spacer(Modifier.height(8.dp))
                WatchTimerRing(
                    secondsRemaining = secondsRemaining,
                    period = account.period
                )
                Text(
                    text = "${secondsRemaining}s",
                    style = WearTypography.caption
                )
            }
        }
    }
}

@Composable
fun WatchEmptyState(
    onSyncHint: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "No accounts",
                style = WearTypography.issuer,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Open NomaKey on phone to sync",
                style = WearTypography.caption,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(Modifier.height(8.dp))
            Card(onClick = onSyncHint) {
                Text("Sync", modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp))
            }
        }
    }
}
