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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuptup.speech.data.CommentHistory
import com.tuptup.speech.device.DeviceAuth
import com.tuptup.speech.ui.MainViewModel
import com.tuptup.speech.ui.UiState
import com.tuptup.speech.ui.theme.*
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
                    clonedVoice = data.optString("voice")
                    saveName = "我的${dialect}音色"
                    note = "克隆已就绪，满意后再保存"
                } else note = msg.ifBlank { "克隆失败，请重试" }
            }
        }, enabled = !busy)
        if (note.isNotBlank()) {
            Spacer(Modifier.height(8.dp))
            Text(note, fontSize = 12.sp, color = if (trialToken.isNotBlank()) Success else Muted)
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
    var busy by remember { mutableStateOf(false) }

    fun doSave() {
        if (title.isBlank()) { Toast.makeText(ctx, "请填写模型名称", Toast.LENGTH_SHORT).show(); return }
        busy = true
        scope.launch {
            val t = SoundLiveApi.Talent(talentId, title.trim(), content, voiceId, faq, guide, popup)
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
        SlSectionTitle("分段话术 / 内容")
        SlField(content, { content = it }, "每行一段直播话术", singleLine = false, minHeight = 100.dp)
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
    var speaking by remember { mutableStateOf(true) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("直播中", onBack, right = { SlChip("● 推流中") })
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.fillMaxWidth().height(150.dp).clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF22252B)), contentAlignment = Alignment.Center) {
            Text("抖音直播画面", fontSize = 12.sp, color = Color(0xFF888C96))
            SlChip("● LIVE", modifier = Modifier.align(Alignment.TopStart).padding(9.dp))
            Text("分屏 2/3", fontSize = 10.sp, color = Color.White,
                modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp)
                    .clip(RoundedCornerShape(6.dp)).background(Color(0x88000000))
                    .padding(horizontal = 7.dp, vertical = 3.dp))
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

/** 开播设置（LiveSetupNavKey） */
@Composable
internal fun SlLiveSetupPage(vm: MainViewModel, onBack: () -> Unit, onStartLive: () -> Unit) {
    val ctx = LocalContext.current
    var platform by remember { mutableStateOf("抖音") }
    var autoReply by remember { mutableStateOf(true) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)) {
        SlTopBar("直播设置", onBack)
        Spacer(Modifier.height(10.dp))
        SlSectionTitle("直播平台")
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            listOf("抖音" to "抖", "快手" to "快", "小红书" to "红", "淘宝" to "淘").forEach { (name, ch) ->
                Column(
                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(14.dp))
                        .background(if (platform == name) AccentSoft else Card)
                        .border(BorderStroke(if (platform == name) 1.dp else 0.5.dp,
                            if (platform == name) Accent else Line), RoundedCornerShape(14.dp))
                        .clickable { platform = name }.padding(vertical = 14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(ch, fontSize = 18.sp, color = if (platform == name) Accent else Muted)
                    Spacer(Modifier.height(3.dp))
                    Text(if (platform == name) "$name ✓" else name, fontSize = 11.sp,
                        color = if (platform == name) AccentDeep else TextMain)
                }
            }
        }
        Spacer(Modifier.height(14.dp))
        SlSectionTitle("开播参数")
        SlCard {
            SlKeyValue("直播平台", platform)
            SlKeyValue("评论自动回复", if (autoReply) "已开启" else "已关闭",
                valueColor = if (autoReply) Success else Muted, onClick = { autoReply = !autoReply })
            SlKeyValue("分段话术延时", "3 秒")
            SlKeyValue("平台登录", "在内嵌 WebView 中登录 ›", onClick = {
                Toast.makeText(ctx, "请在「直播助手 → 平台登录」中完成平台后台登录", Toast.LENGTH_SHORT).show()
            })
        }
        Spacer(Modifier.height(14.dp))
        SlPrimaryButton("保存设置", onClick = {
            vm.setPlatformTag(platform)
            Toast.makeText(ctx, "已保存：$platform", Toast.LENGTH_SHORT).show()
            onStartLive()
        })
        Spacer(Modifier.height(24.dp))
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

/** 日志 / 评论明细（LogManagerNavKey、LogDetailNavKey） */
@Composable
internal fun SlLogManagerPage(vm: MainViewModel, onBack: () -> Unit) {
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
                SlCard(Modifier.padding(bottom = 8.dp)) {
                    Text("${h.user.ifBlank { "观众" }}：${h.text}", fontSize = 13.sp, fontWeight = FontWeight.Medium)
                    if (!h.reply.isNullOrBlank()) {
                        Spacer(Modifier.height(4.dp))
                        Text("主播助手：${h.reply}", fontSize = 12.sp, color = AccentDeep)
                    }
                    Spacer(Modifier.height(3.dp))
                    Text(java.text.SimpleDateFormat("MM-dd HH:mm:ss", java.util.Locale.getDefault())
                        .format(java.util.Date(h.ts)), fontSize = 10.sp, color = Ink3)
                }
            }
            item { Spacer(Modifier.height(20.dp)) }
        }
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
