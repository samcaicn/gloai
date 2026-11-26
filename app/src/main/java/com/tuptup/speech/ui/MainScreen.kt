package com.tuptup.speech.ui

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuptup.speech.data.Product
import com.tuptup.speech.data.Settings
import com.tuptup.speech.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun MainScreen(vm: MainViewModel) {
    val ctx = LocalContext.current
    val settings = remember { Settings(ctx) }
    val ui by vm.ui.collectAsState()
    val products by vm.products.collectAsState()
    var tab by remember { mutableIntStateOf(0) }
    val scope = rememberCoroutineScope()

    val micPerm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}

    LaunchedEffect(Unit) {
        vm.tts.init { }
        micPerm.launch(Manifest.permission.RECORD_AUDIO)
    }

    Scaffold(
        containerColor = Bg,
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF14151F), tonalElevation = 0.dp) {
                val items = listOf("首页" to Icons.Default.Home, "直播" to Icons.Default.PlayArrow,
                    "评论" to Icons.Default.Comment, "数据" to Icons.Default.BarChart,
                    "设置" to Icons.Default.Settings)
                items.forEachIndexed { i, (label, icon) ->
                    NavigationBarItem(
                        selected = tab == i, onClick = { tab = i },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label, fontSize = 11.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF07C160), selectedTextColor = Color(0xFF07C160),
                            unselectedIconColor = Muted, unselectedTextColor = Muted,
                            indicatorColor = Color.Transparent)
                    )
                }
            }
        }
    ) { pad ->
        when (tab) {
            0 -> HomePage(Modifier.padding(pad)) { i -> tab = i }
            1 -> ScriptPage(vm, ui, Modifier.padding(pad))
            2 -> CommentPage(Modifier.padding(pad))
            3 -> DataPage(Modifier.padding(pad), ui, settings, products) { i -> tab = i }
            4 -> SettingsPage(vm, settings, ui, products, Modifier.padding(pad))
        }
    }
}

@Composable
fun CardBox(content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 7.dp)
            .background(Card, RoundedCornerShape(16.dp)).padding(16.dp),
        content = content
    )
}

@Composable
fun Hint(text: String) { Text(text, color = Muted, fontSize = 12.sp) }

