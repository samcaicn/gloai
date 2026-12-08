package com.tuptup.speech.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.tuptup.speech.data.MusicItem
import com.tuptup.speech.data.ScriptItem
import com.tuptup.speech.data.StudioLayer
import com.tuptup.speech.data.StudioRoom
import com.tuptup.speech.data.VoiceItem
import com.tuptup.speech.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

sealed class StudioSheet {
    object AddComponent : StudioSheet()
    object Background : StudioSheet()
    object Voice : StudioSheet()
    object Music : StudioSheet()
    object Duration : StudioSheet()
    object Reply : StudioSheet()
    object Popup : StudioSheet()
    object Platform : StudioSheet()
    object CanvasRatio : StudioSheet()
    object Timer : StudioSheet()
    object Rename : StudioSheet()
}

/**
 * 导播台功能弹窗集合。每一页对应真机上点开的实际界面：
 * 添加组件 / 选择背景图片 / 语音播放列表 / 背景音乐 / 直播时长 / 素材来源 /
 * 弹窗规则 / 平台 / 画布比例 / 定时发布 / 保存配置。
 */
@Composable
fun StudioSheetDialog(
    sheet: StudioSheet,
    room: StudioRoom,
    scripts: List<ScriptItem>,
    onRoom: (StudioRoom) -> Unit,
    onPick: (PickTarget, String) -> Unit,
    onMusic: (String, Int) -> Unit,
    onMusicVolume: (Int) -> Unit,
    onSpeak: (String) -> Unit,
    onCamera: () -> Unit,
    onDismiss: () -> Unit
) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    when (sheet) {
        StudioSheet.AddComponent -> BottomSheet("添加组件", onDismiss) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ComponentCard(Icons.Default.PhotoCamera, "相机") {
                    onCamera()
                    if (room.layers.any { it.type == "camera" }) { /* 已存在，真机同样只允许一个 */ }
                    else onRoom(room.copy(layers = (room.layers + StudioLayer(type = "camera", name = "相机1")).toMutableList()))
                    onDismiss()
                }
                ComponentCard(Icons.Default.Movie, "视频") { onPick(PickTarget.Layer("video"), "video/*") }
                ComponentCard(Icons.Default.Image, "图片/GIF") { onPick(PickTarget.Layer("image"), "image/*") }
                ComponentCard(Icons.Default.Face, "数字人") {
                    if (room.layers.any { it.type == "digital" }) { /* 只允许一个 */ }
                    else onRoom(room.copy(layers = (room.layers + StudioLayer(type = "digital", name = "数字人")).toMutableList()))
                    onDismiss()
                }
            }
        }

        StudioSheet.Background -> BottomSheet("选择背景图片", onDismiss) {
            SettingRow("默认") { onRoom(room.copy(backgroundPath = "")); onDismiss() }
            SettingRow("手机相册") { onPick(PickTarget.Background, "image/*") }
            // 贴片库：内置渐变背景，点击即用（真机导播台是素材库，这里先给 4 款常用底色）
            Text("贴片库", color = Muted, fontSize = 11.sp, modifier = Modifier.padding(start = 4.dp, top = 8.dp))
            Row(Modifier.fillMaxWidth().padding(top = 6.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    intArrayOf(0xFF1E3A5F.toInt(), 0xFF3D6B9E.toInt()),
                    intArrayOf(0xFF14432A.toInt(), 0xFF2E7D52.toInt()),
                    intArrayOf(0xFF5F2E1E.toInt(), 0xFF9E6B3D.toInt()),
                    intArrayOf(0xFF2E1E4F.toInt(), 0xFF5E4A9E.toInt())
                ).forEachIndexed { i, colors ->
                    val brush = androidx.compose.ui.graphics.Brush.verticalGradient(listOf(
                        androidx.compose.ui.graphics.Color(colors[0]),
                        androidx.compose.ui.graphics.Color(colors[1])))
                    Box(Modifier.weight(1f).height(44.dp).clip(RoundedCornerShape(10.dp))
                        .background(brush)
                        .border(1.dp, Color.White.copy(0.35f), RoundedCornerShape(10.dp))
                        .clickable {
                            val f = com.tuptup.speech.ui.StudioMediaHelper.saveGradientPatch(
                                ctx, colors, "patch_$i.png")
                            if (f != null) { onRoom(room.copy(backgroundPath = f)); onDismiss() }
                        })
                }
            }
        }

        StudioSheet.Voice -> VoiceSheet(room, scripts, onRoom, onSpeak, onDismiss)

        StudioSheet.Music -> MusicSheet(room, onRoom, onPick, onMusic, onMusicVolume, onDismiss)

        StudioSheet.Duration -> BottomSheet("设置直播时长", onDismiss) {
            var mode by remember { mutableStateOf(room.durationMode) }
            var hour by remember { mutableIntStateOf(room.customDurationMin / 60) }
            var minute by remember { mutableIntStateOf(room.customDurationMin % 60) }
            Column(Modifier.fillMaxWidth().background(Card2, RoundedCornerShape(12.dp)).padding(16.dp)) {
                RadioRow("选择素材时长", mode == "material") { mode = "material" }
                Text("素材播放完毕后直播结束；其他组件素材时长小于该时长时会循环播放。",
                    color = Muted, fontSize = 11.sp, modifier = Modifier.padding(start = 28.dp, bottom = 10.dp))
                RadioRow("自定义直播时长", mode == "custom") { mode = "custom" }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically) {
                    NumberPicker(hour, 0..23) { hour = it }
                    Text("时", color = TextMain, fontSize = 15.sp, modifier = Modifier.padding(horizontal = 12.dp))
                    NumberPicker(minute, 0..59) { minute = it }
                    Text("分", color = TextMain, fontSize = 15.sp, modifier = Modifier.padding(start = 12.dp))
                }
            }
            Spacer(Modifier.height(12.dp))
            PrimaryButton("确认") {
                onRoom(room.copy(durationMode = mode, customDurationMin = hour * 60 + minute))
                onDismiss()
            }
        }

        StudioSheet.Reply -> BottomSheet("选择素材来源", onDismiss) {
            SettingRow("本地素材", selected = room.replySource == "local") {
                onRoom(room.copy(replySource = "local")); onDismiss()
            }
            SettingRow("云端素材", selected = room.replySource == "cloud") {
                onRoom(room.copy(replySource = "cloud")); onDismiss()
            }
            Spacer(Modifier.height(10.dp))
            PrimaryButton("确认", onDismiss)
        }

        StudioSheet.Popup -> FullSheet("设置弹窗规则", onDismiss) {
            SwitchCard(
                "根据播放列表顺序弹出商品卡片",
                "按播放列表素材顺序映射商品讲解序号，播放到对应素材时自动弹出关联序号的商品卡片。",
                room.popupByList
            ) { onRoom(room.copy(popupByList = it)) }
            Spacer(Modifier.height(12.dp))
            SwitchCard(
                "自定义时间弹出商品卡片",
                "按直播时段映射商品讲解序号，在时间段时自动弹出关联序号的商品卡片。时间起点为开始直播算起。例如：00:00-01:00，表示开播后1小时内。",
                room.popupByTime
            ) { onRoom(room.copy(popupByTime = it)) }
            Spacer(Modifier.height(20.dp))
            PrimaryButton("确定", onDismiss)
        }

        StudioSheet.Platform -> BottomSheet("选择平台", onDismiss) {
            val platforms = listOf("全平台", "视频号", "抖音", "快手", "B站")
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(Card2)) {
                platforms.forEach { p ->
                    SettingRow(p, selected = room.platform == p) {
                        onRoom(room.copy(platform = p)); onDismiss()
                    }
                }
            }
        }

        StudioSheet.CanvasRatio -> BottomSheet("画布比例", onDismiss) {
            val ratios = listOf("9:16", "16:9", "1:1")
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ratios.forEach { r ->
                    FilterChip(selected = room.canvasRatio == r, onClick = {
                        onRoom(room.copy(canvasRatio = r)); onDismiss()
                    }, label = { Text(r, modifier = Modifier.padding(8.dp)) },
                        modifier = Modifier.weight(1f))
                }
            }
        }

        StudioSheet.Timer -> TimerSheet(room, onRoom, onDismiss)

        StudioSheet.Rename -> {
            var name by remember { mutableStateOf(room.name) }
            Dialog(onDismissRequest = onDismiss) {
                Surface(color = Card, shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.padding(20.dp)) {
                        Text("保存直播间配置", color = TextMain, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(14.dp))
                        OutlinedTextField(value = name, onValueChange = { name = it },
                            singleLine = true, label = { Text("直播间名称") },
                            modifier = Modifier.fillMaxWidth())
                        Spacer(Modifier.height(18.dp))
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            TextButton(onDismiss) { Text("取消") }
                            Spacer(Modifier.width(8.dp))
                            Button(onClick = { onRoom(room.copy(name = name.ifBlank { room.name })); onDismiss() }) {
                                Text("确定")
                            }
                        }
                    }
                }
            }
        }
    }
}

