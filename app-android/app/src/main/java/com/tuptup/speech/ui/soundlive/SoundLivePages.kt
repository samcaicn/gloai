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
import androidx.compose.ui.draw.scale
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
        val platformItem = LiveBroadcast.byName(platform)
        SlCard {
            SlKeyValue("开播平台", platform)
            SlKeyValue("播放模式", LiveBroadcast.playModeAt(settings.livePlayMode).label)
            SlKeyValue("直播链接",
                settings.liveUrl.ifBlank { platformItem?.url ?: "未填写" },
                valueColor = if (settings.liveUrl.isBlank() && platformItem?.url == null) Muted else TextMain)
            SlKeyValue("主播模型", if (settings.liveMultiModel) "多模型轮播" else "单模型")
            SlKeyValue("切换时长",
                if (settings.liveMultiModel)
                    "${settings.liveSlot1Minutes}/${settings.liveSlot2Minutes} 分"
                else "${settings.liveSlot1Minutes} 分")
            val onFeats = LiveBroadcast.FEATURES.filter {
                settings.isVoiceOn(it.key) || settings.isTextOn(it.key)
            }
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
 * 开播设置（LiveSetupNavKey）——按反编译复刻清单逐项还原（_reWork/复刻清单_LiveSetupScreen.md）：
 * 基本配置（开播平台 / 播放模式）→ 京东提示 → 直播链接（仅内置 URL 为 null 的平台显示）→
 * 主播模型（TalentSlotsCard：槽位行 + 音频同步指示 + 添加模型）→
 * 功能配置（5 × 语音/文字双开关 + 常显间隔）→ 个性化（称呼后缀 / 忽略用户 / 选择副播）。
 * 文案、默认值、校验顺序均取自 X2/M.smali、H2/Q.smali、z2.1/{i,l}.smali。
 */
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
internal fun SlLiveSetupPage(
    vm: MainViewModel,
    onBack: () -> Unit,
    onStartLive: () -> Unit,
) {
    val ctx = LocalContext.current
    val settings = remember { Settings(ctx) }

    var platform by remember { mutableStateOf(settings.livePlatform) }
    var playModeIdx by remember { mutableStateOf(settings.livePlayMode) }
    var url by remember { mutableStateOf(settings.liveUrl) }
    var persistUrl by remember { mutableStateOf(settings.liveUrlPersisted) }
    var multi by remember { mutableStateOf(settings.liveMultiModel) }
    var slot1Min by remember { mutableStateOf(settings.liveSlot1Minutes.toString()) }
    var slot2Min by remember { mutableStateOf(settings.liveSlot2Minutes.toString()) }
    var talent1 by remember { mutableStateOf(settings.liveTalentId) }
    var talent2 by remember { mutableStateOf(settings.liveTalentId2) }
    var subVoice by remember { mutableStateOf(settings.liveSubVoiceId) }
    var suffixes by remember { mutableStateOf(settings.nickSuffixList()) }
    var ignores by remember { mutableStateOf(settings.ignoreNickList()) }
    var voiceOn by remember {
        mutableStateOf(LiveBroadcast.FEATURES.associate { it.key to settings.isVoiceOn(it.key) })
    }
    var textOn by remember {
        mutableStateOf(LiveBroadcast.FEATURES.associate { it.key to settings.isTextOn(it.key) })
    }
    var intervals by remember {
        mutableStateOf(LiveBroadcast.FEATURES.associate {
            it.key to settings.featureInterval(it.key, it.defInterval).toString()
        })
    }
    var talents by remember { mutableStateOf<List<SoundLiveApi.Talent>>(emptyList()) }
    var voices by remember { mutableStateOf<List<SoundLiveApi.Voice>>(emptyList()) }
    var previewVoice by remember { mutableStateOf<SoundLiveApi.Voice?>(null) }
    var errorMsg by remember { mutableStateOf("") }
    var sheet by remember { mutableStateOf(0) }   // 0=无 1=添加昵称后缀 2=添加屏蔽昵称
    var sheetText by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(true) }

    // 原版权 LaunchedEffect：首屏加载 + 按已存 LiveConfig 恢复 UI + 剪贴板一次性自动填充链接
    LaunchedEffect(Unit) {
        talents = runCatching { SoundLiveApi.talents(ctx) }.getOrDefault(emptyList())
        voices = runCatching { SoundLiveApi.myClones(ctx) }.getOrDefault(emptyList())
        if (url.isBlank()) {
            runCatching {
                val cm = ctx.getSystemService(android.content.Context.CLIPBOARD_SERVICE)
                        as? android.content.ClipboardManager
                val txt = cm?.primaryClip?.getItemAt(0)?.coerceToText(ctx)?.toString().orEmpty()
                if (txt.startsWith("http")) url = txt
            }
        }
        loading = false
    }

    val platformItem = LiveBroadcast.byName(platform)
    val selectedIds = listOf(talent1, talent2).filter { it != 0 }
    val available = talents.filter { t -> selectedIds.none { it == t.id } }
    val slots = buildList {
        if (talent1 != 0) add(LiveBroadcast.TalentSlot(talent1, slot1Min.toIntOrNull() ?: 0))
        if (multi && talent2 != 0) add(LiveBroadcast.TalentSlot(talent2, slot2Min.toIntOrNull() ?: 0))
    }
    val showLinkCard = platformItem?.url == null

    fun pickTalent(id: Int) {
        when {
            talent1 == id -> { talent1 = 0; slot1Min = "0" }
            multi && talent2 == id -> { talent2 = 0; slot2Min = "0" }
            talent1 == 0 -> { talent1 = id; if ((slot1Min.toIntOrNull() ?: 0) <= 0) slot1Min = "10" }
            multi && talent2 == 0 -> { talent2 = id; if ((slot2Min.toIntOrNull() ?: 0) <= 0) slot2Min = "10" }
            else -> { talent1 = id; slot1Min = "10" }
        }
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("直播设置", onBack)
        Spacer(Modifier.height(10.dp))

        // ---- 基本配置 ----
        SlSectionTitle("基本配置")
        SlCard {
            SlSelectRow("开播平台", platformItem?.name ?: platform,
                LiveBroadcast.PLATFORMS.map { it.name to it.name }) { platform = it }
            Spacer(Modifier.height(6.dp))
            Box(Modifier.fillMaxWidth().height(0.5.dp).background(Line))
            SlSelectRow("播放模式", LiveBroadcast.playModeAt(playModeIdx).label,
                LiveBroadcast.PLAY_MODES.map { it.label to it.key }) { key ->
                    playModeIdx = LiveBroadcast.PLAY_MODES.indexOfFirst { it.key == key }.coerceAtLeast(0)
                }
        }

        // 京东中控专属提示（X2/M.smali: platform == "jd_live_center_control"）
        if (platformItem?.key == "jd_live_center_control") {
            Spacer(Modifier.height(12.dp))
            Text("打开悬浮窗后，在京东首页选择已开播场次，点击「去管理」，进入中控后再开启业务。",
                fontSize = 11.sp, color = Ink3, lineHeight = 17.sp)
        }

        // ---- 直播链接：仅内置 URL 为 null 的平台需要手填（X2/z key0）----
        if (showLinkCard) {
            Spacer(Modifier.height(12.dp))
            SlSectionTitle("直播链接")
            SlCard {
                OutlinedTextField(value = url, onValueChange = { url = it },
                    placeholder = { Text("粘贴或输入直播链接", fontSize = 12.sp) },
                    singleLine = true, textStyle = TextStyle(fontSize = 12.sp),
                    modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(6.dp))
                Row(Modifier.fillMaxWidth().clickable { persistUrl = !persistUrl },
                    verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = persistUrl, onCheckedChange = { persistUrl = it })
                    Text("记住", fontSize = 12.sp, color = Muted)
                }
            }
        }

        // ---- 主播模型（X2/i TalentSlotsCard，kt:384）----
        Spacer(Modifier.height(12.dp))
        SlSectionTitle("主播模型")
        SlCard {
            Text("主播模型", fontSize = 13.sp, color = TextMain, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(5.dp))
            Text("默认使用单个模型全程直播。\n\n开启「多模型」后可添加第二个模型，两个模型按设定时长依次切换，循环进行。\n\n注意：多模型模式下两个模型同时保持就绪状态，算力消耗高于单模型，建议仅在有明确需求时开启。",
                fontSize = 10.sp, color = Ink3, lineHeight = 16.sp)
            Spacer(Modifier.height(10.dp))

            if (slots.isEmpty()) {
                if (available.isNotEmpty()) {
                    SlAddTalentRow(available) { pickTalent(it.id) }
                } else {
                    Box(Modifier.fillMaxWidth().height(50.dp), contentAlignment = Alignment.Center) {
                        Text(if (loading) "加载中…" else "暂无可用模型", fontSize = 12.sp, color = Muted)
                    }
                }
            } else {
                SlSlotRow(
                    name = slotName(talents, slots[0].talentId),
                    showDuration = multi && slots.size > 1,
                    durationText = if (slots[0].durationMinutes > 0) slots[0].durationMinutes.toString() else "",
                    onDuration = { v ->
                        if (slots[0].talentId == talent1) slot1Min = v else slot2Min = v
                    },
                    onRemove = {
                        if (slots[0].talentId == talent1) { talent1 = 0; slot1Min = "0" }
                        else { talent2 = 0; slot2Min = "0" }
                    },
                )
                if (multi) {
                    Spacer(Modifier.height(6.dp))
                    Box(Modifier.fillMaxWidth().height(0.5.dp).background(Line))
                    if (slots.size > 1) {
                        SlSlotRow(
                            name = slotName(talents, slots[1].talentId),
                            showDuration = true,
                            durationText = if (slots[1].durationMinutes > 0) slots[1].durationMinutes.toString() else "",
                            onDuration = { v ->
                                if (slots[1].talentId == talent1) slot1Min = v else slot2Min = v
                            },
                            onRemove = {
                                if (slots[1].talentId == talent1) { talent1 = 0; slot1Min = "0" }
                                else { talent2 = 0; slot2Min = "0" }
                            },
                        )
                    } else if (available.isNotEmpty()) {
                        SlAddTalentRow(available) { pickTalent(it.id) }
                    }
                    Spacer(Modifier.height(6.dp))
                    Box(Modifier.fillMaxWidth().height(0.5.dp).background(Line))
                    // 多模型开关行（整行可点，Switch onCheckedChange=null）
                    Row(Modifier.fillMaxWidth().clickable { multi = !multi }.padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text("多模型", fontSize = 13.sp, color = TextMain, modifier = Modifier.weight(1f))
                        Switch(checked = multi, onCheckedChange = null, modifier = Modifier.scale(0.75f))
                    }
                }
            }
        }

        // ---- 功能配置（5 × DualSwitchWithIntervalRow）----
        Spacer(Modifier.height(12.dp))
        SlSectionTitle("功能配置")
        SlCard {
            LiveBroadcast.FEATURES.forEachIndexed { idx, f ->
                if (idx > 0) {
                    Spacer(Modifier.height(6.dp))
                    Box(Modifier.fillMaxWidth().height(0.5.dp).background(Line))
                }
                SlDualSwitchIntervalRow(
                    f = f,
                    voiceOn = voiceOn[f.key] == true,
                    textOn = textOn[f.key] == true,
                    interval = intervals[f.key] ?: f.defInterval.toString(),
                    onVoice = { voiceOn = voiceOn.toMutableMap().also { m -> m[f.key] = it } },
                    onText = { textOn = textOn.toMutableMap().also { m -> m[f.key] = it } },
                    onInterval = { intervals = intervals.toMutableMap().also { m -> m[f.key] = it } },
                )
            }
            Spacer(Modifier.height(6.dp))
            Text("每项含「语音」「文字」两个开关；点按秒数可直接修改触发间隔",
                fontSize = 10.sp, color = Ink3)
        }

        // ---- 个性化 ----
        Spacer(Modifier.height(12.dp))
        SlSectionTitle("个性化")
        SlCard {
            SlConfigurableList("称呼后缀", suffixes,
                onAdd = { sheet = 1; sheetText = "" }, onRemove = { suffixes = suffixes - it })
            Spacer(Modifier.height(4.dp))
            Box(Modifier.fillMaxWidth().height(0.5.dp).background(Line))
            SlConfigurableList("忽略用户", ignores,
                onAdd = { sheet = 2; sheetText = "" }, onRemove = { ignores = ignores - it })
            Spacer(Modifier.height(4.dp))
            Box(Modifier.fillMaxWidth().height(0.5.dp).background(Line))
            Text("选择副播", fontSize = 11.sp, color = Muted)
            Spacer(Modifier.height(6.dp))
            SlVoiceCharacterRow(
                voices = voices, selectedId = subVoice,
                onSelect = { subVoice = it },
                onPreview = { previewVoice = it },
            )
            previewVoice?.let { v ->
                Spacer(Modifier.height(6.dp))
                SlAudioBar(v.demoUrl, title = "试听 ${v.name}")
            }
        }

        Spacer(Modifier.height(16.dp))
        SlPrimaryButton("开播", onClick = {
            // 校验顺序逐条对齐 H2/Q.smali
            val msg = when {
                slots.isEmpty() -> "请至少选择一个主播模型"
                slots.size > 2 -> "最多支持 2 个模型轮播"
                slots.any { it.durationMinutes <= 0 } -> "请为每个模型设置播放时长"
                showLinkCard && url.isBlank() -> "请输入开播链接"
                else -> {
                    val bad = LiveBroadcast.FEATURES.firstOrNull { f ->
                        val v = intervals[f.key]?.toIntOrNull() ?: f.defInterval
                        v !in f.min..f.max
                    }
                    bad?.let { "${it.shortLabel}间隔必须在${it.min}-${it.max}秒之间" } ?: ""
                }
            }
            if (msg.isNotEmpty()) {
                errorMsg = msg
                return@SlPrimaryButton
            }
            settings.livePlatform = platformItem?.name ?: platform
            settings.livePlayMode = playModeIdx
            settings.liveUrl = url.trim().ifBlank { platformItem?.url ?: "" }
            settings.liveUrlPersisted = persistUrl
            settings.liveMultiModel = multi && slots.size > 1
            settings.liveSlot1Minutes = slot1Min.toIntOrNull() ?: 0
            settings.liveSlot2Minutes = slot2Min.toIntOrNull() ?: 0
            settings.liveTalentId = talent1
            settings.liveTalentId2 = if (multi) talent2 else 0
            settings.liveSubVoiceId = subVoice
            settings.liveNickSuffixes = suffixes.joinToString(",")
            settings.liveIgnoreNicks = ignores.joinToString(",")
            voiceOn.forEach { (k, v) -> settings.setVoiceOn(k, v) }
            textOn.forEach { (k, v) -> settings.setTextOn(k, v) }
            intervals.forEach { (k, v) -> settings.setFeatureInterval(k, v.toIntOrNull() ?: 0) }
            // 平台名回写采集引擎名，保证评论采集仍走 Platforms.ALL 的选择器
            vm.setPlatformTag(LiveBroadcast.engineOf(platform).ifBlank { platform })
            onStartLive()
        })
        Spacer(Modifier.height(24.dp))
    }

    // 错误弹窗（标题「提示」、按钮「知道了」）
    if (errorMsg.isNotEmpty()) {
        AlertDialog(
            onDismissRequest = { errorMsg = "" },
            title = { Text("提示", fontSize = 16.sp) },
            text = { Text(errorMsg, fontSize = 13.sp, color = TextMain) },
            confirmButton = { TextButton(onClick = { errorMsg = "" }) { Text("知道了") } },
        )
    }

    // 添加弹层（原版权底部弹层，标题/placeholder/maxLength=50 见 X2/M.smali §3）
    if (sheet > 0) {
        ModalBottomSheet(onDismissRequest = { sheet = 0 }) {
            Column(Modifier.fillMaxWidth().padding(horizontal = 18.dp).padding(bottom = 24.dp)) {
                Text(if (sheet == 1) "添加昵称后缀" else "添加屏蔽昵称",
                    fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = TextMain)
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(value = sheetText,
                    onValueChange = { if (it.length <= 50) sheetText = it },
                    placeholder = {
                        Text(if (sheet == 1) "请输入昵称后缀..." else "请输入屏蔽昵称...", fontSize = 13.sp)
                    },
                    singleLine = true, textStyle = TextStyle(fontSize = 13.sp),
                    modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    SlGhostButton("取消", { sheet = 0 }, Modifier.weight(1f))
                    SlPrimaryButton("确定", {
                        val v = sheetText.trim()
                        if (v.isNotEmpty()) {
                            if (sheet == 1) suffixes = (suffixes + v).distinct()
                            else ignores = (ignores + v).distinct()
                        }
                        sheet = 0
                    }, Modifier.weight(1f))
                }
            }
        }
    }
}

