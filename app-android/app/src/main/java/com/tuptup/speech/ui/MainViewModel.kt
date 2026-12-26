package com.tuptup.speech.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tuptup.speech.audio.MicCapture
import com.tuptup.speech.audio.SenseVoiceAsr
import com.tuptup.speech.data.*
import com.tuptup.speech.network.ContextApi
import com.tuptup.speech.network.DoubaoAsr
import com.tuptup.speech.network.LlmApi
import com.tuptup.speech.tts.SpeechService
import com.tuptup.speech.tts.TtsEngine
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class UiState(
    val lines: List<String> = emptyList(),
    val status: String = "初始化中",
    val note: String = "",
    val generating: Boolean = false,
    val playingIndex: Int = -1,
    /** 话术池条数（初始 10 条，每播讲 20 条自动请求 AI +1） */
    val scriptCount: Int = 0,
    /** 正在播讲的话术 id，供话术列表高亮 */
    val playingId: Long = -1L,
    /** AI 陪播状态：idle / listening / thinking / responding */
    val companionState: String = "idle",
    /** 陪播识别到的店主原话（浮窗显示） */
    val companionHeard: String = "",
    /** 陪播角色回复（浮窗显示） */
    val companionReply: String = ""
)

/**
 * 极简链路：用户只维护「工作信息 + 产品信息」，其余（策略/风格/上下文/回复）全由 AI 判断。
 * 信息一变更就用新信息重新调用 AI。
 */
class MainViewModel(app: Application) : AndroidViewModel(app) {
    private val settings = Settings(app)
    private val db = AppDatabase.get(app)
    private val llm = LlmApi(settings, app.applicationContext)
    private val contextApi = ContextApi(settings)
    private val doubaoAsr = DoubaoAsr(settings)
    /** 端侧 SenseVoice ASR（第三条链路：本地识别 → 角色 LLM → TTS，零 Key） */
    val localAsr = SenseVoiceAsr(app.applicationContext)
    val mic = MicCapture(settings)
    /** 应用级单例：ViewModel 重建/Activity 退出后播讲不中断 */
    val tts = TtsEngine.get(app)
    /** 播讲编排作用域：不随 viewModelScope 取消，锁屏后台继续把队列播完 */
    private val speechScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private val _ui = MutableStateFlow(UiState())
    val ui: StateFlow<UiState> = _ui.asStateFlow()

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    /** 话术池：初始 10 条，播讲随机取用，每播讲 20 条请求 AI 接口 +1，用户改过的条目不会覆盖 */
    private val _scripts = MutableStateFlow<List<ScriptItem>>(emptyList())
    val scripts: StateFlow<List<ScriptItem>> = _scripts.asStateFlow()

    /** AI 生成的评论回复，CommentPage 收到后发送回直播间页面 */
    private val _aiReply = MutableStateFlow<String?>(null)
    val aiReply: StateFlow<String?> = _aiReply.asStateFlow()

    /** 评论历史（含对应 AI 回复），落库持久化，App 重启后照样能查 */
    private val _history = MutableStateFlow<List<CommentHistory>>(emptyList())
    val history: StateFlow<List<CommentHistory>> = _history.asStateFlow()

