package com.tuptup.speech.ui

import android.Manifest
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.provider.Settings as AndroidSettings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.tuptup.speech.data.CompanionScene
import com.tuptup.speech.data.Product
import com.tuptup.speech.data.Settings
import com.tuptup.speech.update.HotUpdate
import com.tuptup.speech.sso.SsoManager
import com.tuptup.speech.device.DeviceAuth
import com.tuptup.speech.tts.AnchorVoiceEngine
import com.tuptup.speech.tts.DoubaoTtsEngine
import com.tuptup.speech.tts.TtsFloatWindow
import com.tuptup.speech.tts.ZipVoiceEngine
import com.tuptup.speech.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Date
import java.util.Locale

@Composable
fun MainScreen(vm: MainViewModel) {
    val ctx = LocalContext.current
    val settings = remember { Settings(ctx) }
    val ui by vm.ui.collectAsState()
    val products by vm.products.collectAsState()
    val history by vm.history.collectAsState()
    var tab by remember { mutableIntStateOf(0) }
    var showLive by remember { mutableStateOf(false) }
    var showComments by remember { mutableStateOf(false) }
    var showCompanion by remember { mutableStateOf(false) }

    // 无人开播：先把界面隐藏（退回后台），再开始播讲——只留悬浮窗继续采集/回复/播讲。
    // 顺序有意为之：先隐藏再出声，避免「点开就播报」的突兀。
    fun startUnmanned() {
        (ctx as? android.app.Activity)?.moveTaskToBack(true)
        vm.startBackgroundSpeech()
        TtsFloatWindow.show(ctx)
    }

    // 有人开播：优先拉起 dex 插入点提供的易创 LmZbActivity（实景/绿幕/蓝幕/AI 四模式）。
    // 未装入原易创 dex 时走降级分支——不引用该类型、不崩溃，只给出明确提示。
    fun startYcLive() {
        try {
            val cls = Class.forName("com.luxin.yichuang.ui.act.LmZbActivity")
            val intent = android.content.Intent(ctx, cls)
            intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
            ctx.startActivity(intent)
        } catch (e: ClassNotFoundException) {
            android.widget.Toast.makeText(
                ctx,
                "易创开播模块未装入：请把原易创 APK 的 dex 放入 yichuang/libs",
                android.widget.Toast.LENGTH_LONG
            ).show()
        } catch (e: android.content.ActivityNotFoundException) {
            android.widget.Toast.makeText(
                ctx,
                "开播界面未在 manifest 声明，无法拉起",
                android.widget.Toast.LENGTH_LONG
            ).show()
        } catch (e: Exception) {
            android.widget.Toast.makeText(
                ctx,
                "开播启动失败：${e.javaClass.simpleName} ${e.message ?: ""}",
                android.widget.Toast.LENGTH_LONG
            ).show()
        }
    }

    val micPerm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}

    // 热更新：启动后台检查（6h 节流在 HotUpdate 内部），有更新才显示横幅
    var updateInfo by remember { mutableStateOf<HotUpdate.Info?>(null) }
    var updateBusy by remember { mutableStateOf(false) }
    var updateNote by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    fun startDownload() {
        updateBusy = true; updateNote = ""
        scope.launch {
            try {
                val apk = withContext(Dispatchers.IO) { HotUpdate.downloadApk(ctx) }
                HotUpdate.install(ctx, apk)
                updateBusy = false
            } catch (e: Exception) {
                updateBusy = false
                updateNote = "下载失败：${e.message?.take(40) ?: "稍后重试"}"
            }
        }
    }
    // 权限页返回后自动继续下载，不用用户再点一次“更新”
    val installPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        if (HotUpdate.canInstall(ctx) && updateInfo != null && !updateBusy) startDownload()
        else if (!HotUpdate.canInstall(ctx)) updateNote = "请允许「安装未知应用」后再更新"
    }

    LaunchedEffect(Unit) {
        vm.tts.init { }
        micPerm.launch(Manifest.permission.RECORD_AUDIO)
        val info = withContext(Dispatchers.IO) { HotUpdate.check(ctx) }
        updateInfo = info
    }

    // 悬浮窗权限：每次启动检测 1 次。没有就提示，用户点「去授权」跳系统悬浮窗设置页。
    // 从设置页返回（ON_RESUME）自动复检，授权过就不再打扰。
    var overlayTip by remember { mutableStateOf(!AndroidSettings.canDrawOverlays(ctx)) }
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val obs = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                val granted = AndroidSettings.canDrawOverlays(ctx)
                overlayTip = !granted
                // 授权通过后立即显示常驻悬浮球（show 幂等，已显示则跳过）
                if (granted) TtsFloatWindow.show(ctx)
            }
        }
        lifecycleOwner.lifecycle.addObserver(obs)
        onDispose { lifecycleOwner.lifecycle.removeObserver(obs) }
    }
    if (overlayTip) {
        AlertDialog(
            onDismissRequest = { overlayTip = false },
            title = { Text("开启悬浮窗权限", fontSize = 16.sp) },
            text = {
                Text("播讲时悬浮状态球（暂停/继续）需要悬浮窗权限才能显示。去「显示在其他应用上层」里允许本应用后，回到 App 即可。",
                    fontSize = 13.sp, color = Muted)
            },
            confirmButton = {
                Button(onClick = {
                    overlayTip = false
                    runCatching {
                        ctx.startActivity(android.content.Intent(
                            AndroidSettings.ACTION_MANAGE_OVERLAY_PERMISSION,
                            Uri.parse("package:${ctx.packageName}")).addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK))
                    }.onFailure {
                        android.widget.Toast.makeText(ctx, "打开设置失败，请到系统设置里手动开启", android.widget.Toast.LENGTH_SHORT).show()
                    }
                }) { Text("去授权") }
            },
            dismissButton = {
                TextButton(onClick = { overlayTip = false }) { Text("暂不") }
            }
        )
    }

    Scaffold(
        containerColor = Bg,
        topBar = {
            if (updateInfo != null && !showComments) {
                UpdateBanner(
                    info = updateInfo!!, busy = updateBusy, note = updateNote,
                    onDismiss = { updateInfo = null; updateNote = "" },
                    onUpdate = {
                        if (!HotUpdate.canInstall(ctx)) {
                            installPermLauncher.launch(HotUpdate.installPermIntent(ctx))
                            updateNote = "请允许「安装未知应用」，返回后自动下载"
                        } else {
                            startDownload()
                        }
                    }
                )
            }
        },
        bottomBar = {
            // 有人开播/陪播/评论页为全屏工作区，隐藏底部导航避免遮挡
            if (!showComments && !showCompanion && !showLive) NavigationBar(containerColor = Card, tonalElevation = 2.dp,
                modifier = Modifier.borderTop(Line)) {
                val items = listOf(
                    "快速开播" to Icons.Default.PlayArrow,
                    "直播助手" to Icons.Default.Build, "个人中心" to Icons.Default.Person
                )
                items.forEachIndexed { i, (label, icon) ->
                    NavigationBarItem(
                        selected = tab == i, onClick = { tab = i },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label, fontSize = 11.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Accent, selectedTextColor = Accent,
                            unselectedIconColor = Muted, unselectedTextColor = Muted,
                            indicatorColor = AccentSoft)
                    )
                }
            }
        }
    ) { pad ->
        if (showComments) {
            CommentHistoryPage(vm, Modifier.padding(pad), onBack = { showComments = false })
        } else if (showCompanion) {
            CompanionPage(vm, settings, ui, Modifier.padding(pad), onBack = { showCompanion = false })
        } else {
            when (tab) {
                0 -> HomePage(vm, Modifier.padding(pad), onTab = { i -> tab = i },
                    onLive = { showLive = true }, onComments = { showComments = true },
                    onCompanion = { showCompanion = true }, onUnmanned = { startUnmanned() },
                    onYcLive = { startYcLive() })
                1 -> AssistantPage(vm, Modifier.padding(pad), onLive = { showLive = true },
                    onComments = { showComments = true }, onCompanion = { showCompanion = true },
                    onTab = { i -> tab = i })
                2 -> SettingsPage(vm, settings, ui, products, Modifier.padding(pad),
                    onUpdateFound = { updateInfo = it })
            }
        }
    }
    if (showLive) LiveSheet(vm, settings, onClose = { showLive = false })
}

