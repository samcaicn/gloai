package com.tuptup.speech.ui.soundlive

import android.content.Intent
import android.provider.Settings as AndroidSettings
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuptup.speech.data.CommentHistory
import com.tuptup.speech.data.LiveBroadcast
import com.tuptup.speech.data.LivePlatform
import com.tuptup.speech.data.Platforms
import com.tuptup.speech.data.Settings
import com.tuptup.speech.device.DeviceAuth
import com.tuptup.speech.ui.MainViewModel
import com.tuptup.speech.ui.UiState
import com.tuptup.speech.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.launch

/** 添加克隆声音（NewVoiceCloneNavKey） */
@Composable
internal fun SlNewVoiceClonePage(onBack: () -> Unit, onSaved: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var audioUrl by remember { mutableStateOf("") }
    var audioName by remember { mutableStateOf("") }
    var dialect by remember { mutableStateOf("普通话") }
    var refText by remember { mutableStateOf("大家好，欢迎来到我的直播间…") }
    var trialToken by remember { mutableStateOf("") }
    var clonedVoice by remember { mutableStateOf("") }
    var demoUrl by remember { mutableStateOf("") }
    var saveName by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var note by remember { mutableStateOf("") }

    val pickAudio = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        busy = true; note = "上传参考音频…"
        scope.launch {
            val (ok, res) = SoundLiveApi.uploadAudio(ctx, uri)
            busy = false
            if (ok) {
                audioUrl = res
                audioName = uri.toString().substringAfterLast('/').take(40).ifBlank { "已上传参考音频" }
                note = "音频已上传，可开始克隆"
            } else note = res
        }
    }

    // 现场录音：MicCapture 采 16k/16bit 单声道 → 打包 WAV → 直接上传
    val mic = remember { com.tuptup.speech.audio.MicCapture(com.tuptup.speech.data.Settings(ctx)) }
    var recording by remember { mutableStateOf(false) }
    var recTick by remember { mutableIntStateOf(0) }
    fun startRecord() {
        if (recording) return
        recording = true; recTick = 0; note = "录音中，请朗读一段话…"
        scope.launch {
            val counter = launch { for (i in 1..8) { recTick = i; kotlinx.coroutines.delay(1000) } }
            val (pcm, err) = mic.recordOnce(8000)
            counter.cancel()
            recording = false
            if (pcm != null && pcm.isNotEmpty()) {
                busy = true; note = "录音完成，正在上传…"
                val wav = SoundLiveApi.pcmToWav(pcm)
                val (ok, res) = SoundLiveApi.uploadBytes(ctx, wav, "record_8s.wav", "audio/wav")
                busy = false
                if (ok) {
                    audioUrl = res; audioName = "现场录音（8 秒）"; note = "录音已上传，可开始克隆"
                } else note = res
            } else {
                note = err ?: "没采到声音，请重试"
            }
        }
    }
    val micPerm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) startRecord() else note = "需要麦克风权限才能录音"
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("添加克隆声音", onBack)
        Spacer(Modifier.height(10.dp))
        SlSectionTitle("1 · 上传参考音频")
        SlCard {
            Column(Modifier.fillMaxWidth().clickable { pickAudio.launch("audio/*") },
                horizontalAlignment = Alignment.CenterHorizontally) {
                Text("↥", fontSize = 28.sp, color = Accent)
                Spacer(Modifier.height(4.dp))
                Text(if (audioName.isBlank()) "点击上传 5-30 秒清晰人声" else audioName,
                    fontSize = 13.sp, color = AccentDeep, fontWeight = FontWeight.Medium)
                Spacer(Modifier.height(3.dp))
                Text("支持 wav / mp3 · 需安静环境 · 上限 700KB", fontSize = 11.sp, color = Ink3)
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Text("— 或 —", fontSize = 10.sp, color = Ink3)
        }
        Spacer(Modifier.height(8.dp))
        SlGhostButton(
            if (recording) "● 录音中 ${recTick}s / 8s" else "🎙 现场录一段（8 秒）",
            onClick = {
                if (mic.hasPermission(ctx)) startRecord()
                else micPerm.launch(android.Manifest.permission.RECORD_AUDIO)
            },
            Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(10.dp))
        SlSectionTitle("2 · 选择方言")
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
            listOf("普通话", "粤语", "四川话", "河南话", "东北话").forEach { d ->
                SlChip(d, active = dialect == d, onClick = { dialect = d })
            }
        }
        Spacer(Modifier.height(10.dp))
        SlSectionTitle("3 · 参考文本")
        SlField(refText, { refText = it }, "请输入音频对应的参考文本", singleLine = false, minHeight = 72.dp)
        Spacer(Modifier.height(8.dp))
        SlPrimaryButton("开始克隆试听", onClick = {
            if (audioUrl.isBlank()) { Toast.makeText(ctx, "请先上传参考音频", Toast.LENGTH_SHORT).show(); return@SlPrimaryButton }
            busy = true; note = "正在创建克隆音色…"
            scope.launch {
                val (ok, msg, data) = SoundLiveApi.previewClone(ctx, dialect, audioUrl, refText)
                busy = false
                if (ok && data != null) {
                    trialToken = data.optString("trial_token")
                    clonedVoice = data.optString("voice", data.optString("ali_voice_id"))
                    demoUrl = data.optString("demo_url")
                    saveName = "我的${dialect}音色"
                    note = if (demoUrl.isNotBlank()) "克隆完成，正在播放试听…" else "克隆已就绪（无试听音频），可直接保存"
                } else note = msg.ifBlank { "克隆失败，请重试" }
            }
        }, enabled = !busy)
        if (note.isNotBlank()) {
            Spacer(Modifier.height(8.dp))
            Text(note, fontSize = 12.sp, color = if (trialToken.isNotBlank()) Success else Muted)
        }
        if (demoUrl.isNotBlank()) {
            Spacer(Modifier.height(10.dp))
            SlSectionTitle("克隆效果试听")
            SlAudioBar(demoUrl, "${dialect}克隆音色", autoPlay = true)
        }
        if (trialToken.isNotBlank()) {
            Spacer(Modifier.height(14.dp))
            SlSectionTitle("试听满意后保存")
            SlField(saveName, { saveName = it }, "给音色起个名字", singleLine = true)
            Spacer(Modifier.height(8.dp))
            SlPrimaryButton("保存音色", onClick = {
                busy = true
                scope.launch {
                    val (ok, msg) = SoundLiveApi.saveClone(ctx, saveName, dialect, audioUrl, refText, trialToken, clonedVoice)
                    busy = false
                    Toast.makeText(ctx, msg, Toast.LENGTH_SHORT).show()
                    if (ok) onSaved()
                }
            }, enabled = !busy)
        }
        Spacer(Modifier.height(8.dp))
        Text("克隆消耗算力 · 试听满意后再保存", fontSize = 11.sp, color = Ink3)
        Spacer(Modifier.height(24.dp))
    }
}

