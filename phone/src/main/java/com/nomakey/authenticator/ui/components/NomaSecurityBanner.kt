package com.nomakey.authenticator.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.nomakey.authenticator.ui.theme.NomaKeyError
import com.nomakey.authenticator.ui.theme.NomaOtpUrgent
import com.nomakey.authenticator.ui.theme.NomaSpacing

enum class BannerSeverity { Info, Warning, Error }

@Composable
fun NomaSecurityBanner(
    message: String,
    actionLabel: String,
    onAction: () -> Unit,
    onDismiss: () -> Unit,
    severity: BannerSeverity,
    modifier: Modifier = Modifier
) {
    val container = when (severity) {
        BannerSeverity.Info -> MaterialTheme.colorScheme.primaryContainer
        BannerSeverity.Warning -> MaterialTheme.colorScheme.tertiaryContainer
        BannerSeverity.Error -> MaterialTheme.colorScheme.errorContainer
    }
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = container)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(NomaSpacing.md),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = message, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
            NomaTextButton(text = actionLabel, onClick = onAction)
            NomaTextButton(text = "Dismiss", onClick = onDismiss)
        }
    }
}
