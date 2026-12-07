package com.tuptup.speech.ui

import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.content.ContextCompat
import com.tuptup.speech.data.StudioLayer
import com.tuptup.speech.data.StudioRoom
import com.tuptup.speech.data.StudioStore
import com.tuptup.speech.ui.theme.*
import kotlin.math.roundToInt

/**
 * 导播台「直播间编辑」界面。1:1 还原手机导播台 StudioLiveFragment：
 * 顶部 返回/标题/保存 · 左右两侧 11 个功能入口 · 中央画布 + 图层列表 · 底部 画布比例/开始直播/定时发布。
 * 语音播放列表直接接快直播自己的话术池 + 豆包 TTS（见 StudioDialogs.kt）。
 */
@Composable
fun StudioScreen(
    vm: MainViewModel,
    onClose: () -> Unit,
    onStartLive: () -> Unit,
    onOpenPlatform: () -> Unit = {}
) {
    val ctx = LocalContext.current
    val store = remember { StudioStore(ctx) }
    var room by remember { mutableStateOf(store.load()) }
    val scripts by vm.scripts.collectAsState()
    val history by vm.history.collectAsState()
    // 开播后留在导播台：工具栏/画布继续可调，采集与播讲走应用级后台服务。
    var liveMode by remember { mutableStateOf(false) }

    var sheet by remember { mutableStateOf<StudioSheet?>(null) }
    var toast by remember { mutableStateOf<String?>(null) }
    if (toast != null) LaunchedEffect(toast) { kotlinx.coroutines.delay(1600); toast = null }

    fun saveAnd(msg: String) {
        store.save(room)
        toast = msg
    }

    // 相册选图/视频/音频：复制进 filesDir 后写入房间素材
    var pickTarget by remember { mutableStateOf<PickTarget?>(null) }
    val pickLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri == null) { pickTarget = null; return@rememberLauncherForActivityResult }
        val path = copyUriToStudio(ctx, uri)
        if (path == null) { toast = "读取素材失败" }
        else when (val t = pickTarget) {
            is PickTarget.Layer -> {
                val name = when (t.type) { "video" -> "视频${room.layers.size + 1}"; "image" -> "图片/GIF${room.layers.size + 1}"; else -> "图层${room.layers.size + 1}" }
                room = room.copy(layers = (room.layers + StudioLayer(type = t.type, name = name, path = path)).toMutableList())
                toast = "已添加${name}"
            }
            is PickTarget.Background -> { room = room.copy(backgroundPath = path); toast = "背景已更新" }
            is PickTarget.Cover -> { room = room.copy(coverPath = path); toast = "封面已更新" }
            is PickTarget.Music -> {
                val nm = uri.toString().substringAfterLast('/').take(20)
                room = room.copy(musicItems = (room.musicItems + com.tuptup.speech.data.MusicItem(nm, path)).toMutableList())
                toast = "已添加音乐：$nm"
            }
            null -> {}
        }
        pickTarget = null
    }
    fun pick(t: PickTarget, mime: String) { pickTarget = t; pickLauncher.launch(mime) }

    val camPerm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { ok ->
        if (!ok) toast = "未授权相机，图层显示占位"
    }
    fun requestCamera() {
        if (ContextCompat.checkSelfPermission(ctx, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            runCatching { camPerm.launch(Manifest.permission.CAMERA) }
        }
    }

    val musicPlayer = rememberStudioMusicPlayer()
    DisposableEffect(Unit) { onDispose { musicPlayer.stop() } }

    // 画布比例 -> 宽高比（9:16=0.5625 / 16:9=1.777 / 1:1=1）
    val canvasRatio = when (room.canvasRatio) { "16:9" -> 16f / 9f; "1:1" -> 1f; else -> 9f / 16f }

    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(Modifier.fillMaxSize(), color = Color(0xFF0B0B0D)) {
            Box(Modifier.fillMaxSize().systemBarsPadding()) {
                Column(Modifier.fillMaxSize()) {
                    // ===== 顶部栏 =====
                    Row(
                        Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = {
                            saveAnd("已保存，退出编辑")
                            onClose()
                        }) { Icon(Icons.Default.ArrowBack, "返回", tint = Color.White) }
                        Text(room.name, color = Color.White, fontSize = 16.sp,
                            fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        if (liveMode) {
                            Surface(color = Color(0xFF05C48A), shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.padding(end = 8.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
                                    Box(Modifier.size(6.dp).clip(RoundedCornerShape(50)).background(Color.White))
                                    Spacer(Modifier.width(4.dp))
                                    Text("直播中", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                        TextButton(onClick = { sheet = StudioSheet.Rename }) {
                            Text("保存", color = Color.White, fontSize = 14.sp)
                        }
                    }

                    // ===== 中央画布区 =====
                    Box(Modifier.fillMaxWidth().weight(1f)) {
                        // 画布（安全区：左右留白，避免被平台 UI 遮挡）
                        Box(
                            Modifier.fillMaxHeight().align(Alignment.Center)
                                .aspectRatio(canvasRatio)
                                .background(if (room.showSafeArea) Color(0xFF1A1A1E) else Color.Black)
                                .clip(RoundedCornerShape(2.dp))
                        ) {
                            if (room.backgroundPath.isNotBlank()) {
                                StudioImage(room.backgroundPath, Modifier.fillMaxSize(), ContentScale.Crop)
                            }
                            room.layers.filter { it.visible }.forEach { layer ->
                                StudioLayerView(
                                    layer = layer,
                                    onChange = { updated ->
                                        room = room.copy(layers = room.layers.map {
                                            if (it.id == updated.id) updated else it
                                        }.toMutableList())
                                        store.save(room)
                                    },
                                    onPickVideo = { pick(PickTarget.Layer("video"), "video/*") },
                                    onPickImage = { pick(PickTarget.Layer("image"), "image/*") }
                                )
                            }
                            // 图层列表标题（导播台在画布顶部覆盖一行）
                            Row(
                                Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Layers, null, tint = Color.White.copy(0.75f), modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("图层列表", color = Color.White.copy(0.75f), fontSize = 12.sp)
                            }
                        }

                        // 左侧工具栏
                        Column(
                            Modifier.align(Alignment.CenterStart).padding(start = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            ToolButton(Icons.Default.Layers, "组件") { sheet = StudioSheet.AddComponent }
                            ToolButton(Icons.Default.Image, "背景", dot = room.backgroundPath.isNotBlank()) {
                                sheet = StudioSheet.Background
                            }
                            ToolButton(Icons.Default.GraphicEq, "语音", dot = room.voiceItems.isNotEmpty() || scripts.isNotEmpty()) {
                                sheet = StudioSheet.Voice
                            }
                            ToolButton(Icons.Default.MusicNote, "音乐", dot = room.musicItems.isNotEmpty()) {
                                sheet = StudioSheet.Music
                            }
                            ToolButton(Icons.Default.Language, "平台", small = true) { sheet = StudioSheet.Platform }
                        }

                        // 右侧工具栏
                        Column(
                            Modifier.align(Alignment.CenterEnd).padding(end = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            ToolButton(Icons.Default.Schedule, "时长", dot = true) { sheet = StudioSheet.Duration }
                            ToolButton(Icons.Default.Comment, "回复") { sheet = StudioSheet.Reply }
                            ToolButton(Icons.Default.DashboardCustomize, "弹窗") { sheet = StudioSheet.Popup }
                            ToolButton(Icons.Default.PhotoCamera, "封面", dot = room.coverPath.isNotBlank()) {
                                pick(PickTarget.Cover, "image/*")
                            }
                            ToolButton(Icons.Default.CropFree, "区域", small = true, active = room.showSafeArea) {
                                room = room.copy(showSafeArea = !room.showSafeArea)
                                saveAnd(if (room.showSafeArea) "已显示安全区" else "已隐藏安全区")
                            }
                            ToolButton(Icons.Default.VisibilityOff, "清屏", small = true, active = room.clearScreen) {
                                room = room.copy(clearScreen = !room.clearScreen)
                                saveAnd(if (room.clearScreen) "已清屏" else "已退出清屏")
                            }
                        }
                    }

                    // ===== 底部栏 =====
                    Column(
                        Modifier.fillMaxWidth().background(Color(0xFF1E1E24)).padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        TextButton(onClick = { sheet = StudioSheet.CanvasRatio }) {
                            Text("画布比例${room.canvasRatio}", color = Color.White.copy(0.8f), fontSize = 12.sp)
                        }
                        // 直播中：最近评论一行滚动提示（采集/播讲在应用级后台跑）
                        if (liveMode) {
                            val last = history.lastOrNull()
                            Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFF2A2A31)).padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Comment, null, tint = Color(0xFF05C48A), modifier = Modifier.size(14.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (last == null) "等待评论 · 后台采集与播讲已启动"
                                     else "${last.user}：${last.text.take(24)}",
                                    color = Color.White.copy(0.85f), fontSize = 11.sp, maxLines = 1,
                                    modifier = Modifier.weight(1f))
                                Text("${history.size}条", color = Color.White.copy(0.5f), fontSize = 10.sp)
                            }
                            Spacer(Modifier.height(6.dp))
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            if (!liveMode) {
                                Button(
                                    onClick = {
                                        store.save(room)
                                        if (room.voiceItems.isEmpty() && scripts.isEmpty()) {
                                            toast = "请先添加语音素材或话术"
                                        } else if (room.layers.none { it.type == "camera" || it.type == "video" || it.type == "digital" }) {
                                            toast = "请先添加相机/视频/数字人组件"
                                        } else {
                                            liveMode = true
                                            vm.startBackgroundSpeech()
                                            onStartLive()
                                        }
                                    },
                                    modifier = Modifier.weight(1f).height(46.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF05C48A)),
                                    shape = RoundedCornerShape(24.dp)
                                ) {
                                    Icon(Icons.Default.PlayArrow, null, tint = Color.White, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("开始直播", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                }
                                OutlinedButton(
                                    onClick = { sheet = StudioSheet.Timer },
                                    modifier = Modifier.weight(1f).height(46.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF05C48A)),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF05C48A)),
                                    shape = RoundedCornerShape(24.dp)
                                ) { Text("定时发布", fontSize = 14.sp) }
                            } else {
                                OutlinedButton(
                                    onClick = onOpenPlatform,
                                    modifier = Modifier.weight(1f).height(46.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF05C48A)),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF05C48A)),
                                    shape = RoundedCornerShape(24.dp)
                                ) { Text("平台页/评论", fontSize = 14.sp) }
                                Button(
                                    onClick = { liveMode = false; saveAnd("已结束直播") },
                                    modifier = Modifier.weight(1f).height(46.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE8431A)),
                                    shape = RoundedCornerShape(24.dp)
                                ) { Text("结束直播", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold) }
                            }
                        }
                    }
                }

                // ===== 弹窗层 =====
                sheet?.let { s ->
                    StudioSheetDialog(
                        sheet = s, room = room, scripts = scripts,
                        onRoom = { room = it; store.save(it) },
                        onPick = { t, mime -> pick(t, mime) },
                        onMusic = { path, vol ->
                            if (path.isBlank()) musicPlayer.stop() else musicPlayer.play(ctx, path, vol)
                        },
                        onSpeak = { text -> vm.speakText(text) },
                        onCamera = { requestCamera() },
                        onDismiss = { sheet = null }
                    )
                }
                if (toast != null) {
                    Box(Modifier.fillMaxSize().padding(bottom = 40.dp), contentAlignment = Alignment.BottomCenter) {
                        Surface(color = Color(0xFF33333A), shape = RoundedCornerShape(18.dp)) {
                            Text(toast!!, color = Color.White, fontSize = 13.sp, modifier = Modifier.padding(12.dp, 8.dp))
                        }
                    }
                }
            }
        }
    }
}

