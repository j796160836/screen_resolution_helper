package com.johnny.screen_resolution_helper.density

enum class BackendType { ADB, ROOT }

/** A way to change the forced display density. All methods block; call them off the main thread. */
interface DensityBackend {
    val type: BackendType
    fun isAvailable(): Boolean

    /** @throws Exception if the change could not be applied. */
    fun apply(dpi: Int)

    /** Clears the forced density, returning to the factory value. */
    fun reset()
}