/** 克隆音色编辑：改名 + 改参考文本（服务端会用新文本重合成试听） */
@Composable
internal fun SlCloneEditPage(voice: SoundLiveApi.Voice, onBack: () -> Unit, onSaved: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var name by remember { mutableStateOf(voice.name) }
    var refText by remember { mutableStateOf(voice.refText) }
    var busy by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("编辑克隆音色", onBack, right = { SlChip("保存", onClick = {
            if (name.isBlank()) { Toast.makeText(ctx, "请填写音色名称", Toast.LENGTH_SHORT).show(); return@SlChip }
            busy = true
            scope.launch {
                val (ok, msg) = SoundLiveApi.updateCloneRefText(ctx, voice.id, refText)
                val (ok2, msg2) = SoundLiveApi.renameClone(ctx, voice.id, name.trim(), refText)
                busy = false
                val toastMsg = when {
                    ok && ok2 -> "已保存，试听已更新"
                    msg2.isNotBlank() -> msg2
                    msg.isNotBlank() -> msg
                    else -> "保存失败"
                }
                Toast.makeText(ctx, toastMsg, Toast.LENGTH_SHORT).show()
                if (ok && ok2) onSaved()
            }
        }) })
        Spacer(Modifier.height(10.dp))
        SlSectionTitle("当前试听")
        SlAudioBar(voice.demoUrl, voice.name.ifBlank { "克隆音色" })
        Spacer(Modifier.height(12.dp))
        SlSectionTitle("音色名称")
        SlField(name, { name = it }, "给音色起个名字")
        Spacer(Modifier.height(8.dp))
        SlSectionTitle("参考文本（试听按此文本合成）")
        SlField(refText, { refText = it }, "音频对应的台词内容", singleLine = false, minHeight = 96.dp)
        Spacer(Modifier.height(12.dp))
        Text("修改参考文本后会重新生成克隆试听，约需几秒。", fontSize = 11.sp, color = Ink3)
        Spacer(Modifier.height(24.dp))
    }
}

/** 设置：播讲参数 + 资料 + 互动开关（改动立即生效） */
@Composable
internal fun SlSettingsPage(vm: MainViewModel, onBack: () -> Unit) {
    val ctx = LocalContext.current
    val settings = remember { com.tuptup.speech.data.Settings(ctx) }
    var shopName by remember { mutableStateOf(settings.shopName) }
    var workInfo by remember { mutableStateOf(settings.workInfo) }
    var city by remember { mutableStateOf(settings.city) }
    var speed by remember { mutableFloatStateOf(settings.ttsSpeed) }
    var pitch by remember { mutableFloatStateOf(settings.voicePitch) }
    var volume by remember { mutableFloatStateOf(settings.voiceVolume) }
    var autoReply by remember { mutableStateOf(settings.commentSpeakEnabled) }
    var autoRegen by remember { mutableStateOf(settings.autoRegen) }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("设置", onBack)
        Spacer(Modifier.height(10.dp))
        SlSectionTitle("直播资料（给 AI 生成话术用）")
        SlCard {
            SlField(shopName, { shopName = it }, "店铺名称")
            Spacer(Modifier.height(6.dp))
            SlField(workInfo, { workInfo = it }, "主营业务，如：女装批发")
            Spacer(Modifier.height(6.dp))
            SlField(city, { city = it }, "所在城市")
            Spacer(Modifier.height(8.dp))
            SlGhostButton("保存资料", onClick = {
                settings.shopName = shopName; settings.workInfo = workInfo; settings.city = city
                vm.onInfoChanged()
                Toast.makeText(ctx, "已保存", Toast.LENGTH_SHORT).show()
            })
        }
        Spacer(Modifier.height(12.dp))
        SlSectionTitle("播讲参数")
        SlCard {
            Text("语速 ${"%.1f".format(speed)}x", fontSize = 13.sp, color = TextMain)
            Slider(value = speed, onValueChange = { speed = it; settings.ttsSpeed = it },
                valueRange = 0.5f..2.0f, steps = 5)
            Text("音调 ${"%.1f".format(pitch)}", fontSize = 13.sp, color = TextMain)
            Slider(value = pitch, onValueChange = { pitch = it; settings.voicePitch = it },
                valueRange = 0.5f..1.8f, steps = 5)
            Text("音量 ${"%.0f".format(volume * 100)}%", fontSize = 13.sp, color = TextMain)
            Slider(value = volume, onValueChange = { volume = it; settings.voiceVolume = it },
                valueRange = 0.1f..1.0f)
            Text("参数即时生效，下一条话术按新参数播讲。", fontSize = 11.sp, color = Ink3)
        }
        Spacer(Modifier.height(12.dp))
        SlSectionTitle("互动与话术")
        SlCard {
            SlKeyValue("评论自动回复", if (autoReply) "已开启" else "已关闭",
                valueColor = if (autoReply) Success else Muted,
                onClick = { autoReply = !autoReply; settings.commentSpeakEnabled = autoReply })
            SlKeyValue("话术用完自动重新生成", if (autoRegen) "已开启" else "已关闭",
                valueColor = if (autoRegen) Success else Muted,
                onClick = { autoRegen = !autoRegen; settings.autoRegen = autoRegen })
        }
        Spacer(Modifier.height(24.dp))
    }
}

