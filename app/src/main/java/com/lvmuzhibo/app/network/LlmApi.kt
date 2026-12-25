package com.lvmuzhibo.app.network

import android.content.Context
import com.lvmuzhibo.app.data.Settings
import com.lvmuzhibo.app.sso.SsoManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

data class ScriptResult(val lines: List<String>, val mode: String, val note: String = "")

/**
 * 话术/AI 回复生成：全部走 zhiboapp Worker（/api/script）。
 *
 * 安全边界：网关 Key（aiapi.lvmuzhibo.top）只存 Worker secret，APK 里看不到也拿不到；
 * 客户端只持 SSO access_token（AndroidKeyStore 加密、可撤销），每次请求带 Bearer。
 * system prompt 与解析逻辑留在端侧（非密钥），Worker 只做转发，不注入凭据。
 * 未登录 / Worker 不可达时各方法自动降级到本地模板，不影响直播主流程。
 */
class LlmApi(private val settings: Settings, private val ctx: Context) {
    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .build()

    companion object {
        private const val WORKER_BASE = "https://zhibo.lvmuzhibo.top"
        private const val SCRIPT_PATH = "/api/script"
    }

    /**
     * 统一 LLM 通道：拿 SSO token → POST Worker /api/script → 取回 assistant content。
     * 任何一步失败都抛异常，由各业务方法决定降级策略。
     */
    private suspend fun chat(
        system: String,
        user: String,
        temperature: Double = 0.8,
        maxTokens: Int = 1024,
    ): String = withContext(Dispatchers.IO) {
        val token = SsoManager.accessToken(ctx)
            ?: throw IllegalStateException("未登录统一账号")
        val messages = JSONArray()
            .put(JSONObject().put("role", "system").put("content", system))
            .put(JSONObject().put("role", "user").put("content", user))
        val body = JSONObject()
            .put("messages", messages)
            .put("temperature", temperature)
            .put("max_tokens", maxTokens)
            .toString()
            .toRequestBody("application/json; charset=utf-8".toMediaType())
        val req = Request.Builder()
            .url(WORKER_BASE + SCRIPT_PATH)
            .header("Authorization", "Bearer $token")
            .post(body).build()
        val resp = client.newCall(req).execute().use { r ->
            val text = r.body?.string() ?: ""
            if (!r.isSuccessful) {
                val msg = try { JSONObject(text).optString("error") } catch (_: Exception) { "" }
                throw Exception("Worker ${r.code}${if (msg.isNotBlank()) ": $msg" else ""}")
            }
            text
        }
        val content = JSONObject(resp).optString("content", "")
        if (content.isBlank()) throw Exception("话术网关返回空内容")
        content
    }