/** 语音页：播放列表来自快直播话术池，点击条目走我们自己的豆包 TTS */
@Composable
private fun VoiceSheet(
    room: StudioRoom,
    scripts: List<ScriptItem>,
    onRoom: (StudioRoom) -> Unit,
    onSpeak: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var addText by remember { mutableStateOf("") }
    val playList = room.voiceItems.ifEmpty {
        scripts.take(30).map { VoiceItem(id = it.id, text = it.text, fromScript = true) }.toMutableList()
    }
    BottomSheet("语音", onDismiss) {
        // 播放模式 + 音量（真机：顺序播放/随机播放 + 音量滑块 100）
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            FilterChip(selected = room.voiceOrder == "sequential", onClick = {
                onRoom(room.copy(voiceOrder = "sequential"))
            }, label = { Text("顺序播放", fontSize = 11.sp) })
            Spacer(Modifier.width(8.dp))
            FilterChip(selected = room.voiceOrder == "random", onClick = {
                onRoom(room.copy(voiceOrder = "random"))
            }, label = { Text("随机播放", fontSize = 11.sp) })
            Spacer(Modifier.width(12.dp))
            Icon(Icons.Default.VolumeUp, null, tint = TextMain, modifier = Modifier.size(18.dp))
            Slider(value = room.voiceVolume / 100f, onValueChange = {
                onRoom(room.copy(voiceVolume = (it * 100).roundToInt()))
            }, modifier = Modifier.weight(1f))
            Text("${room.voiceVolume}", color = Muted, fontSize = 11.sp)
        }
        Spacer(Modifier.height(10.dp))
        Text("播放列表", color = TextMain, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("素材来源：${if (room.replySource == "local") "本地话术池" else "云端素材"}",
                color = Muted, fontSize = 11.sp)
            Spacer(Modifier.weight(1f))
            TextButton(onClick = {
                if (playList.isNotEmpty()) {
                    val idx = if (room.voiceOrder == "random") (0 until playList.size).random() else 0
                    onSpeak(playList[idx].text)
                }
            }) { Text("▶ 试播", color = Accent) }
        }
        LazyColumn(Modifier.fillMaxWidth().heightIn(max = 320.dp)) {
            itemsIndexed(playList) { i, item ->
                Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Card2)
                    .clickable { onSpeak(item.text) }.padding(horizontal = 10.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.DragHandle, null, tint = Muted, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("${i + 1}", color = Muted, fontSize = 11.sp)
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text(item.text.take(26), color = TextMain, fontSize = 13.sp, maxLines = 1)
                        Text("03分21秒", color = Muted, fontSize = 10.sp)
                    }
                    IconButton(onClick = {
                        onRoom(room.copy(voiceItems = playList.filterIndexed { idx, _ -> idx != i }.toMutableList()))
                    }) { Icon(Icons.Default.Cancel, "删除", tint = Muted, modifier = Modifier.size(18.dp)) }
                }
                Spacer(Modifier.height(6.dp))
            }
        }
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(value = addText, onValueChange = { addText = it },
            label = { Text("自定义语音文本（加入播放列表）") },
            modifier = Modifier.fillMaxWidth(), maxLines = 2)
        Spacer(Modifier.height(8.dp))
        PrimaryButton("加入播放列表") {
            if (addText.isNotBlank()) {
                onRoom(room.copy(voiceItems = (playList + VoiceItem(text = addText.trim(), fromScript = false)).toMutableList()))
                addText = ""
            }
        }
    }
}