    init {
        viewModelScope.launch {
            reloadHistory()
            reloadScripts()
            // 话术纯自动生成：启动即补齐到 10 条，无需用户点按钮
            ensureScripts(auto = true)
        }
        refreshProducts()
        // 视频号 RPA 评论自动接通：无障碍服务采集到微信直播评论后，
        // 不依赖开播页是否打开，直接进播讲队列 + AI 回复。
        // injectComment(fromRpa=true) 仅供开播页 UI 显示；开播页看到 fromRpa 不再重复 onNewComment。
        viewModelScope.launch {
            com.tuptup.speech.live.WechatChannelsRpa.comments.collect { (user, text) ->
                // 网页登录态可用且原生采集正在跑时，忽略 RPA 评论，避免两条通道重复播讲。
                // 原生采集只在开播页运行；页面关掉后 RPA 自动恢复兜底。
                if (settings.platformCookies("视频号").isNotBlank() &&
                    !settings.vhUseRpaFallback &&
                    com.tuptup.speech.live.WechatChannelsClient.get(getApplication()).isRunning()
                ) return@collect
                val ts = System.currentTimeMillis()
                lastRpaCommentAt = ts
                com.tuptup.speech.live.LiveCommentClient.get(getApplication())
                    .injectComment(user, text, fromRpa = true)
                onNewComment(user, text, ts)
            }
        }
        // 局域网评论中继：PC 采集器推评论进来，App 不登录任何平台直接消费（SSE/拉取二选一）。
        // 复用同一条链路：注入 LiveCommentClient + onNewComment（播讲 / AI 回复 / 落库全一致）。
        syncRelay()
        // 暂停/继续联动：暂停会杀掉播放器，onDone 不再回调，必须手动复位 speakingNow，
        // 否则点「继续」后 pump() 被 speakingNow 卡死；继续时立即恢复随机续播（循环播放）。
        // 注意：pump 依赖的 _queue/mainHandler 等属性在 init 之后才初始化，且 Main.immediate
        // 会同步执行首帧 collect——必须把注册整体 post 到构造完成后的下一轮消息循环。
        android.os.Handler(android.os.Looper.getMainLooper()).post {
            viewModelScope.launch {
                tts.paused.collect { paused ->
                    if (paused) {
                        speakingNow = false
                        explaining = false
                        _ui.value = _ui.value.copy(playingId = -1L)
                    } else {
                        pump()
                    }
                }
            }
        }
        // 默认播讲走云端神经 TTS（0.4s），不预热端侧模型，省 4s 启动时间和几百 MB 内存；
        // 端侧只作断网兜底，触发时才 lazy 加载。仅当主动选了「我的声音」且材料齐全时预热克隆音。
        val cloneReady = settings.useLocalVoice && tts.local.hasReference() && settings.localRefText.isNotBlank()
        if (cloneReady) tts.local.warmUp()
        _ui.value = _ui.value.copy(status = "已就绪")
        // 专业音色包没下过就后台自动下一次：否则默认音色会落到干涩的系统 TTS。
        // 仅 WiFi 下自动拉取 180MB，避免走流量；成功后置标记不再重复。
        if (!settings.useLocalVoice && !tts.anchor.isDownloaded && !settings.anchorAutoDownloaded) {
            viewModelScope.launch {
                // 权限/系统异常一律降级为不自动下载，绝不让后台任务崩掉主线程
                val wifi = try {
                    val cm = app.getSystemService(android.net.ConnectivityManager::class.java)
                    val info = cm?.activeNetworkInfo
                    info != null && info.isConnected &&
                        info.type == android.net.ConnectivityManager.TYPE_WIFI
                } catch (_: Exception) { false }
                if (!wifi) return@launch
                if (tts.anchor.downloadAll { _, _, _ -> Unit }) {
                    settings.anchorAutoDownloaded = true
                    // 下载好即可，不预热：断网兜底时才 lazy init，避免占用内存
                }
            }
        }
    }

    private fun workInfo(): String = listOf(settings.shopName, settings.workInfo)
        .filter { it.isNotBlank() }.joinToString(" · ")

    private fun productsText(): String =
        if (_products.value.isEmpty()) ""
        else _products.value.joinToString("\n") { "- ${it.name}：${it.points.replace("\n", "，")}" }

    private suspend fun extraInfo(): String = try {
        contextApi.build().asText()
    } catch (_: Exception) { "" }

    /** 话术池初始条数：自动生成到 10 条，播讲时随机取用；每播讲 20 条请求 AI 接口 +1 */
    companion object {
        const val SCRIPT_POOL_SIZE = 10
        /** 每播讲 N 条话术，自动请求 AI 补充的新话术条数 */
        const val SCRIPT_GROW_EVERY_SPOKEN = 20
        const val SCRIPT_GROW_COUNT = 1
        /** 话术风格/规模版本：改 prompt 或规模时 +1，启动时自动清旧稿重生成 */
        const val SCRIPT_STYLE_VER = 5
    }

    /** 启动/进入话术页时调用：纯自动补齐到 10 条，不覆盖用户改过的条目 */
    fun ensureScripts(auto: Boolean = false) = viewModelScope.launch { ensureScriptsSuspend(auto) }