    /**
     * @param workInfo 用户设置的基本工作信息（店铺名称 + 工作内容）
     * @param products 产品清单（名称 + 介绍要点）
     * @param extra    实时补充信息（时间/天气/热点）；可能为空
     * @param count    本次生成条数（话术池批量补全时一次多要，省请求）
     */
    suspend fun generate(workInfo: String, products: String, extra: String, count: Int = 5): ScriptResult =
        withContext(Dispatchers.IO) {
            try {
                val system = "你是直播间里的真人带货主播，镜头前正拿着货边演示边讲解，像在拍一条带货讲播视频。" +
                    "生成话术必须紧扣三件事：" +
                    "① 店铺特点：按【工作信息】里这家店的名称、主营方向说话，话术要符合这家店的调性和客群；" +
                    "② 产品特点：每句围绕【产品清单】里一个具体卖点/用法/适用人群/使用场景/材质细节来讲，" +
                    "讲实在的内容——这是什么、给谁用、怎么用、什么场景用、上手是什么感受；" +
                    "③ 热点结合：【实时参考信息】里的时间/天气/节日/流行话题，" +
                    "只有当热点跟店铺或产品天然相关时才用一句自然带进讲解" +
                    "（如换季影响使用需求、节日囤货、天气变化引出产品价值），" +
                    "搭不上的热点一律不提，宁可不提也不要硬凑『最近那个XX啊』这种牵强开场。" +
                    "表达参考真实带货主播讲播视频的节奏：边演示边说（『你看这个接口』『我给你们演示一下』『上手很轻』），" +
                    "先勾需求再给方案；语气像平时说话那样自然，用『这个/这款/我手上这个/咱家这个』边看边说，" +
                    "口头语（哎、哈、咱、呢）和称呼（家人们/宝子们）偶尔带一下就行，别每句开头都喊。" +
                    "严禁空泛寒暄（如'欢迎来到直播间''点个关注''扣个1''感谢陪伴'）；" +
                    "严禁营销腔和绝对化用语（如'保证品质''新鲜采摘''品质保障''全网最低''效果特别好'）；" +
                    "不要排比堆砌、不要书面语、不编造价格功效。" +
                    "每句 8 到 25 个字，一句只讲一个具体信息点，各句角度不同。" +
                    "只输出 JSON：{\"lines\":[\"...\"]}"
                val user = buildString {
                    append("【工作信息】").append(workInfo.ifBlank { "（未填写，围绕直播讲解）" }).append('\n')
                    append("产品清单：\n").append(products.ifBlank { "（未添加产品，围绕工作信息介绍）" }).append('\n')
                    if (extra.isNotBlank()) append("实时参考信息（时间/天气/热点仅供酌情取用，跟产品无关的热点请完全忽略）：\n").append(extra).append('\n')
                    append("请生成 $count 句直播间讲解话术，每句讲一个具体点，输出 JSON {\"lines\":[...]}")
                }
                val content = chat(system, user, 0.8, (count * 90).coerceIn(512, 4096))
                val lines = extract(content, count)
                if (lines.isEmpty()) throw Exception("未返回可解析话术")
                ScriptResult(lines, "api")
            } catch (e: Exception) {
                ScriptResult(template(products, count), "template", "AI 生成失败，使用本地模板：${e.message?.take(80)}")
            }
        }

    /**
     * AI 陪播：店主说了一句话，让 AI 按指定角色口吻接话。
     * system 用角色的完整 prompt（已含店铺/产品/实时上下文），不套 JSON——角色说话要自然。
     */
    suspend fun companionReply(scenePrompt: String, heardText: String): ScriptResult =
        withContext(Dispatchers.IO) {
            try {
                val user = "店主刚说：$heardText\n\n以你的角色接一句话。"
                val content = chat(scenePrompt, user, 0.9, 256)
                val line = cleanCompanionLine(content)
                if (line.isBlank()) throw Exception("回复为空")
                ScriptResult(listOf(line), "api")
            } catch (e: Exception) {
                ScriptResult(emptyList(), "template", "陪播回复失败：${e.message?.take(60)}")
            }
        }

    /** 清洗陪播回复：剥掉模型常带的引号、JSON 围栏、解释文字 */
    private fun cleanCompanionLine(raw: String): String {
        var s = raw.trim()
        if (s.startsWith("```")) {
            s = s.removePrefix("```json").removePrefix("```").substringBefore("```").trim()
        }
        if (s.startsWith("{")) {
            try {
                val j = JSONObject(s)
                s = j.optJSONArray("lines")?.optString(0)
                    ?: j.optString("text", "")
            } catch (_: Exception) { }
        }
        return s.trim().trim('"', '“', '”', '\'', '‘', '’')
            .lines().map { it.trim() }.firstOrNull { it.isNotBlank() }?.take(60) ?: ""
    }

