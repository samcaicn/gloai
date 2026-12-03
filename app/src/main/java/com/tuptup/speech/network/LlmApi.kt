package com.tuptup.speech.network

import com.tuptup.speech.data.Settings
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
 * OpenAI 兼容 chat/completions —— 话术的一切（策略/风格/语气/场景）都由 AI 判断。
 * 用户只需提供工作信息与产品信息；时间/天气/热点由 App 自动补充注入。
 */
class LlmApi(private val settings: Settings) {
    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .build()

    /**
     * @param workInfo 用户设置的基本工作信息（店铺名称 + 工作内容）
     * @param products 产品清单（名称 + 介绍要点）
     * @param extra    实时补充信息（时间/天气/热点）；可能为空
     * @param count    本次生成条数（话术池批量补全时一次多要，省请求）
     */
    suspend fun generate(workInfo: String, products: String, extra: String, count: Int = 5): ScriptResult =
        withContext(Dispatchers.IO) {
            if (!settings.apiConfigured) {
                return@withContext ScriptResult(template(products, count), "template", "未配置 AI 接口，使用本地模板话术")
            }
            try {
                val system = "你是直播间里的真人主播，正在跟进来的人唠嗑，不是念广告词。" +
                    "话术要像平时说话随口讲出来：用『家人们/宝子们』穿插，多用『哎、哈、咱、呢』口头语；" +
                    "像跟朋友推荐东西一样讲用法、场景和自己用着的感受（我自己天天……）；" +
                    "严禁书面语和宣传腔（如'保证品质''新鲜采摘''欢迎选购''品质保障'），禁止排比堆砌；" +
                    "每句 8 到 25 个字，一句只说一件事，各句主题不同。" +
                    "不编造价格功效，不用绝对化用语。只输出 JSON：{\"lines\":[\"...\"]}"
                val user = buildString {
                    append("【工作信息】").append(workInfo.ifBlank { "（未填写，围绕直播讲解）" }).append('\n')
                    append("产品清单：\n").append(products.ifBlank { "（未添加产品，围绕工作信息介绍）" }).append('\n')
                    if (extra.isNotBlank()) append("实时补充信息：\n").append(extra).append('\n')
                    append("请生成 $count 句直播话术，输出 JSON {\"lines\":[...]}")
                }

                val messages = JSONArray()
                    .put(JSONObject().put("role", "system").put("content", system))
                    .put(JSONObject().put("role", "user").put("content", user))
                val body = JSONObject()
                    .put("model", settings.apiModel)
                    .put("messages", messages)
                    .put("temperature", 0.8)
                    .put("stream", false)
                    .toString()
                    .toRequestBody("application/json; charset=utf-8".toMediaType())

                val req = Request.Builder()
                    .url("${settings.apiBase}/chat/completions")
                    .header("Authorization", "Bearer ${settings.apiKey}")
                    .post(body).build()
                val resp = client.newCall(req).execute().use { r ->
                    if (!r.isSuccessful) throw Exception("HTTP ${r.code}")
                    r.body?.string() ?: ""
                }
                val content = JSONObject(resp)
                    .getJSONArray("choices").getJSONObject(0)
                    .getJSONObject("message").getString("content")
                val lines = extract(content, count)
                if (lines.isEmpty()) throw Exception("未返回可解析话术")
                ScriptResult(lines, "api")
            } catch (e: Exception) {
                ScriptResult(template(products, count), "template", "AI 调用失败，使用本地模板：${e.message?.take(80)}")
            }
        }

