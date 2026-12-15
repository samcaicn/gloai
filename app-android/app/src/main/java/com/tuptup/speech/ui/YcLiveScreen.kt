package com.tuptup.speech.ui

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.widget.VideoView
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.content.ContextCompat
import com.tuptup.speech.data.SceneCatalog
import com.tuptup.speech.data.SceneCatalogData
import com.tuptup.speech.data.SceneItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File

private const val TAG = "YcLiveScreen"
private val YC_BG = Color(0xFF0B0B0D)

/**
 * 易创相机「开播界面」复刻（LmZbActivity）。
 * 主要结构：顶部 返回 + 实景/绿幕/蓝幕/AI 模式；中央预览（背景视频/图 + 相机）；
 * 右侧竖排工具栏；底部 场景组 / 开播 / 屏幕清理。
 * 背景素材：内置 2 个（assets），其余经 R2 边缘按需下载缓存。
 */
@Composable
fun YcLiveScreen(
    vm: MainViewModel,
    onClose: () -> Unit,
    onStartLive: () -> Unit
) {
    val ctx = LocalContext.current
    val catalog = remember { SceneCatalog.load(ctx) }
    var selectedId by remember {
        mutableIntStateOf(catalog.scenes.firstOrNull { it.builtin }?.id ?: catalog.scenes.firstOrNull()?.id ?: 0)
    }
    val selected = catalog.byId(selectedId)
    var mode by remember { mutableStateOf("AI") }      // 实景 / 绿幕 / 蓝幕 / AI
    var clearScreen by remember { mutableStateOf(false) }
    var showScenes by remember { mutableStateOf(false) }
    var liveMode by remember { mutableStateOf(false) }
    var toast by remember { mutableStateOf<String?>(null) }
    if (toast != null) LaunchedEffect(toast) { kotlinx.coroutines.delay(1500); toast = null }

    val camPerm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { ok ->
        if (!ok) toast = "未授权相机，预览显示占位"
    }
    fun ensureCamera() {
        if (ContextCompat.checkSelfPermission(ctx, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            runCatching { camPerm.launch(Manifest.permission.CAMERA) }
        }
    }
    LaunchedEffect(Unit) { ensureCamera() }

    val density = LocalDensity.current
    val navBottom = remember { dialogNavBarBottom(ctx, density) }
    val bottomPad = if (navBottom > 0.dp) navBottom else 16.dp

    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(Modifier.fillMaxSize(), color = YC_BG) {
            Box(Modifier.fillMaxSize()) {
                // ===== 预览层 =====
                // 背景（视频/图）铺满在最下；上层为实时抠像相机：透明区透出背景。
                // 实景模式：不显示背景，直接全屏相机画面。
                if (mode != "实景") {
                    selected?.let { SceneBackground(it) }
                }
                AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = { c -> CutoutCameraView(c).also { it.start() } },
                    update = { it.setMode(mode) },
                    onRelease = { it.stop() }
                )

                if (!clearScreen) {
                    // ===== 顶部：返回 + 模式 + 更多 =====
                    Row(
                        Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = onClose, modifier = Modifier.size(44.dp)
                            .clip(CircleShape).background(Color(0x66000000))) {
                            Icon(Icons.Default.Close, "退出", tint = Color.White)
                        }
                        Spacer(Modifier.width(10.dp))
                        Row(
                            Modifier.clip(RoundedCornerShape(10.dp)).background(Color(0x66000000)).padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            listOf("实景", "绿幕", "蓝幕", "AI").forEach { m ->
                                val active = mode == m
                                Text(
                                    m,
                                    color = if (active) Color.White else Color(0x99FFFFFF),
                                    fontSize = 13.sp,
                                    fontWeight = if (active) FontWeight.Bold else FontWeight.Normal,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (active) Color(0xFFFF5A2C) else Color.Transparent)
                                        .clickable { mode = m }
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                        Spacer(Modifier.weight(1f))
                        IconButton(onClick = { toast = "更多功能 · 易创复刻待接入" }, modifier = Modifier.size(44.dp)
                            .clip(CircleShape).background(Color(0x66000000))) {
                            Icon(Icons.Default.MoreVert, "更多功能", tint = Color.White)
                        }
                    }

                    // ===== 右侧竖排工具栏 =====
                    Column(
                        Modifier.align(Alignment.CenterEnd).padding(end = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        YcTool(Icons.Default.Settings, "设置") { toast = "设置 · 易创复刻待接入" }
                        YcTool(Icons.Default.Edit, "编辑") { toast = "编辑 · 易创复刻待接入" }
                        YcTool(Icons.Default.Image, "贴纸") { toast = "贴纸 · 易创复刻待接入" }
                        YcTool(Icons.Default.Apps, "拼幕") { toast = "拼幕 · 易创复刻待接入" }
                        YcTool(Icons.Default.VideogameAsset, "游戏") { toast = "游戏 · 易创复刻待接入" }
                        YcTool(Icons.Default.AutoAwesome, "特效") { toast = "特效 · 易创复刻待接入" }
                        YcTool(Icons.Default.FaceRetouchingNatural, "美颜") { toast = "美颜 · 易创复刻待接入" }
                    }

                    // ===== 底部栏 =====
                    Row(
                        Modifier.fillMaxWidth().align(Alignment.BottomCenter)
                            .background(Color(0xE61E1E24))
                            .padding(bottom = bottomPad)
                            .padding(horizontal = 28.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        YcBottomItem(Icons.Default.Layers, "场景组") { showScenes = true }
                        // 中间开播大按钮
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clip(RoundedCornerShape(50)).background(Color(0xFF05C48A))
                                .clickable {
                                    if (!liveMode) {
                                        liveMode = true
                                        vm.startBackgroundSpeech()
                                        onStartLive()
                                        toast = "已开播 · 后台播讲启动"
                                    } else {
                                        liveMode = false
                                        vm.stopSpeak()
                                        toast = "已结束直播"
                                    }
                                }
                                .padding(horizontal = 30.dp, vertical = 12.dp)
                        ) {
                            Icon(if (liveMode) Icons.Default.Stop else Icons.Default.PlayArrow, null,
                                tint = Color.White, modifier = Modifier.size(26.dp))
                            Text(if (liveMode) "结束直播" else "开播", color = Color.White,
                                fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                        YcBottomItem(Icons.Default.VisibilityOff, if (clearScreen) "退出清屏" else "屏幕清理") {
                            clearScreen = !clearScreen
                        }
                    }
                } else {
                    // 清屏态：只留右上角退出
                    IconButton(
                        onClick = { clearScreen = false },
                        modifier = Modifier.align(Alignment.TopEnd).statusBarsPadding().padding(8.dp)
                            .size(40.dp).clip(CircleShape).background(Color(0x66000000))
                    ) { Icon(Icons.Default.Close, "退出清屏", tint = Color.White) }
                }

                if (toast != null) {
                    Box(Modifier.fillMaxSize().padding(bottom = 120.dp), contentAlignment = Alignment.BottomCenter) {
                        Surface(color = Color(0xCC33333A), shape = RoundedCornerShape(16.dp)) {
                            Text(toast!!, color = Color.White, fontSize = 13.sp,
                                modifier = Modifier.padding(12.dp, 8.dp))
                        }
                    }
                }
            }
        }
    }

    if (showScenes) {
        ScenePanel(
            catalog = catalog,
            selectedId = selectedId,
            onSelect = { selectedId = it; showScenes = false; toast = "已切换场景" },
            onDismiss = { showScenes = false }
        )
    }
}

/** 背景层：视频循环（静音，避免与播讲/采集互扰）或图片铺满 */
@Composable
private fun SceneBackground(item: SceneItem) {
    val ctx = LocalContext.current
    var path by remember(item.id) { mutableStateOf<String?>(null) }
    var failed by remember(item.id) { mutableStateOf(false) }
    LaunchedEffect(item.id) {
        val f = SceneCatalog.resolveVideo(ctx, item)
        if (f != null) path = f.absolutePath else failed = true
    }
    if (path != null) {
        SceneVideoLoop(path!!, Modifier.fillMaxSize())
    } else {
        Box(Modifier.fillMaxSize().background(Color.Black), contentAlignment = Alignment.Center) {
            Text(if (failed) "背景下载失败\n${item.name}" else "背景加载中…",
                color = Color(0x88FFFFFF), fontSize = 12.sp)
        }
    }
}

/** 背景视频循环：静音（与 TTS 主通道分离），铺满裁剪 */
@Composable
private fun SceneVideoLoop(path: String, modifier: Modifier) {
    androidx.compose.ui.viewinterop.AndroidView(
        modifier = modifier,
        factory = { c ->
            VideoView(c).apply {
                setVideoPath(path)
                setOnPreparedListener { mp ->
                    mp.setVolume(0f, 0f)
                    mp.isLooping = true
                    start()
                }
                setOnErrorListener { _, _, _ -> true }
            }
        },
        update = { v ->
            if (!v.isPlaying) {
                v.setVideoPath(path)
                v.setOnPreparedListener { mp -> mp.setVolume(0f, 0f); mp.isLooping = true; v.start() }
            }
        }
    )
}

@Composable
private fun YcTool(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(52.dp).clip(RoundedCornerShape(10.dp))
            .background(Color(0x33000000)).clickable { onClick() }.padding(vertical = 8.dp)
    ) {
        Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.size(20.dp))
        Spacer(Modifier.height(4.dp))
        Text(label, color = Color(0xCCFFFFFF), fontSize = 10.sp)
    }
}

@Composable
private fun YcBottomItem(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clip(RoundedCornerShape(10.dp)).clickable { onClick() }.padding(vertical = 6.dp, horizontal = 10.dp)
    ) {
        Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.size(24.dp))
        Spacer(Modifier.height(4.dp))
        Text(label, color = Color(0xCCFFFFFF), fontSize = 11.sp)
    }
}

