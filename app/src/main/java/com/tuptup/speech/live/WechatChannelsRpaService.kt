package com.tuptup.speech.live

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.AccessibilityServiceInfo
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import com.tuptup.speech.tts.TtsEngine

/**
 * 复刻「AI无人直播」App 的视频号方案（com.yunke.rpa.business.scripts.wechatvideo）：
 * 不登录视频号助手网页、不抓 cookie，而是直接操作用户已登录的微信 App：
 *   - FinderLiveAnchor*Activity 判定主播直播页
 *   - RecyclerView 里的 TextView 当评论来源
 *   - 聊一聊输入框 + 发送按钮做回复
 *   - 弹窗/录播验证/结束页数据按原文匹配
 */
class WechatChannelsRpaService : AccessibilityService() {

    private val handler = Handler(Looper.getMainLooper())
    private val seen = LinkedHashMap<String, Long>()
    @Volatile private var inLive = false
    @Volatile private var lastVerifyAt = 0L
    @Volatile private var lastEvtLogAt = 0L

    override fun onServiceConnected() {
        serviceInfo = serviceInfo?.apply {
            packageNames = arrayOf("com.tencent.mm")
            eventTypes = AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED or
                AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED or
                AccessibilityEvent.TYPE_VIEW_CLICKED
            flags = flags or AccessibilityServiceInfo.FLAG_REPORT_VIEW_IDS or
                AccessibilityServiceInfo.FLAG_INCLUDE_NOT_IMPORTANT_VIEWS
            notificationTimeout = 120
        }
        WechatChannelsRpa.bindService(this)
        Log.d(TAG, "connected")
    }

    override fun onDestroy() {
        WechatChannelsRpa.onServiceDisconnected()
        super.onDestroy()
    }

    override fun onInterrupt() { inLive = false }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val e = event ?: return
        if (e.packageName != "com.tencent.mm") {
            if (inLive && e.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
                WechatChannelsRpa.onState("⚠ 已离开微信，直播可能被中断")
            }
            return
        }
        val root = rootInActiveWindow ?: return
        val texts = ArrayList<String>()
        collectTexts(root, texts)
        val now = System.currentTimeMillis()
        if (now - lastEvtLogAt > 5_000L) {
            lastEvtLogAt = now
            Log.i(TAG, "evt type=${e.eventType} cls=${e.className} inLive=$inLive texts=${texts.size} head=${texts.take(6)}")
        }

        when {
            texts.any { it.contains("录播验证提醒") } -> {
                handleRecordVerify(texts.first { it.contains("录播验证提醒") })
                return
            }
            texts.any { it.contains("真人出镜") || it.contains("口述以下内容") } -> {
                WechatChannelsRpa.onState("⚠ 微信要求真人验证，请手动处理")
                return
            }
            texts.any { it.contains("直播已结束") || it.contains("回放生成后将展示在个人主页") } -> {
                parseEndStats(texts)
                inLive = false
                return
            }
        }

