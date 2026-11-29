package com.johnny.screen_resolution_helper.density

import java.io.IOException
import kotlin.concurrent.thread

internal object Shell {

    data class Result(val exitCode: Int, val output: String)

    /** Runs [command], returning null on timeout or if the binary cannot be started. */
    fun run(command: Array<String>, timeoutMs: Long = 10_000): Result? {
        val process = try {
            ProcessBuilder(*command).redirectErrorStream(true).start()
        } catch (e: IOException) {
            return null
        }
        val output = StringBuilder()
        val reader = thread(isDaemon = true) {
            runCatching { output.append(process.inputStream.bufferedReader().readText()) }
        }
        reader.join(timeoutMs)
        if (reader.isAlive) {
            process.destroy()
            return null
        }
        return Result(process.waitFor(), output.toString().trim())
    }

    fun getprop(name: String): String? =
        run(arrayOf("getprop", name), 3_000)?.output?.takeIf { it.isNotEmpty() }
}
