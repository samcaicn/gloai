package com.tuptup.speech.ui.soundlive

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuptup.speech.data.CommentHistory
import com.tuptup.speech.data.Settings
import com.tuptup.speech.device.DeviceAuth
import com.tuptup.speech.ui.LoginSheet
import com.tuptup.speech.ui.MainViewModel
import com.tuptup.speech.ui.UiState
import com.tuptup.speech.ui.theme.*
import com.tuptup.speech.update.HotUpdate
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * soundlive 快直播界面复刻（22 个 NavKey → 10 屏核心界面）。
 * 视觉基线：快直播品牌原型配色与文案。
 * 业务能力复用 MainViewModel / DeviceAuth / Worker ealive 兼容层。
 */
@Composable
fun SoundLiveApp(vm: MainViewModel) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val ui by vm.ui.collectAsState()
    val scripts by vm.scripts.collectAsState()
    val history by vm.history.collectAsState()

    var boot by remember { mutableStateOf(true) }
    var accName by remember { mutableStateOf(DeviceAuth.localUsername(ctx) ?: "设备账号") }
    var balance by remember { mutableStateOf<Int?>(null) }
    var expireDays by remember { mutableStateOf<Int?>(null) }
    var officialVoices by remember { mutableStateOf<List<SoundLiveApi.Voice>>(emptyList()) }
    var myClones by remember { mutableStateOf<List<SoundLiveApi.Voice>>(emptyList()) }

    var tab by remember { mutableIntStateOf(0) }
    var route by remember { mutableStateOf<String?>(null) }
    var talentEditId by remember { mutableIntStateOf(0) }
    var editClone by remember { mutableStateOf<SoundLiveApi.Voice?>(null) }
    var logItem by remember { mutableStateOf<CommentHistory?>(null) }
    val settings = remember { Settings(ctx) }
    // 直播平台页点击某个平台 → 直接打开该平台的登录浮层（原版点击即进该平台授权流程）
    var loginTarget by remember { mutableStateOf<String?>(null) }

    fun refreshAccount() = scope.launch {
        val info = SoundLiveApi.userInfo(ctx)
        if (info != null) {
            balance = info.optInt("score")
            expireDays = (info.optInt("expires_in") / 86400).takeIf { info.optInt("expires_in") > 0 }
            if (info.optString("username").isNotBlank()) accName = info.optString("username")
        }
    }

    fun refreshVoices() = scope.launch {
        officialVoices = withContext(Dispatchers.IO) { SoundLiveApi.officialVoices(ctx) }
        myClones = withContext(Dispatchers.IO) { SoundLiveApi.myClones(ctx) }
    }

    LaunchedEffect(Unit) {
        vm.tts.init { }
        vm.ensureScripts(true)
        val acc = withContext(Dispatchers.IO) {
            var a = DeviceAuth.ensureToken(ctx)
            var tries = 0
            while (a == null && tries < 4) { delay(1200); tries++; a = DeviceAuth.ensureToken(ctx) }
            a
        }
        if (acc != null) accName = acc.username.ifBlank { acc.nickname.ifBlank { "设备账号" } }
        boot = false
        refreshAccount()
        refreshVoices()
        // 后台自动更新（Q4：自动检查+自动下载、无横幅，下载完直接拉起系统安装界面；失败一律静默）
        scope.launch {
            runCatching {
                val info = withContext(Dispatchers.IO) { HotUpdate.check(ctx) }
                if (info != null) {
                    val apk = withContext(Dispatchers.IO) { HotUpdate.downloadApk(ctx, info.downloadProxy) }
                    withContext(Dispatchers.Main) {
                        if (HotUpdate.canInstall(ctx)) HotUpdate.install(ctx, apk)
                        else HotUpdate.openInstallPermSettings(ctx)
                    }
                }
            }
        }
    }

    if (boot) {
        SlSplashScreen()
        return
    }

    Scaffold(
        containerColor = Bg,
        bottomBar = {
            if (route == null) NavigationBar(containerColor = Card, tonalElevation = 2.dp,
                modifier = Modifier.border(0.5.dp, Line)) {
                // 首位「直播」：底部导航主 tab 结构（LiveTabNavKey）
                val items = listOf(
                    Triple(0, "直播", Icons.Default.LiveTv),
                    Triple(1, "首页", Icons.Default.Home),
                    Triple(2, "话术", Icons.Default.ChatBubbleOutline),
                    Triple(3, "声音", Icons.Default.GraphicEq),
                    Triple(4, "我的", Icons.Default.Person)
                )
                items.forEach { (i, label, icon) ->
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
        Box(Modifier.padding(pad).fillMaxSize()) {
            when (route) {
                "voice_clones" -> SlVoiceClonesPage(
                    official = officialVoices, clones = myClones,
                    onBack = { route = null }, onAdd = { route = "new_voice_clone" },
                    onEdit = { v -> editClone = v; route = "clone_edit" },
                    onRefresh = { refreshVoices() },
                    onPreview = { v -> vm.speakText("大家好，欢迎来到我的直播间，我是${v.name}") },
                    onDelete = { id -> scope.launch {
                        if (SoundLiveApi.deleteClone(ctx, id)) {
                            refreshVoices(); Toast.makeText(ctx, "已删除", Toast.LENGTH_SHORT).show()
                        }
                    } }
                )
                "clone_edit" -> {
                    val v = editClone
                    if (v != null) {
                        SlCloneEditPage(voice = v, onBack = { route = "voice_clones" },
                            onSaved = { refreshVoices(); route = "voice_clones" })
                    } else {
                        // 数据缺失（如进程重建）时不留白屏
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("音色不存在或已删除", fontSize = 13.sp, color = Muted)
                        }
                    }
                }
                "new_voice_clone" -> SlNewVoiceClonePage(
                    onBack = { route = "voice_clones" },
                    onSaved = { refreshVoices(); refreshAccount(); route = "voice_clones" }
                )
                "talents" -> SlTalentIndexPage(
                    onBack = { route = null },
                    onCreate = { talentEditId = 0; route = "talent_create" },
                    onEdit = { id -> talentEditId = id; route = "talent_detail" }
                )
                "talent_create", "talent_detail" -> SlTalentFormPage(
                    talentId = talentEditId, voices = officialVoices + myClones,
                    onBack = { route = "talents" }, onSaved = { route = "talents" }
                )
                "live" -> SlLivePage(
                    vm = vm, ui = ui, history = history,
                    onBack = { route = null }, onComments = { route = "log_manager" }
                )
                "live_setup" -> SlLiveSetupPage(
                    vm = vm,
                    onBack = { route = null }, onStartLive = { route = "live" },
                )
                "recharge" -> SlRechargePage(onBack = { route = "user" }, onDone = { refreshAccount() })
                "score_records" -> SlScoreRecordsPage(onBack = { route = "user" })
                "computing_power" -> SlComputingPowerPage(onBack = { route = "user" })
                "background_run" -> SlBackgroundRunGuidePage(onBack = { route = "user" })
                "log_manager" -> SlLogManagerPage(
                    vm = vm, onBack = { route = "user" },
                    onOpen = { h -> logItem = h; route = "log_detail" },
                )
                "log_detail" -> {
                    val h = logItem
                    if (h != null) SlLogDetailPage(item = h, onBack = { route = "log_manager" })
                    else Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("记录不存在", fontSize = 13.sp, color = Muted)
                    }
                }
                "settings" -> SlSettingsPage(vm = vm, onBack = { route = "user" })
                "feedback" -> SlFeedbackPage(onBack = { route = "user" })
                "about" -> SlAboutPage(onBack = { route = "user" })
                "developer" -> SlDeveloperPage(onBack = { route = "user" }, accName = accName)
                "account" -> SlAccountPage(onBack = { route = "user" }, accName = accName)
                "user" -> SlUserPage(
                    accName = accName, balance = balance, expireDays = expireDays,
                    onBack = { route = null }, onNav = { route = it }
                )
                else -> when (tab) {
                    0 -> SlLivePlatformPage(
                        settings = settings,
                        modifier = Modifier.padding(pad),
                        onPick = { loginTarget = it }
                    )
                    1 -> SlHomePage(
                        ui = ui, balance = balance,
                        onVoiceClones = { route = "voice_clones" },
                        onScripts = { tab = 2 },
                        onTalents = { route = "talents" },
                        // 「平台登录」直达直播平台页（选平台 → 登录）
                        onLive = { tab = 0 },
                        onLiveSetup = { route = "live_setup" },
                        onRecharge = { route = "recharge" },
                    )
                    2 -> SlScriptPage(
                        vm = vm, ui = ui, scripts = scripts,
                        onVoiceClones = { route = "voice_clones" }, onLive = { route = "live" },
                    )
                    3 -> SlSoundHomePage(
                        official = officialVoices, clones = myClones,
                        onList = { route = "voice_clones" }, onAdd = { route = "new_voice_clone" },
                        onEdit = { v -> editClone = v; route = "clone_edit" },
                        onPreview = { v -> vm.speakText("大家好，欢迎来到我的直播间，我是${v.name}") },
                    )
                    else -> SlUserPage(
                        accName = accName, balance = balance, expireDays = expireDays,
                        onBack = null, onNav = { route = it }
                    )
                }
            }
        }
    }

    // 直播平台页点选的平台：直接打开登录浮层并预选该平台
    loginTarget?.let { name ->
        LoginSheet(settings = settings, initial = name, onClose = { loginTarget = null })
    }
}

