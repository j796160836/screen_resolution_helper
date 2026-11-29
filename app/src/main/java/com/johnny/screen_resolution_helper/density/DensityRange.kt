package com.johnny.screen_resolution_helper.density

import kotlin.math.min
import kotlin.math.roundToInt

/** Pure helpers for slider range, presets and layout estimation. No Android dependencies (unit-testable). */
object DensityRange {

    const val ABS_MIN = 72
    const val ABS_MAX = 1280

    /** Android's standard density buckets and common in-between values. */
    val STANDARD_PRESETS = listOf(120, 160, 213, 240, 280, 320, 360, 400, 420, 480, 560, 640)

    /** Slider range computed from the device's factory density, so any device gets a sensible span. */
    fun forDefault(defaultDpi: Int): IntRange {
        val lo = min(120, roundTo10(defaultDpi * 0.5)).coerceIn(ABS_MIN, ABS_MAX)
        val hi = maxOf(640, roundTo10(defaultDpi * 2.0)).coerceIn(ABS_MIN, ABS_MAX)
        return lo..hi
    }

    fun presets(range: IntRange): List<Int> = STANDARD_PRESETS.filter { it in range }

    /** Snap a raw slider value to the nearest multiple of 10 inside [range]. */
    fun snap(raw: Float, range: IntRange): Int =
        roundTo10(raw.toDouble()).coerceIn(range.first, range.last)

    fun smallestWidthDp(widthPx: Int, heightPx: Int, dpi: Int): Int {
        if (dpi <= 0 || widthPx <= 0 || heightPx <= 0) return 0
        return (min(widthPx, heightPx) * 160.0 / dpi).roundToInt()
    }

    enum class LayoutClass { PHONE, SMALL_TABLET, TABLET }

    fun layoutClass(smallestWidthDp: Int): LayoutClass = when {
        smallestWidthDp >= 720 -> LayoutClass.TABLET
        smallestWidthDp >= 600 -> LayoutClass.SMALL_TABLET
        else -> LayoutClass.PHONE
    }

    private fun roundTo10(v: Double): Int = ((v / 10.0).roundToInt() * 10)
}
