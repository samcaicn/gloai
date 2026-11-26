package com.tuptup.speech.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tuptup.speech.data.*
import com.tuptup.speech.inference.DecisionResult
import com.tuptup.speech.inference.JevEngine
import com.tuptup.speech.network.ContextApi
import com.tuptup.speech.network.ContextInfo
import com.tuptup.speech.network.LlmApi
import com.tuptup.speech.tts.TtsEngine
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class UiState(
    val lines: List<String> = emptyList(),
    val decision: DecisionResult? = null,
    val context: ContextInfo? = null,
    val status: String = "初始化中",
    val note: String = "",
    val generating: Boolean = false,
    val jevReady: Boolean = false,
    val jevProvider: String = "",
    val playingIndex: Int = -1
)

class MainViewModel(app: Application) : AndroidViewModel(app) {
    private val settings = Settings(app)
    private val db = AppDatabase.get(app)
    private val jev = JevEngine.get(app)
    private val llm = LlmApi(settings)
    private val contextApi = ContextApi(settings)
    val tts = TtsEngine(app)

    private val _ui = MutableStateFlow(UiState())
    val ui: StateFlow<UiState> = _ui.asStateFlow()

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    init {
        refreshProducts()
        viewModelScope.launch {
            _ui.value = _ui.value.copy(status = "加载端侧 Jev 决策模型…")
            val ok = jev.init()
            _ui.value = _ui.value.copy(
                jevReady = ok, jevProvider = jev.provider,
                status = if (ok) "Jev就绪(${jev.provider}) · ${if (settings.apiConfigured) settings.apiModel else "本地模板"}"
                         else "Jev规则降级 · 可生成"
            )
        }
    }

    fun generate(scene: String, count: Int) = viewModelScope.launch {
        _ui.value = _ui.value.copy(generating = true, status = "获取实时上下文…")
        try {
            val ctx = contextApi.build()
            _ui.value = _ui.value.copy(context = ctx, status = "Jev 决策中…")

            // 1) 端侧 Jev 决策（GPU/NNAPI）
            val stateText = ctx.asText() + "\n店铺：${settings.shopName} ${settings.shopFeatures}"
            val decision = jev.decide(stateText, scene)
            val strategy = jev.strategyById(decision.selectedId)
            _ui.value = _ui.value.copy(decision = decision, status = "API 生成话术…")

            // 2) 文本 API 生成
            val prodList = db.productDao().all()
            val prodText = if (prodList.isEmpty()) "（未添加产品，围绕店铺特色介绍）"
                           else prodList.joinToString("\n") { "- ${it.name}：${it.points.replace("\n", "，")}" }
            val result = llm.generate(ctx.asText(), prodText, strategy, scene, count)

            _ui.value = _ui.value.copy(
                lines = result.lines, generating = false, note = result.note,
                jevReady = jev.isReady, jevProvider = jev.provider,
                status = if (result.mode == "api") "API已生成 · ${strategy.name}" else "模板话术 · ${strategy.name}"
            )
        } catch (e: Exception) {
            // 任何未预料异常都要回到可重试状态，不能让按钮永久转圈
            _ui.value = _ui.value.copy(
                generating = false,
                status = "生成失败：${e.message?.take(60) ?: "未知错误"}",
                note = "可重试；检查网络或店铺/产品数据"
            )
        }
    }

    fun speak(index: Int) {
        val text = _ui.value.lines.getOrNull(index) ?: return
        _ui.value = _ui.value.copy(playingIndex = index)
        val voiceId = settings.selectedVoiceId
        // 已录制专属音色 → 用端侧提取的 pitch；未录制 → 系统音色默认
        val stylePitch = if (settings.hasVoiceProfile) settings.voicePitch else 1.0f
        val voice = if (voiceId.isBlank()) null else tts.voices().firstOrNull { it.name.contains(voiceId, true) }
        tts.speed = settings.ttsSpeed
        tts.speak(text, voice, stylePitch) {
            viewModelScope.launch { _ui.value = _ui.value.copy(playingIndex = -1) }
        }
    }

    fun stopSpeak() { tts.stop(); _ui.value = _ui.value.copy(playingIndex = -1) }

    /** 任意文本播讲：走声音复刻优先，失败自动降级 */
    fun speakText(text: String) {
        tts.speed = settings.ttsSpeed
        tts.speak(text, null, 1.0f)
    }

    /** 直播间新评论播讲 */
    fun speakComment(text: String) = speakText(text)

    fun settings(): Settings = settings

    fun jevEngine(): JevEngine = jev
    suspend fun testApi(): String = llm.testConnection()

    private val _dlProgress = MutableStateFlow(-1)
    val dlProgress: StateFlow<Int> = _dlProgress.asStateFlow()   // -1=未下载 0..100 101=完成

    /** 首次启动下载 606MB 端侧模型（hf-mirror），完成后自动加载 */
    fun downloadModel() = viewModelScope.launch {
        if (jev.isModelDownloaded) { jev.init(); return@launch }
        _ui.value = _ui.value.copy(status = "下载端侧模型中…")
        val ok = jev.downloadModel { p -> _dlProgress.value = p }
        _dlProgress.value = if (ok) 101 else -1
        val ready = ok && jev.init()
        _ui.value = _ui.value.copy(
            jevReady = ready, jevProvider = jev.provider,
            status = if (ready) "Jev就绪(${jev.provider})" else "下载失败，可重试 · 当前规则降级"
        )
    }

    fun addProduct(name: String, points: String) = viewModelScope.launch {
        db.productDao().insert(Product("p_${System.currentTimeMillis()}", name.trim(), points.trim()))
        refreshProducts()
    }
    fun deleteProduct(id: String) = viewModelScope.launch { db.productDao().delete(id); refreshProducts() }

    private fun refreshProducts() = viewModelScope.launch { _products.value = db.productDao().all() }

    override fun onCleared() { super.onCleared(); tts.shutdown(); jev.close() }
}