/** 场景组面板：全宽底部弹出，分组 Tab + 场景网格（缩略图走 R2） */
@Composable
private fun ScenePanel(
    catalog: SceneCatalogData,
    selectedId: Int,
    onSelect: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    var groupFilter by remember { mutableStateOf("all") }
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(Modifier.fillMaxSize(), color = Color(0xF20B0B0D)) {
            Column(Modifier.fillMaxSize().statusBarsPadding()) {
                Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, "关闭", tint = Color.White) }
                    Text("场景组", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f))
                    Text("使用中·${catalog.byId(selectedId)?.name ?: "-"}", color = Color(0xFFFF5A2C),
                        fontSize = 11.sp)
                }
                // 分组 Tab
                Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    GroupTab("全部", groupFilter == "all") { groupFilter = "all" }
                    catalog.groups.forEach { g ->
                        GroupTab(g.name, groupFilter == g.id) { groupFilter = g.id }
                    }
                }
                Spacer(Modifier.height(8.dp))
                val list = if (groupFilter == "all") catalog.scenes
                else catalog.scenes.filter { it.group == groupFilter }
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    contentPadding = PaddingValues(14.dp, 4.dp, 14.dp, 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(list.size) { idx ->
                        val s = list[idx]
                        SceneCard(s, selected = s.id == selectedId, onClick = { onSelect(s.id) })
                    }
                }
            }
        }
    }
}