    private suspend fun ensureScriptsSuspend(auto: Boolean) {
        db.scriptDao().purgeInvalid() // 清掉历史遗留的原始 JSON 行
        // prompt 改版后旧话术整体作废：清掉 AI 原稿（用户手改的保留），触发重新生成
        if (settings.scriptStyleVer != SCRIPT_STYLE_VER) {
            db.scriptDao().clearEditedFalse()
            settings.scriptStyleVer = SCRIPT_STYLE_VER
            reloadScripts()
            android.util.Log.d("TuptupTTS", "话术风格升级 v$SCRIPT_STYLE_VER，旧稿已清，重新生成")
        }
        val existing = db.scriptDao().count()
        if (existing >= SCRIPT_POOL_SIZE) {
            _ui.value = _ui.value.copy(scriptCount = existing, status = "话术已就绪 · $existing 条（每播讲 $SCRIPT_GROW_EVERY_SPOKEN 条自动 +$SCRIPT_GROW_COUNT）")
            return
        }
        _ui.value = _ui.value.copy(generating = true, status = "AI 自动生成话术…", note = "")
        var lastNote = ""
        try {
            val wi = workInfo(); val pts = productsText(); val extra = extraInfo()
            var guard = 0
            while (db.scriptDao().count() < SCRIPT_POOL_SIZE && guard++ < 12) {
                val have = db.scriptDao().count()
                val want = (SCRIPT_POOL_SIZE - have).coerceAtMost(20)
                val result = llm.generate(wi, pts, extra, want)
                lastNote = result.note
                val known = _scripts.value.map { it.text.trim() }.toHashSet()
                val fresh = result.lines.map { it.trim() }
                    .filter {
                        it.isNotBlank() && !it.startsWith("{") && !it.startsWith("[") &&
                            !it.startsWith("```") && it !in known
                    }
                    .distinct().take(want)
                if (fresh.isEmpty()) {
                    android.util.Log.w("TuptupTTS", "补全无新增 mode=${result.mode} note=${result.note} lines=${result.lines.take(2)}")
                    break
                }
                db.scriptDao().insertAll(fresh.map { ScriptItem(text = it) })
                reloadScripts()
                android.util.Log.d("TuptupTTS", "话术池补全 +${fresh.size} = ${db.scriptDao().count()}/$SCRIPT_POOL_SIZE")
            }
        } catch (e: Exception) {
            lastNote = "生成失败：${e.message?.take(60) ?: "未知错误"}"
        }
        val n = db.scriptDao().count()
        _ui.value = _ui.value.copy(
            generating = false, scriptCount = n, note = lastNote,
            status = if (n >= SCRIPT_POOL_SIZE) "话术已就绪 · $n 条（每播讲 $SCRIPT_GROW_EVERY_SPOKEN 条自动 +$SCRIPT_GROW_COUNT）" else "话术 $n/$SCRIPT_POOL_SIZE 条",
            lines = _scripts.value.take(6).map { it.text }
        )
    }

    /** 工作/产品信息变更后：丢弃 AI 生成的旧条目，保留用户手改条目，再补满 10 */
    fun generate() = viewModelScope.launch {
        db.scriptDao().clearEditedFalse()
        reloadScripts()
        ensureScriptsSuspend(auto = false)
    }

    /** 用户点某条话术直接改文字：写回本机数据库，重启仍在，自动补全不会覆盖 */
    fun updateScript(id: Long, text: String) = viewModelScope.launch {
        val v = text.trim()
        if (v.isBlank()) return@launch
        db.scriptDao().updateText(id, v, System.currentTimeMillis())
        reloadScripts()
        android.widget.Toast.makeText(getApplication(), "已保存", android.widget.Toast.LENGTH_SHORT).show()
    }

    /** 工作信息/产品信息变更后调用：用新信息立即重新生成 */
    fun onInfoChanged() {
        refreshProducts()
        if (settings.autoRegen) generate()
    }

    fun saveWorkInfo(name: String, work: String, city: String) {
        settings.shopName = name.trim()
        settings.workInfo = work.trim()
        if (city.isNotBlank()) settings.city = city.trim()
        onInfoChanged()
    }

    fun speak(index: Int) {
        val item = _scripts.value.getOrNull(index) ?: return
        speakScript(item)
    }

    /** 点话术条目/播讲随机取用：TTS 口播并高亮当前条目 */
    fun speakScript(item: ScriptItem) {
        _ui.value = _ui.value.copy(playingId = item.id)
        val stylePitch = if (settings.hasVoiceProfile) settings.voicePitch else 1.0f
        tts.speed = settings.ttsSpeed
        tts.speak(item.text, null, stylePitch) {
            speechScope.launch { _ui.value = _ui.value.copy(playingId = -1L) }
        }
    }