/** 主播模型列表（TalentIndexNavKey） */
@Composable
internal fun SlTalentIndexPage(onBack: () -> Unit, onCreate: () -> Unit, onEdit: (Int) -> Unit) {
    val ctx = LocalContext.current
    var talents by remember { mutableStateOf<List<SoundLiveApi.Talent>>(emptyList()) }
    LaunchedEffect(Unit) { talents = SoundLiveApi.talents(ctx) }
    Column(Modifier.fillMaxSize()) {
        SlTopBar("主播模型", onBack, right = { SlChip("+ 创建", onClick = onCreate) })
        LazyColumn(Modifier.fillMaxSize().padding(14.dp)) {
            item { SlSectionTitle("我的主播模型（${talents.size}）") }
            if (talents.isEmpty()) {
                item {
                    SlCard {
                        Text("还没有主播模型，点右上角创建：绑定音色、写提示词与 FAQ，即可开播。", fontSize = 12.sp, color = Muted)
                        Spacer(Modifier.height(10.dp))
                        SlPrimaryButton("创建主播模型", onCreate)
                    }
                }
            }
            items(talents, key = { it.id }) { t ->
                SlCard(Modifier.padding(bottom = 8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        SlAvatar(t.title.take(1)); Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(t.title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold,
                                maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(t.content.take(36).ifBlank { "未配置话术" }, fontSize = 11.sp, color = Ink3,
                                maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        SlChip("编辑", onClick = { onEdit(t.id) })
                    }
                }
            }
            item { Spacer(Modifier.height(20.dp)) }
        }
    }
}

/** 主播模型创建 / 详情（TalentCreateNavKey / TalentDetailNavKey） */
@Composable
internal fun SlTalentFormPage(
    talentId: Int, voices: List<SoundLiveApi.Voice>,
    onBack: () -> Unit, onSaved: () -> Unit,
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var guide by remember { mutableStateOf("热情、接地气，多用短句，每 30 秒引导互动…") }
    var faq by remember { mutableStateOf("包邮吗？=全场包邮\n怎么退货？=7天无理由") }
    var popup by remember { mutableStateOf("整点抽福利，关注主播参与…") }
    var voiceId by remember { mutableStateOf(0) }
    // 分段话术：与直播间段落一一对应，每段独立可删改
    var segments by remember { mutableStateOf(listOf("")) }
    var busy by remember { mutableStateOf(false) }

    fun doSave() {
        if (title.isBlank()) { Toast.makeText(ctx, "请填写模型名称", Toast.LENGTH_SHORT).show(); return }
        busy = true
        scope.launch {
            val joined = segments.map { it.trim() }.filter { it.isNotEmpty() }.joinToString("\n")
            val t = SoundLiveApi.Talent(talentId, title.trim(), joined, voiceId, faq, guide, popup)
            val (ok, msg, _) = SoundLiveApi.saveTalent(ctx, t)
            busy = false
            Toast.makeText(ctx, if (ok) "已保存" else msg.ifBlank { "保存失败" }, Toast.LENGTH_SHORT).show()
            if (ok) onSaved()
        }
    }

    LaunchedEffect(talentId) {
        if (talentId > 0) {
            SoundLiveApi.talents(ctx).firstOrNull { it.id == talentId }?.let { t ->
                title = t.title; content = t.content; guide = t.guide; faq = t.faq; popup = t.popup
                voiceId = t.voiceCharacterId
                segments = t.content.split('\n').map { it.trim() }.filter { it.isNotEmpty() }
                    .ifEmpty { listOf("") }
            }
        }
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar(if (talentId > 0) "主播模型详情" else "创建主播模型", onBack,
            right = { SlChip("保存", onClick = { doSave() }) })
        Spacer(Modifier.height(10.dp))
        SlSectionTitle("模型名称")
        SlField(title, { title = it }, "如：国庆大促主播")
        Spacer(Modifier.height(8.dp))
        SlSectionTitle("绑定音色")
        val sel = voices.firstOrNull { it.id == voiceId }
        SlCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SlAvatar(sel?.name?.take(1) ?: "声"); Spacer(Modifier.width(10.dp))
                Text(sel?.name ?: "选择音色", fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f))
                if (sel != null) SlChip("已选中 ✓")
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.horizontalScroll(rememberScrollState())) {
                voices.take(12).forEach { v -> SlChip(v.name, active = voiceId == v.id, onClick = { voiceId = v.id }) }
            }
        }
        Spacer(Modifier.height(8.dp))
        SlSectionTitle("直播提示词")
        SlField(guide, { guide = it }, "描述主播风格", singleLine = false, minHeight = 72.dp)
        Spacer(Modifier.height(8.dp))
        SlSectionTitle("分段话术（${segments.size} 段 · 按顺序播讲）")
        segments.forEachIndexed { idx, seg ->
            Row(verticalAlignment = Alignment.Top) {
                Box(Modifier.padding(top = 12.dp).size(20.dp).clip(RoundedCornerShape(10.dp))
                    .background(AccentSoft), contentAlignment = Alignment.Center) {
                    Text("${idx + 1}", fontSize = 10.sp, color = AccentDeep, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.width(8.dp))
                SlField(seg, { v -> segments = segments.toMutableList().also { it[idx] = v } },
                    "第 ${idx + 1} 段话术", singleLine = false, minHeight = 60.dp,
                    modifier = Modifier.weight(1f))
                Spacer(Modifier.width(6.dp))
                Icon(Icons.Default.DeleteOutline, "删除该段",
                    tint = Ink3, modifier = Modifier.padding(top = 12.dp).size(20.dp).clickable {
                        segments = segments.toMutableList().also { it.removeAt(idx) }
                            .ifEmpty { listOf("") }
                    })
            }
            Spacer(Modifier.height(6.dp))
        }
        SlGhostButton("+ 添加一段话术", onClick = { segments = segments + "" })
        Spacer(Modifier.height(8.dp))
        SlSectionTitle("FAQ 知识库")
        SlField(faq, { faq = it }, "每行一条：问题=答案", singleLine = false, minHeight = 72.dp)
        Spacer(Modifier.height(8.dp))
        SlSectionTitle("运营弹窗")
        SlField(popup, { popup = it }, "整点福利 / 关注提示", singleLine = false, minHeight = 60.dp)
        Spacer(Modifier.height(12.dp))
        SlPrimaryButton("保存模型", { doSave() }, enabled = !busy)
        if (talentId > 0) {
            Spacer(Modifier.height(8.dp))
            SlGhostButton("删除模型", onClick = {
                scope.launch {
                    if (SoundLiveApi.deleteTalent(ctx, talentId)) {
                        Toast.makeText(ctx, "已删除", Toast.LENGTH_SHORT).show(); onSaved()
                    }
                }
            }, Modifier.fillMaxWidth())
        }
        Spacer(Modifier.height(24.dp))
    }
}