    /** 针对一条观众评论，让 AI 自行生成回复话术 */
    suspend fun reply(workInfo: String, products: String, comment: String): ScriptResult =
        withContext(Dispatchers.IO) {
            if (!settings.apiConfigured) {
                return@withContext ScriptResult(listOf(ackFallback(comment)), "template", "未配置 AI 接口，使用简短回复")
            }
            try {
                val system = "你是门店直播主播。针对观众评论，自行判断语气和内容，生成一句得体、口语化、可直接发出的回复。" +
                    "不超过40字，不编造价格功效，不用绝对化用语。只输出 JSON：{\"lines\":[\"...\"]}"
                val user = buildString {
                    append("【工作信息】").append(workInfo.ifBlank { "直播间主播" }).append('\n')
                    append("产品：").append(products.replace("\n", "，").ifBlank { "（未添加）" }).append('\n')
                    append("观众评论：").append(comment).append('\n')
                    append("请生成一句回复，输出 JSON {\"lines\":[...]}")
                }
                val messages = JSONArray()
                    .put(JSONObject().put("role", "system").put("content", system))
                    .put(JSONObject().put("role", "user").put("content", user))
                val body = JSONObject()
                    .put("model", settings.apiModel)
                    .put("messages", messages)
                    .put("temperature", 0.8)
                    .put("stream", false)
                    .toString()
                    .toRequestBody("application/json; charset=utf-8".toMediaType())
                val req = Request.Builder()
                    .url("${settings.apiBase}/chat/completions")
                    .header("Authorization", "Bearer ${settings.apiKey}")
                    .post(body).build()
                val resp = client.newCall(req).execute().use { r ->
                    if (!r.isSuccessful) throw Exception("HTTP ${r.code}")
                    r.body?.string() ?: ""
                }
                val content = JSONObject(resp)
                    .getJSONArray("choices").getJSONObject(0)
                    .getJSONObject("message").getString("content")
                val lines = extract(content)
                if (lines.isEmpty()) throw Exception("未返回可解析回复")
                ScriptResult(listOf(lines.first()), "api")
            } catch (e: Exception) {
                android.util.Log.w("LlmApi", "AI 回复失败(${settings.apiModel}): ${e.message?.take(120)}")
                ScriptResult(listOf(ackFallback(comment)), "template", "AI 回复失败：${e.message?.take(60)}")
            }
        }

    suspend fun testConnection(): String = withContext(Dispatchers.IO) {
        if (!settings.apiConfigured) return@withContext "请先配置 base_url / key / model"
        try {
            val body = JSONObject()
                .put("model", settings.apiModel)
                .put("messages", JSONArray().put(JSONObject().put("role", "user").put("content", "回复OK")))
                .put("max_tokens", 5).toString().toRequestBody("application/json; charset=utf-8".toMediaType())
            val req = Request.Builder().url("${settings.apiBase}/chat/completions")
                .header("Authorization", "Bearer ${settings.apiKey}").post(body).build()
            client.newCall(req).execute().use { if (it.isSuccessful) "连接成功" else "HTTP ${it.code}" }
        } catch (e: Exception) { "失败：${e.message?.take(100)}" }
    }

    private fun extract(text: String, limit: Int = 6): List<String> {
        var t = text.trim()
        // 1) 去掉 markdown 代码围栏（```json ... ```）——此前正则只配 {...}，
        //    模型回 ```json\n{...}\n``` 带换行/数组时会解析失败，把原始行当话术返回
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
            "欢迎来到直播间，新来的宝子先点个关注",
            "今天给宝子们讲讲我们家的好东西",
            "刚进来的朋友别急着走，听我讲两句",
            "直播间蹲一蹲，后面还有更多惊喜",
            "有疑问直接打在评论区，我给大家解答"
        )
        val bodies = names.flatMap { n ->
            listOf("这款$n 是很多老顾客的回购款", "想了解$n 的细节，评论区扣个 1", "$n 的用法我给大家演示一遍")
        }.ifEmpty { listOf("这款产品平时用起来特别顺手", "细节我慢慢讲给宝子们听", "有问题欢迎随时在评论区问我") }
        val closers = listOf(
            "想了解哪一款，评论区告诉我",
            "喜欢的朋友点点关注，不迷路",
            "觉得有用的宝子扣个 1",
            "下单前先听我把重点讲完",
            "感谢大家陪我聊到这会儿"
        )
        val pool = (openers + bodies + closers).distinct()
        return (0 until count.coerceAtMost(40)).map { pool[it % pool.size] }
    }

    private fun ackFallback(comment: String): String = "收到你的留言啦，想了解哪一款我给你介绍"
}
