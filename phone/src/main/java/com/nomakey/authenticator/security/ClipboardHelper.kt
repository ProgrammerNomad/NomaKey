package com.nomakey.authenticator.security

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.os.Handler
import android.os.Looper

/**
 * Copies OTP to clipboard and auto-clears after a short delay.
 */
object ClipboardHelper {

    private const val CLEAR_DELAY_MS = 30_000L

    fun copyOtp(context: Context, code: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("OTP", code))

        Handler(Looper.getMainLooper()).postDelayed({
            if (clipboard.primaryClip?.getItemAt(0)?.text?.toString() == code) {
                clearClipboard(clipboard)
            }
        }, CLEAR_DELAY_MS)
    }

    private fun clearClipboard(clipboard: ClipboardManager) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            clipboard.clearPrimaryClip()
        } else {
            clipboard.setPrimaryClip(ClipData.newPlainText("", ""))
        }
    }
}