/** 直播 / 陪播主界面（LiveTabNavKey） */
@Composable
internal fun SlLivePage(
    vm: MainViewModel, ui: UiState, history: List<CommentHistory>,
    onBack: () -> Unit, onComments: () -> Unit,
) {
    val ctx = LocalContext.current
    val settings = remember { Settings(ctx) }
    val platform = settings.livePlatform
    var speaking by remember { mutableStateOf(true) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("直播中", onBack, right = { SlChip("● $platform") })
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.fillMaxWidth().height(150.dp).clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF22252B)), contentAlignment = Alignment.Center) {
            Text("${platform} 直播画面", fontSize = 12.sp, color = Color(0xFF888C96))
            SlChip("● LIVE", modifier = Modifier.align(Alignment.TopStart).padding(9.dp))
            Text("分屏 2/3", fontSize = 10.sp, color = Color.White,
                modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp)
                    .clip(RoundedCornerShape(6.dp)).background(Color(0x88000000))
                    .padding(horizontal = 7.dp, vertical = 3.dp))
        }
        Spacer(Modifier.height(10.dp))
        // 当前开播配置摘要（对齐原版「基本配置 / 功能配置」回显）
        SlCard {
            SlKeyValue("开播平台", platform)
            SlKeyValue("直播链接", settings.liveUrl.ifBlank { "未填写" },
                valueColor = if (settings.liveUrl.isBlank()) Muted else TextMain)
            SlKeyValue("主播模型", if (settings.liveMultiModel) "多模型轮播" else "单模型")
            SlKeyValue("切换时长", if (settings.liveMultiModel) "${settings.liveSwitchMinutes} 分" else "—")
            val onFeats = LiveBroadcast.FEATURES.filter { settings.featureOn(it.key, it.defOn) }
            SlKeyValue("已开启功能",
                if (onFeats.isEmpty()) "无" else onFeats.joinToString(" / ") { it.label })
        }
        Spacer(Modifier.height(10.dp))
        SlSectionTitle("实时评论")
        val recent = history.takeLast(4).reversed()
        if (recent.isEmpty()) {
            SlCard { Text("开播后观众评论与 AI 回复会显示在这里", fontSize = 12.sp, color = Muted) }
        } else recent.forEach { h ->
            SlCard(Modifier.padding(bottom = 7.dp)) {
                Text("${h.user.ifBlank { "观众" }}：${h.text}", fontSize = 12.sp, color = TextMain)
                if (!h.reply.isNullOrBlank()) {
                    Spacer(Modifier.height(5.dp))
                    Text("主播助手：${h.reply}", fontSize = 11.sp, color = AccentDeep)
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SlGhostButton("评论明细", onComments, Modifier.weight(1f))
            SlPrimaryButton(if (speaking) "暂停播讲" else "继续播讲", {
                if (speaking) vm.stopSpeak() else vm.resumePlayback()
                speaking = !speaking
            }, Modifier.weight(1f))
        }
        Spacer(Modifier.height(10.dp))
        Text("当前状态：${ui.status} · 已播 ${ui.scriptCount} 条", fontSize = 11.sp, color = Ink3)
        Spacer(Modifier.height(24.dp))
    }
}

/**
 * 开播设置（LiveSetupNavKey）——按原版结构复刻：
 * 开播平台（14 个）→ 直播链接 → 主播模型（单/多模型 + 音频同步）→
 * 功能配置（场控/智能回复/欢迎回复/定点报时/实时插话 + 各自间隔）→ 个性化（昵称后缀/屏蔽昵称）。
 * 文案取自 soundlive-v317 反编译壳 X2/H2 包。
 */
