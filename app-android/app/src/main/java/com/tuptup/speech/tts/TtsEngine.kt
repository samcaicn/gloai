package com.tuptup.speech.tts

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.MediaPlayer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import com.tuptup.speech.data.Settings
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.net.URLEncoder
import java.util.Locale
import java.util.concurrent.TimeUnit

/**
 * 播讲引擎：优先系统离线 TTS；系统无引擎/无中文数据时自动切在线合成（百度翻译 TTS）。
 * 两条路都必须回调 onDone，否则 UI 的“播放中”会卡住。
 */
class TtsEngine private constructor(private val ctx: Context) {
    private val settings = Settings(ctx.applicationContext)
    val local = ZipVoiceEngine(ctx.applicationContext)
    /** 本地硬件加速兜底：NNAPI 走 GPU/NPU/DSP（mt6835 无独立 GPU EP，NNAPI 是唯一通路） */
    val anchor = AnchorVoiceEngine(ctx.applicationContext, provider = "nnapi")
    /** NNAPI 不可用时的纯 CPU 兜底 */
    private val anchorCpu = AnchorVoiceEngine(ctx.applicationContext, provider = "cpu")
    /** 豆包语音合成 2.0（云端神经音色 + 情绪指令 + 声音复刻） */
    val doubao = DoubaoTtsEngine(ctx.applicationContext)

    companion object {
        @Volatile private var instance: TtsEngine? = null
        /** 应用级单例：Activity 退出/旋转不重建播讲引擎，队列与媒体播放器得以延续 */
        fun get(ctx: Context): TtsEngine = instance ?: synchronized(this) {
            instance ?: TtsEngine(ctx.applicationContext).also { instance = it }
        }

        private const val TAG = "TuptupTTS"
        private const val SYSTEM_ENGINE = "com.yuemeng.speechsuite" // 本机预装讯飞语萌
        private const val ONLINE_TTS = "https://fanyi.baidu.com/gettts?lan=zh&spd=5&source=web&text="
        private val ZH_LOCALES = listOf(
            Locale.SIMPLIFIED_CHINESE,
            Locale.forLanguageTag("zh-CN"),
            Locale.forLanguageTag("zho-CN")
        )

        /** 端侧录音音色分析：RMS 响度 + 过零率→音高近似 */
        fun analyze(pcm: ShortArray, sampleRate: Int): Pair<Float, Float> {
            var zcr = 0; var energy = 0.0; var count = 0
            val step = maxOf(1, pcm.size / 20000)
            var prev = 0
            for (i in pcm.indices step step) {
                val v = pcm[i].toInt()
                if (i > 0 && ((prev < 0) != (v < 0))) zcr++
                energy += v * v; count++; prev = v
            }
            val z = zcr.toFloat() / maxOf(1, count)
            val rms = kotlin.math.sqrt(energy / maxOf(1, count)).toFloat() / 32768f
            val pitch = (0.7f + z * 18f).coerceIn(0.6f, 1.8f)
            val volume = (0.8f + rms * 3f).coerceIn(0.6f, 1.4f)
            return pitch to volume
        }
    }

    // 合成结果缓存：话术/欢迎语/同一句评论重复播讲时直接回放，省掉几百毫秒到数秒的推理。
    // 音频落盘到 filesDir/tts_audio（持久目录，系统不清、重启不丢），文件名 = md5(引擎+音色+语速+文本)，
    // 跨启动按文件名直接命中 → 已合成过的话术随机重播不再请求 API。
    // wavCache 只是会话内索引（LRU），淘汰时不删磁盘文件。
    private val audioCacheDir = File(ctx.filesDir, "tts_audio").apply { mkdirs() }