    fun stopSpeak() {
        _queue.value = emptyList()
        tts.stop()
        speakingNow = false
        _ui.value = _ui.value.copy(
            playingIndex = -1, playingId = -1L,
            companionState = if (companionRunning && settings.companionMicMode == "continuous") "listening" else "idle"
        )
    }

    fun resumePlayback() { pump() }

    fun speakText(text: String) {
        tts.speed = settings.ttsSpeed
        tts.speak(text, null, 1.0f)
    }

    /** 用服务端复刻音色（ali_voice_id）试听：走 kuai-zhibo.pages.dev/api/tts */
    fun speakWithVoice(text: String, voiceId: String) {
        tts.speed = settings.ttsSpeed
        if (voiceId.isBlank()) { speakText(text); return }
        tts.speakKzb(text, voiceId)
    }

    // ---------- AI 陪播：麦克风 → ASR → 角色回复 → 播讲队列 ----------

    private var companionRunning = false
    private val companionPcm = java.io.ByteArrayOutputStream()

    // ---------- 阶段二：端到端实时语音（Seeduplex 3.0）----------
    // 与阶段一（ASR+LLM+TTS）互斥：端到端自己收音、自己出声，走独立 AudioTrack，
    // 工作期间暂停播讲队列，避免两条音频抢喇叭。
    private var seeduplex: com.tuptup.speech.network.SeeduplexClient? = null
    private val realtimeMode: Boolean get() = settings.companionRealtimeMode

    /** 开/关陪播。开启时按设置里的收音模式启动采集。 */
    fun toggleCompanion(): Boolean {
        if (companionRunning) {
            stopCompanion()
            return false
        }
        settings.companionEnabled = true
        companionRunning = true
        if (realtimeMode) {
            startRealtime()
        } else if (settings.companionMicMode == "continuous") {
            startContinuousListen()
        } else {
            _ui.value = _ui.value.copy(companionState = "idle")
        }
        return true
    }

    fun stopCompanion() {
        settings.companionEnabled = false
        companionRunning = false
        mic.stop()
        seeduplex?.close()
        seeduplex = null
        // 端到端退出后恢复话术循环播讲（若之前被 pause）
        if (realtimeMode && tts.paused.value) tts.resume()
        _ui.value = _ui.value.copy(companionState = "idle", companionHeard = "", companionReply = "")
    }

    /** 长按模式下：按下开始收音 */
    fun companionPressDown() {
        if (!settings.companionEnabled || settings.companionMicMode != "push") return
        companionPcm.reset()
        _ui.value = _ui.value.copy(companionState = "listening")
        if (realtimeMode) {
            val err = mic.start { chunk -> seeduplex?.sendAudio(chunk) }
            if (err != null) _ui.value = _ui.value.copy(companionState = "idle", companionHeard = err)
            return
        }
        val err = mic.start { companionPcm.write(it) }
        if (err != null) {
            _ui.value = _ui.value.copy(companionState = "idle", companionHeard = err)
        }
    }

    /** 长按模式下：松开 → 阶段一走识别+队列；阶段二提交音频流给端到端模型 */
    fun companionPressUp() {
        if (!settings.companionEnabled || settings.companionMicMode != "push") return
        if (!mic.stop()) return
        if (realtimeMode) {
            seeduplex?.commitAudio()
            return
        }
        val pcm = companionPcm.toByteArray()
        companionPcm.reset()
        speechScope.launch { processHeard(pcm) }
    }

    /** 持续监听：边录边切片，每片单独识别（静音片会被 ASR 忽略） */
    private fun startContinuousListen() {
        _ui.value = _ui.value.copy(companionState = "listening")
        val err = mic.start { chunk ->
            // 简单能量门限：静音片不送 ASR，省请求
            val peak = chunk.indices.step(2).maxOfOrNull { idx -> kotlin.math.abs(chunk[idx].toInt()) } ?: 0
            if (peak > 300) speechScope.launch { processHeard(chunk, continuous = true) }
        }
        if (err != null) {
            _ui.value = _ui.value.copy(companionState = "idle", companionHeard = err)
        }
    }