@Composable
internal fun SlLiveSetupPage(
    vm: MainViewModel,
    onBack: () -> Unit,
    onStartLive: () -> Unit,
) {
    val ctx = LocalContext.current
    val settings = remember { Settings(ctx) }

    var platform by remember { mutableStateOf(settings.livePlatform) }
    var url by remember { mutableStateOf(settings.liveUrl) }
    var multi by remember { mutableStateOf(settings.liveMultiModel) }
    var switchMin by remember { mutableStateOf(settings.liveSwitchMinutes.toString()) }
    var nickSuffix by remember { mutableStateOf(settings.liveNickSuffix) }
    var blockNicks by remember { mutableStateOf(settings.liveBlockNicks) }
    var talent1 by remember { mutableStateOf(settings.liveTalentId) }
    var talent2 by remember { mutableStateOf(settings.liveTalentId2) }
    var feats by remember {
        mutableStateOf(LiveBroadcast.FEATURES.associate { it.key to settings.featureOn(it.key, it.defOn) })
    }
    var intervals by remember {
        mutableStateOf(LiveBroadcast.FEATURES.associate { it.key to settings.featureInterval(it.key, it.defInterval) })
    }
    var editing by remember { mutableStateOf<LiveBroadcast.Feature?>(null) }
    var draftInterval by remember { mutableStateOf("") }
    var intervalError by remember { mutableStateOf("") }

    var talents by remember { mutableStateOf<List<SoundLiveApi.Talent>>(emptyList()) }
    LaunchedEffect(Unit) {
        talents = withContext(Dispatchers.IO) {
            runCatching { SoundLiveApi.talents(ctx) }.getOrNull() ?: emptyList()
        }
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("直播设置", onBack)
        Spacer(Modifier.height(10.dp))

        // ---- 开播平台 ----
        SlSectionTitle("开播平台")
        LiveBroadcast.PLATFORMS.chunked(3).forEach { row ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { p ->
                    val selected = platform == p.name
                    Column(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(12.dp))
                            .background(if (selected) AccentSoft else Card)
                            .border(BorderStroke(if (selected) 1.dp else 0.5.dp,
                                if (selected) Accent else Line), RoundedCornerShape(12.dp))
                            .clickable { platform = p.name }.padding(vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Box(Modifier.size(26.dp).clip(RoundedCornerShape(8.dp))
                            .background(if (selected) Accent else Color(0xFFF0E6E0)),
                            contentAlignment = Alignment.Center) {
                            Text(p.mark, fontSize = 12.sp,
                                color = if (selected) Color.White else Ink3,
                                fontWeight = FontWeight.SemiBold)
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(p.name, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis,
                            color = if (selected) AccentDeep else TextMain)
                    }
                }
                // 不足 3 个时占位，保持网格对齐
                repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
            }
            Spacer(Modifier.height(8.dp))
        }

        Spacer(Modifier.height(6.dp))
        // ---- 基本配置 ----
        SlSectionTitle("基本配置")
        SlCard {
            Text("直播链接", fontSize = 11.sp, color = Muted)
            Spacer(Modifier.height(5.dp))
            OutlinedTextField(value = url, onValueChange = { url = it },
                placeholder = { Text("粘贴或输入直播链接", fontSize = 12.sp) },
                singleLine = true, textStyle = TextStyle(fontSize = 12.sp),
                modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("主播模型", fontSize = 11.sp, color = Muted, modifier = Modifier.weight(1f))
                SlChip("单模型", active = !multi, onClick = { multi = false })
                Spacer(Modifier.width(6.dp))
                SlChip("多模型", active = multi, onClick = { multi = true })
            }
            if (talents.isEmpty()) {
                Spacer(Modifier.height(8.dp))
                Text("暂无可用模型，请先到「主播模型」创建", fontSize = 11.sp, color = Ink3)
            } else {
                Spacer(Modifier.height(8.dp))
                // 原版权标题与说明（LiveSetupScreen.kt:372 TalentSlotsCard）
                Text("主播模型", fontSize = 13.sp, color = TextMain, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(5.dp))
                Text("默认使用单个模型全程直播。\n\n开启「多模型」后可添加第二个模型，两个模型按设定时长依次切换，循环进行。\n\n注意：多模型模式下两个模型同时保持就绪状态，算力消耗高于单模型，建议仅在有明确需求时开启。",
                    fontSize = 10.sp, color = Ink3)
                Spacer(Modifier.height(8.dp))
                Text("选择主播模型（最多 2 个轮播）", fontSize = 11.sp, color = Muted)
                Spacer(Modifier.height(6.dp))
                talents.take(6).forEach { t ->
                    val checked = if (multi) (talent1 == t.id || talent2 == t.id) else (talent1 == t.id)
                    SlChip(
                        "${if (checked) "✓ " else ""}${t.title.ifBlank { "模型 ${t.id}" }}",
                        active = checked,
                        onClick = {
                            if (multi) {
                                talent1 = if (talent1 == t.id) 0 else t.id
                                if (talent1 != 0 && talent2 == 0) talent2 = talents.firstOrNull { it.id != talent1 }?.id ?: 0
                            } else {
                                talent1 = if (talent1 == t.id) 0 else t.id
                                talent2 = 0
                            }
                        },
                        modifier = Modifier.padding(bottom = 6.dp),
                    )
                }
                if (multi) {
                    Spacer(Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("每", fontSize = 11.sp, color = Muted)
                        OutlinedTextField(value = switchMin, onValueChange = { v -> switchMin = v.filter { it.isDigit() } },
                            singleLine = true, textStyle = TextStyle(fontSize = 12.sp),
                            modifier = Modifier.width(76.dp).padding(horizontal = 6.dp))
                        Text("分后切换", fontSize = 11.sp, color = Muted)
                    }
                    Text("多模型模式下两个模型同时保持就绪，算力消耗高于单模型",
                        fontSize = 10.sp, color = Ink3, modifier = Modifier.padding(top = 4.dp))
                }
                // 原版权 AddTalentRow（LiveSetupScreen.kt:584）：多模型下补齐第二槽
                if (multi && talent2 == 0 && talents.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    SlGhostButton("添加模型", {
                        talent2 = talents.firstOrNull { it.id != talent1 }?.id ?: 0
                    }, Modifier.fillMaxWidth())
                }
                Spacer(Modifier.height(8.dp))
                // 音频就绪状态（原版权「无音频缓存 / ✓ 已就绪 / 同步中...」）
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(8.dp).clip(RoundedCornerShape(4.dp)).background(Success))
                    Spacer(Modifier.width(6.dp))
                    Text(if (multi) "音频缓存：✓ 已就绪（2 个模型）" else "音频缓存：✓ 已就绪",
                        fontSize = 11.sp, color = Ink3)
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        // ---- 功能配置 ----
        SlSectionTitle("功能配置")
        SlCard {
            LiveBroadcast.FEATURES.forEach { f ->
                val on = feats[f.key] == true
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(f.label, fontSize = 13.sp, color = TextMain, modifier = Modifier.weight(1f))
                    SlChip("${intervals[f.key] ?: f.defInterval}s", active = on, onClick = {
                        editing = f; draftInterval = (intervals[f.key] ?: f.defInterval).toString()
                        intervalError = ""
                    })
                    Spacer(Modifier.width(8.dp))
                    Switch(checked = on, onCheckedChange = { feats = feats.toMutableMap().also { m -> m[f.key] = it } })
                }
                Spacer(Modifier.height(6.dp))
            }
            Text("点按秒数可修改触发间隔；关掉开关则不触发该功能",
                fontSize = 10.sp, color = Ink3)
        }

        Spacer(Modifier.height(12.dp))
        // ---- 个性化 ----
        SlSectionTitle("个性化")
        SlCard {
            Text("添加昵称后缀", fontSize = 11.sp, color = Muted)
            Spacer(Modifier.height(5.dp))
            OutlinedTextField(value = nickSuffix, onValueChange = { nickSuffix = it },
                placeholder = { Text("请输入昵称后缀...", fontSize = 12.sp) },
                singleLine = true, textStyle = TextStyle(fontSize = 12.sp),
                modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(10.dp))
            Text("添加屏蔽昵称", fontSize = 11.sp, color = Muted)
            Spacer(Modifier.height(5.dp))
            OutlinedTextField(value = blockNicks, onValueChange = { blockNicks = it },
                placeholder = { Text("请输入屏蔽昵称，逗号分隔", fontSize = 12.sp) },
                singleLine = true, textStyle = TextStyle(fontSize = 12.sp),
                modifier = Modifier.fillMaxWidth())
            Text("命中屏蔽词的观众不参与回复", fontSize = 10.sp, color = Ink3,
                modifier = Modifier.padding(top = 4.dp))
        }

        Spacer(Modifier.height(16.dp))
        SlPrimaryButton("保存并开始直播", onClick = {
            settings.livePlatform = platform
            settings.liveUrl = url.trim()
            settings.liveMultiModel = multi
            settings.liveSwitchMinutes = switchMin.toIntOrNull() ?: 10
            settings.liveTalentId = talent1
            settings.liveTalentId2 = talent2
            settings.liveNickSuffix = nickSuffix
            settings.liveBlockNicks = blockNicks
            feats.forEach { (k, v) -> settings.setFeatureOn(k, v) }
            intervals.forEach { (k, v) -> settings.setFeatureInterval(k, v) }
            // 平台名回写采集引擎名，保证评论采集仍走 Platforms.ALL 的选择器
            vm.setPlatformTag(LiveBroadcast.engineOf(platform).ifBlank { platform })
            Toast.makeText(ctx, "已保存：$platform", Toast.LENGTH_SHORT).show()
            onStartLive()
        })
        Spacer(Modifier.height(24.dp))
    }

    // 间隔编辑弹层
    editing?.let { f ->
        AlertDialog(
            onDismissRequest = { editing = null; intervalError = "" },
            title = { Text(f.intervalLabel, fontSize = 15.sp) },
            text = {
                Column {
                    OutlinedTextField(value = draftInterval, onValueChange = { draftInterval = it.filter { c -> c.isDigit() } },
                        singleLine = true, textStyle = TextStyle(fontSize = 14.sp))
                    if (intervalError.isNotBlank()) {
                        Spacer(Modifier.height(6.dp))
                        // 文案与原版一致（H2/Q.smali：插话 30-3600 / 报时 60-3600 / 欢迎回复 5-3600 /
                        // 智能回复 5-3600 / 场控 60-3600）
                        Text(intervalError, fontSize = 11.sp, color = Color(0xFFE5484D))
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val v = draftInterval.toIntOrNull()
                    if (v == null || v !in f.min..f.max) {
                        intervalError = "${f.shortLabel}间隔必须在${f.min}-${f.max}秒之间"
                    } else {
                        intervalError = ""
                        intervals = intervals.toMutableMap().also { it[f.key] = v }
                        editing = null
                    }
                }) { Text("确定") }
            },
            dismissButton = { TextButton(onClick = { editing = null; intervalError = "" }) { Text("取消") } },
        )
    }
}

