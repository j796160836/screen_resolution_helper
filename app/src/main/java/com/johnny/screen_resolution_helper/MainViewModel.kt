package com.johnny.screen_resolution_helper

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.johnny.screen_resolution_helper.density.BackendType
import com.johnny.screen_resolution_helper.density.DensityBackend
import com.johnny.screen_resolution_helper.density.DensityManager
import com.johnny.screen_resolution_helper.density.DensityRange
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** A density change waiting for the user to confirm; reverted automatically when the countdown ends. */
data class PendingConfirm(
    val newDpi: Int,
    /** Density to restore, or null to clear the override (it was the factory value). */
    val revertTo: Int?,
    val secondsLeft: Int,
)

data class UiState(
    val loading: Boolean = true,
    val busy: Boolean = false,
    val backend: BackendType? = null,
    val currentDpi: Int = 0,
    val defaultDpi: Int = 0,
    val widthPx: Int = 0,
    val heightPx: Int = 0,
    val selectedDpi: Int = 0,
    val range: IntRange = 120..640,
    val presets: List<Int> = emptyList(),
    val applyOnBoot: Boolean = false,
    val savedTarget: Int? = null,
    val pending: PendingConfirm? = null,
    val error: String? = null,
)

class MainViewModel(app: Application) : AndroidViewModel(app) {

    private val manager = DensityManager(app)
    private val prefs = Prefs(app)
    private var backend: DensityBackend? = null
    private var countdownJob: Job? = null

    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _state.update { it.copy(loading = true, error = null) }
            val (detected, info) = withContext(Dispatchers.IO) {
                manager.detectBackend() to manager.deviceInfo()
            }
            backend = detected
            val range = DensityRange.forDefault(info.defaultDpi)
            _state.update { s ->
                s.copy(
                    loading = false,
                    backend = detected?.type,
                    currentDpi = info.currentDpi,
                    defaultDpi = info.defaultDpi,
                    widthPx = info.widthPx,
                    heightPx = info.heightPx,
                    // Keep the user's in-progress choice across refreshes; first load starts at current.
                    selectedDpi = if (s.selectedDpi == 0) info.currentDpi else s.selectedDpi,
                    range = range,
                    presets = DensityRange.presets(range),
                    applyOnBoot = prefs.applyOnBoot,
                    savedTarget = prefs.targetDensity,
                )
            }
        }
    }

    fun select(dpi: Int) {
        _state.update { it.copy(selectedDpi = dpi.coerceIn(DensityRange.ABS_MIN, DensityRange.ABS_MAX)) }
    }

    fun apply() {
        val s = _state.value
        val b = backend ?: return
        if (s.busy || s.pending != null || s.selectedDpi == s.currentDpi) return
        val revertTo = if (s.currentDpi == s.defaultDpi) null else s.currentDpi
        // Countdown starts right away; runChange clears it if applying fails.
        runChange { b.apply(s.selectedDpi) }
        startCountdown(PendingConfirm(s.selectedDpi, revertTo, CONFIRM_SECONDS))
    }

    fun keep() {
        val p = _state.value.pending ?: return
        countdownJob?.cancel()
        prefs.targetDensity = p.newDpi
        _state.update { it.copy(pending = null, savedTarget = p.newDpi) }
    }

    fun revert() {
        val p = _state.value.pending ?: return
        countdownJob?.cancel()
        _state.update { it.copy(pending = null) }
        val b = backend ?: return
        runChange {
            if (p.revertTo == null) b.reset() else b.apply(p.revertTo)
        }
    }

    fun resetToDefault() {
        val b = backend ?: return
        if (_state.value.pending != null) return
        runChange {
            b.reset()
            prefs.targetDensity = null
        }
    }

    fun setApplyOnBoot(enabled: Boolean) {
        prefs.applyOnBoot = enabled
        _state.update { it.copy(applyOnBoot = enabled) }
    }

    fun dismissError() = _state.update { it.copy(error = null) }

    /** Runs a blocking change on IO, then re-reads device info. A failure cancels any pending confirmation. */
    private fun runChange(block: () -> Unit) {
        _state.update { it.copy(busy = true, error = null) }
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) { runCatching(block) }
            val info = withContext(Dispatchers.IO) { manager.deviceInfo() }
            _state.update {
                it.copy(
                    busy = false,
                    currentDpi = info.currentDpi,
                    widthPx = info.widthPx,
                    heightPx = info.heightPx,
                    savedTarget = prefs.targetDensity,
                    error = result.exceptionOrNull()?.let { e -> e.message ?: e.javaClass.simpleName },
                )
            }
            if (result.isFailure) {
                countdownJob?.cancel()
                _state.update { it.copy(pending = null) }
            }
        }
    }

    private fun startCountdown(initial: PendingConfirm) {
        countdownJob?.cancel()
        _state.update { it.copy(pending = initial) }
        countdownJob = viewModelScope.launch {
            for (left in initial.secondsLeft - 1 downTo 0) {
                delay(1_000)
                _state.update { s -> s.pending?.let { s.copy(pending = it.copy(secondsLeft = left)) } ?: s }
            }
            revert()
        }
    }

    private companion object {
        const val CONFIRM_SECONDS = 15
    }
}