    /** 阶段二：建端到端会话 → 暂停话术循环 → 按收音模式起麦。 */
    private fun startRealtime() {
        speechScope.launch {
            _ui.value = _ui.value.copy(companionState = "thinking", companionHeard = "正在连接实时语音…")
            val scene = CompanionScene.find(settings.companionSceneId)
            val context = try { contextApi.build().asText() } catch (_: Exception) { "" }
            val prompt = scene.buildPrompt(settings.shopName, settings.workInfo, productsText(), context)
            // 端到端音色：直接用玩家在原生 TTS 选的日常音色对应的豆包 speaker
            val voice = settings.realtimeVoice.ifBlank { "zh_female_vv_jupiter_bigtts" }
            val client = com.tuptup.speech.network.SeeduplexClient(
                settings,
                onState = { st -> _ui.value = _ui.value.copy(companionState = st) },
                onHeard = { h -> _ui.value = _ui.value.copy(companionHeard = h) },
                onReply = { r -> _ui.value = _ui.value.copy(companionReply = r) }
            )
            val result = client.connect(prompt, voice)
            if (!result.ok) {
                _ui.value = _ui.value.copy(companionState = "idle", companionHeard = result.error ?: "连接失败")
                companionRunning = false
                settings.companionEnabled = false
                client.close()
                return@launch
            }
            seeduplex = client
            // 端到端独占喇叭：暂停话术循环，避免抢播
            if (!tts.paused.value) tts.pause()
            android.util.Log.d("Seeduplex", "端到端陪播已连接，角色=${scene.name} 音色=$voice")
            if (settings.companionMicMode == "continuous") {
                _ui.value = _ui.value.copy(companionState = "listening", companionHeard = "")
                val err = mic.start { chunk ->
                    val peak = chunk.indices.step(2).maxOfOrNull { idx -> kotlin.math.abs(chunk[idx].toInt()) } ?: 0
                    if (peak > 300) {
                        seeduplex?.unmute(); seeduplex?.sendAudio(chunk)
                    } else {
                        seeduplex?.mute()
                    }
                }
                if (err != null) {
                    _ui.value = _ui.value.copy(companionState = "idle", companionHeard = err)
                }
            } else {
                _ui.value = _ui.value.copy(companionState = "idle", companionHeard = "")
            }
        }
    }

    /** 识别店主语音 → 生成角色回复 → 进播讲队列 */
    private suspend fun processHeard(pcm: ByteArray, continuous: Boolean = false) {
        if (pcm.size < 1600) return
        _ui.value = _ui.value.copy(companionState = "thinking")

        // 阶段一 ASR 双来源：local=端侧 SenseVoice（零 Key，默认）/ cloud=云端豆包（需开通 Key）
        val heardText: String?
        val asrError: String?
        if (settings.companionAsrSource == "local") {
            if (!localAsr.isDownloaded) {
                _ui.value = _ui.value.copy(
                    companionState = "idle",
                    companionHeard = "端侧模型未下载：请在陪播页点「下载本地模型」（约 228MB）"
                )
                return
            }
            val text = localAsr.recognize(localAsr.bytesToFloats(pcm))
            heardText = text
            asrError = if (text.isNullOrBlank()) "本地识别为空（可能环境嘈杂）" else null
        } else {
            val asr = doubaoAsr.recognize(pcm)
            heardText = asr.text
            asrError = asr.error
        }

        if (heardText.isNullOrBlank()) {
            if (asrError != null && !continuous) {
                _ui.value = _ui.value.copy(companionState = "idle", companionHeard = asrError)
            } else {
                _ui.value = _ui.value.copy(companionState = if (companionRunning) "listening" else "idle")
            }
            return
        }
        _ui.value = _ui.value.copy(companionHeard = heardText)

        val scene = CompanionScene.find(settings.companionSceneId)
        val context = try { contextApi.build().asText() } catch (_: Exception) { "" }
        val prompt = scene.buildPrompt(settings.shopName, settings.workInfo, productsText(), context)
        val result = llm.companionReply(prompt, heardText)
        val reply = result.lines.firstOrNull()
        if (reply.isNullOrBlank()) {
            _ui.value = _ui.value.copy(companionState = "idle", companionReply = result.note)
            return
        }
        _ui.value = _ui.value.copy(companionState = "responding", companionReply = reply)
        android.util.Log.d("TuptupTTS", "陪播[${scene.name}] 听到=${heardText.take(20)} 回复=$reply")

        // 进播讲队列（isCompanion 标记，播完后由 speakItem 复位状态），串行输出不抢喇叭
        _queue.value = _queue.value + SpeechItem(reply, true, isCompanion = true)
        pump()
    }

