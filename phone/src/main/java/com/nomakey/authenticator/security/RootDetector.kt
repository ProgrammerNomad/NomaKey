package com.nomakey.authenticator.security

import android.content.Context
import java.io.File
import java.io.IOException

/**
 * Basic root/compromise detection heuristics.
 */
object RootDetector {

    fun isDeviceCompromised(): Boolean {
        return checkSuBinary() || checkBuildTags() || checkRootApps()
    }

    fun getWarningMessage(context: Context): String? {
        return if (isDeviceCompromised()) {
            "This device may be rooted or compromised. OTP secrets could be at risk."
        } else {
            null
        }
    }

    private fun checkSuBinary(): Boolean {
        val paths = arrayOf(
            "/system/app/Superuser.apk",
            "/sbin/su",
            "/system/bin/su",
            "/system/xbin/su",
            "/data/local/xbin/su",
            "/data/local/bin/su",
            "/system/sd/xbin/su",
            "/system/bin/failsafe/su",
            "/data/local/su"
        )
        return paths.any { File(it).exists() }
    }

    private fun checkBuildTags(): Boolean {
        val tags = android.os.Build.TAGS
        return tags != null && tags.contains("test-keys")
    }

    private fun checkRootApps(): Boolean {
        return try {
            Runtime.getRuntime().exec(arrayOf("/system/xbin/which", "su"))
            true
        } catch (_: IOException) {
            false
        }
    }
}