/**
 * 更新横幅：发现新版本时置顶提示，点击下载并拉起系统安装器。
 * 无障碍：状态同时用文字 + 图标表达，不靠颜色单独传达；点击区≥48dp。
 */
@Composable
private fun UpdateBanner(
    info: HotUpdate.Info, busy: Boolean, note: String,
    onDismiss: () -> Unit, onUpdate: () -> Unit
) {
    Surface(color = AccentSoft, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.SystemUpdate, contentDescription = "有新版本",
                    tint = AccentDeep, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text("发现新版本 v${info.versionCode}", color = AccentDeep,
                        fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text(
                        if (busy) "正在下载安装包，请稍候…"
                        else if (note.isNotBlank()) note
                        else "点击下载并安装 · ${info.sizeBytes / 1024 / 1024}MB",
                        color = TextMain, fontSize = 11.sp
                    )
                }
                if (busy) {
                    CircularProgressIndicator(modifier = Modifier.size(22.dp), color = Accent,
                        strokeWidth = 2.dp)
                } else {
                    TextButton(onClick = onUpdate, modifier = Modifier.heightIn(min = 48.dp)) {
                        Text("更新", color = AccentDeep, fontWeight = FontWeight.Bold)
                    }
                }
                IconButton(onClick = onDismiss, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.Close, "关闭更新提示", tint = Muted, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

private fun Modifier.borderTop(color: Color) = this.border(1.dp, color)

/**
 * 评论明细三级页：数据页「评论条数」卡片下钻进来。
 * 每条评论与其 AI 回复一一对应持久化保存，App 重启后仍在。
 */
@Composable
fun CommentHistoryPage(vm: MainViewModel, mod: Modifier, onBack: () -> Unit) {
    val history by vm.history.collectAsState()
    val ctx = LocalContext.current
    var confirmClear by remember { mutableStateOf(false) }
    val timeFmt = remember { java.text.SimpleDateFormat("MM-dd HH:mm:ss", Locale.getDefault()) }

    Column(mod.fillMaxSize().background(Bg)) {
        // 返回栏 + 面包屑
        Row(Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "返回数据", tint = Accent) }
            Column(Modifier.weight(1f)) {
                Text("评论明细", color = TextMain, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text("数据 › 评论", color = Muted, fontSize = 10.sp)
            }
            if (history.isNotEmpty()) {
                TextButton(onClick = { confirmClear = true }) { Text("清空", color = Danger, fontSize = 12.sp) }
            }
        }

        if (history.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
                    Icon(Icons.Default.Comment, null, tint = Muted, modifier = Modifier.size(44.dp))
                    Spacer(Modifier.height(12.dp))
                    Text("还没有评论记录", color = TextMain, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text("开播后，观众的评论和 AI 对应回复会自动保存在这里，重启应用也不会丢。",
                        color = Muted, fontSize = 12.sp, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                }
            }
        } else {
            LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)) {
                item {
                    Text("共 ${history.size} 条 · 仅保存在此设备", color = Muted, fontSize = 11.sp,
                        modifier = Modifier.padding(top = 4.dp, bottom = 2.dp))
                }
                items(history) { h ->
                    Surface(color = Card, shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth(), tonalElevation = 1.dp) {
                        Column(Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(color = AccentSoft, shape = RoundedCornerShape(14.dp)) {
                                    Text(h.user.ifBlank { "观众" }, color = AccentDeep, fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp))
                                }
                                Spacer(Modifier.width(8.dp))
                                Text(timeFmt.format(Date(h.ts)), color = Muted, fontSize = 10.sp)
                                Spacer(Modifier.weight(1f))
                                if (h.platform.isNotBlank()) {
                                    Text(h.platform, color = Muted, fontSize = 10.sp)
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(h.text, color = TextMain, fontSize = 14.sp)
                            Spacer(Modifier.height(10.dp))
                            HorizontalDivider(color = Line)
                            Spacer(Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.Top) {
                                Icon(Icons.Default.SmartToy, null, tint = Accent, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Column(Modifier.weight(1f)) {
                                    Text("AI 回复", color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                    Spacer(Modifier.height(3.dp))
                                    if (h.reply.isNullOrBlank()) {
                                        Text("（未生成回复：触发节流或模型不可用）", color = Muted, fontSize = 12.sp)
                                    } else {
                                        Text(h.reply, color = TextMain, fontSize = 13.sp)
                                    }
                                }
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(24.dp)) }
            }
        }
    }

    if (confirmClear) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text("清空评论历史") },
            text = { Text("将删除本机全部 ${history.size} 条评论及对应 AI 回复，不可恢复。") },
            confirmButton = {
                TextButton(onClick = {
                    vm.clearHistory()
                    confirmClear = false
                    android.widget.Toast.makeText(ctx, "已清空", android.widget.Toast.LENGTH_SHORT).show()
                }) { Text("清空", color = Danger) }
            },
            dismissButton = { TextButton(onClick = { confirmClear = false }) { Text("取消") } }
        )
    }
}

@Composable
fun CardBox(content: @Composable ColumnScope.() -> Unit) {
    Surface(color = Card, shape = RoundedCornerShape(16.dp), modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp).fillMaxWidth(),
        tonalElevation = 1.dp) {
        Column(Modifier.padding(16.dp), content = content)
    }
}

@Composable
fun Hint(text: String) { Text(text, color = Muted, fontSize = 12.sp) }

@Composable
fun ScriptPage(vm: MainViewModel, ui: UiState, mod: Modifier) {
    val scripts by vm.scripts.collectAsState()
    var editing by remember { mutableStateOf<Long?>(null) }
    var editText by remember { mutableStateOf("") }
    val current = scripts.firstOrNull { it.id == editing }

    LazyColumn(mod.fillMaxSize().background(Bg), contentPadding = PaddingValues(bottom = 80.dp)) {
        item {
            Spacer(Modifier.height(18.dp))
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("直播话术", color = TextMain, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("初始 10 条 · 每播讲 20 条请求 AI +1 · 点击可修改", color = Muted, fontSize = 11.sp)
                }
                StatusDot(ui)
            }
            Spacer(Modifier.height(14.dp))
            CardBox {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("话术池", fontWeight = FontWeight.Bold, color = TextMain, modifier = Modifier.weight(1f))
                    Text("${scripts.size} 条",
                        color = if (scripts.size >= MainViewModel.SCRIPT_POOL_SIZE) Success else Accent,
                        fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = { (scripts.size.toFloat() / MainViewModel.SCRIPT_POOL_SIZE).coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                    color = Accent, trackColor = AccentSoft
                )
                Spacer(Modifier.height(8.dp))
                Hint(if (ui.generating) "AI 正在自动生成话术，无需操作；生成完即可随机口播。"
                     else "初始 10 条，直播空闲时随机口播；每播讲 20 条请求 AI 接口加 1 条新话术。点任意一条即可修改文字。")
            }
            if (ui.note.isNotBlank()) CardBox { Hint(ui.note) }
        }
        items(scripts, key = { it.id }) { item ->
            Surface(color = Card, shape = RoundedCornerShape(14.dp),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp).fillMaxWidth()
                    .clickable {
                        editing = item.id; editText = item.text
                        vm.stopSpeak()
                    },
                tonalElevation = 1.dp) {
                Row(Modifier.padding(horizontal = 12.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("${item.id}", color = if (item.edited) AccentDeep else Accent,
                        fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.width(28.dp))
                    Text(item.text, Modifier.weight(1f), fontSize = 14.sp,
                        color = if (ui.playingId == item.id) Accent else TextMain)
                    if (item.edited) {
                        Surface(color = AccentSoft, shape = RoundedCornerShape(8.dp)) {
                            Text("已改", color = AccentDeep, fontSize = 9.sp,
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp))
                        }
                        Spacer(Modifier.width(4.dp))
                    }
                    IconButton(onClick = { vm.speakScript(item) }) {
                        Icon(Icons.Default.PlayArrow, "播放", tint = Accent)
                    }
                }
            }
        }
        item {
            TextButton(onClick = { vm.stopSpeak() }, modifier = Modifier.fillMaxWidth()) { Text("停止播讲") }
            Spacer(Modifier.height(20.dp))
        }
    }

    if (current != null && editing != null) {
        AlertDialog(
            onDismissRequest = { editing = null },
            title = { Text("修改话术") },
            text = {
                OutlinedTextField(editText, { editText = it }, modifier = Modifier.fillMaxWidth(),
                    label = { Text("话术内容") }, minLines = 3, maxLines = 6)
            },
            confirmButton = {
                TextButton(onClick = {
                    vm.updateScript(editing!!, editText)
                    editing = null
                }) { Text("保存", color = Accent) }
            },
            dismissButton = { TextButton(onClick = { editing = null }) { Text("取消") } }
        )
    }
}

