package com.johnny.screen_resolution_helper.density

import android.os.Build
import android.util.Log
import android.view.Display
import org.lsposed.hiddenapibypass.HiddenApiBypass
import java.lang.reflect.InvocationTargetException
import java.lang.reflect.Method

/**
 * Reflection wrapper around the hidden `IWindowManager` binder.
 * Reads need no permission; writes need WRITE_SECURE_SETTINGS (granted via adb).
 */
object WindowManagerService {

    private const val TAG = "WindowManagerService"
    /** Our own user id (UserHandle.myUserId()); USER_CURRENT (-2) would need INTERACT_ACROSS_USERS_FULL. */
    private val MY_USER_ID = android.os.Process.myUid() / 100_000
    private val INT = Int::class.javaPrimitiveType!!

    private val service: Any? by lazy {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            runCatching { HiddenApiBypass.addHiddenApiExemptions("L") }
                .onFailure { Log.w(TAG, "Hidden API bypass failed", it) }
        }
        runCatching {
            Class.forName("android.view.WindowManagerGlobal")
                .getMethod("getWindowManagerService")
                .invoke(null)
        }.onFailure { Log.w(TAG, "Cannot obtain IWindowManager", it) }.getOrNull()
    }

    val isReachable: Boolean get() = service != null

    /** Factory (panel) density, or null if unavailable. */
    fun initialDensity(): Int? = callInt("getInitialDisplayDensity", Display.DEFAULT_DISPLAY)

    /** Effective density: forced value if set, otherwise the factory value. */
    fun baseDensity(): Int? = callInt("getBaseDisplayDensity", Display.DEFAULT_DISPLAY)

    fun setForcedDensity(dpi: Int) {
        val svc = requireService()
        val forUser = findMethod(svc, "setForcedDisplayDensityForUser", INT, INT, INT)
        if (forUser != null) {
            invoke(forUser, svc, Display.DEFAULT_DISPLAY, dpi, MY_USER_ID)
        } else {
            val legacy = findMethod(svc, "setForcedDisplayDensity", INT, INT)
                ?: throw UnsupportedOperationException("setForcedDisplayDensity not found")
            invoke(legacy, svc, Display.DEFAULT_DISPLAY, dpi)
        }
    }

    fun clearForcedDensity() {
        val svc = requireService()
        val forUser = findMethod(svc, "clearForcedDisplayDensityForUser", INT, INT)
        if (forUser != null) {
            invoke(forUser, svc, Display.DEFAULT_DISPLAY, MY_USER_ID)
        } else {
            val legacy = findMethod(svc, "clearForcedDisplayDensity", INT)
                ?: throw UnsupportedOperationException("clearForcedDisplayDensity not found")
            invoke(legacy, svc, Display.DEFAULT_DISPLAY)
        }
    }

    private fun requireService(): Any =
        service ?: throw IllegalStateException("IWindowManager unavailable")

    private fun callInt(name: String, displayId: Int): Int? {
        val svc = service ?: return null
        val m = findMethod(svc, name, INT) ?: return null
        return runCatching { m.invoke(svc, displayId) as? Int }
            .onFailure { Log.w(TAG, "$name failed", it) }
            .getOrNull()
            ?.takeIf { it > 0 }
    }

    private fun findMethod(target: Any, name: String, vararg params: Class<*>): Method? =
        runCatching { target.javaClass.getMethod(name, *params) }.getOrNull()

    /** Invokes and unwraps InvocationTargetException so callers see the real cause (e.g. SecurityException). */
    private fun invoke(m: Method, target: Any, vararg args: Any) {
        try {
            m.invoke(target, *args)
        } catch (e: InvocationTargetException) {
            throw e.targetException ?: e
        }
    }
}
