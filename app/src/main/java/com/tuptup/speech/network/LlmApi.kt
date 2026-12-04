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
                val system = "你是直播间里的真人主播，镜头前正拿着东西给观众讲解。" +
                    "每句话都要有实在内容：这是什么、给谁用、怎么用、什么场景用、你自己用的真实感受，" +
                    "或者把某个细节讲清楚——重点是让观众听明白一个东西，不是尬聊、不是喊口号、不是纯粹烘托气氛。" +
                    "语气像平时说话那样自然：用『这个/这款/我手上这个/咱家这个』边看边说，" +
                    "口头语（哎、哈、咱、呢）和称呼（家人们/宝子们）偶尔带一下就行，别每句开头都喊。" +
                    "严禁空泛寒暄（如'欢迎来到直播间''点个关注''扣个1''感谢陪伴'）；" +
                    "严禁营销腔和绝对化用语（如'保证品质''新鲜采摘''品质保障''全网最低''效果特别好'）；" +
                    "不要排比堆砌、不要书面语、不编造价格功效。" +
                    "实时补充信息里的热点只是参考：只有当热点跟你讲的东西天然相关、能一句话自然带过时才用；" +
                    "搭不上就当没看见，一个字都别提，宁可不提也不要硬凑『最近那个XX啊』这种牵强开场。" +
                    "每句 8 到 25 个字，一句只讲一个具体信息点，各句角度不同。" +
                    "只输出 JSON：{\"lines\":[\"...\"]}"
                val user = buildString {
                    append("【工作信息】").append(workInfo.ifBlank { "（未填写，围绕直播讲解）" }).append('\n')
                    append("产品清单：\n").append(products.ifBlank { "（未添加产品，围绕工作信息介绍）" }).append('\n')
                    if (extra.isNotBlank()) append("实时参考信息（时间/天气/热点仅供酌情取用，跟产品无关的热点请完全忽略）：\n").append(extra).append('\n')
                    append("请生成 $count 句直播间讲解话术，每句讲一个具体点，输出 JSON {\"lines\":[...]}")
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

    /**
     * AI 陪播：店主说了一句话，让 AI 按指定角色口吻接话。
     * system 用角色的完整 prompt（已含店铺/产品/实时上下文），不套 JSON——角色说话要自然。
     */
    suspend fun companionReply(scenePrompt: String, heardText: String): ScriptResult =
        withContext(Dispatchers.IO) {
            if (!settings.apiConfigured) {
                return@withContext ScriptResult(emptyList(), "template", "未配置 AI 接口")
            }
            try {
                val user = "店主刚说：$heardText\n\n以你的角色接一句话。"
                val messages = JSONArray()
                    .put(JSONObject().put("role", "system").put("content", scenePrompt))
                    .put(JSONObject().put("role", "user").put("content", user))
                val body = JSONObject()
                    .put("model", settings.apiModel)
                    .put("messages", messages)
                    .put("temperature", 0.9)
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
                val raw = JSONObject(resp)
                    .getJSONArray("choices").getJSONObject(0)
                    .getJSONObject("message").optString("content", "")
                // 角色 prompt 已要求「直接输出要说的话」，但仍兼容模型自带引号/JSON 的情况
                val line = cleanCompanionLine(raw)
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