/** 槽位名：原版 O.a.b ?: "未命名" */
private fun slotName(talents: List<SoundLiveApi.Talent>, id: Int): String {
    val t = talents.firstOrNull { it.id == id } ?: return "未命名"
    return t.title.ifBlank { "未命名" }
}

/** 通用选择行（原版 SetupSelectRow）：标题 + 当前值 + 下拉 */
@Composable
private fun SlSelectRow(
    title: String,
    value: String,
    options: List<Pair<String, String>>,
    onPick: (String) -> Unit,
) {
    var open by remember { mutableStateOf(false) }
    Box(Modifier.fillMaxWidth().heightIn(min = 50.dp)) {
        Row(Modifier.fillMaxWidth().height(50.dp).clickable { open = true }.padding(horizontal = 2.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Text(title, fontSize = 13.sp, color = TextMain, modifier = Modifier.weight(1f))
            Text(value, fontSize = 13.sp, color = Muted)
            Spacer(Modifier.width(6.dp))
            Text("›", fontSize = 16.sp, color = Ink3)
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            options.forEach { (label, key) ->
                DropdownMenuItem(text = { Text(label, fontSize = 13.sp) },
                    onClick = { open = false; onPick(key) })
            }
        }
    }
}

/** 添加模型行（原版 AddTalentRow）：展开可用模型下拉 */
@Composable
private fun SlAddTalentRow(
    options: List<SoundLiveApi.Talent>,
    onPick: (SoundLiveApi.Talent) -> Unit,
) {
    var open by remember { mutableStateOf(false) }
    Box(Modifier.fillMaxWidth().height(50.dp)) {
        Row(Modifier.fillMaxWidth().height(50.dp).clip(RoundedCornerShape(10.dp))
            .background(AccentSoft).clickable { open = true }.padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Text("添加模型", fontSize = 13.sp, color = AccentDeep, modifier = Modifier.weight(1f))
            Text("+", fontSize = 16.sp, color = AccentDeep)
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            options.forEach { t ->
                DropdownMenuItem(text = { Text(t.title.ifBlank { "未命名" }, fontSize = 13.sp) },
                    onClick = { open = false; onPick(t) })
            }
        }
    }
}

/**
 * 槽位行（原版 SlotRow + SlotSyncIndicator）。
 * 原版权有 Idle / Syncing(进度) / Ready / NotCached(+重试) 四态；本工程没有音频缓存下载链路，
 * 选中即视为已就绪（否则无法通过原版「部分模型音频未就绪」校验），重试入口保留给后续接入。
 */
@Composable
private fun SlSlotRow(
    name: String,
    showDuration: Boolean,
    durationText: String,
    onDuration: (String) -> Unit,
    onRemove: () -> Unit,
) {
    Column(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(name, fontSize = 13.sp, color = TextMain, modifier = Modifier.weight(1f))
            if (showDuration) {
                OutlinedTextField(value = durationText,
                    onValueChange = { onDuration(it.filter { c -> c.isDigit() }.take(3)) },
                    singleLine = true, textStyle = TextStyle(fontSize = 12.sp),
                    modifier = Modifier.width(52.dp).height(46.dp))
                Text("分后切换", fontSize = 11.sp, color = Muted)
                Spacer(Modifier.width(6.dp))
            }
            IconButton(onClick = onRemove, modifier = Modifier.size(32.dp)) {
                Icon(Icons.Default.DeleteOutline, contentDescription = "删除", tint = Ink3,
                    modifier = Modifier.size(16.dp))
            }
        }
        Text("✓ 已就绪", fontSize = 11.sp, color = Success)
    }
}

