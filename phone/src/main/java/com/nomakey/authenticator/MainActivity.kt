package com.nomakey.authenticator

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.fragment.app.FragmentActivity
import androidx.navigation.compose.rememberNavController
import com.nomakey.authenticator.security.ScreenshotBlocker
import com.nomakey.authenticator.ui.navigation.NomaKeyNavHost
import com.nomakey.authenticator.ui.navigation.Routes
import com.nomakey.authenticator.ui.screens.isOnboardingCompleted
import com.nomakey.authenticator.ui.theme.NomaKeyTheme

class MainActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val app = application as NomaKeyApplication
        val appLock = app.appLockManager
        val startDestination = when {
            !isOnboardingCompleted(this) -> Routes.ONBOARDING
            appLock.isAppLockEnabled() && (appLock.shouldShowLock() || !appLock.hasPin()) -> Routes.LOCK
            else -> Routes.ACCOUNT_LIST
        }

        setContent {
            NomaKeyTheme {
                val navController = rememberNavController()

                DisposableEffect(appLock.isScreenshotBlockEnabled()) {
                    if (appLock.isScreenshotBlockEnabled()) {
                        ScreenshotBlocker.enable(this@MainActivity)
                    }
                    onDispose {
                        ScreenshotBlocker.disable(this@MainActivity)
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NomaKeyNavHost(
                        navController = navController,
                        startDestination = startDestination
                    )
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
        val appLock = (application as NomaKeyApplication).appLockManager
        if (appLock.isAppLockEnabled()) {
            appLock.lockNow()
        }
    }
}
