package com.nomakey.authenticator.ui.screens

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.nomakey.authenticator.ui.components.NomaPrimaryButton
import com.nomakey.authenticator.ui.components.NomaTextButton
import com.nomakey.authenticator.ui.theme.NomaSpacing

private const val PREFS_NAME = "nomakey"
private const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"

private data class OnboardingStep(
    val emoji: String,
    val title: String,
    val description: String
)

private val steps = listOf(
    OnboardingStep("🔐", "Secure 2FA on your terms", "NomaKey keeps your authenticator codes private and under your control."),
    OnboardingStep("📴", "Offline first", "No cloud account required. Your secrets stay on your device."),
    OnboardingStep("⌚", "Watch ready", "Phone and watch work together - or independently when you need them."),
    OnboardingStep("📷", "Camera for QR codes", "Grant camera access to scan setup codes quickly. You can skip and add accounts manually.")
)

fun isOnboardingCompleted(context: Context): Boolean {
    return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .getBoolean(KEY_ONBOARDING_COMPLETED, false)
}

fun markOnboardingCompleted(context: Context) {
    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .edit()
        .putBoolean(KEY_ONBOARDING_COMPLETED, true)
        .apply()
}

@Composable
fun OnboardingScreen(
    onComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var currentStep by remember { mutableIntStateOf(0) }
    val step = steps[currentStep]

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(NomaSpacing.xl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            NomaTextButton(
                text = "Skip",
                onClick = {
                    markOnboardingCompleted(context)
                    onComplete()
                }
            )
        }

        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = step.emoji, style = MaterialTheme.typography.displayLarge)
            Spacer(Modifier.height(NomaSpacing.lg))
            Text(
                text = step.title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(NomaSpacing.md))
            Text(
                text = step.description,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(NomaSpacing.lg))
            Text(
                text = "${currentStep + 1} of ${steps.size}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(NomaSpacing.sm)
        ) {
            NomaPrimaryButton(
                text = if (currentStep == steps.lastIndex) "Get started" else "Next",
                onClick = {
                    if (currentStep == steps.lastIndex) {
                        markOnboardingCompleted(context)
                        onComplete()
                    } else {
                        currentStep++
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
            if (currentStep > 0) {
                NomaTextButton(
                    text = "Back",
                    onClick = { currentStep-- },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
