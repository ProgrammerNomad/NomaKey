package com.nomakey.authenticator.watch.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.view.HapticFeedbackConstants
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.core.otp.Base32
import com.nomakey.authenticator.core.otp.HotpGenerator
import com.nomakey.authenticator.core.otp.TotpGenerator
import com.nomakey.authenticator.watch.ui.components.WatchEmptyState
import com.nomakey.authenticator.watch.ui.components.WatchOtpCard
import kotlinx.coroutines.delay

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun WatchOtpScreen(
    accounts: List<Account>,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val view = LocalView.current

    LaunchedEffect(Unit) {
        while (true) {
            delay(30_000)
            onRefresh()
        }
    }

    if (accounts.isEmpty()) {
        WatchEmptyState(
            onSyncHint = onRefresh,
            modifier = modifier
        )
        return
    }

    val pagerState = rememberPagerState(pageCount = { accounts.size })

    HorizontalPager(
        state = pagerState,
        modifier = modifier.fillMaxSize()
    ) { page ->
        val account = accounts[page]
        WatchAccountPage(
            account = account,
            onCopy = { code ->
                copyOtp(context, code)
                view.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
            },
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp, vertical = 12.dp)
        )
    }
}

@Composable
private fun WatchAccountPage(
    account: Account,
    onCopy: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var code by remember(account.id) { mutableStateOf("------") }
    var remaining by remember(account.id) { mutableIntStateOf(account.period) }

    LaunchedEffect(account.id, account.otpType, account.period, account.counter) {
        while (true) {
            try {
                val secret = Base32.decode(account.secret)
                if (account.otpType == OtpType.TOTP) {
                    val newCode = TotpGenerator.generate(
                        secret = secret,
                        period = account.period,
                        digits = account.digits,
                        algorithm = account.algorithm.getHmacAlgorithm()
                    )
                    if (newCode != code) code = newCode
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

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        WatchOtpCard(
            account = account,
            otp = code,
            secondsRemaining = remaining,
            onClick = { onCopy(code) }
        )
    }
}

private fun copyOtp(context: Context, code: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText("OTP", code))
}
