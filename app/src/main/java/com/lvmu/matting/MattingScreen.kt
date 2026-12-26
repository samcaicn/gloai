package com.lvmu.matting

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MattingScreen() {
    val ctx = LocalContext.current
    val owner = LocalLifecycleOwner.current

    var granted by remember {
        mutableStateOf(ContextCompat.checkSelfPermission(ctx, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED)
    }
    var frame by remember { mutableStateOf<Bitmap?>(null) }
    var fps by remember { mutableStateOf(0f) }
    var mode by remember { mutableStateOf(BgMode.GREEN) }
    var invert by remember { mutableStateOf(false) }
    var running by remember { mutableStateOf(true) }
    var status by remember { mutableStateOf("若画面类别相反请打开「反转」") }

    val controller = remember { MattingController(ctx) }
    DisposableEffect(Unit) {
        controller.onFrame = { bmp, f ->
            frame = bmp
            fps = f
        }
        controller.onError = { status = it }
        onDispose { controller.stop() }
    }
    LaunchedEffect(mode) { controller.mode = mode }
    LaunchedEffect(invert) { controller.invert = invert }
    LaunchedEffect(running) { controller.running = running }
    DisposableEffect(granted, owner) {
        if (granted) controller.start(owner)
        onDispose { controller.stop() }
    }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { ok ->
        granted = ok
    }
    LaunchedEffect(Unit) {
        if (!granted) launcher.launch(Manifest.permission.CAMERA)
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("绿幕AI · AI抠图 Demo", fontWeight = FontWeight.Bold) }) }
    ) { pad ->
        Column(modifier = Modifier.padding(pad).fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Color(0xFF101010)),
                contentAlignment = Alignment.Center,
            ) {
                val f = frame
                if (f != null) {
                    Image(
                        bitmap = f.asImageBitmap(),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                    )
                } else {
                    Text(
                        if (granted) "相机启动中…" else "需要相机权限",
                        color = Color.White,
                    )
                }
                Text(
                    text = if (fps > 0f) "%.1f fps".format(fps) else "",
                    color = Color(0xFF00E676),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .background(Color(0x88000000))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                ModeButton("原图", BgMode.ORIGINAL, mode) { mode = it }
                ModeButton("绿幕", BgMode.GREEN, mode) { mode = it }
                ModeButton("蓝幕", BgMode.BLUE, mode) { mode = it }
                ModeButton("黑底", BgMode.BLACK, mode) { mode = it }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("反转类别")
                    Switch(checked = invert, onCheckedChange = { invert = it })
                }
                Button(onClick = { running = !running }) { Text(if (running) "暂停" else "继续") }
                OutlinedButton(onClick = {
                    val p = controller.savePng()
                    status = if (p != null) "已导出透明PNG: $p" else "导出失败"
                }) { Text("导出PNG") }
            }

            Text(
                text = status,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF9E9E9E),
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            )
            Text(
                text = "端侧离线推理 · selfie_multiclass 256×256 · TFLite CPU",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF616161),
                modifier = Modifier.padding(horizontal = 12.dp),
            )
            Box(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ModeButton(label: String, value: BgMode, current: BgMode, onClick: (BgMode) -> Unit) {
    if (value == current) {
        Button(onClick = { onClick(value) }) { Text(label) }
    } else {
        OutlinedButton(onClick = { onClick(value) }) { Text(label) }
    }
}
