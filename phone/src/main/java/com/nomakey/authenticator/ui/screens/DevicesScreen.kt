package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.nomakey.authenticator.security.RootDetector
import androidx.compose.ui.platform.LocalContext
import com.nomakey.authenticator.ui.components.NomaCard
import com.nomakey.authenticator.ui.components.NomaPrimaryButton
import com.nomakey.authenticator.ui.theme.NomaSpacing
import com.nomakey.authenticator.util.TimeDriftChecker

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DevicesScreen(
    lastSyncMessage: String,
    onBack: () -> Unit,
    onSyncNow: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val driftWarning = TimeDriftChecker.getDriftWarning(null)
    val rootWarning = RootDetector.getWarningMessage(context)

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Devices") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(NomaSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NomaSpacing.md)
        ) {
            NomaCard {
                Text("Phone", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(NomaSpacing.sm))
                Text(
                    text = driftWarning ?: "Time synchronized",
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (driftWarning != null) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )
                rootWarning?.let {
                    Spacer(Modifier.height(NomaSpacing.sm))
                    Text(it, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.error)
                }
            }

            NomaCard {
                Text("Wear OS watch", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(NomaSpacing.sm))
                Text(
                    text = lastSyncMessage,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(NomaSpacing.md))
                NomaPrimaryButton(
                    text = "Sync now",
                    onClick = onSyncNow,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