/** 背景音乐页：本地曲库，选择后独立循环播放，不抢 TTS 喇叭；音量独立于语音 */
@Composable
private fun MusicSheet(
    room: StudioRoom,
    onRoom: (StudioRoom) -> Unit,
    onPick: (PickTarget, String) -> Unit,
    onMusic: (String, Int) -> Unit,
    onMusicVolume: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    var volume by remember { mutableIntStateOf(room.musicVolume) }
    FullSheet("选择背景音乐", onDismiss) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = { onPick(PickTarget.Music, "audio/*") }) { Text("添加本地音乐") }
            Spacer(Modifier.width(12.dp))
            Text("音量", color = TextMain, fontSize = 12.sp)
            Slider(value = volume / 100f, onValueChange = {
                volume = (it * 100).roundToInt()
                onRoom(room.copy(musicVolume = volume))
                onMusicVolume(volume)   // 实时改音量，不重启播放
            }, modifier = Modifier.weight(1f))
        }
        Spacer(Modifier.height(12.dp))
        if (room.musicItems.isEmpty()) {
            Box(Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.Inventory2, null, tint = Ink3, modifier = Modifier.size(48.dp))
                    Text("暂无数据", color = Muted, fontSize = 14.sp)
                }
            }
        } else {
            LazyColumn(Modifier.fillMaxWidth().weight(1f)) {
                itemsIndexed(room.musicItems) { i, m ->
                    Row(Modifier.fillMaxWidth().clickable { onMusic(m.path, volume) }.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.MusicNote, null, tint = Accent)
                        Spacer(Modifier.width(10.dp))
                        Text(m.name, color = TextMain, fontSize = 13.sp, modifier = Modifier.weight(1f))
                        IconButton(onClick = {
                            onRoom(room.copy(musicItems = room.musicItems.filterIndexed { idx, _ -> idx != i }.toMutableList()))
                            onMusic("", volume)
                        }) { Icon(Icons.Default.Delete, "删除", tint = Muted) }
                    }
                }
            }
        }
        val totalMin = room.musicItems.sumOf { it.durationSec } / 60
        Text("共计${room.musicItems.size}首 可播放${totalMin}分钟", color = Muted, fontSize = 11.sp)
        Spacer(Modifier.height(8.dp))
        PrimaryButton("确定", onDismiss)
    }
}

