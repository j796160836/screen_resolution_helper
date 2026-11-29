package com.johnny.screen_resolution_helper

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.johnny.screen_resolution_helper.density.DensityManager
import kotlin.concurrent.thread

/** Re-applies the confirmed density after boot (some firmwares reset it). */
class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action !in ACTIONS) return
        val prefs = Prefs(context)
        if (!prefs.applyOnBoot) return
        val target = prefs.targetDensity ?: return

        val pending = goAsync()
        val appContext = context.applicationContext
        thread(name = "density-boot") {
            try {
                applyWithRetry(appContext, target)
            } finally {
                pending.finish()
            }
        }
    }

    private fun applyWithRetry(context: Context, target: Int) {
        val manager = DensityManager(context)
        repeat(MAX_ATTEMPTS) { attempt ->
            Thread.sleep(DELAY_MS)
            if (manager.currentDensity() == target) {
                Log.i(TAG, "Density already $target")
                return
            }
            val backend = manager.detectBackend()
            if (backend == null) {
                Log.w(TAG, "No backend available (attempt ${attempt + 1})")
                return@repeat
            }
            runCatching { backend.apply(target) }
                .onSuccess {
                    Log.i(TAG, "Applied $target via ${backend.type}")
                    return
                }
                .onFailure { Log.w(TAG, "Apply failed (attempt ${attempt + 1})", it) }
        }
    }

    private companion object {
        const val TAG = "BootReceiver"
        const val MAX_ATTEMPTS = 3
        const val DELAY_MS = 3_000L
        val ACTIONS = setOf(
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_LOCKED_BOOT_COMPLETED,
            "android.intent.action.QUICKBOOT_POWERON",
            "com.htc.intent.action.QUICKBOOT_POWERON",
        )
    }
}
