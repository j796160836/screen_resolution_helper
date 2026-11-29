package com.johnny.screen_resolution_helper

import com.johnny.screen_resolution_helper.density.DensityRange
import com.johnny.screen_resolution_helper.density.DensityRange.LayoutClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DensityRangeTest {

    @Test
    fun `head unit factory 240 can reach 320`() {
        val range = DensityRange.forDefault(240)
        assertEquals(120..640, range)
        assertTrue(320 in DensityRange.presets(range))
    }

    @Test
    fun `low factory density keeps sensible minimum`() {
        // min(120, 80) = 80; max(640, 320) = 640
        assertEquals(80..640, DensityRange.forDefault(160))
    }

    @Test
    fun `high density phone extends upper bound`() {
        assertEquals(120..1120, DensityRange.forDefault(560))
        assertEquals(120..880, DensityRange.forDefault(440))
    }

    @Test
    fun `range is clamped to absolute bounds`() {
        assertEquals(DensityRange.ABS_MIN, DensityRange.forDefault(100).first)
        assertEquals(DensityRange.ABS_MAX, DensityRange.forDefault(900).last)
    }

    @Test
    fun `presets only within range`() {
        val presets = DensityRange.presets(120..400)
        assertEquals(listOf(120, 160, 213, 240, 280, 320, 360, 400), presets)
    }

    @Test
    fun `snap rounds to tens and clamps`() {
        val range = 120..640
        assertEquals(320, DensityRange.snap(317.4f, range))
        assertEquals(120, DensityRange.snap(50f, range))
        assertEquals(640, DensityRange.snap(700f, range))
    }

    @Test
    fun `smallest width for 2K head unit`() {
        assertEquals(600, DensityRange.smallestWidthDp(2000, 1200, 320))
        assertEquals(800, DensityRange.smallestWidthDp(2000, 1200, 240))
        assertEquals(360, DensityRange.smallestWidthDp(1920, 720, 320))
        assertEquals(0, DensityRange.smallestWidthDp(2000, 1200, 0))
    }

    @Test
    fun `layout class thresholds`() {
        assertEquals(LayoutClass.PHONE, DensityRange.layoutClass(599))
        assertEquals(LayoutClass.SMALL_TABLET, DensityRange.layoutClass(600))
        assertEquals(LayoutClass.TABLET, DensityRange.layoutClass(720))
    }
}
