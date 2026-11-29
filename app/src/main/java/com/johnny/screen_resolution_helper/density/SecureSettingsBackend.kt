package com.johnny.screen_resolution_helper.density

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager

/**
 * No-root backend. Requires a one-time grant from a computer:
 * `adb shell pm grant <package> android.permission.WRITE_SECURE_SETTINGS`
 */
class SecureSettingsBackend(private val context: Context) : DensityBackend {

    override val type = BackendType.ADB

    override fun isAvailable(): Boolean =
        context.checkSelfPermission(Manifest.permission.WRITE_SECURE_SETTINGS) ==
            PackageManager.PERMISSION_GRANTED && WindowManagerService.isReachable

    override fun apply(dpi: Int) = WindowManagerService.setForcedDensity(dpi)

    override fun reset() = WindowManagerService.clearForcedDensity()
}
