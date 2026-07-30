package com.nomakey.authenticator.security

import android.app.Activity
import android.view.WindowManager

/**
 * Prevents screenshots and screen recording on sensitive screens.
 */
object ScreenshotBlocker {

    fun enable(activity: Activity) {
        activity.window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
    }

    fun disable(activity: Activity) {
        activity.window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
    }
}