@Composable
private fun GroupTab(label: String, active: Boolean, onClick: () -> Unit) {
    Text(label,
        color = if (active) Color.White else Color(0x99FFFFFF),
        fontSize = 13.sp,
        fontWeight = if (active) FontWeight.Bold else FontWeight.Normal,
        modifier = Modifier.clip(RoundedCornerShape(8.dp))
            .background(if (active) Color(0xFFFF5A2C) else Color(0x22FFFFFF))
            .clickable { onClick() }.padding(horizontal = 12.dp, vertical = 6.dp))
}

@Composable
private fun SceneCard(item: SceneItem, selected: Boolean, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clip(RoundedCornerShape(12.dp))
            .background(if (selected) Color(0x33FF5A2C) else Color(0xFF1A1A1E))
            .border(if (selected) 2.dp else 0.dp, Color(0xFFFF5A2C), RoundedCornerShape(12.dp))
            .clickable { onClick() }.padding(6.dp)
    ) {
        Box(Modifier.fillMaxWidth().aspectRatio(3f / 4f).clip(RoundedCornerShape(8.dp)).background(Color(0xFF26262C)),
            contentAlignment = Alignment.Center) {
            SceneThumb(item.thumb, Modifier.fillMaxSize())
            if (item.builtin) {
                Text("内置", color = Color.White, fontSize = 9.sp,
                    modifier = Modifier.align(Alignment.TopStart).padding(4.dp)
                        .background(Color(0xCC05C48A), RoundedCornerShape(4.dp)).padding(3.dp, 1.dp))
            }
            if (selected) {
                Icon(Icons.Default.CheckCircle, "使用中", tint = Color(0xFF05C48A),
                    modifier = Modifier.align(Alignment.TopEnd).padding(4.dp).size(16.dp))
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(item.name, color = Color.White, fontSize = 11.sp, maxLines = 1)
    }
}

/** 网络缩略图（R2 边缘）：下载到 cacheDir 后解码，避免每次重下 */
@Composable
private fun SceneThumb(url: String, modifier: Modifier) {
    val ctx = LocalContext.current
    var bmp by remember(url) { mutableStateOf<android.graphics.Bitmap?>(null) }
    LaunchedEffect(url) {
        bmp = withContext(Dispatchers.IO) {
            runCatching {
                val f = File(ctx.cacheDir, "scene_thumb_${url.hashCode()}.jpg")
                if (!f.exists() || f.length() < 100) {
                    OkHttpClient().newCall(Request.Builder().url(url).build()).execute().use { r ->
                        if (!r.isSuccessful) return@runCatching null
                        r.body?.byteStream()?.use { input -> f.outputStream().use { input.copyTo(it) } }
                    }
                }
                BitmapFactory.decodeFile(f.absolutePath)
            }.getOrNull()
        }
    }
    if (bmp != null) {
        Image(bmp!!.asImageBitmap(), contentDescription = null, modifier = modifier, contentScale = ContentScale.Crop)
    } else {
        Box(modifier, contentAlignment = Alignment.Center) {
            CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 1.5.dp, color = Color.White)
        }
    }
}