/** 双开关 + 常显间隔行（原版 DualSwitchWithIntervalRow，kt:37） */
@Composable
private fun SlDualSwitchIntervalRow(
    f: LiveBroadcast.Feature,
    voiceOn: Boolean,
    textOn: Boolean,
    interval: String,
    onVoice: (Boolean) -> Unit,
    onText: (Boolean) -> Unit,
    onInterval: (String) -> Unit,
) {
    Row(Modifier.fillMaxWidth().heightIn(min = 50.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(f.label, fontSize = 14.sp, color = TextMain)
        Spacer(Modifier.width(8.dp))
        Text("语音", fontSize = 11.sp, color = Muted)
        Switch(checked = voiceOn, onCheckedChange = onVoice, modifier = Modifier.scale(0.7f))
        Spacer(Modifier.width(8.dp))
        Text("间隔", fontSize = 11.sp, color = Muted)
        OutlinedTextField(value = interval,
            onValueChange = { onInterval(it.filter { c -> c.isDigit() }.take(5)) },
            singleLine = true, textStyle = TextStyle(fontSize = 12.sp),
            modifier = Modifier.width(56.dp).height(48.dp))
        Text("秒", fontSize = 11.sp, color = Muted)
        Spacer(Modifier.width(8.dp))
        Text("文字", fontSize = 11.sp, color = Muted)
        Switch(checked = textOn, onCheckedChange = onText, modifier = Modifier.scale(0.7f))
    }
}

/** 可配置词条列表（原版 ConfigurableList）：chips + 「+ 添加」 */
@Composable
private fun SlConfigurableList(
    title: String,
    items: List<String>,
    onAdd: () -> Unit,
    onRemove: (String) -> Unit,
) {
    Column(Modifier.fillMaxWidth().padding(vertical = 10.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(title, fontSize = 13.sp, color = TextMain, modifier = Modifier.weight(1f))
            Text("+ 添加", fontSize = 13.sp, color = Accent,
                modifier = Modifier.clip(RoundedCornerShape(4.dp)).clickable(onClick = onAdd)
                    .padding(horizontal = 4.dp, vertical = 2.dp))
        }
        if (items.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            Row(Modifier.horizontalScroll(rememberScrollState())) {
                items.forEach { s ->
                    Box(Modifier.padding(end = 8.dp).clip(RoundedCornerShape(16.dp))
                        .background(Card2).padding(horizontal = 8.dp, vertical = 4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(s, fontSize = 11.sp, color = TextMain)
                            Text("  ✕", fontSize = 10.sp, color = Color(0xFFE5484D),
                                modifier = Modifier.clickable { onRemove(s) })
                        }
                    }
                }
            }
        }
    }
}

/** 副播音色横滑行（原版 ElVoiceCharacterRow：LazyRow + 每项「试听」pill） */
@Composable
private fun SlVoiceCharacterRow(
    voices: List<SoundLiveApi.Voice>,
    selectedId: Int,
    onSelect: (Int) -> Unit,
    onPreview: (SoundLiveApi.Voice) -> Unit,
) {
    if (voices.isEmpty()) {
        Text("暂无可用副播音色", fontSize = 11.sp, color = Ink3)
        return
    }
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
        voices.take(12).forEach { v ->
            Column(Modifier.padding(end = 6.dp).clip(RoundedCornerShape(10.dp))
                .background(if (selectedId == v.id) AccentSoft else Card2)
                .clickable { onSelect(v.id) }.padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Text(v.name.ifBlank { "音色 ${v.id}" }, fontSize = 11.sp,
                    color = if (selectedId == v.id) AccentDeep else TextMain, maxLines = 1)
                Text("试听", fontSize = 10.sp, color = Accent,
                    modifier = Modifier.clip(RoundedCornerShape(4.dp)).clickable { onPreview(v) }
                        .padding(horizontal = 4.dp, vertical = 1.dp))
            }
        }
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
