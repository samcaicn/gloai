package SVS.pdfinspector.ui

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import compose.icons.TablerIcons
import compose.icons.tablericons.Download
import kotlinx.coroutines.launch
import SVS.pdfinspector.BuildConfig
import SVS.pdfinspector.R
import SVS.pdfinspector.update.UpdateManager

/** Driven by the About sheet's "检查更新" button. */
@Composable
fun UpdateDialog(
    context: Context,
    onDismiss: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    var phase by remember { mutableStateOf(Phase.CHECKING) }
    var release by remember { mutableStateOf<UpdateManager.Release?>(null) }
    var progress by remember { mutableIntStateOf(0) }

    suspend fun runCheck() {
        // 已有下载好的待安装包：直接提示下次启动安装，无需重新下载。
        if (UpdateManager.pendingInstall(context) != null) {
            phase = Phase.SCHEDULED
            return
        }
        phase = Phase.CHECKING
        when (val result = UpdateManager.check()) {
            is UpdateManager.CheckResult.Available -> {
                release = result.release
                phase = Phase.FOUND
            }
            UpdateManager.CheckResult.UpToDate -> phase = Phase.UPTODATE
            UpdateManager.CheckResult.Failed -> phase = Phase.FAILED_CHECK
        }
    }

    androidx.compose.runtime.LaunchedEffect(Unit) { runCheck() }

    // 下载后不立即安装：标记待安装，下次 App 启动时自动拉起安装器替换。
    // 因此这里不再要求「安装未知应用」权限——权限检查放到下次启动真正安装时。
    fun requestDownload(rel: UpdateManager.Release) {
        phase = Phase.DOWNLOADING
        progress = 0
        scope.launch {
            val file = UpdateManager.download(context, rel) { progress = it }
            if (file != null) {
                UpdateManager.markPending(context, rel.versionCode, file)
                phase = Phase.SCHEDULED
            } else {
                phase = Phase.FAILED_DOWNLOAD
            }
        }
    }

    when (phase) {
        Phase.CHECKING -> AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text(stringResource(R.string.update_checking)) },
            text = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                    Spacer(Modifier.width(12.dp))
                    Text(stringResource(R.string.update_checking))
                }
            },
            confirmButton = {},
        )

        Phase.UPTODATE -> AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text(stringResource(R.string.update_check)) },
            text = { Text(stringResource(R.string.update_current)) },
            confirmButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.about_close)) } },
        )

        Phase.FAILED_CHECK -> AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text(stringResource(R.string.update_check)) },
            text = { Text(stringResource(R.string.update_check_failed)) },
            dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.update_later)) } },
            confirmButton = {
                TextButton(onClick = { scope.launch { runCheck() } }) {
                    Text(stringResource(R.string.action_apply))
                }
            },
        )

        Phase.FOUND -> {
            val rel = release
            // Never call onDismiss() during composition (Phase.CHECKING handles the
            // empty case); if state is inconsistent, fall back to a retry prompt.
            if (rel == null) {
                AlertDialog(
                    onDismissRequest = onDismiss,
                    title = { Text(stringResource(R.string.update_check)) },
                    text = { Text(stringResource(R.string.update_check_failed)) },
                    confirmButton = {
                        TextButton(onClick = { scope.launch { runCheck() } }) {
                            Text(stringResource(R.string.action_apply))
                        }
                    },
                )
            } else {
            AlertDialog(
                onDismissRequest = onDismiss,
                icon = { Icon(TablerIcons.Download, contentDescription = null) },
                title = { Text(stringResource(R.string.update_found_title)) },
                text = {
                    Column {
                        Text(
                            text = stringResource(
                                R.string.update_found_body,
                                "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                                rel.versionLabel,
                                rel.notes.take(300),
                            ),
                            style = MaterialTheme.typography.bodyMedium,
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            stringResource(R.string.update_install_hint),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                },
                dismissButton = {
                    TextButton(onClick = onDismiss) { Text(stringResource(R.string.update_later)) }
                },
                confirmButton = {
                    FilledTonalButton(onClick = { requestDownload(rel) }) {
                        Icon(TablerIcons.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(stringResource(R.string.update_download))
                    }
                },
            )
            } // end else (rel != null)
        }

        Phase.DOWNLOADING -> AlertDialog(
            onDismissRequest = { /* keep until done */ },
            title = { Text(stringResource(R.string.update_download)) },
            text = {
                Column {
                    Text(stringResource(R.string.update_downloading, progress))
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { progress / 100f },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            },
            confirmButton = {},
        )

        Phase.SCHEDULED -> AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text(stringResource(R.string.update_found_title)) },
            text = { Text(stringResource(R.string.update_downloaded_pending)) },
            dismissButton = {
                TextButton(onClick = onDismiss) { Text(stringResource(R.string.update_later)) }
            },
            confirmButton = {
                TextButton(onClick = onDismiss) { Text(stringResource(R.string.about_close)) }
            },
        )

        Phase.FAILED_DOWNLOAD -> AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text(stringResource(R.string.update_check)) },
            text = { Text(stringResource(R.string.update_download_failed)) },
            dismissButton = {
                TextButton(onClick = onDismiss) { Text(stringResource(R.string.update_later)) }
            },
            confirmButton = {
                TextButton(onClick = {
                    release?.let { requestDownload(it) }
                }) {
                    Text(stringResource(R.string.action_apply))
                }
            },
        )
    }
}

private enum class Phase {
    CHECKING, UPTODATE, FAILED_CHECK, FOUND, DOWNLOADING, SCHEDULED, FAILED_DOWNLOAD
}
