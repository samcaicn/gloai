package com.tuptup.speech.ui.soundlive

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuptup.speech.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

/** 快直播橙红视觉 token（品牌规范色板） */
object SlColors {
    val BrandLine = Color(0xFFFFE1D5)
    val HeroStart = Color(0xFFFF7A4D)
    val HeroEnd = Color(0xFFE8431A)
    val LogoStart = Color(0xFFFF8A5B)
    val LogoEnd = Color(0xFFE8431A)
    val OkSoft = Color(0xFFE8F8EE)
    val LiveSoft = Color(0xFFFFEEEE)
}

@Composable
fun SlBrandLogo(size: Dp = 72.dp) {
    Box(
        modifier = Modifier.size(size).clip(RoundedCornerShape(size * 0.28f))
            .background(Brush.linearGradient(listOf(SlColors.LogoStart, SlColors.LogoEnd))),
        contentAlignment = Alignment.Center
    ) {
        Icon(Icons.Default.FlashOn, contentDescription = "快直播", tint = Color.White,
            modifier = Modifier.size(size * 0.56f))
    }
}

@Composable
fun SlTopBar(title: String, onBack: (() -> Unit)? = null, right: (@Composable () -> Unit)? = null) {
    Row(
        modifier = Modifier.fillMaxWidth().height(56.dp).background(Card)
            .border(0.5.dp, Line).padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            Text("‹", fontSize = 28.sp, color = TextMain,
                modifier = Modifier.size(40.dp).clip(RoundedCornerShape(10.dp))
                    .clickable(onClick = onBack).wrapContentSize(Alignment.Center))
            Spacer(Modifier.width(4.dp))
        }
        Text(title, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = TextMain,
            modifier = Modifier.weight(1f))
        right?.invoke()
    }
}

@Composable
fun SlSectionTitle(text: String, modifier: Modifier = Modifier) {
    Row(modifier = modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(width = 3.dp, height = 14.dp).clip(RoundedCornerShape(2.dp)).background(Accent))
        Spacer(Modifier.width(7.dp))
        Text(text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextMain)
    }
}

@Composable
fun SlCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
            .background(Card).border(BorderStroke(0.5.dp, Line), RoundedCornerShape(14.dp))
            .padding(14.dp),
        content = content,
    )
}

@Composable
fun SlPrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true) {
    Button(onClick = onClick, enabled = enabled, modifier = modifier.fillMaxWidth().height(48.dp),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Color.White)
    ) { Text(text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold) }
}

@Composable
fun SlGhostButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(onClick = onClick, modifier = modifier.height(44.dp), shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = AccentSoft, contentColor = AccentDeep)
    ) { Text(text, fontSize = 13.sp, fontWeight = FontWeight.Medium) }
}

@Composable
fun SlChip(text: String, onClick: (() -> Unit)? = null, active: Boolean = false, modifier: Modifier = Modifier) {
    val bg = if (active) Accent else AccentSoft
    val fg = if (active) Color.White else AccentDeep
    Box(
        modifier = modifier.clip(RoundedCornerShape(14.dp)).background(bg)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = 10.dp, vertical = 5.dp),
        contentAlignment = Alignment.Center
    ) { Text(text, fontSize = 11.sp, color = fg, fontWeight = FontWeight.Medium) }
}

/** 音色头像网络图缓存：内存上限 64 张、单张解码限 192px，防列表滚动 OOM */
object SlVoiceImageCache {
    private val map = object : LinkedHashMap<String, Bitmap>(32, 0.75f, true) {
        override fun removeEldestEntry(e: MutableMap.MutableEntry<String, Bitmap>?) = size > 64
    }
    private val loading = HashSet<String>()
    private val client = OkHttpClient.Builder()
        .connectTimeout(8, TimeUnit.SECONDS).readTimeout(15, TimeUnit.SECONDS).build()

    fun get(url: String): Bitmap? = synchronized(map) { map[url] }

    /** 异步步进：成功后回调（主线程协程上下文），失败静默回退首字符 */
    suspend fun load(url: String, onLoaded: (Bitmap?) -> Unit) {
        get(url)?.let { onLoaded(it); return }
        if (!synchronized(loading) { loading.add(url) }) return
        try {
            val bmp = withContext(Dispatchers.IO) {
                runCatching {
                    val resp = client.newCall(Request.Builder().url(url).build()).execute()
                    if (!resp.isSuccessful) return@runCatching null
                    val bytes = resp.body?.bytes() ?: return@runCatching null
                    decodeSampled(bytes, 192)
                }.getOrNull()
            }
            if (bmp != null) synchronized(map) { map[url] = bmp }
            onLoaded(bmp)
        } catch (e: Exception) {
            Log.w("SlVoiceImageCache", "load failed: ${e.message}")
            onLoaded(null)
        } finally {
            synchronized(loading) { loading.remove(url) }
        }
    }

