package com.johnny.screen_resolution_helper.density

import android.content.Context
import android.content.res.Resources
import android.hardware.display.DisplayManager
import android.util.DisplayMetrics
import android.view.Display

data class DeviceInfo(
    val currentDpi: Int,
    val defaultDpi: Int,
    val widthPx: Int,
    val heightPx: Int,
)

/** Picks a working backend and reads display information. Blocking; use off the main thread. */
class DensityManager(context: Context) {

    private val app = context.applicationContext
    private val backends: List<DensityBackend> = listOf(SecureSettingsBackend(app), RootBackend())

    /** First available backend; ADB grant is preferred (no su prompt, faster). */
    fun detectBackend(): DensityBackend? = backends.firstOrNull { it.isAvailable() }

    fun backend(type: BackendType): DensityBackend = backends.first { it.type == type }

    fun currentDensity(): Int =
        WindowManagerService.baseDensity() ?: Resources.getSystem().displayMetrics.densityDpi

    fun defaultDensity(): Int =
        WindowManagerService.initialDensity()
            ?: Shell.getprop("ro.sf.lcd_density")?.toIntOrNull()?.takeIf { it > 0 }
            ?: currentDensity()

    fun deviceInfo(): DeviceInfo {
        val metrics = DisplayMetrics()
        val display = app.getSystemService(DisplayManager::class.java).getDisplay(Display.DEFAULT_DISPLAY)
        @Suppress("DEPRECATION")
        display.getRealMetrics(metrics)
        return DeviceInfo(
            currentDpi = currentDensity(),
            defaultDpi = defaultDensity(),
            widthPx = metrics.widthPixels,
            heightPx = metrics.heightPixels,
        )
    }
}