@Composable
private fun TimerSheet(room: StudioRoom, onRoom: (StudioRoom) -> Unit, onDismiss: () -> Unit) {
    var hour by remember { mutableIntStateOf(9) }
    var minute by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(Card).padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text("定时发布", color = TextMain, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text("到点后自动进入开播，配置将按当前直播间保存。", color = Muted, fontSize = 11.sp)
        Spacer(Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            NumberPicker(hour, 0..23) { hour = it }
            Text(":", color = TextMain, fontSize = 18.sp, modifier = Modifier.padding(horizontal = 8.dp))
            NumberPicker(minute, 0..59) { minute = it }
        }
        if (room.timedStartAt > 0) {
            Spacer(Modifier.height(10.dp))
            Text("当前定时：" + SimpleDateFormat("MM-dd HH:mm", Locale.getDefault()).format(Date(room.timedStartAt)),
                color = AccentDeep, fontSize = 12.sp)
        }
        Spacer(Modifier.height(18.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(onClick = {
                onRoom(room.copy(timedStartAt = 0))
                onDismiss()
            }, modifier = Modifier.weight(1f)) {
                Text("取消定时")
            }
            Button(onClick = {
                val now = java.util.Calendar.getInstance()
                now.set(java.util.Calendar.HOUR_OF_DAY, hour)
                now.set(java.util.Calendar.MINUTE, minute)
                now.set(java.util.Calendar.SECOND, 0)
                if (now.timeInMillis < System.currentTimeMillis()) now.add(java.util.Calendar.DATE, 1)
                onRoom(room.copy(timedStartAt = now.timeInMillis))
                onDismiss()
            }, modifier = Modifier.weight(1f)) { Text("确定") }
        }
    }
}

// ---------- 通用布局组件 ----------

@Composable
private fun BottomSheet(title: String, onDismiss: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Column(
            Modifier.fillMaxWidth().wrapContentHeight().clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
                .background(Card).padding(16.dp).padding(bottom = 24.dp)
        ) {
            SheetTitle(title, onDismiss)
            Spacer(Modifier.height(14.dp))
            content()
        }
    }
}