@Composable
fun Chip(label: String, value: String) {
    Surface(color = Card2, shape = RoundedCornerShape(12.dp), modifier = Modifier.padding(end = 6.dp, bottom = 6.dp)) {
        Row(Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
            Text("$label ", color = Accent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Text(value.take(40), color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
fun StatusDot(ui: UiState) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(color = if (ui.status.contains("已")) Success else Color(0xFFD69A3C), shape = RoundedCornerShape(4.dp),
            modifier = Modifier.size(8.dp)) {}
        Spacer(Modifier.width(6.dp))
        Text(ui.status, color = Muted, fontSize = 11.sp)
    }
}

@Composable
fun ShopPage(vm: MainViewModel, s: Settings, mod: Modifier) {
    var name by remember { mutableStateOf(s.shopName) }
    var work by remember { mutableStateOf(s.workInfo) }
    val ctx = LocalContext.current
    Column(mod.fillMaxWidth().verticalScroll(rememberScrollState()).background(Bg)) {
        Spacer(Modifier.height(16.dp))
        CardBox {
            Text("工作信息", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Hint("只填这两项，其余交给 AI；保存后立即用新信息生成话术")
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(name, { name = it }, label = { Text("店铺名称") },
                modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(work, { work = it }, label = { Text("工作内容") },
                modifier = Modifier.fillMaxWidth(), minLines = 3)
            Spacer(Modifier.height(12.dp))
            Button(onClick = {
                vm.saveWorkInfo(name, work, "")
                android.widget.Toast.makeText(ctx, "已保存，正在用新信息生成话术", android.widget.Toast.LENGTH_SHORT).show()
            }, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                Text("保存并生成", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ProductPage(vm: MainViewModel, list: List<Product>, mod: Modifier) {
    var name by remember { mutableStateOf("") }
    var points by remember { mutableStateOf("") }
    val ctx = LocalContext.current
    Column(mod.fillMaxWidth().verticalScroll(rememberScrollState()).background(Bg)) {
        Spacer(Modifier.height(16.dp))
        CardBox {
            Text("新增产品", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(name, { name = it }, label = { Text("产品名称") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(points, { points = it }, label = { Text("介绍要点（每行一条）") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            Button(onClick = {
                if (name.isNotBlank()) { vm.addProduct(name, points); name = ""; points = "" }
                else android.widget.Toast.makeText(ctx, "请填产品名称", android.widget.Toast.LENGTH_SHORT).show()
            }, modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                Text("添加产品", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
        CardBox {
            Text("产品列表（共 ${list.size} 个）", fontWeight = FontWeight.Bold, color = TextMain)
            if (list.isEmpty()) Hint("还没有产品，先添加一个吧")
            list.forEach { p ->
                Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(p.name, fontWeight = FontWeight.Bold, color = TextMain)
                        Text(p.points.replace("\n", " · "), color = Muted, fontSize = 12.sp)
                    }
                    IconButton(onClick = { vm.deleteProduct(p.id) }) {
                        Icon(Icons.Default.Delete, "删除", tint = Danger)
                    }
                }
            }
        }
    }
}

@Composable
fun VoicePage(vm: MainViewModel, s: Settings, mod: Modifier) {
    val ctx = LocalContext.current
    val local = vm.tts.local
    val scope = rememberCoroutineScope()
    var refText by remember { mutableStateOf(s.localRefText) }
    var modelReady by remember { mutableStateOf(local.isDownloaded) }
    var refReady by remember { mutableStateOf(local.hasReference()) }
    var preparing by remember { mutableStateOf(false) }
    var progress by remember { mutableIntStateOf(0) }
    var recording by remember { mutableStateOf(false) }
    var busy by remember { mutableStateOf(false) }
    var filter by remember { mutableStateOf("all") }
    var mode by remember { mutableStateOf(s.voiceMode) }
    var anchorSid by remember { mutableIntStateOf(AnchorVoiceEngine.normalizeSid(s.anchorVoiceSid)) }
    var doubaoOn by remember { mutableStateOf(s.doubaoEnabled) }
    var cloneSpeaker by remember { mutableStateOf(s.doubaoCloneSpeaker) }
    var cloneBusy by remember { mutableStateOf(false) }
    var speed by remember { mutableFloatStateOf(s.ttsSpeed) }
    val main = Handler(Looper.getMainLooper())
    fun toast(m: String) = android.widget.Toast.makeText(ctx, m, android.widget.Toast.LENGTH_SHORT).show()

    Column(mod.fillMaxWidth().verticalScroll(rememberScrollState()).background(Bg)) {
        Spacer(Modifier.height(16.dp))

        // 播讲语速（原型音色页）
        CardBox {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("播讲语速", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextMain,
                    modifier = Modifier.weight(1f))
                Text("${String.format("%.1f", speed)}x", color = Accent, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
            Slider(speed, { speed = it; s.ttsSpeed = it; vm.tts.speed = it },
                valueRange = 0.5f..2f, colors = SliderDefaults.colors(
                    thumbColor = Accent, activeTrackColor = Accent, inactiveTrackColor = Line))
        }

        // 音色切换
        CardBox {
            Text("播讲音色", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = mode == "default", onClick = {
                    mode = "default"; s.voiceMode = "default"
                    val voiceName = DoubaoTtsEngine.voice(anchorSid)?.name ?: "温柔女声"
                    toast("已切换：$voiceName")
                }, label = { Text("主播音色", fontSize = 12.sp) })
                FilterChip(selected = mode == "mine", onClick = {
                    mode = "mine"; s.voiceMode = "mine"
                    toast(if (local.hasReference() && s.localRefText.isNotBlank())
                        "已切换我的声音（克隆）" else "已切换：请先录 3 秒并填对应文本，否则仍用主播音色")
                }, label = { Text("我的声音", fontSize = 12.sp) })
                if (cloneSpeaker.isNotBlank()) {
                    FilterChip(selected = mode == "doubao_clone", onClick = {
                        mode = "doubao_clone"; s.voiceMode = "doubao_clone"
                        toast("已切换：豆包云克隆")
                    }, label = { Text("豆包克隆", fontSize = 12.sp) })
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Switch(checked = doubaoOn, onCheckedChange = {
                    doubaoOn = it; s.doubaoEnabled = it
                    toast(if (it) "已启用豆包云端音色" else "已关闭，改用在线兜底音色")
                })
                Spacer(Modifier.width(8.dp))
                Text("豆包云端音色（情感语气）", fontSize = 12.sp, color = TextMain)
            }
            if (doubaoOn) {
                Spacer(Modifier.height(6.dp))
                Hint("厂商 Key 只存服务端 Worker，客户端不再保存；统一账号请到「设置」右上角登录/注册")
            }
        }

        // 我的声音（本机复刻）
        CardBox {
            Text("我的声音", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Hint("录 3 秒，用你自己的声音播讲评论")
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = {
                    if (preparing) return@OutlinedButton
                    preparing = true; progress = 0
                    scope.launch {
                        val ok = local.downloadAll { done, total, _ -> progress = done * 100 / total }
                        withContext(Dispatchers.Main) {
                            preparing = false; modelReady = ok
                            toast(if (ok) "准备好了，可以录音了" else "准备失败，请检查网络")
                        }
                    }
                }, modifier = Modifier.weight(1f), enabled = !preparing) {
                    Text(if (preparing) "准备中 $progress%" else (if (modelReady) "重新准备" else "准备声音"), fontSize = 12.sp)
                }
                Button(onClick = {
                    if (!modelReady) { toast("请先准备声音"); return@Button }
                    if (recording) return@Button
                    recording = true
                    Thread {
                        try {
                            val sr = 16000
                            val minBuf = android.media.AudioRecord.getMinBufferSize(sr,
                                android.media.AudioFormat.CHANNEL_IN_MONO,
                                android.media.AudioFormat.ENCODING_PCM_16BIT)
                            val rec = android.media.AudioRecord(android.media.MediaRecorder.AudioSource.MIC, sr,
                                android.media.AudioFormat.CHANNEL_IN_MONO,
                                android.media.AudioFormat.ENCODING_PCM_16BIT, maxOf(minBuf, 4096))
                            val max = sr * 3
                            val buf = ShortArray(max)
                            val chunk = ShortArray(1600)
                            rec.startRecording()
                            var total = 0
                            while (total < max) {
                                val n = rec.read(chunk, 0, chunk.size)
                                if (n > 0) { System.arraycopy(chunk, 0, buf, total, minOf(n, max - total)); total += n }
                            }
                            rec.stop(); rec.release()
                            if (total > sr * 2) {
                                ZipVoiceEngine.writeWav(buf.copyOf(total), sr, local.referenceFile())
                                local.invalidateRef()
                                main.post { refReady = true; vm.tts.clearCache(); toast("录好了，填一下刚才读的内容") }
                            } else main.post { toast("录音太短，请重录") }
                        } catch (e: Exception) {
                            main.post { toast("录音失败".take(20)) }
                        } finally { main.post { recording = false } }
                    }.start()
                }, modifier = Modifier.weight(1f), enabled = !recording,
                    colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                    Text(if (recording) "录音中…" else "录 3 秒", color = Color.White, fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(refText, { refText = it; s.localRefText = it },
                label = { Text("刚才读的内容") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = {
                if (!modelReady || !refReady) { toast("请先准备声音并录音"); return@OutlinedButton }
                if (refText.isBlank()) { toast("请填刚才读的内容"); return@OutlinedButton }
                if (busy) return@OutlinedButton
                busy = true
                scope.launch {
                    val f = File(ctx.cacheDir, "voice_preview.wav")
                    val err = local.synthesize("大家好，欢迎来到直播间。", refText, f)
                    withContext(Dispatchers.Main) {
                        busy = false
                        if (err == null) playPreview(vm, f, ctx) else toast("试听失败，请重试")
                    }
                }
            }, modifier = Modifier.fillMaxWidth(), enabled = !busy) {
                Text(if (busy) "准备中…" else "试听我的声音")
            }
            Spacer(Modifier.height(8.dp))
            // 豆包云克隆：上传录音到火山，得到 speaker_id；注意本机录的 3 秒音频也可直接用
            OutlinedButton(onClick = {
                if (!refReady) { toast("请先录 3 秒"); return@OutlinedButton }
                if (cloneBusy) return@OutlinedButton
                cloneBusy = true
                scope.launch {
                    val sid = vm.tts.doubao.cloneVoice(local.referenceFile())
                    withContext(Dispatchers.Main) {
                        cloneBusy = false
                        if (sid != null) {
                            cloneSpeaker = sid; s.doubaoCloneSpeaker = sid
                            mode = "doubao_clone"; s.voiceMode = "doubao_clone"
                            toast("豆包克隆成功，已切换")
                        } else toast("克隆失败：请检查 SSO 登录 / 声音复刻权限")
                    }
                }
            }, modifier = Modifier.fillMaxWidth(), enabled = !cloneBusy) {
                Text(if (cloneBusy) "上传中…" else (if (cloneSpeaker.isNotBlank()) "重新上传到豆包克隆" else "上传到豆包克隆（需开通声音复刻 2.0）"))
            }
            if (cloneSpeaker.isNotBlank()) {
                Hint("豆包克隆音色 ID：$cloneSpeaker")
            }
        }

        // 主播音色（豆包 2.0 云端，按性别筛选；点击即切换）
        CardBox {
            Text("音色列表", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextMain)
            Hint("豆包 3.0 主播音色 · 女声 4 款 / 男声 1 款 · 点击即切换")
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("全部" to "all", "女声" to "女声", "男声" to "男声").forEach { (label, key) ->
                    FilterChip(selected = filter == key, onClick = { filter = key },
                        label = { Text(label, fontSize = 11.sp) })
                }
            }
            Spacer(Modifier.height(4.dp))
            if (refReady || cloneSpeaker.isNotBlank()) {
                if (refReady) {
                    Row(Modifier.fillMaxWidth().clickable {
                        mode = "mine"; s.voiceMode = "mine"; toast("已切换：我的声音（本机克隆）")
                    }.padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.RecordVoiceOver, null, tint = if (mode == "mine") Accent else Muted)
                        Spacer(Modifier.width(10.dp))
                        Text("我的声音", fontSize = 14.sp, color = if (mode == "mine") Accent else TextMain)
                        Spacer(Modifier.width(8.dp))
                        VoiceTag("本机克隆", Accent)
                        Spacer(Modifier.weight(1f))
                        if (mode == "mine") Text("使用中", color = Accent, fontSize = 11.sp)
                    }
                    HorizontalDivider(color = Line)
                }
                if (cloneSpeaker.isNotBlank()) {
                    Row(Modifier.fillMaxWidth().clickable {
                        mode = "doubao_clone"; s.voiceMode = "doubao_clone"; toast("已切换：豆包云克隆")
                    }.padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.RecordVoiceOver, null, tint = if (mode == "doubao_clone") Accent else Muted)
                        Spacer(Modifier.width(10.dp))
                        Text("豆包克隆", fontSize = 14.sp, color = if (mode == "doubao_clone") Accent else TextMain)
                        Spacer(Modifier.width(8.dp))
                        VoiceTag("云端克隆", Accent)
                        Spacer(Modifier.weight(1f))
                        if (mode == "doubao_clone") Text("使用中", color = Accent, fontSize = 11.sp)
                    }
                    HorizontalDivider(color = Line)
                }
            }
            val shown = DoubaoTtsEngine.VOICES.filter { filter == "all" || it.gender == filter }
            // 音色卡片列表（原型：头像色块 + 名称 + 女/男声 + 试听按钮 + 选中态）
            shown.forEach { v ->
                val active = mode == "default" && anchorSid == v.sid
                val cardTint = if (v.gender == "女声") Accent else AiPurple
                Surface(
                    color = if (active) AccentSoft else Card,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable {
                            anchorSid = v.sid; s.anchorVoiceSid = v.sid
                            mode = "default"; s.voiceMode = "default"
                            toast("已切换：${v.name}")
                        },
                    tonalElevation = 1.dp
                ) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(42.dp).clip(RoundedCornerShape(14.dp))
                            .background(cardTint.copy(alpha = if (active) 1f else 0.85f)),
                            contentAlignment = Alignment.Center) {
                            Text(v.name.take(2), color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(v.name, fontSize = 14.sp, fontWeight = FontWeight.Bold,
                                    color = if (active) AccentDeep else TextMain)
                                if (active) {
                                    Spacer(Modifier.width(6.dp))
                                    Surface(color = Accent, shape = RoundedCornerShape(999.dp)) {
                                        Text("当前", color = Color.White, fontSize = 9.sp,
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp))
                                    }
                                }
                            }
                            Spacer(Modifier.height(3.dp))
                            VoiceTag(v.gender, cardTint)
                        }
                        // 试听
                        IconButton(onClick = {
                            anchorSid = v.sid; s.anchorVoiceSid = v.sid
                            mode = "default"; s.voiceMode = "default"
                            vm.speakText("大家好，欢迎来到快直播。")
                        }) {
                            Icon(Icons.Default.PlayArrow, "试听 ${v.name}", tint = Accent)
                        }
                    }
                }
            }
            Spacer(Modifier.height(6.dp))
            Hint("未登录 SSO / Worker 不可达时自动降级在线兜底；端侧音色包仍可保留作离线备用")
        }
        Spacer(Modifier.height(30.dp))
    }

}

@Composable
private fun VoiceTag(text: String, color: androidx.compose.ui.graphics.Color) {
    Surface(color = color.copy(alpha = 0.1f), shape = RoundedCornerShape(4.dp)) {
        Text(text, color = color, fontSize = 9.sp, modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp))
    }
}

private fun playPreview(vm: MainViewModel, f: File, ctx: android.content.Context) {
    try {
        val mp = android.media.MediaPlayer()
        mp.setDataSource(f.absolutePath)
        mp.setOnCompletionListener { it.release() }
        mp.prepare(); mp.start()
        android.widget.Toast.makeText(ctx, "正在播放复刻试听", android.widget.Toast.LENGTH_SHORT).show()
    } catch (e: Exception) {
        android.widget.Toast.makeText(ctx, "播放失败：${e.message}", android.widget.Toast.LENGTH_SHORT).show()
    }
}

@Composable
fun SettingsPage(vm: MainViewModel, s: Settings, ui: UiState, products: List<Product>, mod: Modifier,
                 onUpdateFound: (HotUpdate.Info?) -> Unit = {}) {
    var speed by remember { mutableFloatStateOf(s.ttsSpeed) }
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var sub by remember { mutableStateOf("") }
    var showLogin by remember { mutableStateOf(false) }       // 平台 cookie 登录（视频号/抖音…）
    var showAccount by remember { mutableStateOf(false) }     // 统一账号（登录/注册/支付）
    var ssoLogged by remember { mutableStateOf(DeviceAuth.isLoggedIn(ctx)) } // 设备账号登录态
    var ssoSheetUrl by remember { mutableStateOf<String?>(null) } // 支付 / 忘记密码 H5 兜底
    if (sub.isNotBlank()) {
        Box(mod.fillMaxSize().background(Bg)) {
            when (sub) {
                "店铺" -> ShopPage(vm, s, Modifier)
                "产品" -> ProductPage(vm, products, Modifier)
                "音色" -> VoicePage(vm, s, Modifier)
                "话术" -> ScriptPage(vm, ui, Modifier)
                "算力记录" -> ScoreRecordPage(Modifier)
            }
            Button(onClick = { sub = "" }, modifier = Modifier.align(Alignment.TopEnd).padding(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                Text("返回", fontSize = 12.sp, color = Color.White)
            }
        }
        return
    }
    Column(mod.fillMaxWidth().verticalScroll(rememberScrollState()).background(Bg)) {
        Spacer(Modifier.height(18.dp))
        // 标题行：右上角 = 统一账号入口（登录 / 注册 / 支付 / 退出）
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("设置", color = TextMain, fontSize = 24.sp, fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f))
            OutlinedButton(onClick = { showAccount = true },
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Accent)) {
                Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(15.dp))
                Spacer(Modifier.width(4.dp))
                Text(if (ssoLogged) "账号" else "自动注册", fontSize = 12.sp)
            }
        }
        Spacer(Modifier.height(14.dp))
        // ---- 局域网评论中继：开启后折叠平台登录，评论由 PC 采集器经服务推入 ----
        var relayOn by remember { mutableStateOf(s.relayEnabled) }
        var relayHost by remember { mutableStateOf(s.relayHost) }
        var relayPwd by remember { mutableStateOf(s.relayPassword) }
        var relayMode by remember { mutableStateOf(s.relayMode) }
        var scanning by remember { mutableStateOf(false) }
        val relay = remember { com.tuptup.speech.live.RelayCommentClient.get(ctx) }
        val relayStatus by relay.status.collectAsState()
        val relayConn by relay.connected.collectAsState()

        CardBox {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("局域网评论中继", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
                    Spacer(Modifier.height(3.dp))
                    Text("PC 采集器推评论进来，手机不用再登录任何平台",
                        color = Muted, fontSize = 11.sp)
                }
                Switch(checked = relayOn, onCheckedChange = { on ->
                    relayOn = on
                    s.relayEnabled = on
                    if (on) { relay.start() } else relay.stop()
                    vm.syncRelay()
                })
            }
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(
                value = relayHost, onValueChange = { relayHost = it; s.relayHost = it },
                label = { Text("接口地址（IP:端口，如 192.168.1.10:18765）", fontSize = 11.sp) },
                singleLine = true, modifier = Modifier.fillMaxWidth(),
                trailingIcon = {
                    TextButton(onClick = {
                        scanning = true
                        scope.launch {
                            val found = com.tuptup.speech.live.RelayScanner.scan(ctx, relayPwd.ifBlank { "123456" })
                            scanning = false
                            if (!found.isNullOrBlank()) {
                                relayHost = found
                                s.relayHost = found
                                android.widget.Toast.makeText(ctx, "已找到 $found", android.widget.Toast.LENGTH_SHORT).show()
                                relay.start(); vm.syncRelay()
                            } else {
                                android.widget.Toast.makeText(ctx, "未扫到，请手动填 PC 的 IP", android.widget.Toast.LENGTH_LONG).show()
                            }
                        }
                    }, enabled = !scanning) {
                        Text(if (scanning) "扫描中…" else "扫描", fontSize = 12.sp)
                    }
                }
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = relayPwd, onValueChange = { relayPwd = it; s.relayPassword = it },
                    label = { Text("密码（默认 123456）", fontSize = 11.sp) },
                    singleLine = true, modifier = Modifier.weight(1f)
                )
            }
            Spacer(Modifier.height(8.dp))
            Text("评论取数方式", color = TextMain, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = relayMode == "sse", onClick = {
                    relayMode = "sse"; s.relayMode = "sse"; relay.start(); vm.syncRelay()
                }, label = { Text("等待推送(SSE)", fontSize = 11.sp) })
                FilterChip(selected = relayMode == "poll", onClick = {
                    relayMode = "poll"; s.relayMode = "poll"; relay.start(); vm.syncRelay()
                }, label = { Text("定时拉取(2s)", fontSize = 11.sp) })
            }
            Spacer(Modifier.height(6.dp))
            Hint((if (relayConn) "● 已连接：" else "○ ") + relayStatus +
                if (relayHost.isBlank()) " · 请先填地址或点扫描" else "")
        }
        Spacer(Modifier.height(14.dp))
        CardBox {
            Text("功能", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("店铺", "产品", "音色", "算力记录").forEach { n ->
                    OutlinedButton(onClick = { sub = n }, modifier = Modifier.weight(1f)) { Text(n, fontSize = 10.sp) }
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { sub = "话术" }, modifier = Modifier.weight(1f)) { Text("话术", fontSize = 12.sp) }
                // 局域网中继开启时折叠平台登录：评论来自 PC 中继，不再需要手机扫码
                if (!relayOn) {
                    Button(onClick = { showLogin = true }, modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                        Text("平台登录", color = Color.White, fontSize = 12.sp)
                    }
                } else {
                    Surface(color = Muted.copy(alpha = 0.12f), shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)) {
                        Text("平台登录已折叠（使用中继）", color = Muted, fontSize = 11.sp,
                            modifier = Modifier.padding(vertical = 9.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = {
                // 强制检查（绕过 6h 节流）；有更新时回到首页横幅下载安装
                scope.launch {
                    val info = withContext(Dispatchers.IO) { HotUpdate.check(ctx, force = true) }
                    onUpdateFound(info)
                    android.widget.Toast.makeText(ctx,
                        if (info != null) "发现新版本 v${info.versionCode}，回首页顶部点更新"
                        else "已是最新版本",
                        android.widget.Toast.LENGTH_SHORT).show()
                }
            }, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Default.SystemUpdate, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("检查更新", fontSize = 12.sp)
            }
        }
        CardBox {
            Text("播讲语速", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Text("${String.format("%.1f", speed)}x", color = Muted, fontSize = 12.sp)
            Slider(speed, { speed = it; s.ttsSpeed = it; vm.tts.speed = it }, valueRange = 0.5f..2f)
        }
        Spacer(Modifier.height(30.dp))
    }
    if (showLogin) LoginSheet(s, onClose = { showLogin = false })
    if (showAccount) AccountSheet(
        logged = ssoLogged,
        onClose = { showAccount = false },
        onChanged = { ssoLogged = it },
        onPay = { ssoSheetUrl = SsoManager.payUrl() },
    )
    ssoSheetUrl?.let { url ->
        SsoWebViewSheet(url = url, onClose = { ssoSheetUrl = null },
            onCode = { code ->
                ssoSheetUrl = null
                scope.launch {
                    val ok = SsoManager.completeLogin(ctx, code)
                    ssoLogged = ok
                    android.widget.Toast.makeText(ctx,
                        if (ok) "SSO 登录成功" else "SSO 登录失败", android.widget.Toast.LENGTH_SHORT).show()
                }
            })
    }
}

/**
 * 账号面板：硬件唯一ID自动注册（免输入、卸载重装账号不丢）。
 * - 首次进入：本机设备指纹（AndroidKeyStore 种子 + SSAID + 机型，均摘要化）自动注册会员账号；
 * - 语音额度（字符）显示 + 兑换码充值（后台「兑换码」生成三档券）；
 * - 旧的「登录/注册（用户名 / 邮箱验证码）」原生 UI 已整体注释保留（见下方 AccountSheetLegacy）。
 */
@Composable
private fun AccountSheet(
    logged: Boolean,
    onClose: () -> Unit,
    onChanged: (Boolean) -> Unit,
    onPay: () -> Unit,
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var busy by remember { mutableStateOf(false) }
    var err by remember { mutableStateOf<String?>(null) }
    var quota by remember { mutableStateOf<org.json.JSONObject?>(null) }
    var redeemCode by remember { mutableStateOf("") }
    fun toast(m: String) = android.widget.Toast.makeText(ctx, m, android.widget.Toast.LENGTH_SHORT).show()
    fun refreshQuota() = scope.launch { quota = DeviceAuth.quota(ctx) }
    LaunchedEffect(logged) { if (logged) refreshQuota() }
    AlertDialog(
        onDismissRequest = { if (!busy) onClose() },
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("账号", fontSize = 17.sp, color = TextMain, modifier = Modifier.weight(1f))
                if (logged) Surface(color = Success.copy(alpha = 0.14f), shape = RoundedCornerShape(10.dp)) {
                    Text("设备已认证", color = Success, fontSize = 11.sp, modifier = Modifier.padding(6.dp, 3.dp))
                }
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (logged) {
                    val q = quota
                    Hint("本机设备指纹自动注册：卸载重装 App 账号不变，无需记账号密码")
                    Text(
                        "账号：${DeviceAuth.localUsername(ctx) ?: "-"}",
                        fontSize = 13.sp, color = TextMain)
                    Text(
                        "语音额度：${q?.optInt("balance", -1)?.takeIf { it >= 0 }?.let { b ->
                            "$b 字符（≈${b / 200} 分钟语音）"
                        } ?: "加载中…"}",
                        fontSize = 13.sp, color = TextMain)
                    q?.optString("expires_at")?.takeIf { it.isNotBlank() }?.let {
                        Text("有效期至：${it.take(10)}", fontSize = 12.sp, color = Muted)
                    }
                    Spacer(Modifier.height(4.dp))
                    OutlinedTextField(redeemCode, { redeemCode = it },
                        label = { Text("兑换码（KZB-XXXX-XXXX-XXXX）") },
                        singleLine = true, enabled = !busy, modifier = Modifier.fillMaxWidth())
                    err?.let { Text(it, color = Danger, fontSize = 12.sp) }
                    Button(
                        enabled = !busy && redeemCode.isNotBlank(),
                        onClick = {
                            busy = true; err = null
                            scope.launch {
                                val e = DeviceAuth.redeem(ctx, redeemCode)
                                if (e == null) {
                                    redeemCode = ""; refreshQuota(); toast("兑换成功，额度已到账")
                                } else err = e
                                busy = false
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Accent),
                    ) { Text(if (busy) "兑换中…" else "兑换", color = Color.White) }
                    Hint("没有兑换码？联系客服购买：体验券≈5分钟 · 日券≈1天 · 月券≈1个月")
                } else {
                    Hint("首次使用：将用本机硬件指纹自动注册账号，无需输入任何信息")
                    err?.let { Text(it, color = Danger, fontSize = 12.sp) }
                }
            }
        },
        confirmButton = {
            if (!logged) Button(
                enabled = !busy,
                onClick = {
                    busy = true; err = null
                    scope.launch {
                        val ok = DeviceAuth.register(ctx) != null
                        if (ok) { onChanged(true); onClose(); toast("注册成功，已自动登录") }
                        else err = "自动注册失败：请检查网络后重试"
                        busy = false
                    }
                }
            ) { Text(if (busy) "注册中…" else "自动注册（本机设备认证）") }
        },
        dismissButton = {
            TextButton(onClick = { if (!busy) onClose() }) { Text("关闭") }
        }
    )
}

/** 算力记录页（复刻 soundlive「算力记录」）：调 Worker api/ealive.score_record/index */
@Composable
fun ScoreRecordPage(mod: Modifier) {
    val ctx = LocalContext.current
    var records by remember { mutableStateOf<List<Triple<String, Int, String>>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    var err by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(Unit) {
        val arr = DeviceAuth.scoreRecords(ctx)
        if (arr == null) {
            err = "加载失败：请检查网络或先完成设备自动注册"
        } else {
            val list = mutableListOf<Triple<String, Int, String>>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                list.add(Triple(
                    o.optString("date", ""),
                    o.optInt("score", 0),
                    o.optString("memo", "")
                ))
            }
            records = list
        }
        loading = false
    }
    Column(mod.fillMaxSize().background(Bg)) {
        Spacer(Modifier.height(16.dp))
        Text("算力记录", color = TextMain, fontSize = 20.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 20.dp))
        Spacer(Modifier.height(12.dp))
        when {
            loading -> Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                Text("加载中…", color = Muted, fontSize = 13.sp)
            }
            err != null -> Column(Modifier.padding(20.dp)) {
                Text(err ?: "", color = Danger, fontSize = 13.sp)
                Spacer(Modifier.height(10.dp))
                Hint("算力 = 可合成字符数，1 字 = 1 积分；兑换/播讲都会记流水")
            }
            records.isEmpty() -> Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                Text("暂无算力记录", color = Muted, fontSize = 13.sp)
            }
            else -> LazyColumn(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(records) { r ->
                    CardBox {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(r.third.ifBlank { "算力变动" }, color = TextMain, fontSize = 13.sp)
                                Spacer(Modifier.height(3.dp))
                                Text(r.first, color = Ink3, fontSize = 11.sp)
                            }
                            Text(
                                text = if (r.second >= 0) "+${r.second}" else "${r.second}",
                                color = if (r.second >= 0) Success else Danger,
                                fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

/*
 * ── 旧注册/登录 UI（手机号/用户名/邮箱注册流程，注释保留备查，勿删）──────────
 * 原逻辑：TabRow 登录/注册两 Tab；注册走 SsoManager.registerPassword（用户名一步 /
 * 邮箱验证码两步）；登录走 SsoManager.loginPassword；token 落 SsoTokenStore。
 * 现注册已替换为硬件唯一ID自动注册（DeviceAuth），如需恢复手动注册请解开此块。
 *
 * @Composable
 * private fun AccountSheetLegacy(
 *     logged: Boolean,
 *     onClose: () -> Unit,
 *     onChanged: (Boolean) -> Unit,
 *     onPay: () -> Unit,
 * ) {
 *     val ctx = LocalContext.current
 *     val scope = rememberCoroutineScope()
 *     var tab by remember { mutableIntStateOf(0) } // 0 登录 1 注册
 *     var user by remember { mutableStateOf("") }
 *     var pwd by remember { mutableStateOf("") }
 *     var repeat by remember { mutableStateOf("") }
 *     var code by remember { mutableStateOf("") }
 *     var verifying by remember { mutableStateOf<SsoManager.Result.NeedVerify?>(null) }
 *     var busy by remember { mutableStateOf(false) }
 *     var err by remember { mutableStateOf<String?>(null) }
 *     fun toast(m: String) = android.widget.Toast.makeText(ctx, m, android.widget.Toast.LENGTH_SHORT).show()
 *     AlertDialog(
 *         onDismissRequest = { if (!busy) onClose() },
 *         title = {
 *             Row(verticalAlignment = Alignment.CenterVertically) {
 *                 Text("统一账号", fontSize = 17.sp, color = TextMain, modifier = Modifier.weight(1f))
 *                 if (logged) Surface(color = Success.copy(alpha = 0.14f), shape = RoundedCornerShape(10.dp)) {
 *                     Text("已登录", color = Success, fontSize = 11.sp, modifier = Modifier.padding(6.dp, 3.dp))
 *                 }
 *             }
 *         },
 *         text = {
 *             Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
 *                 if (logged) {
 *                     Hint("登录态已加密保存，仅用于向 Worker 换取短时效 token；厂商 Key 永不下发客户端")
 *                     Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
 *                         Button(onClick = onPay, modifier = Modifier.weight(1f),
 *                             colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
 *                             Text("充值 / 支付", color = Color.White, fontSize = 12.sp)
 *                         }
 *                         OutlinedButton(onClick = {
 *                             SsoManager.logout(ctx); onChanged(false); toast("已退出登录")
 *                         }, modifier = Modifier.weight(1f)) { Text("退出登录", fontSize = 12.sp) }
 *                     }
 *                 } else {
 *                     TabRow(selectedTabIndex = tab, containerColor = Bg) {
 *                         Tab(selected = tab == 0, onClick = { tab = 0; err = null },
 *                             text = { Text("登录") })
 *                         Tab(selected = tab == 1, onClick = { tab = 1; err = null },
 *                             text = { Text("注册") })
 *                     }
 *                     val v = verifying
 *                     if (v != null) {
 *                         Hint("验证码已发往 ${v.email}，请输入 6 位验证码完成注册")
 *                         OutlinedTextField(code, { code = it }, label = { Text("验证码") },
 *                             singleLine = true, enabled = !busy, modifier = Modifier.fillMaxWidth())
 *                     } else {
 *                         OutlinedTextField(user, { user = it },
 *                             label = { Text(if (tab == 0) "邮箱 / 用户名" else "用户名或邮箱") },
 *                             singleLine = true, enabled = !busy, modifier = Modifier.fillMaxWidth())
 *                         OutlinedTextField(pwd, { pwd = it }, label = { Text("密码") }, singleLine = true,
 *                             enabled = !busy, visualTransformation = PasswordVisualTransformation(),
 *                             modifier = Modifier.fillMaxWidth())
 *                         if (tab == 1) {
 *                             OutlinedTextField(repeat, { repeat = it }, label = { Text("确认密码") },
 *                                 singleLine = true, enabled = !busy,
 *                                 visualTransformation = PasswordVisualTransformation(),
 *                                 modifier = Modifier.fillMaxWidth())
 *                         }
 *                     }
 *                     err?.let { Text(it, color = Danger, fontSize = 12.sp) }
 *                     if (tab == 0 && v == null) {
 *                         Text("忘记密码？用浏览器找回", fontSize = 11.sp, color = Accent,
 *                             modifier = Modifier.clickable {
 *                                 try {
 *                                     val intent = android.content.Intent(
 *                                         android.content.Intent.ACTION_VIEW,
 *                                         android.net.Uri.parse(SsoManager.forgotPasswordUrl())
 *                                     ).addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
 *                                     ctx.startActivity(intent)
 *                                     onClose()
 *                                 } catch (e: Exception) { err = "打开浏览器失败：${e.message?.take(60)}" }
 *                             })
 *                     }
 *                 }
 *             }
 *         },
 *         confirmButton = {
 *             if (!logged) Button(
 *                 enabled = !busy && (verifying != null || (user.isNotBlank() && pwd.isNotBlank())),
 *                 onClick = {
 *                     busy = true; err = null
 *                     scope.launch {
 *                         try {
 *                             val v = verifying
 *                             if (v != null) {
 *                                 SsoManager.registerVerify(ctx, v.email, code.trim(), v.tx, v.verifier)
 *                                 onChanged(true); onClose(); toast("注册成功，已登录")
 *                             } else if (tab == 0) {
 *                                 SsoManager.loginPassword(ctx, user.trim(), pwd)
 *                                 onChanged(true); onClose(); toast("登录成功")
 *                             } else {
 *                                 if (pwd != repeat) throw IllegalStateException("两次密码不一致")
 *                                 when (val r = SsoManager.registerPassword(ctx, user.trim(), pwd)) {
 *                                     is SsoManager.Result.Done -> { onChanged(true); onClose(); toast("注册成功，已登录") }
 *                                     is SsoManager.Result.NeedVerify -> verifying = r
 *                                 }
 *                             }
 *                         } catch (e: Exception) {
 *                             err = e.message?.take(100) ?: "操作失败"
 *                         }
 *                         busy = false
 *                     }
 *                 }
 *             ) { Text(if (busy) "处理中…" else if (verifying != null) "提交验证码" else if (tab == 0) "登录" else "注册") }
 *         },
 *         dismissButton = {
 *             TextButton(onClick = { if (!busy) onClose() }) { Text("关闭") }
 *         }
 *     )
 * }
 * ── 旧注册/登录 UI 注释结束 ─────────────────────────────────────────────────
 */

/**
 * AI 陪播：选角色 → 开陪播 → 长按说话（或持续监听）→ ASR → 角色回复 → 播讲。
 * 无障碍：状态文字+图标双表达，卡片点击区≥48dp，选中态含对勾图标不靠颜色单独传达。
 */
@Composable
fun CompanionPage(
    vm: MainViewModel, s: Settings, ui: UiState, mod: Modifier, onBack: () -> Unit
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var enabled by remember { mutableStateOf(s.companionEnabled) }
    var sceneId by remember { mutableStateOf(s.companionSceneId) }
    var micMode by remember { mutableStateOf(s.companionMicMode) }
    var key by remember { mutableStateOf(s.asrApiKey) }
    var showKey by remember { mutableStateOf(false) }
    var realtime by remember { mutableStateOf(s.companionRealtimeMode) }
    var rtcVoice by remember { mutableStateOf(s.realtimeVoice) }
    var asrSource by remember { mutableStateOf(s.companionAsrSource) }
    var modelReady by remember { mutableStateOf(vm.localModelReady) }
    val modelProgress by vm.localModelProgress.collectAsState()
    val micPerm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (!granted) {
            android.widget.Toast.makeText(ctx, "需要麦克风权限才能陪播", android.widget.Toast.LENGTH_SHORT).show()
            enabled = false
            vm.stopCompanion()
        }
    }

    val stateLabel = when (ui.companionState) {
        "listening" -> "聆听中"
        "thinking" -> "思考中"
        "responding" -> "回应中"
        else -> "未开启"
    }
    val stateIcon = when (ui.companionState) {
        "listening" -> Icons.Default.Mic
        "thinking" -> Icons.Default.HourglassEmpty
        "responding" -> Icons.Default.VolumeUp
        else -> Icons.Default.MicOff
    }

    Column(mod.fillMaxSize().verticalScroll(rememberScrollState())) {
        // 顶部标题栏
        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack, modifier = Modifier.size(48.dp)) {
                Icon(Icons.Default.ArrowBack, contentDescription = "返回")
            }
            Text("AI 陪播", fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            Switch(checked = enabled, onCheckedChange = {
                enabled = it
                if (it && !vm.mic.hasPermission(ctx)) {
                    micPerm.launch(Manifest.permission.RECORD_AUDIO)
                }
                vm.toggleCompanion()
            })
        }

        // 状态卡
        Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
            colors = CardDefaults.cardColors(containerColor = Card)) {
            Column(Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(stateIcon, contentDescription = stateLabel, tint = Accent,
                        modifier = Modifier.size(24.dp))
                    Spacer(Modifier.width(10.dp))
                    Text(stateLabel, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = AccentDeep)
                }
                if (ui.companionHeard.isNotBlank()) {
                    Spacer(Modifier.height(8.dp))
                    Text("听到：${ui.companionHeard}", fontSize = 13.sp, color = Muted)
                }
                if (ui.companionReply.isNotBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text("回复：${ui.companionReply}", fontSize = 13.sp, color = TextMain)
                }
            }
        }

        // 长按说话按钮（push 模式）：按下开始收音，松开识别
        if (enabled && micMode == "push") {
            Box(Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
                Surface(
                    modifier = Modifier.size(140.dp).clip(RoundedCornerShape(70.dp))
                        .pointerInput(Unit) {
                            detectTapGestures(
                                onPress = {
                                    vm.companionPressDown()
                                    val released = tryAwaitRelease()
                                    if (released) vm.companionPressUp()
                                    else vm.companionPressUp() // 取消也停麦，避免一直占用
                                }
                            )
                        },
                    color = if (ui.companionState == "listening") AccentDeep else Accent,
                    shape = RoundedCornerShape(70.dp),
                    shadowElevation = 4.dp
                ) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.Mic, contentDescription = "按住说话",
                                tint = Color.White, modifier = Modifier.size(36.dp))
                            Text(if (ui.companionState == "listening") "松开发送" else "按住说话",
                                color = Color.White, fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        // 角色列表
        HomeSectionTitle("陪播角色", "ROLES")
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            CompanionScene.ALL.forEach { scene ->
                val selected = scene.id == sceneId
                Card(modifier = Modifier.fillMaxWidth().clickable {
                    sceneId = scene.id; s.companionSceneId = scene.id
                }.heightIn(min = 64.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (selected) AccentSoft else Card),
                    border = if (selected) BorderStroke(2.dp, Accent) else null) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(scene.icon, fontSize = 24.sp)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(scene.name, fontSize = 15.sp, fontWeight = FontWeight.Bold,
                                color = if (selected) AccentDeep else TextMain)
                            Text(scene.tagline, fontSize = 12.sp, color = Muted)
                        }
                        if (selected) Icon(Icons.Default.CheckCircle, contentDescription = "已选中",
                            tint = Accent, modifier = Modifier.size(24.dp))
                    }
                }
            }
        }

        // 设置项
        Spacer(Modifier.height(14.dp))
        HomeSectionTitle("收音设置", "AUDIO")
        Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(containerColor = Card)) {
            Column(Modifier.padding(16.dp)) {
                Text("收音模式", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = micMode == "push", onClick = {
                        micMode = "push"; s.companionMicMode = "push"; vm.stopCompanion(); enabled = false
                    }, label = { Text("长按说话") })
                    FilterChip(selected = micMode == "continuous", onClick = {
                        micMode = "continuous"; s.companionMicMode = "continuous"; vm.stopCompanion(); enabled = false
                    }, label = { Text("持续监听") })
                }
                Spacer(Modifier.height(12.dp))
                Text("对话链路", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = !realtime, onClick = {
                        realtime = false; s.companionRealtimeMode = false; vm.stopCompanion(); enabled = false
                    }, label = { Text("识别+回复") })
                    FilterChip(selected = realtime, onClick = {
                        realtime = true; s.companionRealtimeMode = true; vm.stopCompanion(); enabled = false
                    }, label = { Text("端到端实时") })
                }
                Text(if (realtime) "语音直接进模型、直接出声，延迟更低；使用下方音色，与话术播讲互斥（播讲会自动暂停）"
                    else "先转文字再让 AI 按角色回复，复用你选好的日常音色和播讲队列",
                    fontSize = 11.sp, color = Muted)

                if (realtime) {
                    Spacer(Modifier.height(12.dp))
                    Text("端到端音色", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Text("豆包 speaker id，留空用默认 vv。需在火山控制台开通「豆包端到端实时语音」",
                        fontSize = 11.sp, color = Muted)
                    OutlinedTextField(rtcVoice, { rtcVoice = it; s.realtimeVoice = it },
                        label = { Text("如 zh_female_vv_jupiter_bigtts") }, modifier = Modifier.fillMaxWidth(),
                        singleLine = true)
                } else {
                    Spacer(Modifier.height(12.dp))
                    Text("语音识别来源", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(selected = asrSource == "local", onClick = {
                            asrSource = "local"; s.companionAsrSource = "local"; vm.stopCompanion(); enabled = false
                        }, label = { Text("端侧识别") })
                        FilterChip(selected = asrSource == "cloud", onClick = {
                            asrSource = "cloud"; s.companionAsrSource = "cloud"; vm.stopCompanion(); enabled = false
                        }, label = { Text("云端识别") })
                    }
                    Text(if (asrSource == "local")
                        "端侧 SenseVoice：零 Key、可离线、不花钱；首次需下载约 228MB 模型（四层源自动兜底）"
                    else "云端豆包 ASR：需在火山控制台开通「豆包流式语音识别 2.0」并填 Key",
                        fontSize = 11.sp, color = Muted)

                    if (asrSource == "local") {
                        Spacer(Modifier.height(10.dp))
                        if (modelReady) {
                            Text("✓ 本地模型已就绪，可直接陪播", fontSize = 12.sp, color = androidx.compose.ui.graphics.Color(0xFF4CAF50))
                        } else {
                            Button(onClick = { vm.downloadLocalModel() }, modifier = Modifier.fillMaxWidth(),
                                enabled = modelProgress.isEmpty()) {
                                Text(if (modelProgress.isEmpty()) "下载本地模型（约 228MB）" else "下载中：$modelProgress")
                            }
                            Text("模型存手机本地，下好后离线可用；也可 adb push 到 Android/data/com.tuptup.speech/files/sense-voice/",
                                fontSize = 10.sp, color = Muted)
                        }
                    } else {
                        Spacer(Modifier.height(10.dp))
                        Text("语音识别 Key", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        Text("内置 Key 只开通了 TTS，ASR 需在火山语音控制台开通后填自己的 Key",
                            fontSize = 11.sp, color = Muted)
                        OutlinedTextField(key, { key = it; s.asrApiKey = it },
                            label = { Text("火山语音 API Key") }, modifier = Modifier.fillMaxWidth(),
                            singleLine = true, visualTransformation = if (showKey) VisualTransformation.None else PasswordVisualTransformation(),
                            trailingIcon = {
                                IconButton(onClick = { showKey = !showKey }) {
                                    Icon(if (showKey) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                        contentDescription = if (showKey) "隐藏" else "显示")
                                }
                            })
                    }
                }
            }
        }
        Spacer(Modifier.height(30.dp))
    }
}
