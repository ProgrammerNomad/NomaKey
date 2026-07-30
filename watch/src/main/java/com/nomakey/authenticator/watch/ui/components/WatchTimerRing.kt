package com.nomakey.authenticator.watch.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.CircularProgressIndicator
import com.nomakey.authenticator.watch.ui.theme.WearPrimary
import com.nomakey.authenticator.watch.ui.theme.WearUrgent

@Composable
fun WatchTimerRing(
    secondsRemaining: Int,
    period: Int,
    modifier: Modifier = Modifier
) {
    val urgent = secondsRemaining in 1..5
    CircularProgressIndicator(
        progress = secondsRemaining.toFloat() / period.coerceAtLeast(1),
        modifier = modifier.size(32.dp),
        strokeWidth = 3.dp,
        indicatorColor = if (urgent) WearUrgent else WearPrimary,
        trackColor = Color.DarkGray
    )
}