@Composable
private fun FullSheet(title: String, onDismiss: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Column(Modifier.fillMaxWidth().fillMaxHeight(0.85f).clip(RoundedCornerShape(18.dp))
            .background(Card).padding(16.dp)) {
            SheetTitle(title, onDismiss)
            Spacer(Modifier.height(14.dp))
            content()
        }
    }
}

@Composable
private fun SheetTitle(title: String, onDismiss: () -> Unit) {
    Box(Modifier.fillMaxWidth()) {
        Text(title, color = TextMain, fontSize = 17.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center))
        IconButton(onClick = onDismiss, modifier = Modifier.align(Alignment.CenterEnd)) {
            Icon(Icons.Default.Close, "关闭", tint = Muted)
        }
    }
}

@Composable
private fun RowScope.ComponentCard(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    Column(Modifier.weight(1f).clip(RoundedCornerShape(14.dp)).background(Card2)
        .clickable { onClick() }.padding(vertical = 18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = label, tint = TextMain, modifier = Modifier.size(28.dp))
        Spacer(Modifier.height(8.dp))
        Text(label, color = TextMain, fontSize = 12.sp)
    }
}

@Composable
private fun SettingRow(label: String, selected: Boolean = false, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Card2)
        .clickable { onClick() }.padding(horizontal = 14.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Text(label, color = TextMain, fontSize = 14.sp, modifier = Modifier.weight(1f))
        if (selected) Icon(Icons.Default.CheckCircle, null, tint = Accent, modifier = Modifier.size(18.dp))
    }
    Spacer(Modifier.height(8.dp))
}

@Composable
private fun RadioRow(label: String, selected: Boolean, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable { onClick() }.padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically) {
        RadioButton(selected = selected, onClick = onClick)
        Text(label, color = TextMain, fontSize = 14.sp)
    }
}

@Composable
private fun SwitchCard(title: String, desc: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(Card2).padding(14.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, color = TextMain, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(desc, color = Muted, fontSize = 11.sp)
        }
        Spacer(Modifier.width(10.dp))
        Switch(checked = checked, onCheckedChange = onChange)
    }
}

@Composable
private fun NumberPicker(value: Int, range: IntRange, onChange: (Int) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = { if (value > range.first) onChange(value - 1) }) {
            Icon(Icons.Default.KeyboardArrowUp, null, tint = Muted)
        }
        Text("${value}".padStart(2, '0'), color = TextMain, fontSize = 20.sp,
            fontWeight = FontWeight.Bold, modifier = Modifier.widthIn(min = 44.dp))
        IconButton(onClick = { if (value < range.last) onChange(value + 1) }) {
            Icon(Icons.Default.KeyboardArrowDown, null, tint = Muted)
        }
    }
}

@Composable
private fun PrimaryButton(label: String, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth().height(44.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Accent),
        shape = RoundedCornerShape(22.dp)) { Text(label, color = Color.White, fontSize = 14.sp) }
}