/** 画布上的单个图层：可拖拽定位、双指不适用（手机端单指拖动），锁定后不可动 */
@Composable
private fun StudioLayerView(
    layer: StudioLayer,
    onChange: (StudioLayer) -> Unit,
    onPickVideo: () -> Unit,
    onPickImage: () -> Unit
) {
    var selected by remember { mutableStateOf(false) }
    // 相机是主画面：铺满整个画布，不做小窗定位/拖拽（导播台真机就是满屏预览）
    if (layer.type == "camera") {
        Box(Modifier.fillMaxSize().clickable { selected = !selected }) {
            StudioCameraPreview(Modifier.fillMaxSize())
            if (selected) {
                Row(Modifier.align(Alignment.TopEnd).padding(6.dp)) {
                    IconButton(onClick = { onChange(layer.copy(locked = !layer.locked)) },
                        modifier = Modifier.size(30.dp).background(Color(0x88000000), RoundedCornerShape(8.dp))) {
                        Icon(if (layer.locked) Icons.Default.Lock else Icons.Default.LockOpen, null,
                            tint = Color.White, modifier = Modifier.size(16.dp))
                    }
                    IconButton(onClick = { onChange(layer.copy(visible = false)) },
                        modifier = Modifier.size(30.dp).background(Color(0x88000000), RoundedCornerShape(8.dp))) {
                        Icon(Icons.Default.VisibilityOff, null, tint = Color.White, modifier = Modifier.size(16.dp))
                    }
                }
                Text("相机 · 主画面", color = Color.White, fontSize = 11.sp,
                    modifier = Modifier.align(Alignment.BottomStart).padding(8.dp)
                        .background(Color(0x88000000), RoundedCornerShape(6.dp)).padding(6.dp))
            }
        }
        return
    }
    val w = 150.dp * layer.scale
    val h = 120.dp * layer.scale
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val cw = maxWidth
        val ch = maxHeight
        val canvasW = androidx.compose.ui.platform.LocalDensity.current.run { cw.toPx() }
        val canvasH = androidx.compose.ui.platform.LocalDensity.current.run { ch.toPx() }
        Box(
            Modifier
                .offset(x = cw * layer.x - w / 2, y = ch * layer.y - h / 2)
                .width(w).height(h)
                .pointerInput(layer.id, layer.locked) {
                    if (layer.locked) return@pointerInput
                    detectDragGestures { change, drag ->
                        change.consume()
                        onChange(layer.copy(
                            x = (layer.x + drag.x / canvasW).coerceIn(0f, 1f),
                            y = (layer.y + drag.y / canvasH).coerceIn(0f, 1f)
                        ))
                    }
                }
                .clickable { selected = !selected }
                .border(if (selected) 2.dp else 0.dp, Color(0xFFFF5A2C), RoundedCornerShape(6.dp))
        ) {
            when (layer.type) {
                "camera" -> StudioCameraPreview(Modifier.fillMaxSize().clip(RoundedCornerShape(6.dp)))
                "video" -> if (layer.path.isNotBlank()) StudioVideo(layer.path, Modifier.fillMaxSize())
                          else Box(Modifier.fillMaxSize().background(Color(0xFF222228)), contentAlignment = Alignment.Center) {
                              Text("点此选择视频", color = Color.White, fontSize = 11.sp, modifier = Modifier.clickable { onPickVideo() })
                          }
                "image" -> if (layer.path.isNotBlank()) StudioImage(layer.path, Modifier.fillMaxSize())
                           else Box(Modifier.fillMaxSize().background(Color(0xFF222228)), contentAlignment = Alignment.Center) {
                               Text("点此选择图片", color = Color.White, fontSize = 11.sp, modifier = Modifier.clickable { onPickImage() })
                           }
                "digital" -> Box(Modifier.fillMaxSize().background(Color(0xFF1A1A24)), contentAlignment = Alignment.Center) {
                    Text("数字人\n(需云端开通)", color = Color.White.copy(0.7f), fontSize = 11.sp)
                }
            }
            if (selected) {
                Row(Modifier.align(Alignment.TopEnd).padding(2.dp)) {
                    IconButton(onClick = { onChange(layer.copy(locked = !layer.locked)) }, modifier = Modifier.size(26.dp)) {
                        Icon(if (layer.locked) Icons.Default.Lock else Icons.Default.LockOpen, null, tint = Color.White, modifier = Modifier.size(14.dp))
                    }
                    IconButton(onClick = { onChange(layer.copy(visible = false)) }, modifier = Modifier.size(26.dp)) {
                        Icon(Icons.Default.VisibilityOff, null, tint = Color.White, modifier = Modifier.size(14.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun ToolButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    dot: Boolean = false,
    small: Boolean = false,
    active: Boolean = false,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(if (small) 46.dp else 52.dp).clip(RoundedCornerShape(8.dp))
            .background(if (active) Color(0xFFFF5A2C).copy(0.25f) else Color.Transparent)
            .clickable { onClick() }.padding(vertical = 6.dp)
    ) {
        Box {
            Icon(icon, contentDescription = label, tint = if (active) Color(0xFFFF5A2C) else Color.White,
                modifier = Modifier.size(if (small) 20.dp else 22.dp))
            if (dot) Box(Modifier.size(5.dp).background(Color(0xFFE8431A), RoundedCornerShape(50)).align(Alignment.TopEnd))
        }
        Spacer(Modifier.height(3.dp))
        Text(if (label == "平台" || label == "区域" || label == "清屏") label
             else if (label == "组件") "组件" else label,
            color = Color.White, fontSize = 10.sp)
    }
}

sealed class PickTarget {
    data class Layer(val type: String) : PickTarget()
    object Background : PickTarget()
    object Cover : PickTarget()
    object Music : PickTarget()
}
