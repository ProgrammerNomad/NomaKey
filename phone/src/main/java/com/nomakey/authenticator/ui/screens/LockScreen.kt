package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.fragment.app.FragmentActivity
import com.nomakey.authenticator.NomaKeyApplication
import com.nomakey.authenticator.security.BiometricAuth
import com.nomakey.authenticator.ui.components.NomaOutlinedButton
import com.nomakey.authenticator.ui.components.NomaPrimaryButton
import com.nomakey.authenticator.ui.theme.NomaSpacing
import com.nomakey.authenticator.util.NomaHaptics

@Composable
fun LockScreen(
    onUnlocked: () -> Unit
) {
    val context = LocalContext.current
    val view = LocalView.current
    val appLockManager = NomaKeyApplication.instance.appLockManager
    var pin by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var setupPin by remember { mutableStateOf(!appLockManager.hasPin()) }
    var confirmPin by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        if (BiometricAuth.canAuthenticate(context as FragmentActivity) && appLockManager.hasPin()) {
            BiometricAuth.authenticate(
                activity = context,
                title = "Unlock NomaKey",
                subtitle = "Authenticate to view your codes",
                onSuccess = {
                    appLockManager.recordUnlock()
                    NomaHaptics.confirm(view)
                    onUnlocked()
                },
                onError = { errorMessage = it }
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(NomaSpacing.xl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("🔐", style = MaterialTheme.typography.displayLarge)
        Spacer(Modifier.height(NomaSpacing.md))
        Text(
            text = "Unlock NomaKey",
            style = MaterialTheme.typography.headlineMedium
        )
        if (setupPin) {
            Spacer(Modifier.height(NomaSpacing.xs))
            Text(
                text = "Set up a PIN to protect your codes",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(Modifier.height(NomaSpacing.lg))

        OutlinedTextField(
            value = pin,
            onValueChange = { if (it.length <= 6) pin = it },
            label = { Text("PIN") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            singleLine = true
        )

        if (setupPin) {
            Spacer(Modifier.height(NomaSpacing.sm))
            OutlinedTextField(
                value = confirmPin,
                onValueChange = { if (it.length <= 6) confirmPin = it },
                label = { Text("Confirm PIN") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                singleLine = true
            )
        }

        errorMessage?.let {
            Spacer(Modifier.height(NomaSpacing.sm))
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(NomaSpacing.lg))

        NomaPrimaryButton(
            text = if (setupPin) "Save PIN" else "Unlock",
            onClick = {
                if (setupPin) {
                    if (pin.length < 4) {
                        errorMessage = "PIN must be at least 4 digits"
                        return@NomaPrimaryButton
                    }
                    if (pin != confirmPin) {
                        errorMessage = "PINs do not match"
                        return@NomaPrimaryButton
                    }
                    appLockManager.setPin(pin)
                    appLockManager.recordUnlock()
                    NomaHaptics.confirm(view)
                    onUnlocked()
                } else {
                    if (appLockManager.verifyPin(pin)) {
                        appLockManager.recordUnlock()
                        NomaHaptics.confirm(view)
                        onUnlocked()
                    } else {
                        errorMessage = "Incorrect PIN"
                        NomaHaptics.reject(view)
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        if (!setupPin && BiometricAuth.canAuthenticate(context as FragmentActivity)) {
            Spacer(Modifier.height(NomaSpacing.sm))
            NomaOutlinedButton(
                text = "Use biometrics",
                onClick = {
                    BiometricAuth.authenticate(
                        activity = context,
                        title = "Unlock NomaKey",
                        subtitle = "Use biometrics",
                        onSuccess = {
                            appLockManager.recordUnlock()
                            NomaHaptics.confirm(view)
                            onUnlocked()
                        },
                        onError = { errorMessage = it }
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
