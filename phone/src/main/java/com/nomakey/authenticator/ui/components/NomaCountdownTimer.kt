package com.nomakey.authenticator.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.nomakey.authenticator.ui.theme.NomaOtpUrgent

enum class TimerStyle { Linear, Circular }

@Composable
fun NomaCountdownTimer(
    secondsRemaining: Int,
    period: Int = 30,
    style: TimerStyle = TimerStyle.Linear,
    modifier: Modifier = Modifier
) {
    val progress = secondsRemaining.toFloat() / period.coerceAtLeast(1)
    val urgent = secondsRemaining in 1..5
    val color = if (urgent) NomaOtpUrgent else MaterialTheme.colorScheme.primary

    if (style == TimerStyle.Linear) {
        LinearProgressIndicator(
            progress = progress.coerceIn(0f, 1f),
            modifier = modifier
                .fillMaxWidth()
                .height(4.dp)
                .semantics {
                    contentDescription = "$secondsRemaining seconds remaining"
                },
            color = color,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )
    } else {
        Text(
            text = "${secondsRemaining}s",
            style = MaterialTheme.typography.labelSmall,
            color = color,
            modifier = modifier.semantics {
                contentDescription = "$secondsRemaining seconds remaining"
            }
        )
    }
}
