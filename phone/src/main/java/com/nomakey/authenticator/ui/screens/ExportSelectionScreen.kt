package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import com.nomakey.authenticator.ui.components.NomaPrimaryButton
import com.nomakey.authenticator.ui.theme.NomaSpacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExportSelectionScreen(
    exportMessage: String?,
    onBack: () -> Unit,
    onExport: (String) -> Unit,
    onExportComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var password by remember { mutableStateOf("") }

    LaunchedEffect(exportMessage) {
        if (exportMessage?.startsWith("Exported to") == true) {
            onExportComplete()
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Export accounts") },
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
            Text(
                text = "Create an encrypted backup file. Choose a strong password - you'll need it to restore.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Export password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            exportMessage?.let {
                Text(it, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(Modifier.weight(1f))

            NomaPrimaryButton(
                text = "Export",
                onClick = { onExport(password) },
                enabled = password.length >= 8,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