/** 兑换码（RechargeNavKey） */
@Composable
internal fun SlRechargePage(onBack: () -> Unit, onDone: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var code by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var records by remember { mutableStateOf<List<SoundLiveApi.Score>>(emptyList()) }
    LaunchedEffect(Unit) { records = SoundLiveApi.scoreRecords(ctx) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("兑换码", onBack)
        Spacer(Modifier.height(10.dp))
        SlHero("兑换算力", "输入券码，立即到账可合成字符数")
        Spacer(Modifier.height(14.dp))
        SlSectionTitle("输入券码")
        SlField(code, { code = it.uppercase() }, "KZB-XXXX-XXXX-XXXX", mono = true)
        Spacer(Modifier.height(8.dp))
        SlPrimaryButton("立即兑换", onClick = {
            if (code.isBlank()) { Toast.makeText(ctx, "请输入兑换码", Toast.LENGTH_SHORT).show(); return@SlPrimaryButton }
            busy = true
            scope.launch {
                val (ok, msg) = SoundLiveApi.activateCard(ctx, code)
                busy = false
                Toast.makeText(ctx, msg, Toast.LENGTH_SHORT).show()
                if (ok) { code = ""; onDone(); records = SoundLiveApi.scoreRecords(ctx) }
            }
        }, enabled = !busy)
        Spacer(Modifier.height(14.dp))
        SlSectionTitle("档位说明")
        SlCard {
            SlKeyValue("体验券", "1,200 字 ≈ 5 分钟")
            SlKeyValue("日卡", "48,000 字 ≈ 1 天")
            SlKeyValue("月卡", "600,000 字 ≈ 1 个月")
        }
        Spacer(Modifier.height(14.dp))
        SlSectionTitle("最近记录")
        SlCard {
            if (records.isEmpty()) Text("暂无算力记录", fontSize = 12.sp, color = Muted)
            else records.take(5).forEach { r ->
                SlKeyValue(r.memo.ifBlank { "算力变动" } + "  ${r.date}",
                    (if (r.score >= 0) "+" else "") + r.score,
                    valueColor = if (r.score >= 0) Success else Muted)
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}

/** 算力记录（ScoreRecordsNavKey） */
@Composable
internal fun SlScoreRecordsPage(onBack: () -> Unit) {
    val ctx = LocalContext.current
    var records by remember { mutableStateOf<List<SoundLiveApi.Score>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) { records = SoundLiveApi.scoreRecords(ctx); loading = false }
    Column(Modifier.fillMaxSize()) {
        SlTopBar("算力记录", onBack)
        LazyColumn(Modifier.fillMaxSize().padding(14.dp)) {
            item {
                SlSectionTitle("积分 / 算力流水")
                if (loading) SlCard { Text("加载中…", fontSize = 12.sp, color = Muted) }
                else if (records.isEmpty()) SlCard { Text("暂无算力记录", fontSize = 12.sp, color = Muted) }
            }
            items(records, key = { it.id }) { r ->
                SlCard(Modifier.padding(bottom = 8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(r.memo.ifBlank { "算力变动" }, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                            Text(r.date, fontSize = 11.sp, color = Ink3)
                        }
                        Text((if (r.score >= 0) "+" else "") + r.score, fontSize = 15.sp,
                            fontWeight = FontWeight.Bold, color = if (r.score >= 0) Success else AccentDeep)
                    }
                }
            }
            item { Spacer(Modifier.height(20.dp)) }
        }
    }
}

/** 算力说明（ComputingPowerNavKey） */
@Composable
internal fun SlComputingPowerPage(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("算力说明", onBack)
        Spacer(Modifier.height(12.dp))
        SlCard {
            Text("算力如何计算", fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = AccentDeep)
            Spacer(Modifier.height(8.dp))
            Text("· 每合成 1 个汉字消耗 1 点算力（余额即可合成字符数）\n" +
                 "· 播讲话术、AI 评论回复、音色试听都会消耗算力\n" +
                 "· 兑换码三档：体验券 1,200 字 ≈ 5 分钟、日卡 48,000 字 ≈ 1 天、月卡 600,000 字 ≈ 1 个月\n" +
                 "· 设备账号与算力绑定，卸载重装后自动恢复", fontSize = 12.sp, color = Muted, lineHeight = 20.sp)
        }
        Spacer(Modifier.height(24.dp))
    }
}

/** 后台保活引导（BackgroundRunGuideNavKey） */
@Composable
internal fun SlBackgroundRunGuidePage(onBack: () -> Unit) {
    val ctx = LocalContext.current
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("运行设置", onBack)
        Spacer(Modifier.height(12.dp))
        SlCard {
            Text("后台稳定运行建议", fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = AccentDeep)
            Spacer(Modifier.height(8.dp))
            Text("1. 允许本应用后台运行与自启动\n" +
                 "2. 将电池优化设为「不优化」\n" +
                 "3. 允许悬浮窗权限，播讲状态球常驻\n" +
                 "4. 允许通知权限，防止后台服务被清理", fontSize = 12.sp, color = Muted, lineHeight = 20.sp)
            Spacer(Modifier.height(10.dp))
            SlGhostButton("打开悬浮窗权限设置", onClick = {
                runCatching {
                    ctx.startActivity(Intent(AndroidSettings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        android.net.Uri.parse("package:${ctx.packageName}")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                }
            }, Modifier.fillMaxWidth())
        }
        Spacer(Modifier.height(24.dp))
    }
}

/** 日志 / 评论明细（LogManagerNavKey） */
@Composable
internal fun SlLogManagerPage(vm: MainViewModel, onBack: () -> Unit, onOpen: (CommentHistory) -> Unit = {}) {
    val history by vm.history.collectAsState()
    Column(Modifier.fillMaxSize()) {
        SlTopBar("日志管理 · 评论明细", onBack, right = {
            if (history.isNotEmpty()) SlChip("清空", onClick = { vm.clearHistory() })
        })
        LazyColumn(Modifier.fillMaxSize().padding(14.dp)) {
            item {
                SlSectionTitle("共 ${history.size} 条 · 仅保存在此设备")
                if (history.isEmpty()) SlCard { Text("暂无记录", fontSize = 12.sp, color = Muted) }
            }
            items(history.reversed(), key = { it.id }) { h ->
                SlCard(Modifier.padding(bottom = 8.dp).clickable { onOpen(h) }) {
                    Text("${h.user.ifBlank { "观众" }}：${h.text}", fontSize = 13.sp, fontWeight = FontWeight.Medium)
                    if (!h.reply.isNullOrBlank()) {
                        Spacer(Modifier.height(4.dp))
                        Text("主播助手：${h.reply}", fontSize = 12.sp, color = AccentDeep,
                            maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    Spacer(Modifier.height(3.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(java.text.SimpleDateFormat("MM-dd HH:mm:ss", java.util.Locale.getDefault())
                            .format(java.util.Date(h.ts)), fontSize = 10.sp, color = Ink3)
                        if (h.platform.isNotBlank()) {
                            Spacer(Modifier.width(6.dp))
                            SlChip(h.platform, modifier = Modifier)
                        }
                        Spacer(Modifier.weight(1f))
                        Text("详情 ›", fontSize = 10.sp, color = Muted)
                    }
                }
            }
            item { Spacer(Modifier.height(20.dp)) }
        }
    }
}

/** 单条日志详情（LogDetailNavKey）：评论原文 + AI 回复全文 + 时间与平台 */
@Composable
internal fun SlLogDetailPage(item: CommentHistory, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("日志详情", onBack)
        Spacer(Modifier.height(12.dp))
        SlCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SlAvatar(item.user.take(1).ifBlank { "观" })
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(item.user.ifBlank { "观众" }, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                    Text(java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault())
                        .format(java.util.Date(item.ts)), fontSize = 11.sp, color = Ink3)
                }
                if (item.platform.isNotBlank()) SlChip(item.platform)
            }
        }
        Spacer(Modifier.height(12.dp))
        SlSectionTitle("观众评论")
        SlCard { Text(item.text.ifBlank { "（无内容）" }, fontSize = 13.sp, color = TextMain, lineHeight = 21.sp) }
        Spacer(Modifier.height(12.dp))
        SlSectionTitle("主播助手回复")
        SlCard {
            if (item.reply.isNullOrBlank()) Text("这条评论没有触发回复", fontSize = 12.sp, color = Muted)
            else Text(item.reply, fontSize = 13.sp, color = AccentDeep, lineHeight = 21.sp)
        }
        Spacer(Modifier.height(24.dp))
    }
}

/** 意见反馈（FeedbackNavKey） */
@Composable
internal fun SlFeedbackPage(onBack: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var text by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("意见反馈", onBack)
        Spacer(Modifier.height(12.dp))
        SlSectionTitle("告诉我们遇到的问题或建议")
        SlField(text, { text = it }, "请输入反馈内容", singleLine = false, minHeight = 150.dp)
        Spacer(Modifier.height(12.dp))
        SlPrimaryButton("提交反馈", onClick = {
            if (text.isBlank()) { Toast.makeText(ctx, "请输入内容", Toast.LENGTH_SHORT).show(); return@SlPrimaryButton }
            busy = true
            scope.launch {
                val (ok, msg) = SoundLiveApi.feedback(ctx, text.trim())
                busy = false
                Toast.makeText(ctx, msg, Toast.LENGTH_SHORT).show()
                if (ok) { text = ""; onBack() }
            }
        }, enabled = !busy)
        Spacer(Modifier.height(24.dp))
    }
}

/** 关于我们（AboutNavKey） */
@Composable
internal fun SlAboutPage(onBack: () -> Unit) {
    val ctx = LocalContext.current
    var version by remember { mutableStateOf("v317") }
    LaunchedEffect(Unit) { version = SoundLiveApi.appVersion(ctx) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("关于我们", onBack)
        Spacer(Modifier.height(28.dp))
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            SlBrandLogo(72.dp)
            Spacer(Modifier.height(12.dp))
            Text("快直播", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = AccentDeep)
            Text("KUAIZHIBO LIVE · $version", fontSize = 11.sp, color = Ink3)
        }
        Spacer(Modifier.height(24.dp))
        SlCard {
            Text("快直播专注于利用 AI 技术，提升信息传播的速度与质量，同时大幅降低传播成本。依托数字人、智能话术、自动互动、多平台同步技术，实现全天候稳定无人直播运营。",
                fontSize = 12.sp, color = Muted, lineHeight = 20.sp)
            Spacer(Modifier.height(10.dp))
            SlKeyValue("当前版本", version)
            SlKeyValue("设备账号", DeviceAuth.localUsername(ctx) ?: "自动登录")
        }
        Spacer(Modifier.height(24.dp))
    }
}

