@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package com.johnny.screen_resolution_helper

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.johnny.screen_resolution_helper.density.BackendType
import com.johnny.screen_resolution_helper.density.DensityRange
import com.johnny.screen_resolution_helper.ui.theme.Screen_resolution_helperTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Screen_resolution_helperTheme {
                val state by viewModel.state.collectAsStateWithLifecycle()
                MainScreen(
                    state = state,
                    onRefresh = viewModel::refresh,
                    onSelect = viewModel::select,
                    onApply = viewModel::apply,
                    onReset = viewModel::resetToDefault,
                    onBootChange = viewModel::setApplyOnBoot,
                    onKeep = viewModel::keep,
                    onRevert = viewModel::revert,
                    onDismissError = viewModel::dismissError,
                )
            }
        }
    }
}

@Composable
private fun MainScreen(
    state: UiState,
    onRefresh: () -> Unit,
    onSelect: (Int) -> Unit,
    onApply: () -> Unit,
    onReset: () -> Unit,
    onBootChange: (Boolean) -> Unit,
    onKeep: () -> Unit,
    onRevert: () -> Unit,
    onDismissError: () -> Unit,
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { TopAppBar(title = { Text(stringResource(R.string.app_name)) }) },
    ) { padding ->
        if (state.loading && state.currentDpi == 0) {
            Column(
                Modifier.fillMaxSize().padding(padding),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) { CircularProgressIndicator() }
            return@Scaffold
        }
        BoxWithConstraints(Modifier.fillMaxSize().padding(padding)) {
            if (maxWidth >= 720.dp) {
                Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    ScrollColumn(Modifier.weight(1f)) {
                        StatusCard(state, onRefresh)
                        HelpCard()
                    }
                    ScrollColumn(Modifier.weight(1.3f)) {
                        AdjustCard(state, onSelect, onApply, onReset)
                        BootCard(state, onBootChange)
                    }
                }
            } else {
                ScrollColumn(Modifier.fillMaxSize()) {
                    StatusCard(state, onRefresh)
                    AdjustCard(state, onSelect, onApply, onReset)
                    BootCard(state, onBootChange)
                    HelpCard()
                }
            }
        }
    }

    state.pending?.let { ConfirmDialog(it, onKeep, onRevert) }
    state.error?.let { ErrorDialog(it, onDismissError) }
}

@Composable
private fun ScrollColumn(modifier: Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        content = content,
    )
}

@Composable
private fun SectionCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge)
            content()
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Text(value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun StatusCard(state: UiState, onRefresh: () -> Unit) {
    val context = LocalContext.current
    SectionCard(stringResource(R.string.status_title)) {
        val backendText = when (state.backend) {
            BackendType.ADB -> stringResource(R.string.backend_adb)
            BackendType.ROOT -> stringResource(R.string.backend_root)
            null -> stringResource(R.string.backend_none)
        }
        InfoRow(stringResource(R.string.status_permission), backendText)
        InfoRow(stringResource(R.string.status_current), "${state.currentDpi} dpi")
        InfoRow(stringResource(R.string.status_default), "${state.defaultDpi} dpi")
        InfoRow(stringResource(R.string.status_resolution), "${state.widthPx} × ${state.heightPx}")
        val sw = DensityRange.smallestWidthDp(state.widthPx, state.heightPx, state.currentDpi)
        InfoRow(stringResource(R.string.status_sw), "$sw dp · ${layoutLabel(sw)}")

        if (state.backend == null) {
            HorizontalDivider()
            Text(stringResource(R.string.grant_explain), style = MaterialTheme.typography.bodyMedium)
            val cmd = grantCommand(context)
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                Text(
                    cmd,
                    Modifier.padding(12.dp),
                    fontFamily = FontFamily.Monospace,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
            Text(stringResource(R.string.grant_steps), style = MaterialTheme.typography.bodySmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { copyToClipboard(context, cmd) }) {
                    Text(stringResource(R.string.copy_command))
                }
                FilledTonalButton(onClick = onRefresh, enabled = !state.loading) {
                    Text(stringResource(R.string.redetect))
                }
            }
        }
    }
}

@Composable
private fun AdjustCard(
    state: UiState,
    onSelect: (Int) -> Unit,
    onApply: () -> Unit,
    onReset: () -> Unit,
) {
    var showInput by rememberSaveable { mutableStateOf(false) }
    val enabled = state.backend != null && !state.busy && state.pending == null

    SectionCard(stringResource(R.string.adjust_title)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            FilledTonalIconButton(onClick = { onSelect(state.selectedDpi - 1) }, Modifier.size(56.dp)) {
                Text("−", style = MaterialTheme.typography.headlineMedium)
            }
            TextButton(onClick = { showInput = true }, Modifier.weight(1f)) {
                Text(
                    "${state.selectedDpi} dpi",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                )
            }
            FilledTonalIconButton(onClick = { onSelect(state.selectedDpi + 1) }, Modifier.size(56.dp)) {
                Text("+", style = MaterialTheme.typography.headlineMedium)
            }
        }

        val previewSw = DensityRange.smallestWidthDp(state.widthPx, state.heightPx, state.selectedDpi)
        Text(
            stringResource(R.string.preview_sw, previewSw, layoutLabel(previewSw)),
            Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary,
        )

        Slider(
            value = state.selectedDpi.toFloat().coerceIn(state.range.first.toFloat(), state.range.last.toFloat()),
            onValueChange = { onSelect(DensityRange.snap(it, state.range)) },
            valueRange = state.range.first.toFloat()..state.range.last.toFloat(),
        )
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("${state.range.first}", style = MaterialTheme.typography.bodySmall)
            Text("${state.range.last}", style = MaterialTheme.typography.bodySmall)
        }

        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = state.selectedDpi == state.defaultDpi,
                onClick = { onSelect(state.defaultDpi) },
                label = { Text(stringResource(R.string.preset_default, state.defaultDpi)) },
            )
            state.presets.forEach { dpi ->
                FilterChip(
                    selected = state.selectedDpi == dpi,
                    onClick = { onSelect(dpi) },
                    label = { Text("$dpi") },
                )
            }
        }

        Spacer(Modifier.height(4.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = onApply,
                enabled = enabled && state.selectedDpi != state.currentDpi,
                modifier = Modifier.weight(1f).height(56.dp),
            ) { Text(stringResource(R.string.apply)) }
            OutlinedButton(
                onClick = onReset,
                enabled = enabled && state.currentDpi != state.defaultDpi,
                modifier = Modifier.weight(1f).height(56.dp),
            ) { Text(stringResource(R.string.reset_default)) }
        }
    }

    if (showInput) {
        DensityInputDialog(
            initial = state.selectedDpi,
            onConfirm = { onSelect(it); showInput = false },
            onDismiss = { showInput = false },
        )
    }
}