@Composable
private fun SlSplashScreen() {
    Column(
        modifier = Modifier.fillMaxSize().background(Brush.linearGradient(listOf(Color(0xFFFFF5F0), Color.White))),
        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center
    ) {
        SlBrandLogo(72.dp)
        Spacer(Modifier.height(16.dp))
        Text("快直播", fontSize = 21.sp, fontWeight = FontWeight.Bold, color = AccentDeep)
        Spacer(Modifier.height(4.dp))
        Text("KUAIZHIBO LIVE", fontSize = 11.sp, color = Ink3)
        Spacer(Modifier.height(120.dp))
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = Accent)
            Text("正在识别设备并自动登录…", fontSize = 12.sp, color = Muted)
        }
        Spacer(Modifier.height(10.dp))
        Text("无需手机号 · 卸载重装自动恢复", fontSize = 10.sp, color = Ink3)
    }
}

@Composable
private fun SlHomePage(
    ui: UiState, balance: Int?,
    onVoiceClones: () -> Unit, onScripts: () -> Unit, onTalents: () -> Unit,
    onLive: () -> Unit, onLiveSetup: () -> Unit, onRecharge: () -> Unit,
) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            SlBrandLogo(30.dp)
            Spacer(Modifier.width(8.dp))
            Text("快直播", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = AccentDeep,
                modifier = Modifier.weight(1f))
            SlChip("设备账号")
        }
        Spacer(Modifier.height(12.dp))
        SlHero("开启一场直播", "声音克隆 · AI 话术 · 自动播讲\n一台手机就是你的直播间")
        Spacer(Modifier.height(14.dp))
        SlSectionTitle("常用功能")
        val items = listOf(
            Triple("◉", "克隆声音", onVoiceClones), Triple("▤", "AI 话术", onScripts),
            Triple("♙", "主播模型", onTalents), Triple("▶", "开始开播", onLive)
        )
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items.chunked(2).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    row.forEach { (icon, label, action) ->
                        Column(
                            modifier = Modifier.weight(1f).clip(RoundedCornerShape(14.dp))
                                .background(Card).border(androidx.compose.foundation.BorderStroke(0.5.dp, Line),
                                    RoundedCornerShape(14.dp)).clickable(onClick = action).padding(vertical = 18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(icon, fontSize = 24.sp, color = Accent)
                            Spacer(Modifier.height(5.dp))
                            Text(label, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextMain)
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(14.dp))
        SlSectionTitle("算力余额")
        SlCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("剩余可合成", fontSize = 13.sp, color = Muted)
                Spacer(Modifier.weight(1f))
                Text("${balance ?: "—"} 字", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = AccentDeep)
            }
            Spacer(Modifier.height(8.dp))
            Box(Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(6.dp)).background(Line)) {
                Box(Modifier.fillMaxWidth(0.64f).height(6.dp).clip(RoundedCornerShape(6.dp)).background(Accent))
            }
            Spacer(Modifier.height(6.dp))
            Text("约可播讲 ${((balance ?: 0) / 12000).coerceAtLeast(0)} 小时 · 当前状态：${ui.status}",
                fontSize = 11.sp, color = Ink3)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SlGhostButton("直播设置", onLiveSetup, Modifier.weight(1f))
                SlPrimaryButton("兑换算力", onRecharge, Modifier.weight(1f))
            }
        }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun SlScriptPage(
    vm: MainViewModel, ui: UiState,
    scripts: List<com.tuptup.speech.data.ScriptItem>,
    onVoiceClones: () -> Unit, onLive: () -> Unit,
) {
    var editing by remember { mutableStateOf<com.tuptup.speech.data.ScriptItem?>(null) }
    var editText by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize()) {
        SlTopBar("话术库", right = { SlChip("+ 生成", onClick = { vm.generate() }) })
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
            SlCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("✦", fontSize = 20.sp, color = AiPurple)
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text("AI 自动生成话术", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = AccentDeep)
                        Text("话术池 ${scripts.size} 条 · 点击可改稿，播讲随机取用", fontSize = 11.sp, color = Muted)
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
            SlSectionTitle("主播话术池（当前：${ui.status}）")
            scripts.forEachIndexed { idx, item ->
                val tag = when (idx % 4) { 0 -> "开场"; 1 -> "讲品"; 2 -> "互动"; else -> "催单" }
                SlCard(Modifier.padding(bottom = 8.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        SlChip(tag); Spacer(Modifier.width(8.dp))
                        Text(item.text, fontSize = 12.sp, color = TextMain, lineHeight = 18.sp,
                            modifier = Modifier.weight(1f))
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SlGhostButton("试听", { vm.speakScript(item) }, Modifier.weight(1f))
                        SlGhostButton("编辑", { editing = item; editText = item.text }, Modifier.weight(1f))
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SlGhostButton("音色", onVoiceClones, Modifier.weight(1f))
                SlPrimaryButton("进入直播", onLive, Modifier.weight(1f))
            }
            Spacer(Modifier.height(24.dp))
        }
    }
    if (editing != null) {
        AlertDialog(
            onDismissRequest = { editing = null },
            title = { Text("修改话术", fontSize = 16.sp) },
            text = { SlField(editText, { editText = it }, "输入话术内容", singleLine = false, minHeight = 120.dp) },
            confirmButton = {
                TextButton(onClick = { editing?.let { vm.updateScript(it.id, editText.trim()) }; editing = null }) {
                    Text("保存", color = AccentDeep)
                }
            },
            dismissButton = { TextButton(onClick = { editing = null }) { Text("取消") } }
        )
    }
}