        val cls = e.className?.toString().orEmpty()
        val anchor = cls.contains("FinderLiveAnchor") ||
            texts.any { it.contains("观众总数") || it.contains("评论总数") || it.contains("点赞数") }
        if (anchor || inLive) {
            inLive = true
            WechatChannelsRpa.onState("微信直播中 · 正在采集评论")
            captureComments(root)
        }
    }

    // ---------- 评论采集 ----------

    private fun captureComments(root: AccessibilityNodeInfo) {
        val lists = ArrayList<AccessibilityNodeInfo>()
        collectByClassName(root, "androidx.recyclerview.widget.RecyclerView", lists)
        val sources = if (lists.isEmpty()) listOf(root) else lists
        val items = ArrayList<String>()
        sources.forEach { collectTexts(it, items) }
        if (System.currentTimeMillis() - lastEvtLogAt > 4_500L) {
            lastEvtLogAt = System.currentTimeMillis()
            Log.i(TAG, "capture lists=${lists.size} items=${items.size} sample=${items.take(8)}")
        }

        items.distinct().forEach { raw ->
            val t = raw.trim()
            if (t.length < 2 || t.length > 200 || skip(t)) return@forEach
            val now = System.currentTimeMillis()
            val fresh = synchronized(seen) {
                if (seen.size > 400) {
                    val cutoff = now - 120_000L
                    seen.entries.removeIf { it.value < cutoff }
                }
                val last = seen[t] ?: 0L
                if (now - last < 8_000L) false else { seen[t] = now; true }
            }
            if (!fresh) return@forEach
            val (user, text) = splitUser(t)
            WechatChannelsRpa.onComment(user, text)
        }
    }

    private fun skip(t: String): Boolean =
        t.startsWith("主题") ||                       // 直播间主题标签
        UI_WORDS.any { it in t } || WARN_WORDS.any { it in t } ||
        Regex("^欢迎.{0,16}来到直播间$").matches(t) ||      // 「欢迎XX来到直播间」进场语
        // 「昵称 + 空格 + 来了/进入直播间」进场消息；注意不能按 endsWith("来了") 误杀
        // 观众真实评论（如「进来了」「我来了」）
        Regex("^[^\\s　]{1,16}[\\s　]+(?:来了|进入直播间|来到直播间)$").matches(t) ||
        Regex("^(微信|视频号|直播|关注|粉丝|观众|点赞|评论|分享|更多|返回|设置|关闭|确定|取消|完成|发送|聊一聊|随机匹配|继续匹配)$")
            .matches(t)

    private fun splitUser(raw: String): Pair<String, String> {
        Regex("^([^：:]{1,16})[：:]\\s*(.+)$").find(raw)?.let {
            return it.groupValues[1].trim() to it.groupValues[2].trim()
        }
        Regex("^(.{1,16}?)\\s+(来了|进入直播间|来到直播间)$").find(raw)?.let {
            return it.groupValues[1].trim() to it.groupValues[2].trim()
        }
        return "宝子" to raw
    }

    // ---------- 回复 ----------

    fun reply(text: String): Boolean {
        val root = rootInActiveWindow ?: return false
        val edits = ArrayList<AccessibilityNodeInfo>()
        collectByClassName(root, "android.widget.EditText", edits)
        val edit = edits.firstOrNull { it.isEnabled }
        if (edit != null) return sendInto(edit, root, text)
        // 输入框未展开：点「聊一聊」打开输入面板，延迟后重试发送
        val chat = findByText(root, "聊一聊").firstOrNull { it.isEnabled }
        if (chat?.performAction(AccessibilityNodeInfo.ACTION_CLICK) == true) {
            WechatChannelsRpa.onState("正在打开聊天输入框…")
            handler.postDelayed({
                val r2 = rootInActiveWindow
                if (r2 == null) {
                    WechatChannelsRpa.onState("回复失败：窗口不可用")
                    return@postDelayed
                }
                val es = ArrayList<AccessibilityNodeInfo>()
                collectByClassName(r2, "android.widget.EditText", es)
                val e2 = es.firstOrNull { it.isEnabled }
                if (e2 == null) {
                    WechatChannelsRpa.onState("回复失败：未找到输入框")
                } else {
                    sendInto(e2, r2, text)
                }
            }, 800L)
            return true
        }
        WechatChannelsRpa.onState("回复失败：未找到聊一聊按钮")
        return false
    }

    private fun sendInto(
        edit: AccessibilityNodeInfo, root: AccessibilityNodeInfo, text: String
    ): Boolean {
        val args = Bundle().apply {
            putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, text)
        }
        if (!edit.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args)) {
            WechatChannelsRpa.onState("回复失败：无法输入文本")
            return false
        }
        val send = findByText(root, "发送").firstOrNull { it.isEnabled }
        val ok = send?.performAction(AccessibilityNodeInfo.ACTION_CLICK) == true
        WechatChannelsRpa.onState(if (ok) "评论已回复" else "回复失败：未找到发送按钮")
        return ok
    }

    // ---------- 开播 / 关播（尽力而为，来自反编译的操作序列） ----------

    fun startLive(title: String?): Boolean {
        WechatChannelsRpa.openWechat(applicationContext)
        WechatChannelsRpa.onState("正在微信里打开视频号开播页…")
        val steps: List<Pair<Long, () -> Boolean>> = listOf(
            1400L to { clickAny("发现", "微信") },
            1200L to { clickAny("视频号") },
            1200L to { clickAny("个人中心", "我") },
            1200L to { clickAny("发起直播", "开播", "直播") },
            1000L to { clickAny("简易版", "完整版") },
            900L to { dismissDialogs() },
            800L to { if (title.isNullOrBlank()) true else setFirstEditText(title) },
            700L to { clickAny("完成", "下一步") },
            1200L to { clickAny("开始直播", "开始") },
            1000L to { dismissDialogs() }
        )
        var delay = 0L
        steps.forEach { (d, action) ->
            delay += d
            handler.postDelayed({
                runCatching(action).onFailure { Log.w(TAG, "startLive step failed", it) }
            }, delay)
        }
        return true
    }

    fun stopLive(): Boolean {
        val root = rootInActiveWindow ?: return false
        val close = runCatching {
            root.findAccessibilityNodeInfosByViewId("com.tencent.mm:id/igx").firstOrNull()
        }.getOrNull()
        val ok = close?.performAction(AccessibilityNodeInfo.ACTION_CLICK) == true || clickAny("结束")
        handler.postDelayed({ clickAny("结束直播", "确定", "确认结束") }, 800L)
        WechatChannelsRpa.onState(if (ok) "已发送关播指令" else "关播失败：请手动结束直播")
        return ok
    }

    private fun clickAny(vararg words: String): Boolean {
        val root = rootInActiveWindow ?: return false
        for (w in words) {
            val node = findByText(root, w).firstOrNull { it.isEnabled } ?: continue
            if (node.performAction(AccessibilityNodeInfo.ACTION_CLICK)) {
                Log.d(TAG, "click $w")
                return true
            }
        }
        return false
    }

    private fun dismissDialogs(): Boolean {
        val root = rootInActiveWindow ?: return false
        for (w in arrayOf("同意并继续", "允许", "我知道了", "不再提醒", "始终允许")) {
            val n = findByText(root, w).firstOrNull { it.isEnabled } ?: continue
            if (n.performAction(AccessibilityNodeInfo.ACTION_CLICK)) return true
        }
        return false
    }

    private fun setFirstEditText(value: String): Boolean {
        val root = rootInActiveWindow ?: return false
        val edits = ArrayList<AccessibilityNodeInfo>()
        collectByClassName(root, "android.widget.EditText", edits)
        val edit = edits.firstOrNull { it.isEnabled } ?: return false
        return edit.performAction(
            AccessibilityNodeInfo.ACTION_SET_TEXT,
            Bundle().apply {
                putCharSequence(
                    AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, value
                )
            }
        )
    }

    // ---------- 弹窗 / 结束页 ----------

    private fun handleRecordVerify(text: String) {
        val now = System.currentTimeMillis()
        if (now - lastVerifyAt < 30_000L) return
        val quote = Regex("“([^”]+)”").find(text)?.groupValues?.getOrNull(1)
        if (quote.isNullOrBlank()) {
            WechatChannelsRpa.onState("⚠ 录播验证提醒，请手动口播")
            return
        }
        lastVerifyAt = now
        WechatChannelsRpa.onState("检测到录播验证，自动口播：$quote")
        runCatching { TtsEngine.get(applicationContext).speak(quote, null, 1f) }
    }

    private fun parseEndStats(texts: List<String>) {
        val joined = texts.joinToString(" ")
        fun grab(re: String): String =
            Regex(re).find(joined)?.groupValues?.getOrNull(1) ?: "?"
        val detail = listOf(
            "观众" to grab("观众总数[：: ]*(\\d+)"),
            "最高在线" to grab("最高在线(\\d+)人"),
            "新增关注" to grab("新增关注(\\d+)人"),
            "点赞" to grab("点赞次数[：: ]*(\\d+)"),
            "评论" to grab("评论次数(\\d+)次"),
            "分享" to grab("分享次数(\\d+)次")
        ).joinToString(" · ") { "${it.first} ${it.second}" }
        WechatChannelsRpa.onState("直播已结束 $detail")
        Log.d(TAG, "endStats=$detail")
    }

    // ---------- 节点工具 ----------

    private fun collectTexts(node: AccessibilityNodeInfo?, out: MutableList<String>) {
        node ?: return
        node.text?.toString()?.trim()?.takeIf { it.isNotEmpty() }?.let { out.add(it) }
        node.contentDescription?.toString()?.trim()?.takeIf { it.isNotEmpty() }?.let { out.add(it) }
        for (i in 0 until node.childCount) collectTexts(node.getChild(i), out)
    }

    private fun collectByClassName(
        node: AccessibilityNodeInfo?, className: String, out: MutableList<AccessibilityNodeInfo>
    ) {
        node ?: return
        if (node.className?.toString() == className) out.add(node)
        for (i in 0 until node.childCount) collectByClassName(node.getChild(i), className, out)
    }

    private fun findByText(root: AccessibilityNodeInfo, text: String): List<AccessibilityNodeInfo> =
        runCatching { root.findAccessibilityNodeInfosByText(text) }.getOrDefault(emptyList())

    companion object {
        private const val TAG = "VhRpa"
        private val UI_WORDS = arrayOf(
            "观众总数", "点赞数", "关注数", "评论总数", "最高在线", "分享次数",
            "直播时长", "数据详情", "数据概览", "直播已结束", "回放生成后",
            "真人出镜", "口述以下内容", "录播验证", "结束直播", "生成", "更多", "横屏"
        )
        /** 微信系统提醒/违规警告横幅，不是观众评论，必须跳过 */
        private val WARN_WORDS = arrayOf(
            "可能影响观众体验", "请及时调整", "直播内容涉及", "画面光线",
            "违规", "系统提示", "官方提醒", "存在风险", "审核", "申诉"
        )
    }
}
