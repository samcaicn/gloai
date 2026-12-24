package com.tuptup.speech.ui.soundlive

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuptup.speech.data.Platforms
import com.tuptup.speech.data.Settings
import com.tuptup.speech.ui.theme.*

/**
 * 「直播」tab —— 直播平台页。
 *
 * 按反编译原版 com.metal.ealive.feature.live.LivePlatformScreen（docs/live-platform-page 下同名 smali）复刻：
 *  - 全部平台（[Platforms.ALL]）以 3 列网格平铺（原版 `List.chunked(3)` + Row）
 *  - 每项 = 平台图标位 + 平台名；原版用各平台 drawable，本工程未随附这些资源，用平台名首字色块占位
 *  - 点击平台 = 直接进该平台的登录页（原版点击后经 navigator 进入平台授权/登录流程），
 *    登录能力复用 [com.tuptup.speech.ui.LoginSheet]（内嵌 WebView + 桌面 UA + cookie 自动保存）。
 */
@Composable
fun SlLivePlatformPage(
    settings: Settings,
    modifier: Modifier = Modifier,
    onPick: (String) -> Unit,
) {
    val all = remember { Platforms.ALL }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp)
    ) {
        Spacer(Modifier.height(6.dp))
        Text("直播平台", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TextMain)
        Spacer(Modifier.height(4.dp))
        Text("点平台完成登录 · 登录后到「快直播」开始采集评论并语音播讲",
            fontSize = 11.sp, color = Muted)
        Spacer(Modifier.height(14.dp))

        // 原版：列表 chunked(3) 逐行排布，行内 3 列等宽
        all.chunked(3).forEach { row ->
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                row.forEach { p ->
                    val done = settings.isPlatformLoggedIn(p.name)
                    Column(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(16.dp))
                            .background(Card)
                            .clickable { onPick(p.name) }
                            .padding(vertical = 14.dp, horizontal = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box {
                            Surface(color = platformTint(p.name), shape = RoundedCornerShape(12.dp)) {
                                Text(
                                    p.label.take(1), color = Color.White, fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold, textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp)
                                )
                            }
                            if (done) {
                                Box(
                                    Modifier.align(Alignment.TopEnd).size(14.dp)
                                        .background(Success, RoundedCornerShape(7.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.Check, null, tint = Color.White,
                                        modifier = Modifier.size(9.dp))
                                }
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(
                            p.label, color = TextMain, fontSize = 12.sp,
                            fontWeight = FontWeight.Bold, maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            if (done) "已登录" else "未登录",
                            color = if (done) Success else Ink3, fontSize = 10.sp
                        )
                    }
                }
                // 最后一行不足 3 个时占位，保持列宽一致
                repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
            }
            Spacer(Modifier.height(10.dp))
        }

        Spacer(Modifier.height(6.dp))
        Text("登录在该平台自己的网页里完成，登录态自动保存；视频号需用桌面版微信扫码。",
            fontSize = 11.sp, color = Muted)
        Spacer(Modifier.height(16.dp))
    }
}

/** 与登录页同口径的平台底色（原版为各平台 drawable，这里用品牌近似色） */
private fun platformTint(name: String): Color = when {
    name.contains("视频号") -> Color(0xFF16A34A)
    name.contains("抖音") -> Color(0xFF181A1F)
    name.contains("快手") -> Color(0xFFFF6B2C)
    name.contains("B站") -> Color(0xFFFF6699)
    name.contains("淘宝") -> Color(0xFFFF6A00)
    name.contains("小红书") -> Color(0xFFFF2E4D)
    name.contains("拼多多") -> Color(0xFFE22E1F)
    name.contains("京东") -> Color(0xFFE1251B)
    else -> Accent
}
