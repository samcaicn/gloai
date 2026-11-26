package com.tuptup.speech.ui

import android.Manifest
import android.os.Handler
import android.os.Looper
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuptup.speech.data.Product
import com.tuptup.speech.data.Settings
import com.tuptup.speech.tts.VoiceCloneEngine
import com.tuptup.speech.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

@Composable
fun MainScreen(vm: MainViewModel) {
    val ctx = LocalContext.current
    val settings = remember { Settings(ctx) }
    val ui by vm.ui.collectAsState()
    val products by vm.products.collectAsState()
    var tab by remember { mutableIntStateOf(0) }

    val micPerm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}

    LaunchedEffect(Unit) {
        vm.tts.init { }
        micPerm.launch(Manifest.permission.RECORD_AUDIO)
    }

    Scaffold(
        containerColor = Bg,
        bottomBar = {
            NavigationBar(containerColor = Card, tonalElevation = 2.dp,
                modifier = Modifier.borderTop(Line)) {
                val items = listOf(
                    "首页" to Icons.Default.Home, "直播" to Icons.Default.PlayArrow,
                    "评论" to Icons.Default.Comment, "数据" to Icons.Default.BarChart,
                    "设置" to Icons.Default.Settings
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
        when (tab) {
            0 -> HomePage(vm, Modifier.padding(pad)) { i -> tab = i }
            1 -> ScriptPage(vm, ui, Modifier.padding(pad))
            2 -> CommentPage(vm, Modifier.padding(pad))
            3 -> DataPage(Modifier.padding(pad), ui, settings, products) { i -> tab = i }
            4 -> SettingsPage(vm, settings, ui, products, Modifier.padding(pad))
        }
    }
}

private fun Modifier.borderTop(color: Color) = this.border(1.dp, color)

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
    var scene by remember { mutableStateOf("日常迎客") }
    var count by remember { mutableIntStateOf(4) }
    Column(mod.fillMaxWidth().verticalScroll(rememberScrollState()).background(Bg)) {
        Spacer(Modifier.height(18.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("话术生成", color = TextMain, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("端侧决策 + 文本 API + 本机播讲", color = Muted, fontSize = 11.sp)
            }
            StatusDot(ui)
        }
        Spacer(Modifier.height(14.dp))
        CardBox {
            Text("生成今日话术", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Hint("Jev 端侧决策 → 文本 API 生成 → 本机播讲")
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(scene, { scene = it }, label = { Text("场景") },
                modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(8.dp))
            Text("话术条数：$count", color = Muted, fontSize = 13.sp)
            Slider(count.toFloat(), { count = it.toInt() }, valueRange = 3f..6f, steps = 2)
            Button(onClick = { vm.generate(scene, count) }, enabled = !ui.generating,
                modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                if (ui.generating) CircularProgressIndicator(Modifier.size(18.dp), color = Color.White)
                else Text("生成话术", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
        ui.context?.let { c ->
            CardBox {
                Text("实时上下文", fontWeight = FontWeight.Bold, color = TextMain)
                Spacer(Modifier.height(6.dp))
                Chip("时间", c.time); Chip("天气", c.weather); Chip("热点", c.hotspots)
            }
        }
        ui.decision?.let { d ->
            CardBox {
                Text("Jev 决策", fontWeight = FontWeight.Bold, color = TextMain)
                val s = vm.jevEngine().strategyById(d.selectedId)
                Hint("${s.name}（置信度 ${(d.confidence * 100).toInt()}%，${d.mode} ${d.latencyMs}ms）")
            }
        }
        if (ui.lines.isNotEmpty()) {
            CardBox {
                Text("话术列表", fontWeight = FontWeight.Bold, color = TextMain)
                ui.lines.forEachIndexed { i, line ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("${i + 1}", color = Accent, fontWeight = FontWeight.Bold, modifier = Modifier.width(24.dp))
                        Text(line, Modifier.weight(1f), fontSize = 14.sp,
                            color = if (ui.playingIndex == i) Accent else TextMain)
                        IconButton(onClick = { vm.speak(i) }) {
                            Icon(Icons.Default.PlayArrow, "播放", tint = Accent)
                        }
                    }
                }
                Button(onClick = { ui.lines.indices.forEach { vm.speak(it) } },
                    modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                    Text("连续播讲", color = Color.White)
                }
                TextButton(onClick = { vm.stopSpeak() }, modifier = Modifier.fillMaxWidth()) { Text("停止") }
            }
        }
        if (ui.note.isNotBlank()) CardBox { Hint(ui.note) }
        Spacer(Modifier.height(30.dp))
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
        Surface(color = if (ui.jevReady) Success else Color(0xFFD69A3C), shape = RoundedCornerShape(4.dp),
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
    Column(mod.fillMaxWidth().verticalScroll(rememberScrollState()).background(Bg)) {
        Spacer(Modifier.height(16.dp))
        CardBox {
            Text("店铺设置", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Hint("保存在本机，作为话术背景")
            listOf("店铺名称" to name, "店铺地点" to loc, "特色亮点" to feat, "天气城市" to city).forEach { (l, v) ->
                Spacer(Modifier.height(8.dp))
                Text(l, color = Muted, fontSize = 12.sp)
                OutlinedTextField(v, { nv ->
                    when (l) {
                        "店铺名称" -> { name = nv; s.shopName = nv }
                        "店铺地点" -> { loc = nv; s.shopLocation = nv }
                        "特色亮点" -> { feat = nv; s.shopFeatures = nv }
                        "天气城市" -> { city = nv; s.city = nv }
                    }
                }, modifier = Modifier.fillMaxWidth(), singleLine = l != "特色亮点")
            }
            Button(onClick = { android.widget.Toast.makeText(ctx, "已保存到本机", android.widget.Toast.LENGTH_SHORT).show() },
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                Text("保存店铺信息", color = Color.White, fontWeight = FontWeight.Bold)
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
    val voices by vm.tts.voicesState.collectAsState()
    val engine by vm.tts.engineState.collectAsState()
    val clone by vm.tts.cloneState.collectAsState()
    var selected by remember { mutableStateOf(s.selectedVoiceId) }
    var key by remember { mutableStateOf(s.fishApiKey) }
    var model by remember { mutableStateOf(s.fishModel) }
    var transcript by remember { mutableStateOf(s.cloneTranscript) }
    var recording by remember { mutableStateOf(false) }
    var secs by remember { mutableIntStateOf(0) }
    val sample = vm.tts.clone.sampleFile()
    val main = Handler(Looper.getMainLooper())

    fun toast(msg: String) = android.widget.Toast.makeText(ctx, msg, android.widget.Toast.LENGTH_LONG).show()

    Column(mod.fillMaxWidth().verticalScroll(rememberScrollState()).background(Bg)) {
        Spacer(Modifier.height(16.dp))
        CardBox {
            Text("播讲音色切换", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Hint(when (s.voiceMode) {
                "local" -> "当前：本机克隆（端侧 ZipVoice，无需联网/Key）"
                "clone" -> "当前：云复刻（Fish Audio，需 Key + 代理）"
                else -> "当前：默认音色（系统/在线）"
            })
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = s.voiceMode == "default", onClick = {
                    s.voiceMode = "default"
                    toast("已切换默认音色")
                }, label = { Text("默认", fontSize = 12.sp) })
                FilterChip(selected = s.voiceMode == "local", onClick = {
                    s.voiceMode = "local"
                    toast("已切换本机克隆（需先下载模型并录参考音）")
                }, label = { Text("本机克隆", fontSize = 12.sp) })
                FilterChip(selected = s.voiceMode == "clone", enabled = s.cloneReady, onClick = {
                    s.voiceMode = "clone"
                    vm.tts.setCloneState("复刻音色播讲中（已选用）")
                    toast("已切换云复刻音色")
                }, label = { Text("云复刻", fontSize = 12.sp) })
            }
            Hint("推荐本机克隆：完全离线，不消耗额度；云复刻需 Key 且国内要代理")
        }

        LocalVoiceCard(vm, s)

        CardBox {
            Text("声音复刻（Fish Audio）", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Hint("录 10~15 秒干净人声 → 生成专属音色 → 话术和评论都用你的声音播讲")
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(key, { key = it; s.fishApiKey = it },
                label = { Text("Fish Audio API Key") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(model, { model = it; s.fishModel = it },
                label = { Text("模型（s2.1-pro-free 免费测试 / s2.1-pro 生产）") },
                modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(transcript, { transcript = it; s.cloneTranscript = it },
                label = { Text("录音文案（照着读，提升相似度）") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
            Spacer(Modifier.height(10.dp))
            Text("状态：$clone", color = if (s.cloneReady) Success else Muted, fontSize = 11.sp)
            Text("Voice ID：${s.fishVoiceId.take(18)}", color = Muted, fontSize = 11.sp)
        }

        CardBox {
            Text("录制样本", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Hint(if (sample.exists()) "样本已保存：${sample.length() / 1024} KB" else "安静环境下读上面的文案，10~15 秒")
            Spacer(Modifier.height(8.dp))
            Button(onClick = {
                if (recording) return@Button
                recording = true; secs = 0
                Thread {
                    try {
                        val sr = 16000
                        val minBuf = android.media.AudioRecord.getMinBufferSize(
                            sr, android.media.AudioFormat.CHANNEL_IN_MONO,
                            android.media.AudioFormat.ENCODING_PCM_16BIT)
                        val rec = android.media.AudioRecord(
                            android.media.MediaRecorder.AudioSource.MIC, sr,
                            android.media.AudioFormat.CHANNEL_IN_MONO,
                            android.media.AudioFormat.ENCODING_PCM_16BIT, maxOf(minBuf, 8192))
                        val max = sr * 15
                        val buf = ShortArray(max)
                        val chunk = ShortArray(1600)
                        rec.startRecording()
                        var total = 0
                        while (total < max) {
                            val n = rec.read(chunk, 0, chunk.size)
                            if (n > 0) {
                                System.arraycopy(chunk, 0, buf, total, minOf(n, max - total))
                                total += n
                                if (total % (sr * 2) < chunk.size) {
                                    val v = total / sr
                                    main.post { secs = v }
                                }
                            }
                        }
                        rec.stop(); rec.release()
                        if (total > sr * 3) {
                            VoiceCloneEngine.writeWav(buf.copyOf(total), sr, sample)
                            s.cloneSamplePath = sample.absolutePath
                            s.hasVoiceProfile = true
                            main.post { toast("样本已录制 ${total / sr} 秒") }
                        } else main.post { toast("录音太短，请重录") }
                    } catch (e: Exception) {
                        main.post { toast("录音失败：${e.message ?: ""}".take(60)) }
                    } finally {
                        main.post { recording = false }
                    }
                }.start()
            }, modifier = Modifier.fillMaxWidth(), enabled = !recording,
                colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                Text(if (recording) "录音中 ${secs}s…" else "开始录音（10~15 秒）", color = Color.White)
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    if (s.fishApiKey.isBlank()) { toast("请先填 Fish Audio API Key"); return@Button }
                    if (!sample.exists()) { toast("请先录样本"); return@Button }
                    vm.tts.setCloneState("上传复刻中…")
                    vm.tts.clone.clone(s.fishApiKey, sample, transcript, "Tuptup-${System.currentTimeMillis()}",
                        onOk = { id, state ->
                            s.fishVoiceId = id
                            vm.tts.setCloneState("专属音色已就绪（$state）")
                            toast("复刻完成，Voice ID：$id")
                        },
                        onErr = { msg ->
                            vm.tts.setCloneState("复刻失败：$msg")
                            toast("复刻失败：$msg")
                        })
                }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                    Text("生成专属音色", color = Color.White, fontSize = 12.sp)
                }
                OutlinedButton(onClick = {
                    if (s.fishApiKey.isBlank() || !sample.exists()) { toast("需要 API Key 和样本"); return@OutlinedButton }
                    vm.tts.setCloneState("即时复刻试听中…")
                    vm.tts.clone.synthesizeInstant(s.fishApiKey, s.fishModel, sample, transcript,
                        "大家好，这是用我声音复刻后的试听效果。", 1f,
                        onOk = { f -> playPreview(vm, f, ctx) },
                        onErr = { msg -> toast("试听失败：$msg") })
                }, modifier = Modifier.weight(1f)) { Text("即时试听", fontSize = 12.sp) }
            }
        }

        CardBox {
            Text("系统音色（无 API Key 时使用）", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextMain)
            Hint(engine)
            voices.take(10).forEach { v ->
                Row(Modifier.fillMaxWidth().clickable {
                    selected = v.name; s.selectedVoiceId = v.name
                    toast("已选择：${v.name}")
                }.padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.RecordVoiceOver, null, tint = if (selected == v.name) Accent else Muted)
                    Spacer(Modifier.width(10.dp))
                    Text(v.name, fontSize = 14.sp, color = if (selected == v.name) Accent else TextMain)
                }
            }
            if (voices.isEmpty()) Hint("系统暂无中文音色，将使用在线合成兜底")
            OutlinedButton(onClick = { vm.speakText("大家好，这是当前播讲音色的试听。") }, modifier = Modifier.fillMaxWidth()) {
                Text("试听当前播讲")
            }
        }
        Spacer(Modifier.height(30.dp))
    }
}

@Composable
private fun LocalVoiceCard(vm: MainViewModel, s: Settings) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val local = vm.tts.local
    var modelReady by remember { mutableStateOf(local.isDownloaded) }
    var refReady by remember { mutableStateOf(local.hasReference()) }
    var downloading by remember { mutableStateOf(false) }
    var progress by remember { mutableIntStateOf(0) }
    var recording by remember { mutableStateOf(false) }
    var refText by remember { mutableStateOf(s.localRefText) }
    var busy by remember { mutableStateOf(false) }
    val main = Handler(Looper.getMainLooper())
    fun toast(m: String) = android.widget.Toast.makeText(ctx, m, android.widget.Toast.LENGTH_LONG).show()

    CardBox {
        Text("本机克隆（离线 ZipVoice）", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
        Hint("3 秒录音即可克隆你的声音，全程离线，无需 Key/联网。模型约 130MB，仅首次下载。")
        Spacer(Modifier.height(10.dp))
        Text("模型：${if (modelReady) "已就绪" else "未下载"} ｜ 参考音：${if (refReady) "已录制" else "未录制"}",
            color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = {
                if (downloading) return@OutlinedButton
                downloading = true; progress = 0
                scope.launch {
                    val ok = local.downloadAll { done, total, _ -> progress = done * 100 / total }
                    withContext(Dispatchers.Main) {
                        downloading = false
                        modelReady = ok
                        toast(if (ok) "模型下载完成，可录参考音" else "模型下载失败，请检查网络")
                    }
                }
            }, modifier = Modifier.weight(1f), enabled = !downloading) {
                Text(if (downloading) "下载中 $progress%" else (if (modelReady) "重新下载模型" else "下载模型"), fontSize = 12.sp)
            }
            Button(onClick = {
                if (!modelReady) { toast("请先下载模型"); return@Button }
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
                            VoiceCloneEngine.writeWav(buf.copyOf(total), sr, local.referenceFile())
                            refReady = true
                            main.post { toast("参考音已录制 ${total / sr} 秒，请填对应原文") }
                        } else main.post { toast("录音太短，请重录") }
                    } catch (e: Exception) {
                        main.post { toast("录音失败：${e.message ?: ""}".take(60)) }
                    } finally { main.post { recording = false } }
                }.start()
            }, modifier = Modifier.weight(1f), enabled = !recording,
                colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                Text(if (recording) "录音中…" else "录 3 秒参考音", color = Color.White, fontSize = 12.sp)
            }
        }
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(refText, { refText = it; s.localRefText = it },
            label = { Text("参考音原文（照读内容，用于对齐音色）") },
            modifier = Modifier.fillMaxWidth(), minLines = 2)
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = {
            if (!modelReady || !refReady) { toast("请先下载模型并录参考音"); return@OutlinedButton }
            if (refText.isBlank()) { toast("请填参考音原文"); return@OutlinedButton }
            if (busy) return@OutlinedButton
            busy = true
            scope.launch {
                val f = File(ctx.cacheDir, "zipvoice_preview.wav")
                val err = local.synthesize("大家好，这是本机复刻后的试听效果。", refText, f)
                withContext(Dispatchers.Main) {
                    busy = false
                    if (err == null) playPreview(vm, f, ctx) else toast("合成失败：$err")
                }
            }
        }, modifier = Modifier.fillMaxWidth(), enabled = !busy) {
            Text(if (busy) "本地合成中…" else "试听本机音色")
        }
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
        Box(mod.fillMaxSize().background(Bg)) {
            when (sub) {
                "店铺" -> ShopPage(s, Modifier)
                "产品" -> ProductPage(vm, products, Modifier)
                "音色" -> VoicePage(vm, s, Modifier)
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
        Text("设置", color = TextMain, fontSize = 24.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 20.dp))
        Spacer(Modifier.height(14.dp))
        CardBox {
            Text("功能", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("店铺", "产品", "音色").forEach { n ->
                    OutlinedButton(onClick = { sub = n }, modifier = Modifier.weight(1f)) { Text(n, fontSize = 12.sp) }
                }
            }
        }
        CardBox {
            Text("引擎状态", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Hint("决策：${if (ui.jevReady) "端侧就绪(${ui.jevProvider})" else "规则降级"} ｜ 文本 API：${if (s.apiConfigured) s.apiModel else "未配置→模板"} ｜ 声音复刻：${if (s.cloneReady) "已启用" else "未配置"}")
        }
        CardBox {
            Text("Jev 端侧决策", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(jevOn, { jevOn = it; s.jevEnabled = it })
                Text("启用（关闭则用规则决策）", fontSize = 13.sp, color = TextMain)
            }
        }
        CardBox {
            Text("文本话术 API（OpenAI 兼容）", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Hint("话术文本由你自己的接口生成；密钥只存本机")
            OutlinedTextField(base, { base = it; s.apiBase = it }, label = { Text("base_url") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(key, { key = it }, label = { Text(if (s.apiKey.isNotBlank()) "API Key（留空不改）" else "API Key") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(model, { model = it; s.apiModel = it }, label = { Text("模型名") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(10.dp))
            Row {
                Button(onClick = {
                    if (key.isNotBlank()) s.apiKey = key
                    android.widget.Toast.makeText(ctx, "API 设置已保存", android.widget.Toast.LENGTH_SHORT).show()
                }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                    Text("保存", color = Color.White)
                }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = { scope.launch {
                    android.widget.Toast.makeText(ctx, vm.testApi(), android.widget.Toast.LENGTH_SHORT).show()
                } }, modifier = Modifier.weight(1f)) { Text("测试连接") }
            }
        }
        CardBox {
            Text("播讲语速", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextMain)
            Slider(speed, { speed = it; s.ttsSpeed = it; vm.tts.speed = it }, valueRange = 0.5f..2f)
            Text("${String.format("%.1f", speed)}x", color = Muted, fontSize = 12.sp)
        }
        Spacer(Modifier.height(30.dp))
    }
}
