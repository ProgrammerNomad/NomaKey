package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.nomakey.authenticator.ui.components.NomaBadge
import com.nomakey.authenticator.ui.components.NomaBadgeVariant
import com.nomakey.authenticator.ui.components.NomaCard
import com.nomakey.authenticator.ui.theme.NomaSpacing
import com.nomakey.authenticator.ui.viewmodel.SecurityCheck

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecurityHealthScreen(
    rating: Int,
    checks: List<SecurityCheck>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Security health") },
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
                Text("Overall rating", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(NomaSpacing.sm))
                Row(horizontalArrangement = Arrangement.spacedBy(NomaSpacing.xs)) {
                    repeat(5) { index ->
                        Icon(
                            imageVector = if (index < rating) Icons.Filled.Star else Icons.Outlined.Star,
                            contentDescription = null,
                            tint = if (index < rating) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
                }
            }

            Text("Checklist", style = MaterialTheme.typography.titleSmall)

            checks.forEach { check ->
                NomaCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(NomaSpacing.sm)
                    ) {
                        Text(
                            text = check.label,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.weight(1f)
                        )
                        NomaBadge(
                            text = if (check.passed) "Pass" else "Action",
                            variant = if (check.passed) NomaBadgeVariant.Success else NomaBadgeVariant.Warning
                        )
                    }
                }
            }
        }
    }
}