    private fun decodeSampled(bytes: ByteArray, maxPx: Int): Bitmap? {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
        var sample = 1
        while (bounds.outWidth / sample > maxPx * 2 || bounds.outHeight / sample > maxPx * 2) sample *= 2
        return BitmapFactory.decodeByteArray(bytes, 0, bytes.size,
            BitmapFactory.Options().apply { inSampleSize = sample })
    }
}

/**
 * 音色头像：优先网络图（服务端 avatar URL，无则显示默认图/首字符渐变底）。
 * 数据契约与 ealive `/api/ealive.voice_character/index` 的 avatar 字段一致。
 */
@Composable
fun SlVoiceAvatar(url: String, char: String, gold: Boolean = false, size: Dp = 44.dp) {
    var bmp by remember(url) { mutableStateOf(SlVoiceImageCache.get(url)) }
    LaunchedEffect(url) {
        if (bmp == null && url.isNotBlank()) SlVoiceImageCache.load(url) { loaded -> bmp = loaded }
    }
    Box(modifier = Modifier.size(size).clip(RoundedCornerShape(size / 2))
        .background(Brush.linearGradient(listOf(
            if (gold) Color(0xFFFFB020) else SlColors.LogoStart,
            if (gold) Color(0xFFFF7A4D) else SlColors.LogoEnd))),
        contentAlignment = Alignment.Center) {
        if (bmp != null) {
            Image(bitmap = bmp!!.asImageBitmap(), contentDescription = null,
                modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        } else {
            Text(char.take(1).ifBlank { "声" }, color = Color.White,
                fontSize = (size.value * 0.36f).sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun SlAvatar(char: String, gold: Boolean = false, size: Dp = 44.dp) {
    val start = if (gold) Color(0xFFFFB020) else SlColors.LogoStart
    val end = if (gold) Color(0xFFFF7A4D) else SlColors.LogoEnd
    Box(modifier = Modifier.size(size).clip(RoundedCornerShape(size / 2))
        .background(Brush.linearGradient(listOf(start, end))),
        contentAlignment = Alignment.Center
    ) { Text(char.take(1).ifBlank { "快" }, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
}

@Composable
fun SlKeyValue(label: String, value: String, valueColor: Color = Muted, onClick: (() -> Unit)? = null) {
    Row(modifier = Modifier.fillMaxWidth()
        .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
        .padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, fontSize = 13.sp, color = TextMain)
        Spacer(Modifier.weight(1f))
        Text(value, fontSize = 12.sp, color = valueColor, maxLines = 1, overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(start = 8.dp))
    }
}

@Composable
fun SlHero(title: String, subtitle: String) {
    Column(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp))
        .background(Brush.linearGradient(listOf(SlColors.HeroStart, SlColors.HeroEnd))).padding(18.dp)
    ) {
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
        Spacer(Modifier.height(6.dp))
        Text(subtitle, fontSize = 12.sp, color = Color.White.copy(alpha = 0.92f), lineHeight = 19.sp)
    }
}

/**
 * 网络音频试听条：播放服务返回的 demo_url（wav/mp3/m4a）。
 * 自带准备/播放/暂停/完成/失败状态、进度条与时长；url 为空时给兜底文案。
 */
@Composable
fun SlAudioBar(
    url: String,
    title: String = "试听",
    modifier: Modifier = Modifier,
    height: Dp = 52.dp,
    autoPlay: Boolean = false,
) {
    if (url.isBlank()) {
        Row(modifier = modifier.fillMaxWidth().height(height).clip(RoundedCornerShape(12.dp))
            .background(Card2).border(BorderStroke(0.5.dp, Line), RoundedCornerShape(12.dp))
            .padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("♪", fontSize = 15.sp, color = Ink3)
            Spacer(Modifier.width(8.dp))
            Text("该音色暂无试听音频", fontSize = 12.sp, color = Ink3)
        }
        return
    }
    var player by remember { mutableStateOf<android.media.MediaPlayer?>(null) }
    // 0=待播 1=播放中 2=已暂停 3=出错
    var state by remember { mutableIntStateOf(0) }
    var pos by remember { mutableIntStateOf(0) }
    var dur by remember { mutableIntStateOf(0) }

    // 懒加载：列表里每个音色一条，只有点击「播放」才真正建播放器，避免整屏并发缓冲。
    fun obtain(): android.media.MediaPlayer? {
        player?.let { return it }
        val mp = android.media.MediaPlayer()
        return try {
            mp.setAudioAttributes(android.media.AudioAttributes.Builder()
                .setUsage(android.media.AudioAttributes.USAGE_MEDIA)
                .setContentType(android.media.AudioAttributes.CONTENT_TYPE_SPEECH).build())
            mp.setDataSource(url)
            mp.setOnPreparedListener { p ->
                dur = p.duration.coerceAtLeast(0)
                p.start()
                state = 1
            }
            mp.setOnCompletionListener { p -> state = 2; runCatching { p.seekTo(0) }; pos = 0 }
            mp.setOnErrorListener { _, what, extra -> state = 3; Log.w("SlAudioBar", "play error $what/$extra"); true }
            mp.prepareAsync()
            player = mp
            mp
        } catch (e: Exception) {
            state = 3
            Log.w("SlAudioBar", "prepare failed: ${e.message}")
            runCatching { mp.release() }
            null
        }
    }

    DisposableEffect(url) {
        onDispose {
            player?.let { runCatching { it.stop() }; runCatching { it.release() } }
            player = null
        }
    }

    // 克隆刚完成时自动播一次；普通列表项默认静默等待点击
    LaunchedEffect(url, autoPlay) { if (autoPlay && url.isNotBlank()) obtain() }

    LaunchedEffect(state) {
        while (state == 1) {
            pos = runCatching { player?.currentPosition ?: 0 }.getOrDefault(0)
            kotlinx.coroutines.delay(200)
        }
    }

    Row(modifier = modifier.fillMaxWidth().height(height).clip(RoundedCornerShape(12.dp))
        .background(if (state == 3) SlColors.LiveSoft else AccentSoft)
        .border(BorderStroke(0.5.dp, if (state == 3) Color(0xFFE8A9A0) else Line), RoundedCornerShape(12.dp))
        .padding(horizontal = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(32.dp).clip(RoundedCornerShape(16.dp)).background(Accent)
            .clickable {
                val p = obtain() ?: return@clickable
                try {
                    when (state) {
                        1 -> { p.pause(); state = 2 }
                        2 -> { p.start(); state = 1 }
                        else -> { p.seekTo(0); p.start(); state = 1 }
                    }
                } catch (e: Exception) { state = 3 }
            }, contentAlignment = Alignment.Center) {
            Text(if (state == 1) "❚❚" else "▶", fontSize = 11.sp, color = Color.White,
                fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(9.dp))
        Column(Modifier.weight(1f)) {
            Text(if (state == 3) "$title · 播放失败" else title, fontSize = 12.sp,
                color = if (state == 3) Color(0xFFD94F3D) else AccentDeep,
                fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(4.dp))
            Box(Modifier.fillMaxWidth().height(3.dp).clip(RoundedCornerShape(3.dp))
                .background(Color.White.copy(alpha = 0.75f))) {
                val ratio = if (dur > 0) (pos.toFloat() / dur).coerceIn(0f, 1f) else 0f
                Box(Modifier.fillMaxWidth(ratio).height(3.dp).background(Accent))
            }
        }
        Spacer(Modifier.width(8.dp))
        Text(formatMs(pos), fontSize = 10.sp, color = Muted)
    }
}

private fun formatMs(ms: Int): String {
    val s = (ms.coerceAtLeast(0)) / 1000
    return "%d:%02d".format(s / 60, s % 60)
}

@Composable
fun SlField(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    minHeight: Dp = 46.dp,
    mono: Boolean = false,
) {
    OutlinedTextField(
        value = value, onValueChange = onValueChange,
        placeholder = { Text(hint, fontSize = 12.sp, color = Ink3) },
        singleLine = singleLine,
        modifier = modifier.fillMaxWidth().heightIn(min = minHeight),
        shape = RoundedCornerShape(10.dp),
        textStyle = androidx.compose.ui.text.TextStyle(
            fontSize = 13.sp, color = TextMain,
            fontFamily = if (mono) androidx.compose.ui.text.font.FontFamily.Monospace else null,
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Accent, unfocusedBorderColor = Line,
            focusedContainerColor = Card2, unfocusedContainerColor = Card2, cursorColor = Accent,
        ),
    )
}