    private val wavCache = object : LinkedHashMap<String, File>(64, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, File>?): Boolean = size > 200
    }

    init { pruneDiskCache() }

    /** 磁盘缓存上限保护：超过 400 个文件时删最旧的，防止无限膨胀 */
    private fun pruneDiskCache(maxFiles: Int = 400) {
        try {
            val files = audioCacheDir.listFiles() ?: return
            if (files.size <= maxFiles) return
            files.sortedBy { it.lastModified() }.take(files.size - maxFiles)
                .forEach { try { it.delete() } catch (_: Exception) {} }
            Log.d(TAG, "audio cache pruned to $maxFiles, total=${audioCacheDir.listFiles()?.size}")
        } catch (_: Exception) {}
    }

    private fun md5(s: String): String =
        java.security.MessageDigest.getInstance("MD5").digest(s.toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it) }

    private fun cacheFile(key: String): File = File(audioCacheDir, md5(key) + ".mp3")

    /** 两级查找：会话索引 → 磁盘确定性文件名（跨启动恢复） */
    private fun lookupCache(key: String): File? {
        synchronized(wavCache) { wavCache[key] }?.let { if (it.exists()) return it }
        val f = cacheFile(key)
        if (f.exists() && f.length() > 100) {
            synchronized(wavCache) { wavCache[key] = f }
            Log.d(TAG, "cache hit from disk: ${f.name}")
            return f
        }
        return null
    }

    private var tts: TextToSpeech? = null
    private var ready = false
    private var mediaPlayer: MediaPlayer? = null
    private val client = OkHttpClient.Builder().connectTimeout(8, TimeUnit.SECONDS)
        .readTimeout(12, TimeUnit.SECONDS).callTimeout(20, TimeUnit.SECONDS).build()
    /** 应用级作用域：不随 ViewModel/Activity 销毁而取消，锁屏后台也能把合成与播放跑完 */
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    var speed: Float = 1.0f
    var pitch: Float = 1.0f

    private val _voices = MutableStateFlow<List<android.speech.tts.Voice>>(emptyList())
    val voicesState: StateFlow<List<android.speech.tts.Voice>> = _voices.asStateFlow()

    private val _engine = MutableStateFlow("未初始化")
    val engineState: StateFlow<String> = _engine.asStateFlow()

    fun init(onReady: (Boolean) -> Unit) {
        bind(SYSTEM_ENGINE) { ok ->
            if (!ok) {
                Log.w(TAG, "engine $SYSTEM_ENGINE unavailable, trying system default")
                tts?.shutdown(); tts = null
                bind(null, onReady)
            } else onReady(ok)
        }
    }

    private fun bind(engine: String?, onBound: (Boolean) -> Unit) {
        try {
            val listener = TextToSpeech.OnInitListener { status ->
                val inst = tts
                var ok = status == TextToSpeech.SUCCESS && inst != null
                var langResult = TextToSpeech.ERROR
                if (ok) {
                    for (loc in ZH_LOCALES) {
                        langResult = inst!!.setLanguage(loc)
                        if (langResult != TextToSpeech.LANG_MISSING_DATA &&
                            langResult != TextToSpeech.LANG_NOT_SUPPORTED) break
                    }
                    ok = langResult != TextToSpeech.LANG_MISSING_DATA &&
                         langResult != TextToSpeech.LANG_NOT_SUPPORTED
                }
                ready = ok
                _voices.value = inst?.voices?.filter {
                    it.locale.language.startsWith("zh", true)
                }?.toList() ?: emptyList()
                _engine.value = if (ok) "默认音色 · ${_voices.value.size} 种可选" else "默认音色"
                Log.d(TAG, "bind engine=$engine status=$status lang=$langResult ready=$ok voices=${_voices.value.size}")
                onBound(ok)
            }
            tts = if (engine == null) TextToSpeech(ctx, listener) else TextToSpeech(ctx, listener, engine)
        } catch (e: Exception) {
            Log.w(TAG, "bind($engine) threw: ${e.message}")
            ready = false
            _engine.value = "默认音色"
            onBound(false)
        }
    }

    fun voices(): List<android.speech.tts.Voice> = _voices.value

    /** 统一入口：我的声音 → 豆包云克隆 → 豆包2.0(默认) → 百度在线 → 端侧/系统兜底 */
    fun speak(text: String, voice: android.speech.tts.Voice?, stylePitch: Float = 1f, onDone: (() -> Unit)? = null) {
        // 暂停中：丢弃新播讲任务（直播语义，不积压），只静默等待恢复
        if (_paused.value) {
            Log.d(TAG, "paused, drop: ${text.take(20)}")
            onDone?.invoke()
            return
        }
        // 本机克隆音要「参考音频 + 对应文本」齐全才自然；缺一样就不走克隆。
        val cloneReady = settings.useLocalVoice && local.hasReference() && settings.localRefText.isNotBlank()
        if (cloneReady) {
            speakZipVoice(text, voice, stylePitch, onDone)
            return
        }
        // 豆包云克隆：音色页选「豆包克隆」且已上传参考音得到 speaker_id
        if (settings.voiceMode == "doubao_clone" && settings.doubaoCloneSpeaker.isNotBlank()) {
            speakDoubao(text, voice, stylePitch, onDone, useClone = true)
            return
        }
        // 豆包 3.0/2.0：6 个汉字音色 + 情感标签，音质/语气远好于百度机械音。
        // 密钥无效(401)/未开通服务时自动降级百度在线 → 端侧，不影响播讲。
        if (settings.doubaoEnabled) {
            speakDoubao(text, voice, stylePitch, onDone, useClone = false)
            return
        }
        speakOnline(text, onDone) {
            if (anchor.isDownloaded) speakAnchor(text, voice, stylePitch, onDone)
            else speakLocal(text, voice, stylePitch, onDone)
        }
    }

    /**
     * 服务端复刻音色播讲（官方库 37 款 + 会员克隆，均存 ali_voice_id）：
     * POST kuai-zhibo.pages.dev/api/tts（DeviceAuth token），返回 wav/mp3。
     * 缓存 key 带 voiceId，换音色不会串音；失败自动降级默认引擎。
     */
    fun speakKzb(text: String, voiceId: String, onDone: (() -> Unit)? = null) {
        val cacheKey = "kz|$voiceId|${"%.2f".format(speed)}|$text"
        val cached = lookupCache(cacheKey)
        if (cached != null) {
            releasePlayer()
            _engine.value = "复刻音色 · 播讲中（缓存）"
            playFile(cached, "复刻音色", onDone)
            return
        }
        releasePlayer()
        _engine.value = "复刻音色合成中…"
        scope.launch {
            val out = File(ctx.cacheDir, "tts_kzb.bin")
            val err = withContext(Dispatchers.IO) { doubao.kzbTts(text, voiceId, out) }
            if (err == null) {
                withContext(Dispatchers.Main) {
                    try {
                        out.copyTo(cacheFile(cacheKey), overwrite = true)
                        synchronized(wavCache) { wavCache[cacheKey] = cacheFile(cacheKey) }
                    } catch (_: Exception) {}
                    _engine.value = "复刻音色 · 播讲中"
                    playFile(out, "复刻音色", onDone)
                }
            } else {
                Log.w(TAG, "kzb tts failed: $err -> default engine")
                withContext(Dispatchers.Main) { speak(text, null, 1.0f, onDone) }
            }
        }
    }

    /** 豆包云端播讲；失败自动降级百度在线 → 端侧音色包/系统 TTS */
    private fun speakDoubao(
        text: String, voice: android.speech.tts.Voice?, stylePitch: Float,
        onDone: (() -> Unit)?, useClone: Boolean
    ) {
        val sid = settings.anchorVoiceSid
        // 缓存 key 必须带上实际音色 ID：换音色后同 sid 的旧缓存自动失效，不会播旧声音
        val vid = DoubaoTtsEngine.voice(sid)?.voice3 ?: ""
        val tag = if (useClone) "dc|${settings.doubaoCloneSpeaker.hashCode()}" else "d|$sid|$vid"
        // v3=2026-12-08 Worker 代理 + 主播向音色/购物主播语气，旧缓存整体失效
        val cacheKey = "$tag|v3|${"%.2f".format(speed)}|$text"
        val cached = lookupCache(cacheKey)
        if (cached != null) {
            releasePlayer()
            _engine.value = "播讲中（缓存）"
            playFile(cached, "播讲完成", onDone)
            return
        }
        releasePlayer()
        _engine.value = "豆包合成中…"
        scope.launch {
            val t0 = System.currentTimeMillis()
            val out = File(ctx.cacheDir, "tts_doubao.mp3")
            val err = doubao.synthesize(text, sid, out, useClone = useClone)
            if (err == null) {
                withContext(Dispatchers.Main) {
                    try { out.copyTo(cacheFile(cacheKey), overwrite = true); synchronized(wavCache) { wavCache[cacheKey] = cacheFile(cacheKey) } } catch (_: Exception) {}
                    _engine.value = if (useClone) "豆包克隆 · 播讲中" else "豆包3.0 ${DoubaoTtsEngine.voice(sid)?.name ?: "音色"} · 播讲中"
                    playFile(out, "豆包播讲", onDone)
                }
            } else {
                Log.w(TAG, "doubao failed: $err in ${System.currentTimeMillis() - t0}ms -> fallback online")
                withContext(Dispatchers.Main) {
                    speakOnline(text, onDone) {
                        if (anchor.isDownloaded) speakAnchor(text, voice, stylePitch, onDone)
                        else speakLocal(text, voice, stylePitch, onDone)
                    }
                }
            }
        }
    }

    /** 我的声音播讲；合成失败自动降级默认音色，不让播讲卡死 */
    private fun speakZipVoice(
        text: String, voice: android.speech.tts.Voice?, stylePitch: Float,
        onDone: (() -> Unit)?
    ) {
        val cacheKey = "z|${settings.localRefText.hashCode()}|${"%.2f".format(speed)}|$text"
        val cached = lookupCache(cacheKey)
        if (cached != null) {
            releasePlayer()
            _engine.value = "我的声音 · 播讲中（缓存）"
            playFile(cached, "我的声音", onDone)
            return
        }
        releasePlayer()
        _engine.value = "正在准备…"
        scope.launch {
            val err = local.synthesize(text, settings.localRefText, File(ctx.cacheDir, "tts_local.wav"))
            if (err == null) {
                anchor.releaseTts() // 克隆与主播包互斥加载，省内存
                _engine.value = "我的声音 · 播讲中"
                withContext(Dispatchers.Main) {
                    val wav = File(ctx.cacheDir, "tts_local.wav")
                    try { wav.copyTo(cacheFile(cacheKey), overwrite = true); synchronized(wavCache) { wavCache[cacheKey] = cacheFile(cacheKey) } } catch (_: Exception) {}
                    playFile(wav, "我的声音", onDone)
                }
            } else {
                // 失败先降级到主播音色包（仍是自然合成音），只有它也没就绪才落系统 TTS。
                // 直接掉系统 TTS 是「音色突然变得干涩」的主要来源。
                Log.w(TAG, "local voice failed: $err -> fallback to anchor")
                if (anchor.isDownloaded) {
                    withContext(Dispatchers.Main) { speakAnchor(text, voice, stylePitch, onDone) }
                } else {
                    _engine.value = "播讲中"
                    withContext(Dispatchers.Main) { speakLocal(text, voice, stylePitch, onDone) }
                }
            }
        }
    }

    /** 主播音色包播讲；失败自动降级系统音色 */
    private fun speakAnchor(
        text: String, voice: android.speech.tts.Voice?, stylePitch: Float,
        onDone: (() -> Unit)?
    ) {
        val sid = settings.anchorVoiceSid
        val cacheKey = "a|$sid|${"%.2f".format(speed)}|$text"
        val cached = lookupCache(cacheKey)
        if (cached != null) {
            releasePlayer()
            _engine.value = "播讲中（缓存）"
            playFile(cached, "播讲完成", onDone, adjustSpeed = false)
            return
        }
        releasePlayer()
        _engine.value = "正在准备…"
        scope.launch {
            // 语速只由 ttsSpeed 决定：stylePitch 是音高分析结果，乘进语速会让声音忽快忽慢发干
            val out = File(ctx.cacheDir, "tts_anchor.wav")
            // 本地 GPU（NNAPI）优先；失败再用 CPU 音色包；都不行才落系统 TTS。
            var err = anchor.synthesize(text, sid, out, speed = speed)
            Log.d(TAG, "anchor(nnapi) synth: ${if (err == null) "OK" else err}")
            if (err != null) {
                anchor.releaseTts()
                err = anchorCpu.synthesize(text, sid, out, speed = speed)
                Log.d(TAG, "anchor(cpu) synth: ${if (err == null) "OK" else err}")
            }
            if (err == null) {
                local.releaseTts() // 互斥加载
                _engine.value = "播讲中"
                withContext(Dispatchers.Main) {
                    // 缓存副本持久落盘（合成文件下次会被覆盖，必须 copy 一份独立文件）
                    try { out.copyTo(cacheFile(cacheKey), overwrite = true); synchronized(wavCache) { wavCache[cacheKey] = cacheFile(cacheKey) } } catch (_: Exception) {}
                    playFile(out, "播讲完成", onDone, adjustSpeed = false)
                }
            } else {
                Log.w(TAG, "anchor voice failed: $err -> system TTS")
                _engine.value = "播讲中"
                withContext(Dispatchers.Main) { speakLocal(text, voice, stylePitch, onDone) }
            }
        }
    }

    private fun speakLocal(text: String, voice: android.speech.tts.Voice?, stylePitch: Float, onDone: (() -> Unit)?) {
        val am = ctx.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
        val vol = am?.getStreamVolume(AudioManager.STREAM_MUSIC) ?: -1
        val max = am?.getStreamMaxVolume(AudioManager.STREAM_MUSIC) ?: -1
        Log.d(TAG, "speak len=${text.length} ready=$ready musicVolume=$vol/$max")
        if (vol == 0) {
            _engine.value = "⚠ 媒体音量为 0，请调高音量后重试"
            onDone?.invoke()
            return
        }
        val engine = tts
        if (engine != null && ready) {
            engine.stop()
            voice?.let { engine.setVoice(it) }
            engine.setSpeechRate(speed)
            engine.setPitch(stylePitch)
            val utteranceId = "tts_${System.currentTimeMillis()}"
            // 监听器必须在 speak() 之前挂上，否则短句可能先播完再注册，播放状态卡住
            engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(id: String?) {}
                override fun onDone(id: String?) { if (id == utteranceId) onDone?.invoke() }
                override fun onError(id: String?) {
                    if (id != utteranceId) return
                    Log.w(TAG, "system engine onError, fallback to online")
                    speakOnline(text, onDone)
                }
            })
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        } else {
            speakOnline(text, onDone)
        }
    }

    /** 在线神经 TTS：百度翻译端点免 key，0.5s 返回；失败走 onFail 回退端侧 */
    private fun speakOnline(text: String, onDone: (() -> Unit)?, onFail: (() -> Unit)? = null) {
        val cacheKey = "o|${"%.2f".format(speed)}|$text"
        val cached = lookupCache(cacheKey)
        if (cached != null) {
            releasePlayer()
            _engine.value = "播讲中（缓存）"
            playFile(cached, "播讲完成", onDone)
            return
        }
        releasePlayer()
        _engine.value = "播讲中…"
        scope.launch {
            val t0 = System.currentTimeMillis()
            val ok = withContext(Dispatchers.IO) {
                try {
                    val url = ONLINE_TTS + URLEncoder.encode(text, "UTF-8")
                    val resp = client.newCall(Request.Builder().url(url).build()).execute()
                    val bytes = resp.body?.bytes()
                    if (!resp.isSuccessful || bytes == null || bytes.size < 100) {
                        Log.w(TAG, "online tts http=${resp.code} size=${bytes?.size ?: 0}")
                        false
                    } else {
                        val f = File(ctx.cacheDir, "tts_online.mp3")
                        f.writeBytes(bytes)
                        // 缓存副本持久落盘（源 mp3 下次会被覆盖）
                        try { f.copyTo(cacheFile(cacheKey), overwrite = true); synchronized(wavCache) { wavCache[cacheKey] = cacheFile(cacheKey) } } catch (_: Exception) {}
                        Log.d(TAG, "online tts fetched bytes=${bytes.size} in ${System.currentTimeMillis() - t0}ms")
                        withContext(Dispatchers.Main) { playFile(f, "播讲中", onDone) }
                        true
                    }
                } catch (e: Exception) {
                    Log.w(TAG, "online tts failed: ${e.message} in ${System.currentTimeMillis() - t0}ms")
                    false
                }
            }
            if (!ok) {
                if (onFail != null) {
                    Log.w(TAG, "online tts 不可用 -> 回退端侧音色包")
                    onFail()
                } else {
                    _engine.value = "暂时无法播讲"
                    onDone?.invoke()
                }
            }
        }
    }

    private fun playFile(f: File, label: String, onDone: (() -> Unit)?, adjustSpeed: Boolean = true) {
        try {
            val mp = MediaPlayer()
            mp.setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
            )
            mp.setDataSource(f.absolutePath)
            if (adjustSpeed) try { mp.playbackParams = mp.playbackParams.setSpeed(speed) } catch (_: Exception) {}
            mp.setOnCompletionListener { p ->
                _engine.value = "$label · 播讲完成"
                onDone?.invoke()
                p.release()
                if (mediaPlayer === p) mediaPlayer = null
            }
            mp.setOnErrorListener { p, what, extra ->
                Log.w(TAG, "MediaPlayer error what=$what extra=$extra")
                _engine.value = "在线音频播放失败"
                onDone?.invoke()
                p.release()
                if (mediaPlayer === p) mediaPlayer = null
                true
            }
            mp.prepare()
            mp.start()
            mediaPlayer = mp
            Log.d(TAG, "online tts started duration=${mp.duration}ms")
        } catch (e: Exception) {
            Log.w(TAG, "playFile failed: ${e.message}")
            onDone?.invoke()
        }
    }

    private fun releasePlayer() {
        mediaPlayer?.let {
            try { if (it.isPlaying) it.stop() } catch (_: Exception) {}
            try { it.release() } catch (_: Exception) {}
        }
        mediaPlayer = null
    }

    /** 换了参考音/音色/语速后调用，避免回放旧声音 */
    fun clearCache() {
        synchronized(wavCache) { wavCache.clear() }
        audioCacheDir.listFiles()?.forEach { try { it.delete() } catch (_: Exception) {} }
    }

    fun stop() {
        tts?.stop()
        releasePlayer()
    }

    // ---------- 暂停 / 继续（悬浮窗按钮调用） ----------

    private val _paused = MutableStateFlow(false)
    val paused = _paused.asStateFlow()

    /** 暂停：停掉当前播讲；直播语义下暂停期间的新评论直接丢弃，不积压 */
    fun pause() {
        _paused.value = true
        stop()
        _engine.value = "已暂停"
        Log.d(TAG, "paused")
    }

    /** 继续：恢复接收评论并播讲 */
    fun resume() {
        _paused.value = false
        _engine.value = "继续播讲"
        Log.d(TAG, "resumed")
    }

    fun togglePause(): Boolean {
        if (_paused.value) resume() else pause()
        return _paused.value
    }

    fun shutdown() {
        try { tts?.shutdown() } catch (_: Exception) {}
        tts = null
        releasePlayer()
        ready = false
        _voices.value = emptyList()
        _engine.value = "已关闭"
    }
}
