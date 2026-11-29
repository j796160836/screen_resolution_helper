package com.johnny.screen_resolution_helper.density

/** Backend for rooted devices: runs `wm density` through `su`. */
class RootBackend : DensityBackend {

    override val type = BackendType.ROOT

    override fun isAvailable(): Boolean {
        // Generous timeout: Magisk may show a grant prompt on first use.
        val result = su("id", timeoutMs = 20_000) ?: return false
        return result.exitCode == 0 && result.output.contains("uid=0")
    }

    override fun apply(dpi: Int) = exec("wm density $dpi")

    override fun reset() = exec("wm density reset")

    private fun exec(cmd: String) {
        val result = su(cmd) ?: throw IllegalStateException("su timed out or unavailable")
        check(result.exitCode == 0) { "'$cmd' failed (${result.exitCode}): ${result.output}" }
    }

    private fun su(cmd: String, timeoutMs: Long = 10_000) =
        Shell.run(arrayOf("su", "-c", cmd), timeoutMs)
}
