package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.fragment.app.FragmentActivity
import com.nomakey.authenticator.NomaKeyApplication
import com.nomakey.authenticator.security.BiometricAuth

@Composable
fun LockScreen(
    onUnlocked: () -> Unit
) {
    val context = LocalContext.current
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
                    onUnlocked()
                },
                onError = { errorMessage = it }
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("🔐", style = MaterialTheme.typography.displayLarge)
        Spacer(Modifier.height(16.dp))
        Text(
            text = if (setupPin) "Set up PIN" else "Enter PIN",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = pin,
            onValueChange = { if (it.length <= 6) pin = it },
            label = { Text("PIN") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            singleLine = true
        )

        if (setupPin) {
            Spacer(Modifier.height(12.dp))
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
            Spacer(Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                if (setupPin) {
                    if (pin.length < 4) {
                        errorMessage = "PIN must be at least 4 digits"
                        return@Button
                    }
                    if (pin != confirmPin) {
                        errorMessage = "PINs do not match"
                        return@Button
                    }
                    appLockManager.setPin(pin)
                    appLockManager.recordUnlock()
                    onUnlocked()
                } else {
                    if (appLockManager.verifyPin(pin)) {
                        appLockManager.recordUnlock()
                        onUnlocked()
                    } else {
                        errorMessage = "Incorrect PIN"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (setupPin) "Save PIN" else "Unlock")
        }

        if (!setupPin && BiometricAuth.canAuthenticate(context as FragmentActivity)) {
            Spacer(Modifier.height(12.dp))
            OutlinedButton(
                onClick = {
                    BiometricAuth.authenticate(
                        activity = context,
                        title = "Unlock NomaKey",
                        subtitle = "Use biometrics",
                        onSuccess = {
                            appLockManager.recordUnlock()
                            onUnlocked()
                        },
                        onError = { errorMessage = it }
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Use biometrics")
            }
        }
    }
}
