package com.nomakey.authenticator.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.ui.icons.AccountIconResolver
import kotlin.math.abs

@Composable
fun NomaAccountAvatar(
    account: Account,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp
) {
    val letter = (account.issuer.ifBlank { account.accountName }.firstOrNull() ?: '?')
        .uppercaseChar()
        .toString()
    val hue = abs(account.issuer.hashCode() % 360).toFloat()
    val bg = Color.hsl(hue, 0.45f, 0.45f)

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(bg),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = letter,
            color = Color.White,
            fontSize = (size.value * 0.4f).sp
        )
    }
}

fun accountIconKey(account: Account): String = AccountIconResolver.resolve(account)
