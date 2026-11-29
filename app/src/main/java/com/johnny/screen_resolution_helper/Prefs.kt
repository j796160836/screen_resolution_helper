package com.johnny.screen_resolution_helper

import android.content.Context

/** Stored in device-protected storage so BootReceiver can read it during LOCKED_BOOT_COMPLETED. */
class Prefs(context: Context) {

    private val sp = context.applicationContext
        .createDeviceProtectedStorageContext()
        .getSharedPreferences("settings", Context.MODE_PRIVATE)

    /** Density confirmed by the user; re-applied at boot. Null = none. */
    var targetDensity: Int?
        get() = sp.getInt(KEY_TARGET, 0).takeIf { it > 0 }
        set(value) = sp.edit().apply {
            if (value == null) remove(KEY_TARGET) else putInt(KEY_TARGET, value)
        }.apply()

    var applyOnBoot: Boolean
        get() = sp.getBoolean(KEY_BOOT, false)
        set(value) = sp.edit().putBoolean(KEY_BOOT, value).apply()

    private companion object {
        const val KEY_TARGET = "target_density"
        const val KEY_BOOT = "apply_on_boot"
    }
}