    // ---------- 端侧模型下载（大文件铁律：四层源 + 断点续传 + 双校验）----------
    private val _localModelProgress = MutableStateFlow("")
    val localModelProgress: StateFlow<String> = _localModelProgress.asStateFlow()
    val localModelReady: Boolean get() = localAsr.isDownloaded

    /** 下载端侧 SenseVoice 模型。完成后自动预热初始化。 */
    fun downloadLocalModel() {
        if (localModelReady) {
            _ui.value = _ui.value.copy(companionHeard = "本地模型已就绪")
            return
        }
        speechScope.launch {
            _localModelProgress.value = "准备下载…"
            val ok = localAsr.download { done, total, name ->
                _localModelProgress.value = if (total > 0) "$done/$total · $name" else name
            }
            _localModelProgress.value = ""
            if (ok) {
                _ui.value = _ui.value.copy(companionHeard = "本地模型下载完成，正在初始化…")
                localAsr.init()
                _ui.value = _ui.value.copy(companionHeard = "端侧识别已就绪（零 Key、可离线）")
            } else {
                _ui.value = _ui.value.copy(companionHeard = "模型下载失败：请检查网络或稍后重试（四层源已全部尝试）")
            }
        }
    }

    /** 陪播播完后的状态复位（由 speakItem 回调） */
    private fun onCompanionSpoken() {
        speechScope.launch {
            _ui.value = _ui.value.copy(
                companionState = if (companionRunning && settings.companionMicMode == "continuous") "listening" else "idle",
                companionReply = ""
            )
        }
    }

    // ---------- 播讲编排：评论优先、讲完再切、>20s 未回的评论跳过 ----------

    data class SpeechItem(
        val text: String,
        val isReply: Boolean,
        val ts: Long = System.currentTimeMillis(),
        val isCompanion: Boolean = false
    )

    private val _queue = MutableStateFlow<List<SpeechItem>>(emptyList())
    val queueSize: StateFlow<Int> = _queue.map { it.size }.stateIn(viewModelScope, SharingStarted.Eagerly, 0)

    @Volatile private var speakingNow = false
    @Volatile private var explaining = false
    @Volatile private var lastRpaCommentAt = 0L
    private val spokenHistory = LinkedHashSet<String>()
    /** 累计播讲条数：每 SCRIPT_GROW_EVERY_SPOKEN 条触发一次补话术 */
    private var spokenTotal = 0
    private var ackIdx = 0
    @Volatile private var lastAiReplyAt = 0L

    private val mainHandler = android.os.Handler(android.os.Looper.getMainLooper())

    /**
     * 新评论：先落库（评论本体），再 AI 生成回复 + 播讲，回复生成后回填到同一行。
     * 即使 commentSpeakEnabled 关闭，评论本体仍然记录——「评论历史和对应回复都留着」。
     */
    fun onNewComment(user: String, text: String, ts: Long) {
        // 欢迎语即时进队列（不依赖 rowId，保持先出声的手感）
        if (settings.commentSpeakEnabled) {
            val backlog = _queue.value.size
            if (backlog < 6) {
                _queue.value = _queue.value + SpeechItem(ackFor(user), true, ts)
            } else {
                android.util.Log.d("TuptupTTS", "积压 $backlog 条，跳过欢迎语")
            }
            pump()
        }

        // AI 回复节流：8 秒一条，避免频繁调用
        val now = System.currentTimeMillis()
        val doAi = now - lastAiReplyAt >= 8_000
        if (doAi) lastAiReplyAt = now

        // 落库 + AI 在同一个协程里顺序执行：rowId 是协程局部变量，
        // 多条评论并发进来也不会把回复回填到错误的评论行。
        speechScope.launch {
            val rowId = db.commentHistoryDao().insert(
                CommentHistory(user = user, text = text, ts = ts, platform = currentPlatform())
            )
            reloadHistory()
            android.util.Log.d("TuptupTTS", "历史落库 id=$rowId $user: ${text.take(30)}")

            if (!doAi) return@launch
            val result = llm.reply(workInfo(), productsText(), text)
            val reply = result.lines.firstOrNull()
            if (!reply.isNullOrBlank()) {
                // 直播间只做语音讲解：回复不注入直播间输入框，只进 TTS 口播队列
                android.util.Log.d("TuptupTTS", "reply(${result.mode}): $reply -> TTS 口播(不发表文字)")
                db.commentHistoryDao().setReply(rowId, reply)
                reloadHistory()
                // 视频号 RPA 不发微信文字：回复一律 TTS 合成口播（欢迎语 + 回复都进队列）
                if (settings.commentSpeakEnabled) {
                    _queue.value = _queue.value + SpeechItem(reply, true)
                    pump()
                }
            } else {
                android.util.Log.w("LlmApi", "回复为空/失败：mode=${result.mode} lines=${result.lines} note=${result.note}")
            }
        }
    }