@Composable
fun ScriptPage(vm: MainViewModel, ui: UiState, mod: Modifier) {
    var scene by remember { mutableStateOf("日常迎客") }
    var count by remember { mutableIntStateOf(4) }
    Column(mod.fillMaxWidth().verticalScroll(rememberScrollState())) {
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("tuptup ", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text("端侧助手", color = Accent, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(Modifier.weight(1f))
            StatusDot(ui)
        }
        CardBox {
            Text("生成今日话术", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Hint("Jev 端侧决策 → 文本 API 生成 → 本机播讲")
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(scene, { scene = it }, label = { Text("场景") },
                modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(8.dp))
            Text("话术条数：$count", color = Muted, fontSize = 13.sp)
            Slider(count.toFloat(), { count = it.toInt() }, valueRange = 3f..6f, steps = 2)
            Button(onClick = { vm.generate(scene, count) }, enabled = !ui.generating,
                modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                if (ui.generating) CircularProgressIndicator(Modifier.size(18.dp), color = Color.Black)
                else Text("生成话术", color = Color(0xFF04231A), fontWeight = FontWeight.Bold)
            }
        }
        ui.context?.let { c ->
            CardBox {
                Text("实时上下文", fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Chip("时间", c.time); Chip("天气", c.weather); Chip("热点", c.hotspots)
            }
        }
        ui.decision?.let { d ->
            CardBox {
                Text("🧠 Jev 决策", fontWeight = FontWeight.Bold)
                val s = vm.jevEngine().strategyById(d.selectedId)
                Hint("${s.name}（置信度 ${(d.confidence * 100).toInt()}%，${d.mode} ${d.latencyMs}ms）")
            }
        }
        if (ui.lines.isNotEmpty()) {
            CardBox {
                Text("话术列表", fontWeight = FontWeight.Bold)
                ui.lines.forEachIndexed { i, line ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text("${i + 1}", color = Accent, fontWeight = FontWeight.Bold, modifier = Modifier.width(24.dp))
                        Text(line, Modifier.weight(1f), fontSize = 14.sp,
                            color = if (ui.playingIndex == i) Accent else Color.Unspecified)
                        IconButton(onClick = { vm.speak(i) }) {
                            Icon(Icons.Default.PlayArrow, "播放", tint = Accent)
                        }
                    }
                }
                Button(onClick = { ui.lines.indices.forEach { vm.speak(it) } },
                    modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.outlinedButtonColors()) {
                    Text("连续播讲")
                }
                TextButton(onClick = { vm.stopSpeak() }, modifier = Modifier.fillMaxWidth()) { Text("停止") }
            }
        }
        if (ui.note.isNotBlank()) CardBox { Hint(ui.note) }
        Spacer(Modifier.height(20.dp))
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
        Surface(color = if (ui.jevReady) Accent else Color(0xFFFFB454), shape = RoundedCornerShape(4.dp),
            modifier = Modifier.size(8.dp)) {}
        Spacer(Modifier.width(6.dp))
        Text(ui.status, color = Muted, fontSize = 11.sp)
    }
}

@Composable
fun ShopPage(s: Settings, mod: Modifier) {
    var name by remember { mutableStateOf(s.shopName) }
    var loc by remember { mutableStateOf(s.shopLocation) }
    var feat by remember { mutableStateOf(s.shopFeatures) }
    var city by remember { mutableStateOf(s.city) }
    val ctx = LocalContext.current
    Column(mod.fillMaxWidth().verticalScroll(rememberScrollState())) {
        Spacer(Modifier.height(20.dp))
        CardBox {
            Text("店铺设置", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Hint("保存在本机，作为话术背景")
            listOf("店铺名称" to name, "店铺地点" to loc, "特色亮点" to feat, "天气城市" to city).forEach { (l, v) ->
                Spacer(Modifier.height(8.dp))
                Text(l, color = Muted, fontSize = 12.sp)
                OutlinedTextField(v, { nv ->
                    when (l) { "店铺名称" -> { name = nv; s.shopName = nv }
                        "店铺地点" -> { loc = nv; s.shopLocation = nv }
                        "特色亮点" -> { feat = nv; s.shopFeatures = nv }
                        "天气城市" -> { city = nv; s.city = nv } }
                }, modifier = Modifier.fillMaxWidth(), singleLine = l != "特色亮点")
            }
            Button(onClick = { android.widget.Toast.makeText(ctx, "已保存到本机", android.widget.Toast.LENGTH_SHORT).show() },
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                Text("保存店铺信息", color = Color(0xFF04231A), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ProductPage(vm: MainViewModel, list: List<Product>, mod: Modifier) {
    var name by remember { mutableStateOf("") }
    var points by remember { mutableStateOf("") }
    val ctx = LocalContext.current
    Column(mod.fillMaxWidth().verticalScroll(rememberScrollState())) {
        Spacer(Modifier.height(20.dp))
        CardBox {
            Text("新增产品", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(name, { name = it }, label = { Text("产品名称") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(points, { points = it }, label = { Text("介绍要点（每行一条）") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            Button(onClick = {
                if (name.isNotBlank()) { vm.addProduct(name, points); name = ""; points = "" }
                else android.widget.Toast.makeText(ctx, "请填产品名称", android.widget.Toast.LENGTH_SHORT).show()
            }, modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                Text("添加产品", color = Color(0xFF04231A), fontWeight = FontWeight.Bold)
            }
        }
        CardBox {
            Text("产品列表（共 ${list.size} 个）", fontWeight = FontWeight.Bold)
            if (list.isEmpty()) Hint("还没有产品，先添加一个吧")
            list.forEach { p ->
                Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(p.name, fontWeight = FontWeight.Bold)
                        Text(p.points.replace("\n", " · "), color = Muted, fontSize = 12.sp)
                    }
                    IconButton(onClick = { vm.deleteProduct(p.id) }) {
                        Icon(Icons.Default.Delete, "删除", tint = Color(0xFFFF5D5D))
                    }
                }
            }
        }
    }
}

@Composable
fun VoicePage(vm: MainViewModel, s: Settings, mod: Modifier) {
    val ctx = LocalContext.current
    val voices by vm.tts.voicesState.collectAsState()
    val engine by vm.tts.engineState.collectAsState()
    var selected by remember { mutableStateOf(s.selectedVoiceId) }
    Column(mod.fillMaxWidth().verticalScroll(rememberScrollState())) {
        Spacer(Modifier.height(20.dp))
        CardBox {
            Text("播讲引擎", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Hint(engine)
            if (engine.contains("在线")) Hint("离线引擎不可用时自动走网络合成，无需安装语音包")
        }
        CardBox {
            Text("选择音色", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Hint("系统中文音色，离线可用（在线兜底时音色由云端决定）")
            voices.take(10).forEach { v ->
                Row(Modifier.fillMaxWidth().clickable {
                    selected = v.name; s.selectedVoiceId = v.name
                    android.widget.Toast.makeText(ctx, "已选择：${v.name}", android.widget.Toast.LENGTH_SHORT).show()
                }.padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.RecordVoiceOver, null, tint = if (selected == v.name) Accent else Muted)
                    Spacer(Modifier.width(10.dp))
                    Text(v.name, fontSize = 14.sp, color = if (selected == v.name) Accent else Color.Unspecified)
                }
            }
            if (voices.isEmpty()) Hint("系统暂无中文语音，请到系统设置安装中文语音包")
        }
        CardBox {
            Text("录制专属音色", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            val hasProfile = s.hasVoiceProfile
            Hint(if (hasProfile) "已生成专属音色（pitch=%.2f，播讲自动套用）".format(s.voicePitch)
                 else "读一段8~10秒清晰文字，端侧提取音高/响度特征复现（非神经网络克隆）")
            var recording by remember { mutableStateOf(false) }
            Spacer(Modifier.height(8.dp))
            Button(onClick = {
                if (recording) return@Button
                recording = true
                Thread {
                    var ok = false; var msg = ""
                    try {
                        val sr = 16000
                        val minBuf = android.media.AudioRecord.getMinBufferSize(
                            sr, android.media.AudioFormat.CHANNEL_IN_MONO, android.media.AudioFormat.ENCODING_PCM_16BIT)
                        val rec = android.media.AudioRecord(
                            android.media.MediaRecorder.AudioSource.MIC, sr,
                            android.media.AudioFormat.CHANNEL_IN_MONO,
                            android.media.AudioFormat.ENCODING_PCM_16BIT, maxOf(minBuf, 8192))
                        val buf = ShortArray(sr * 10)
                        val chunk = ShortArray(1600)
                        rec.startRecording()
                        var total = 0
                        val t0 = System.currentTimeMillis()
                        while (total < buf.size && System.currentTimeMillis() - t0 < 10_000) {
                            val n = rec.read(chunk, 0, chunk.size)
                            if (n > 0) { System.arraycopy(chunk, 0, buf, total, n); total += n }
                        }
                        rec.stop(); rec.release()
                        if (total > sr) {   // 至少 1 秒有效音频
                            val (pitch, vol) = com.tuptup.speech.tts.TtsEngine.analyze(buf.copyOf(total), sr)
                            s.voicePitch = pitch; s.voiceVolume = vol; s.hasVoiceProfile = true
                            ok = true
                            msg = "专属音色已生成（pitch %.2f）".format(pitch)
                        } else { msg = "录音太短，请再试一次" }
                    } catch (e: Exception) { msg = "录音失败：${e.message ?: ""}".take(60) }
                    android.os.Handler(android.os.Looper.getMainLooper()).post {
                        android.widget.Toast.makeText(ctx, msg, android.widget.Toast.LENGTH_LONG).show()
                        recording = false
                    }
                }.start()
            }, modifier = Modifier.fillMaxWidth(), enabled = !recording,
                colors = ButtonDefaults.outlinedButtonColors()) {
                Text(if (recording) "录音中…（读8~10秒）" else if (hasProfile) "重新录制" else "开始录音（需麦克风权限）")
            }
        }
    }
}

@Composable
fun SettingsPage(vm: MainViewModel, s: Settings, ui: UiState, products: List<Product>, mod: Modifier) {
    var base by remember { mutableStateOf(s.apiBase) }
    var key by remember { mutableStateOf("") }
    var model by remember { mutableStateOf(s.apiModel) }
    var speed by remember { mutableFloatStateOf(s.ttsSpeed) }
    var jevOn by remember { mutableStateOf(s.jevEnabled) }
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var sub by remember { mutableStateOf("") }
    if (sub.isNotBlank()) {
        Box(mod.fillMaxSize()) {
            when (sub) {
                "店铺" -> ShopPage(s, Modifier)
                "产品" -> ProductPage(vm, products, Modifier)
                "音色" -> VoicePage(vm, s, Modifier)
            }
            Button(onClick = { sub = "" }, modifier = Modifier.align(Alignment.TopEnd).padding(8.dp)) {
                Text("返回", fontSize = 12.sp)
            }
        }
        return
    }
    Column(mod.fillMaxWidth().verticalScroll(rememberScrollState())) {
        Spacer(Modifier.height(20.dp))
        CardBox {
            Text("功能", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("店铺", "产品", "音色").forEach { n ->
                    OutlinedButton(onClick = { sub = n }, modifier = Modifier.weight(1f)) { Text(n, fontSize = 12.sp) }
                }
            }
        }
        CardBox {
            Text("引擎状态", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Hint("WebGPU/NNAPI：${ui.jevProvider} ｜ Jev：${if (ui.jevReady) "端侧模型就绪" else "规则降级"} ｜ API：${if (s.apiConfigured) s.apiModel else "未配置→模板"}")
        }
        CardBox {
            Text("Jev 端侧决策", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(jevOn, { jevOn = it; s.jevEnabled = it })
                Text("启用（关闭则用规则决策）", fontSize = 13.sp)
            }
            val dl by vm.dlProgress.collectAsState()
            val downloaded = vm.jevEngine().isModelDownloaded
            Hint(if (downloaded) "模型已下载（verdict.onnx 606MB，NNAPI/XNNPACK 加速）"
                 else "端侧模型未下载（606MB，Verdict-151M，建议 WiFi）")
            if (!downloaded) {
                if (dl in 0..100) {
                    LinearProgressIndicator(progress = dl / 100f, modifier = Modifier.fillMaxWidth())
                    Text("$dl%", fontSize = 12.sp, color = Accent)
                } else {
                    Button(onClick = { vm.downloadModel() }) { Text(if (dl == 101) "重试下载" else "下载端侧模型") }
                }
            }
        }
        CardBox {
            Text("文本话术 API（OpenAI 兼容）", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Hint("话术文本由你自己的接口生成；密钥只存本机")
            OutlinedTextField(base, { base = it; s.apiBase = it }, label = { Text("base_url") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(key, { key = it }, label = { Text(if (s.apiKey.isNotBlank()) "API Key（留空不改）" else "API Key") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(model, { model = it; s.apiModel = it }, label = { Text("模型名") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(8.dp))
            Row {
                Button(onClick = {
                    if (key.isNotBlank()) s.apiKey = key
                    android.widget.Toast.makeText(ctx, "API 设置已保存", android.widget.Toast.LENGTH_SHORT).show()
                }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                    Text("保存", color = Color(0xFF04231A))
                }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = { scope.launch {
                    android.widget.Toast.makeText(ctx, vm.testApi(), android.widget.Toast.LENGTH_SHORT).show()
                } }, modifier = Modifier.weight(1f)) { Text("测试连接") }
            }
        }
        CardBox {
            Text("播讲语速", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Slider(speed, { speed = it; s.ttsSpeed = it; vm.tts.speed = it }, valueRange = 0.5f..2f)
            Text("${speed.format(1)}x", color = Muted, fontSize = 12.sp)
        }
        Spacer(Modifier.height(20.dp))
    }
}

private fun Float.format(d: Int) = String.format("%.${d}f", this)