@Composable
private fun BootCard(state: UiState, onBootChange: (Boolean) -> Unit) {
    SectionCard(stringResource(R.string.boot_title)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                stringResource(R.string.boot_switch),
                Modifier.weight(1f),
                style = MaterialTheme.typography.bodyLarge,
            )
            Switch(
                checked = state.applyOnBoot,
                onCheckedChange = onBootChange,
                enabled = state.backend != null,
            )
        }
        val hint = when {
            state.backend == null -> stringResource(R.string.boot_need_permission)
            state.savedTarget == null -> stringResource(R.string.boot_no_target)
            else -> stringResource(R.string.boot_target, state.savedTarget)
        }
        Text(hint, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun HelpCard() {
    SectionCard(stringResource(R.string.help_title)) {
        Text(stringResource(R.string.help_body), style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun ConfirmDialog(pending: PendingConfirm, onKeep: () -> Unit, onRevert: () -> Unit) {
    AlertDialog(
        onDismissRequest = {},
        title = { Text(stringResource(R.string.confirm_title)) },
        text = { Text(stringResource(R.string.confirm_body, pending.newDpi, pending.secondsLeft)) },
        confirmButton = { Button(onClick = onKeep) { Text(stringResource(R.string.keep)) } },
        dismissButton = { TextButton(onClick = onRevert) { Text(stringResource(R.string.revert)) } },
    )
}

@Composable
private fun ErrorDialog(message: String, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.error_title)) },
        text = { Text(message) },
        confirmButton = { TextButton(onClick = onDismiss) { Text(stringResource(android.R.string.ok)) } },
    )
}

@Composable
private fun DensityInputDialog(initial: Int, onConfirm: (Int) -> Unit, onDismiss: () -> Unit) {
    var text by remember { mutableStateOf(initial.toString()) }
    val value = text.toIntOrNull()
    val valid = value != null && value in DensityRange.ABS_MIN..DensityRange.ABS_MAX
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.input_title)) },
        text = {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it.filter(Char::isDigit).take(4) },
                singleLine = true,
                isError = !valid,
                supportingText = {
                    Text(stringResource(R.string.input_range, DensityRange.ABS_MIN, DensityRange.ABS_MAX))
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            )
        },
        confirmButton = {
            TextButton(onClick = { value?.let(onConfirm) }, enabled = valid) {
                Text(stringResource(android.R.string.ok))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(android.R.string.cancel)) }
        },
    )
}

@Composable
private fun layoutLabel(swDp: Int): String = stringResource(
    when (DensityRange.layoutClass(swDp)) {
        DensityRange.LayoutClass.PHONE -> R.string.layout_phone
        DensityRange.LayoutClass.SMALL_TABLET -> R.string.layout_small_tablet
        DensityRange.LayoutClass.TABLET -> R.string.layout_tablet
    }
)

private fun grantCommand(context: Context) =
    "adb shell pm grant ${context.packageName} android.permission.WRITE_SECURE_SETTINGS"

private fun copyToClipboard(context: Context, text: String) {
    context.getSystemService(ClipboardManager::class.java)
        .setPrimaryClip(ClipData.newPlainText("adb", text))
    Toast.makeText(context, R.string.copied, Toast.LENGTH_SHORT).show()
}