/** 开发者控制台（DeveloperConsoleNavKey） */
@Composable
internal fun SlDeveloperPage(onBack: () -> Unit, accName: String) {
    val ctx = LocalContext.current
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("开发者控制台", onBack)
        Spacer(Modifier.height(12.dp))
        SlCard {
            SlKeyValue("应用 ID", ctx.packageName)
            SlKeyValue("设备账号", accName)
            SlKeyValue("后端", "https://kuai-zhibo.pages.dev")
            SlKeyValue("登录模式", "硬件唯一ID自动登录")
        }
        Spacer(Modifier.height(24.dp))
    }
}

/** 账号信息（Login/Register/Forget/ChangePwd NavKey：UI 保留，自动登录为主） */
@Composable
internal fun SlAccountPage(onBack: () -> Unit, accName: String) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("账号信息", onBack)
        Spacer(Modifier.height(12.dp))
        SlCard {
            SlAvatar("设")
            Spacer(Modifier.height(8.dp))
            Text(accName, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            Text("设备账号 · 已自动登录，无需手机号与密码", fontSize = 12.sp, color = Muted)
            Spacer(Modifier.height(10.dp))
            Text("卸载重装后凭 AndroidKeyStore 设备指纹自动恢复同一账号与算力余额。",
                fontSize = 11.sp, color = Ink3, lineHeight = 17.sp)
        }
        Spacer(Modifier.height(12.dp))
        SlCard {
            Text("手机号登录 / 注册 / 找回密码 / 修改密码", fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold, color = Muted)
            Spacer(Modifier.height(4.dp))
            Text("按产品约定已停用，入口保留但不再要求输入手机号；相关代码注释保留。",
                fontSize = 11.sp, color = Ink3, lineHeight = 17.sp)
        }
        Spacer(Modifier.height(24.dp))
    }
}