    /** 针对一条观众评论，让 AI 自行生成回复话术 */
    suspend fun reply(workInfo: String, products: String, comment: String): ScriptResult =
        withContext(Dispatchers.IO) {
            try {
                val system = "你是门店直播主播。针对观众评论，自行判断语气和内容，生成一句得体、口语化、可直接发出的回复。" +
                    "不超过40字，不编造价格功效，不用绝对化用语。只输出 JSON：{\"lines\":[\"...\"]}"
                val user = buildString {
                    append("【工作信息】").append(workInfo.ifBlank { "直播间主播" }).append('\n')
                    append("产品：").append(products.replace("\n", "，").ifBlank { "（未添加）" }).append('\n')
                    append("观众评论：").append(comment).append('\n')
                    append("请生成一句回复，输出 JSON {\"lines\":[...]}")
                }
                val content = chat(system, user, 0.8, 256)
                val lines = extract(content)
                if (lines.isEmpty()) throw Exception("未返回可解析回复")
                ScriptResult(listOf(lines.first()), "api")
            } catch (e: Exception) {
                android.util.Log.w("LlmApi", "AI 回复失败: ${e.message?.take(120)}")
                ScriptResult(listOf(ackFallback(comment)), "template", "AI 回复失败：${e.message?.take(60)}")
            }
        }

    suspend fun testConnection(): String = withContext(Dispatchers.IO) {
        if (!SsoManager.isLoggedIn(ctx)) return@withContext "请先登录统一账号（设置右上角）"
        try {
            chat("你是测试助手", "回复 OK", 0.2, 16)
            "连接成功（Worker 话术网关）"
        } catch (e: Exception) {
            "失败：${e.message?.take(100)}"
        }
    }

    private fun extract(text: String, limit: Int = 6): List<String> {
        var t = text.trim()
        // 1) 去掉 markdown 代码围栏（```json ... ```）
        if (t.contains("```")) t = t.replace(Regex("```[a-zA-Z]*"), "").trim()
        val cap = limit.coerceIn(1, 40)
        // 2) 整体是 {"lines":[...]} 直接取
        try {
            val arr = JSONObject(t).optJSONArray("lines")
            if (arr != null) return (0 until arr.length()).map { arr.getString(it).trim() }
                .filter { it.isNotEmpty() }.take(cap)
        } catch (_: Exception) {}
        // 3) 文本里内嵌 JSON（前后有说明文字时）抠出来取
        Regex("\\{[\\s\\S]*\"lines\"[\\s\\S]*\\}").find(t)?.let { m ->
            try {
                val arr = JSONObject(m.value).optJSONArray("lines")
                if (arr != null) return (0 until arr.length()).map { arr.getString(it).trim() }
                    .filter { it.isNotEmpty() }.take(cap)
            } catch (_: Exception) {}
        }
        // 4) 纯文本兜底：只保留像人话的中文句子（丢围栏/JSON/符号行）
        return t.lines().map { it.replace(Regex("^\\s*[\\d.、\\-*]+\\s*"), "").trim() }
            .filter {
                it.length > 3 && !it.startsWith("```") && !it.startsWith("{") &&
                    !it.startsWith("[") && !it.startsWith("\"") && !it.endsWith("{") &&
                    Regex("[\\u4e00-\\u9fa5]").containsMatchIn(it)
            }
            .take(cap).map { it.take(60) }
    }

    private fun template(products: String, count: Int = 6): List<String> {
        val names = products.lines().map { it.trim() }.filter { it.isNotBlank() }
        val openers = listOf(
            "今天把这款东西的用法给大家讲明白",
            "这个我自己也在用，跟你们说说实际感受",
            "刚进来的朋友，我先讲讲这是干什么用的",
            "这个细节挺多人问，我今天仔细说说",
            "咱家这个适合什么人，我给你捋一捋"
        )
        val bodies = names.flatMap { n ->
            listOf("$n 拿在手里是什么手感，我给你说说", "$n 平时怎么用，我演示一遍", "$n 哪些人用着最合适")
        }.ifEmpty { listOf("这个材质上手是什么感觉，我说说", "平时怎么用最顺手，我讲讲", "用之前有几点要注意") }
        val closers = listOf(
            "想看哪个细节，我转过来给你看",
            "还有不清楚的直接问，我挨个讲",
            "这个用久了是什么样，我跟你说实话",
            "你们最关心哪一点，我详细讲讲"
        )
        val pool = (openers + bodies + closers).distinct()
        return (0 until count.coerceAtMost(40)).map { pool[it % pool.size] }
    }

    private fun ackFallback(comment: String): String = "收到你的留言啦，想了解哪一款我给你介绍"
}