    /**
     * 局域网中继开关同步：设置页切换后调用；开启即启动，关闭即停止。
     * 评论一律走 onNewComment（与网页登录采集同一链路）。
     */
    fun syncRelay() {
        val relay = com.tuptup.speech.live.RelayCommentClient.get(getApplication())
        if (!settings.relayEnabled) { relay.stop(); return }
        relay.onComment = { user, text, ts ->
            com.tuptup.speech.live.LiveCommentClient.get(getApplication())
                .injectComment(user, text)
            onNewComment(user, text, ts)
        }
        relay.start()
    }

    /** 当前采集平台标记：视频号走 RPA，其余由 LiveSheet 设置 */
    @Volatile private var platformTag = ""
    fun setPlatformTag(tag: String) { platformTag = tag }
    private fun currentPlatform(): String =
        if (platformTag.isBlank()) "视频号(RPA)" else platformTag

    private suspend fun reloadHistory() {
        _history.value = db.commentHistoryDao().recent()
    }

    private suspend fun reloadScripts() {
        val list = db.scriptDao().all()
        _scripts.value = list
        _ui.value = _ui.value.copy(scriptCount = list.size)
    }

    fun clearHistory() = viewModelScope.launch {
        db.commentHistoryDao().clear()
        reloadHistory()
    }

    fun consumeAiReply() { _aiReply.value = null }

    private fun ackFor(user: String): String {
        // 短欢迎语：实测 20 字合成要 8.6s，砍到 8 字内降到约 3s，先出声再播 AI 回复。
        // 实质内容交给后面的 AI 回复播讲（ackFor 只是即时点名反馈）。
        val who = if (user.isBlank() || user.length > 6) "宝宝" else user
        val tpl = listOf(
            "欢迎$who",
            "谢谢$who",
            "$who 来啦",
            "看到$who 了",
        )
        return tpl[ackIdx++ % tpl.size]
    }

    private fun pump() {
        if (speakingNow || explaining) return
        if (!settings.commentSpeakEnabled) return
        if (tts.paused.value) return // 暂停中不排播，避免空转
        val now = System.currentTimeMillis()
        val q = _queue.value.filter { it.isReply || now - it.ts <= 20_000 }
        _queue.value = q
        val item = q.firstOrNull()
        if (item != null) {
            _queue.value = q - item
            speakItem(item)
        } else {
            // 队列空：不点暂停就一直循环随机讲（缓存命中不请求 API；是否开播均可）
            explainNext()
        }
    }

    private fun speakItem(item: SpeechItem) {
        speakingNow = true
        android.util.Log.d("TuptupTTS", "播讲队列: 剩余=${_queue.value.size} isReply=${item.isReply} text=${item.text.take(30)}")
        tts.speed = settings.ttsSpeed
        val stylePitch = if (settings.hasVoiceProfile) settings.voicePitch else 1.0f
        if (!item.isReply) {
            val matched = _scripts.value.firstOrNull { it.text == item.text }
            _ui.value = _ui.value.copy(playingId = matched?.id ?: -1L)
        }
        tts.speak(item.text, null, stylePitch) {
            speakingNow = false
            speechScope.launch { _ui.value = _ui.value.copy(playingId = -1L) }
            if (item.isCompanion) onCompanionSpoken()
            mainHandler.post { pump() }
        }
    }

    /** 无评论时从话术池随机取一条讲解（不再逐条调 AI） */
    private fun explainNext() {
        explaining = true
        speechScope.launch {
            val line = try { randomScriptLine() } catch (e: Exception) {
                _ui.value = _ui.value.copy(note = "讲解取用失败：${e.message?.take(40) ?: "稍后重试"}")
                null
            }
            explaining = false
            if (line == null) {
                // 池子为空则补一次（首次启动网络慢的情况），稍后再来取
                ensureScripts(auto = true)
                mainHandler.postDelayed({ pump() }, 3000)
            } else {
                // 取到话术直接播：以前只调 pump() 会因队列为空再次 explainNext，互相空转从不发声
                android.util.Log.d("TuptupTTS", "随机讲解: ${line.take(30)}")
                speakItem(SpeechItem(line, false))
            }
        }
    }

