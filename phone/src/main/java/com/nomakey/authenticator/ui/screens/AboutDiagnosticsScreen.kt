package com.nomakey.authenticator.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.nomakey.authenticator.BuildConfig
import com.nomakey.authenticator.ui.components.NomaCard
import com.nomakey.authenticator.ui.components.NomaPrimaryButton
import com.nomakey.authenticator.ui.theme.NomaSpacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutDiagnosticsScreen(
    diagnosticsText: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("About & diagnostics") },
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
                Text("NomaKey Authenticator", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(NomaSpacing.sm))
                Text(
                    text = "Version ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(NomaSpacing.sm))
                Text(
                    text = "Offline-first 2FA for Android & Wear OS",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            NomaCard {
                Text("Diagnostics", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(NomaSpacing.sm))
                Text(
                    text = diagnosticsText,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            NomaPrimaryButton(
                text = "Copy diagnostics",
                onClick = {
                    val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE)
                        as android.content.ClipboardManager
                    clipboard.setPrimaryClip(
                        android.content.ClipData.newPlainText("NomaKey Diagnostics", diagnosticsText)
                    )
                    Toast.makeText(context, "Diagnostics copied", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