@Composable
private fun SlSoundHomePage(
    official: List<SoundLiveApi.Voice>, clones: List<SoundLiveApi.Voice>,
    onList: () -> Unit, onAdd: () -> Unit,
    onEdit: (SoundLiveApi.Voice) -> Unit = {},
    onPreview: (SoundLiveApi.Voice) -> Unit = {},
) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("声音", right = { SlChip("+ 添加", onClick = onAdd) })
        Spacer(Modifier.height(10.dp))
        Text("官方音色 ${official.size} 个 · 我的克隆 ${clones.size} 个", fontSize = 12.sp, color = Muted)
        Spacer(Modifier.height(10.dp))
        SlSectionTitle("我的克隆")
        if (clones.isEmpty()) {
            SlCard { Text("还没有克隆音色，点右上角「+ 添加」录 3 秒即可创建", fontSize = 12.sp, color = Muted) }
        } else clones.take(5).forEach { v ->
            SlCard(Modifier.padding(bottom = 8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SlAvatar(v.name.take(1)); Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text(v.name, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                        Text("${v.dialect} · 已就绪", fontSize = 11.sp, color = Ink3)
                    }
                    Icon(Icons.Default.Edit, "编辑", tint = Accent,
                        modifier = Modifier.size(19.dp).clickable { onEdit(v) })
                }
                Spacer(Modifier.height(9.dp))
                SlAudioBar(v.demoUrl, v.name, height = 46.dp)
            }
        }
        Spacer(Modifier.height(6.dp))
        SlSectionTitle("官方音色")
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            official.chunked(3).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    row.forEach { v ->
                        Column(
                            modifier = Modifier.weight(1f).clip(RoundedCornerShape(10.dp))
                                .background(AccentSoft).clickable { onPreview(v) }.padding(vertical = 12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(v.name.take(1).ifBlank { "声" }, fontSize = 18.sp,
                                fontWeight = FontWeight.Bold, color = AccentDeep)
                            Spacer(Modifier.height(3.dp))
                            Text(v.name, fontSize = 10.sp, color = AccentDeep,
                                maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                    repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        SlPrimaryButton("查看全部音色", onList)
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun SlVoiceClonesPage(
    official: List<SoundLiveApi.Voice>, clones: List<SoundLiveApi.Voice>,
    onBack: () -> Unit, onAdd: () -> Unit,
    onEdit: (SoundLiveApi.Voice) -> Unit = {},
    onRefresh: () -> Unit = {},
    onPreview: (SoundLiveApi.Voice) -> Unit = {}, onDelete: (Int) -> Unit,
) {
    Column(Modifier.fillMaxSize()) {
        SlTopBar("克隆声音", onBack, right = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SlChip("↻", onClick = onRefresh)
                Spacer(Modifier.width(6.dp))
                SlChip("+ 添加", onClick = onAdd)
            }
        })
        LazyColumn(Modifier.fillMaxSize().padding(14.dp)) {
            item {
                Text("官方音色 ${official.size} 个 · 我的克隆 ${clones.size} 个", fontSize = 12.sp, color = Muted)
                SlSectionTitle("我的克隆")
            }
            if (clones.isEmpty()) {
                item { SlCard { Text("还没有克隆音色，点右上角「+ 添加」上传一段人声即可创建。", fontSize = 12.sp, color = Muted) } }
            }
            items(clones, key = { "c${it.id}" }) { v ->
                SlCard(Modifier.padding(bottom = 8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        SlAvatar(v.name.take(1)); Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(v.name.ifBlank { "我的克隆" }, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                            Text("${v.dialect} · 已就绪", fontSize = 11.sp, color = Ink3,
                                maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Icon(Icons.Default.Edit, "编辑", tint = Accent,
                            modifier = Modifier.size(19.dp).clickable { onEdit(v) })
                        Spacer(Modifier.width(10.dp))
                        Icon(Icons.Default.DeleteOutline, "删除", tint = Ink3,
                            modifier = Modifier.size(20.dp).clickable { onDelete(v.id) })
                    }
                    Spacer(Modifier.height(9.dp))
                    SlAudioBar(v.demoUrl, v.name.ifBlank { "克隆音色" }, height = 46.dp)
                }
            }
            item { SlSectionTitle("官方音色") }
            items(official, key = { "o${it.id}" }) { v ->
                SlCard(Modifier.padding(bottom = 8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        SlAvatar(v.name.take(1)); Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(v.name.ifBlank { "官方音色" }, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                            Text(v.dialect, fontSize = 11.sp, color = Ink3,
                                maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                    Spacer(Modifier.height(9.dp))
                    SlAudioBar(v.demoUrl, "${v.name} · 官方音色", height = 46.dp)
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun SlUserPage(
    accName: String, balance: Int?, expireDays: Int?,
    onBack: (() -> Unit)?, onNav: (String) -> Unit,
) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("我的", onBack)
        Spacer(Modifier.height(12.dp))
        SlCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SlAvatar("设"); Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(accName, fontSize = 14.sp, fontWeight = FontWeight.SemiBold,
                        maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text("设备账号 · 已自动登录", fontSize = 11.sp, color = Ink3)
                }
                SlChip("正常")
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Column(Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).background(AccentSoft).padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Text("${balance ?: "—"}", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = AccentDeep)
                Text("剩余算力（字）", fontSize = 11.sp, color = Muted)
            }
            Column(Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).background(AccentSoft).padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Text(if (expireDays != null) "$expireDays 天" else "长期", fontSize = 20.sp,
                    fontWeight = FontWeight.Bold, color = AccentDeep)
                Text("会员有效期", fontSize = 11.sp, color = Muted)
            }
        }
        Spacer(Modifier.height(12.dp))
        SlCard {
            val entries = listOf(
                "🎫 兑换码" to "recharge", "📊 算力记录" to "score_records",
                "📖 算力说明" to "computing_power", "⚙ 播讲设置" to "settings",
                "🛡 运行设置" to "background_run",
                "📝 意见反馈" to "feedback", "ℹ 关于我们" to "about",
                "🛠 开发者控制台" to "developer", "👤 账号信息" to "account",
            )
            entries.forEach { (label, r) -> SlKeyValue(label, "›", onClick = { onNav(r) }) }
        }
        Spacer(Modifier.height(24.dp))
    }
}