    private suspend fun randomScriptLine(): String? {
        // 防御性过滤：JSON 行不进播讲（purgeInvalid 兜底清理）
        val pool = db.scriptDao().all().filter { !it.text.trimStart().startsWith("{") }
        if (pool.isEmpty()) return null
        // 本轮还没讲过的优先；讲满一轮（池内每条都讲过）后清空历史开启新一轮
        val unspoken = pool.filter { it.text !in spokenHistory }
        if (unspoken.isEmpty()) {
            android.util.Log.d("TuptupTTS", "讲满一轮：${pool.size} 条全部播过，开启新一轮")
            spokenHistory.clear()
        }
        val candidates = pool.filter { it.text !in spokenHistory }
        val fresh = (candidates.ifEmpty { pool }).random()
        spokenHistory.add(fresh.text)
        // 每播讲 20 条请求 AI 接口补 1 条新话术（异步，不阻塞播讲）
        spokenTotal++
        if (spokenTotal % SCRIPT_GROW_EVERY_SPOKEN == 0) {
            android.util.Log.d("TuptupTTS", "累计播讲 $spokenTotal 条，补 $SCRIPT_GROW_COUNT 条新话术")
            growScriptsForNewRound()
        }
        return fresh.text
    }

    /** 每播讲 20 条请求 AI 接口补 1 条新话术（异步，不阻塞播讲；去重、不覆盖手改条目） */
    private fun growScriptsForNewRound() = viewModelScope.launch {
        try {
            val wi = workInfo(); val pts = productsText(); val extra = extraInfo()
            val result = llm.generate(wi, pts, extra, SCRIPT_GROW_COUNT)
            val known = db.scriptDao().all().map { it.text.trim() }.toHashSet()
            val fresh = result.lines.map { it.trim() }
                .filter {
                    it.isNotBlank() && !it.startsWith("{") && !it.startsWith("[") &&
                        !it.startsWith("```") && it !in known
                }
                .distinct().take(SCRIPT_GROW_COUNT)
            if (fresh.isEmpty()) {
                android.util.Log.w("TuptupTTS", "新一轮补话术无新增 mode=${result.mode} note=${result.note}")
                return@launch
            }
            db.scriptDao().insertAll(fresh.map { ScriptItem(text = it) })
            reloadScripts()
            val n = db.scriptDao().count()
            _ui.value = _ui.value.copy(scriptCount = n, status = "话术已就绪 · $n 条")
            android.util.Log.d("TuptupTTS", "新一轮 +${fresh.size} = $n 条")
        } catch (e: Exception) {
            android.util.Log.w("TuptupTTS", "新一轮补话术失败：${e.message?.take(80)}")
        }
    }

    fun settings(): Settings = settings
    suspend fun testApi(): String = llm.testConnection()

    fun addProduct(name: String, points: String) = viewModelScope.launch {
        db.productDao().insert(Product("p_${System.currentTimeMillis()}", name.trim(), points.trim()))
        onInfoChanged()
    }
    fun deleteProduct(id: String) = viewModelScope.launch { db.productDao().delete(id); onInfoChanged() }

    private fun refreshProducts() = viewModelScope.launch { _products.value = db.productDao().all() }

    /**
     * 开播：拉起前台服务，保证切后台/锁屏后评论采集与播讲仍继续。
     * 服务只负责保活与唤醒锁，队列编排在本 ViewModel 的应用级作用域里。
     */
    fun startBackgroundSpeech() {
        // 悬浮球常驻后可能在开播前被误触暂停，开播时强制恢复，避免话术被 speak() 全部丢弃
        tts.resume()
        SpeechService.start(getApplication())
    }

    override fun onCleared() {
        super.onCleared()
        mic.stop() // 麦克风必须释放，否则锁屏后一直占用（系统状态栏常亮红灯）
        // 不调用 tts.shutdown()：引擎是应用级单例，ViewModel 销毁（如切页面）后
        // 队列和媒体播放器仍要继续播完，等 App 进程结束由系统回收。
    }
}
