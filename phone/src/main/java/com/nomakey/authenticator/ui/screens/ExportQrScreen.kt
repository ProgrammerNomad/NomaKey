package com.nomakey.authenticator.ui.screens

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.nomakey.authenticator.security.ScreenshotBlocker
import com.nomakey.authenticator.ui.components.NomaCard
import com.nomakey.authenticator.ui.components.NomaPrimaryButton
import com.nomakey.authenticator.ui.theme.NomaSpacing
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExportQrScreen(
    exportMessage: String?,
    onBack: () -> Unit,
    onDone: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var secondsRemaining by remember { mutableIntStateOf(120) }

    DisposableEffect(Unit) {
        val activity = context as? Activity
        activity?.let { ScreenshotBlocker.enable(it) }
        onDispose { activity?.let { ScreenshotBlocker.disable(it) } }
    }

    LaunchedEffect(Unit) {
        while (secondsRemaining > 0) {
            delay(1_000)
            secondsRemaining--
        }
        onDone()
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Export complete") },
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
                .padding(NomaSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NomaSpacing.md)
        ) {
            NomaCard {
                Text(
                    text = "⚠ Keep your backup file secure",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.error
                )
                Spacer(Modifier.height(NomaSpacing.sm))
                Text(
                    text = "Anyone with the file and password can access your accounts. Store it safely and delete temporary copies.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            exportMessage?.let {
                NomaCard {
                    Text(text = it, style = MaterialTheme.typography.bodyLarge)
                }
            }

            Text(
                text = "This screen closes in ${secondsRemaining}s",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.weight(1f))

            NomaPrimaryButton(
                text = "Done",
                onClick = onDone,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
