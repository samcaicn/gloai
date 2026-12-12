package SVS.pdfinspector.ui

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import SVS.pdfinspector.R
import SVS.pdfinspector.share.ShareManager
import java.io.File

/**
 * One-tap share: export the current edited PDF, upload to ppt.tuptup.top,
 * then show the resulting public link.
 */
@Composable
fun ShareUploadDialog(
    context: Context,
    pdfFile: File?,
    displayName: String,
    onDismiss: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val clipboard = LocalClipboardManager.current
    var phase by remember { mutableStateOf(if (pdfFile == null) SharePhase.NO_DOC else SharePhase.UPLOADING) }
    var progress by remember { mutableIntStateOf(0) }
    var link by remember { mutableStateOf("") }

    LaunchedEffect(pdfFile) {
        if (pdfFile == null) return@LaunchedEffect
        phase = SharePhase.UPLOADING
        val result = ShareManager.uploadPdf(pdfFile, displayName) { pct ->
            progress = pct
        }
        when (result) {
            is ShareManager.UploadResult.Success -> {
                link = result.link
                phase = SharePhase.SUCCESS
            }
            ShareManager.UploadResult.Failed -> phase = SharePhase.FAILED
        }
    }

    when (phase) {
        SharePhase.NO_DOC -> AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text(stringResource(R.string.share_online)) },
            text = { Text(stringResource(R.string.share_no_doc)) },
            confirmButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.about_close)) } },
        )

        SharePhase.UPLOADING -> AlertDialog(
            onDismissRequest = { /* keep until done */ },
            title = { Text(stringResource(R.string.share_upload)) },
            text = {
                Column {
                    Text(stringResource(R.string.share_uploading, progress))
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { (if (progress < 100) progress else 99) / 100f },
                        modifier = Modifier.fillMaxWidth(),
                    )
                    if (progress >= 100) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            stringResource(R.string.share_publishing),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            },
            confirmButton = {},
        )

        SharePhase.SUCCESS -> AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text(stringResource(R.string.share_success_title)) },
            text = {
                Column {
                    Text(stringResource(R.string.share_success_body))
                    Spacer(Modifier.height(10.dp))
                    Text(
                        link,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = onDismiss) { Text(stringResource(R.string.about_close)) }
            },
            confirmButton = {
                FilledTonalButton(onClick = {
                    clipboard.setText(AnnotatedString(link))
                    Toast.makeText(context, R.string.share_link_copied, Toast.LENGTH_SHORT).show()
                }) {
                    Text(stringResource(R.string.share_copy_link))
                }
            },
        )

        SharePhase.FAILED -> AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text(stringResource(R.string.share_online)) },
            text = { Text(stringResource(R.string.share_failed)) },
            dismissButton = {
                TextButton(onClick = onDismiss) { Text(stringResource(R.string.update_later)) }
            },
            confirmButton = {
                TextButton(onClick = onDismiss) { Text(stringResource(R.string.share_retry)) }
            },
        )
    }
}

private enum class SharePhase { NO_DOC, UPLOADING, SUCCESS, FAILED }
