package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.nomakey.authenticator.ui.components.NomaPrimaryButton
import com.nomakey.authenticator.ui.theme.NomaSpacing

@Composable
fun ImportSummaryScreen(
    importedCount: Int,
    skippedCount: Int,
    onDone: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(NomaSpacing.xl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "✅", style = MaterialTheme.typography.displayLarge)
        Spacer(Modifier.height(NomaSpacing.lg))
        Text(
            text = "Import complete",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(NomaSpacing.md))
        Text(
            text = "$importedCount imported",
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )
        if (skippedCount > 0) {
            Spacer(Modifier.height(NomaSpacing.sm))
            Text(
                text = "$skippedCount skipped (duplicates)",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }

        Spacer(Modifier.height(NomaSpacing.xl))

        NomaPrimaryButton(
            text = "Done",
            onClick = onDone,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
