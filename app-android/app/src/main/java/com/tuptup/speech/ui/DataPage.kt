package com.tuptup.speech.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.ui.draw.clip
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuptup.speech.data.Product
import com.tuptup.speech.data.Settings
import java.text.SimpleDateFormat
import java.util.*

// 与 HomePage 同款配色
private val DGreen = Color(0xFF07C160)
private val DLime = Color(0xFFC7FF3D)
private val DCard = Color(0xFF14151F)
private val DCard2 = Color(0xFF1B1D29)
private val DLine = Color(0xFF252836)
private val DTx = Color(0xFFE9ECF2)
private val DSub = Color(0xFF8C8A9A)

@Composable
fun DataPage(mod: Modifier, ui: UiState, settings: Settings, products: List<Product>, onTab: (Int) -> Unit) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val cs = remember { com.tuptup.speech.ui.ConnectState(ctx) }
    var connected by remember { mutableStateOf(cs.connected) }
    val scroll = rememberScrollState()
    var toast by remember { mutableStateOf<String?>(null) }
    if (toast != null) LaunchedEffect(toast) { kotlinx.coroutines.delay(1600); toast = null }

    Column(mod.fillMaxSize().verticalScroll(scroll).background(Color(0xFF08080F))) {
        Spacer(Modifier.height(14.dp))
        Row(Modifier.padding(horizontal = 18.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("02", color = DGreen, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(10.dp))
            Text("数据中心", color = DTx, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        }
        Text("本机实时运行状态，数据仅保存在此设备。", color = DSub, fontSize = 12.sp,
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 6.dp))
        Spacer(Modifier.height(10.dp))

        // 概览四宫格
        Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            DataTile("接入平台", connected.size.toString(), "CH", DGreen, Modifier.weight(1f))
            DataTile("已生成话术", ui.lines.size.toString(), "条", DLime, Modifier.weight(1f))
        }
        Spacer(Modifier.height(10.dp))
        Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            DataTile("商品条目", products.size.toString(), "项", Color(0xFF5B8CFF), Modifier.weight(1f))
            DataTile("决策模型", if (ui.jevReady) "就绪" else "规则", ui.jevProvider.take(6), DGreen, Modifier.weight(1f))
        }
        Spacer(Modifier.height(18.dp))

        // 运行状态
        SectionTitle("运行状态", "LIVE STATUS")
        Card {
            StatusRow("系统状态", ui.status, ui.generating)
            Divider(color = DLine)
            StatusRow("实时上下文", if (ui.context != null) "已获取 · ${ui.context!!.time}" else "未获取", ui.context != null)
            Divider(color = DLine)
            StatusRow("文本 API", if (settings.apiConfigured) "已配置 ${settings.apiModel}" else "未配置（走本地模板）", settings.apiConfigured)
            Divider(color = DLine)
            StatusRow("端侧决策", if (ui.jevReady) "ON · ${ui.jevProvider}" else "规则降级", ui.jevReady)
            Divider(color = DLine)
            StatusRow("语音播讲", if (ui.playingIndex >= 0) "播讲中" else "空闲", ui.playingIndex >= 0)
        }

        // 实时上下文详情
        ui.context?.let { c ->
            Spacer(Modifier.height(16.dp))
            SectionTitle("实时上下文", "CONTEXT")
            Card {
                InfoLine("天气", c.weather)
                InfoLine("热点", c.hotspots)
                InfoLine("更新时间", c.time)
            }
        }

        // 决策信息
        ui.decision?.let { d ->
            Spacer(Modifier.height(16.dp))
            SectionTitle("最近决策", "JEV DECISION")
            Card {
                InfoLine("策略 ID", d.selectedId)
                InfoLine("置信度", "${(d.confidence * 100).toInt()}%")
                InfoLine("推理模式", d.mode)
                InfoLine("耗时", "${d.latencyMs} ms")
            }
        }

        // 数据管理
        Spacer(Modifier.height(16.dp))
        SectionTitle("数据管理", "DATA")
        Card {
            val items = listOf(
                "平台接入" to Icons.Default.Link,
                "店铺信息" to Icons.Default.Store,
                "商品库" to Icons.Default.Inventory2,
                "音色设置" to Icons.Default.VolumeUp,
                "系统设置" to Icons.Default.Settings
            )
            items.forEachIndexed { i, (label, icon) ->
                Row(Modifier.fillMaxWidth().clickable {
                    when (label) {
                        "平台接入" -> onTab(0)
                        "店铺信息" -> toast = "请在首页工具中进入"
                        "商品库" -> toast = "请在首页工具中进入"
                        "音色设置" -> onTab(4)
                        "系统设置" -> onTab(4)
                    }
                }.padding(vertical = 13.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(icon, contentDescription = label, tint = DGreen, modifier = Modifier.size(19.dp))
                    Spacer(Modifier.width(14.dp))
                    Text(label, color = DTx, fontSize = 14.sp, modifier = Modifier.weight(1f))
                    Text("›", color = DSub, fontSize = 18.sp)
                }
                if (i < items.size - 1) Divider(color = DLine)
            }
        }

        val now = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())
        Text("本机时间 $now · 数据不上传", color = Color(0xFF4A4E5C), fontSize = 10.sp,
            modifier = Modifier.fillMaxWidth().padding(vertical = 18.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        Spacer(Modifier.height(70.dp))
    }
    if (toast != null) {
        Box(Modifier.fillMaxSize().padding(bottom = 90.dp), contentAlignment = Alignment.BottomCenter) {
            Box(Modifier.clip(RoundedCornerShape(20.dp)).background(Color(0xFF2A2F3A)).padding(10.dp, 18.dp)) {
                Text(toast!!, color = DTx, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun DataTile(label: String, value: String, unit: String, color: Color, mod: Modifier) {
    Column(mod.clip(RoundedCornerShape(14.dp)).background(DCard).border(1.dp, DLine, RoundedCornerShape(14.dp))
        .padding(16.dp)) {
        Text(label, color = DSub, fontSize = 11.sp)
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Text(value, color = color, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(4.dp))
            Text(unit, color = DSub, fontSize = 11.sp, modifier = Modifier.padding(bottom = 3.dp))
        }
    }
}

@Composable
private fun SectionTitle(title: String, en: String) {
    Row(Modifier.padding(horizontal = 18.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.width(3.dp).height(16.dp).background(DGreen))
        Spacer(Modifier.width(8.dp))
        Text(title, color = DTx, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.weight(1f))
        Text(en, color = DSub, fontSize = 10.sp)
    }
}

@Composable
private fun Card(content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.padding(horizontal = 16.dp).fillMaxWidth()
        .clip(RoundedCornerShape(14.dp)).background(DCard2)
        .border(1.dp, DLine, RoundedCornerShape(14.dp)).padding(14.dp), content = content)
}

@Composable
private fun StatusRow(label: String, value: String, ok: Boolean) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(6.dp).clip(RoundedCornerShape(3.dp)).background(if (ok) DGreen else DSub))
        Spacer(Modifier.width(10.dp))
        Text(label, color = DSub, fontSize = 12.sp, modifier = Modifier.weight(1f))
        Text(value, color = if (ok) DTx else DSub, fontSize = 12.sp,
            maxLines = 1, modifier = Modifier.weight(1.4f))
    }
}

@Composable
private fun InfoLine(label: String, value: String) {
    Column(Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
        Text(label, color = DSub, fontSize = 11.sp)
        Text(value, color = DTx, fontSize = 12.sp, modifier = Modifier.padding(top = 3.dp))
    }
}
