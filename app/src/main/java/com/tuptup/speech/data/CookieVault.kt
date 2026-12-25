package com.tuptup.speech.data

import android.util.Log
import android.webkit.CookieManager
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL

/**
 * Cookie 持久化。
 *
 * 重要事实：系统浏览器（Chrome/微信内置）和 App 的 WebView **不共享 Cookie 存储**，
 * 所以「用系统浏览器登录再抓 Cookie」永远抓不到。唯一可靠的做法就是让用户在本 App
 * 内嵌 WebView 里登录，然后由原生层从 CookieManager 导出（含 HttpOnly，JS 读不到）。
 *
 * 快照格式：JSON 数组，每项 {domain, pair}。domain 是实际观测到该 Cookie 的 host，
 * pair 是 "k=v"。恢复时按 host 写回 CookieManager。
 */
object CookieVault {
    private const val TAG = "CookieVault"

    /** 单 URL 导出（兼容旧调用） */
    fun export(url: String): String = export(listOf(url))

    /**
     * 从多个 URL 导出 Cookie：
     * - 登录页 / 直播页原始 URL（保留 Path 维度）；
     * - 用户实际访问过的 URL（含登录后跳转路径）；
     * - 各层主域根路径（覆盖 Domain=.weixin.qq.com 这类跨子域 Cookie）。
     */
    fun export(urls: Collection<String>): String {
        return try {
            val mgr = CookieManager.getInstance()
            mgr.flush()
            val arr = JSONArray()
            val seen = HashSet<String>()
            for (url in urls) {
                if (url.isBlank()) continue
                val host = try { URL(url).host } catch (_: Exception) { continue }
                if (host.isBlank()) continue
                // open.weixin.qq.com 只是扫码授权的中转域，它的 cookie 对直播间接口无用，别混进快照
                if (host.equals("open.weixin.qq.com", ignoreCase = true)) continue
                val raw = mgr.getCookie(url).orEmpty()
                for (part in raw.split(";")) {
                    val kv = part.trim()
                    if (!kv.contains("=")) continue
                    val name = kv.substringBefore("=").trim()
                    if (name.isEmpty()) continue
                    val key = host + "|" + kv
                    if (!seen.add(key)) continue
                    arr.put(JSONObject().apply {
                        put("domain", host)
                        put("pair", kv)
                    })
                }
            }
            if (arr.length() == 0) "" else arr.toString()
        } catch (e: Exception) {
            Log.w(TAG, "export failed: ${e.message}")
            ""
        }
    }

    /**
     * 生成需要扫描的 URL 集合：原始 URL + 逐级主域根路径 + 实际访问过的 URL。
     * 例如 channels.weixin.qq.com → channels.weixin.qq.com / weixin.qq.com / qq.com。
     */
    fun urlsFor(loginUrl: String, liveUrl: String, visited: Collection<String> = emptyList()): List<String> {
        val out = LinkedHashSet<String>()
        out.add(loginUrl)
        out.add(liveUrl)
        out.addAll(visited.filter { it.isNotBlank() })
        for (u in listOf(loginUrl, liveUrl)) {
            try {
                val parsed = URL(u)
                val labels = parsed.host.split(".")
                if (labels.size < 2) continue
                for (i in labels.size - 2 downTo 0) {
                    out.add(parsed.protocol + "://" + labels.drop(i).joinToString(".") + "/")
                }
            } catch (_: Exception) {}
        }
        return out.toList()
    }

    /** 把快照恢复到 CookieManager：登录页和开播页共用同一 WebView 数据目录 */
    fun restore(snapshot: String, url: String) {
        if (snapshot.isBlank()) return
        try {
            val mgr = CookieManager.getInstance()
            mgr.setAcceptCookie(true)
            val arr = JSONArray(snapshot)
            val scheme = url.substringBefore("://").ifBlank { "https" }
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val pair = o.optString("pair", "")
                if (!pair.contains("=")) continue
                val domain = o.optString("domain", "").ifBlank { URL(url).host }
                mgr.setCookie("$scheme://$domain/", pair)
            }
            mgr.flush()
            Log.d(TAG, "restored ${arr.length()} cookies (for $url)")
        } catch (e: Exception) {
            Log.w(TAG, "restore($url) failed: ${e.message}")
        }
    }

    /**
     * 各平台「已登录」的会话 Cookie 名。只有这些 cookie 才算真正登录，
     * 避免拿页面自带的埋点/设备类 cookie（如 sessionid、Hm_lvt）误判成已登录。
     */
    private val SESSION_COOKIES: Map<String, List<String>> = mapOf(
        "平台直播通用版" to listOf(),
        "抖音" to listOf("sessionid", "sessionid_ss", "sid_tt", "passport_csrf_token", "uid_tt"),
        "抖音团购" to listOf("sessionid", "sessionid_ss", "sid_tt", "passport_csrf_token"),
        "巨量百应" to listOf("sessionid", "sessionid_ss", "sid_tt", "passport_csrf_token", "x-tt-token"),
        "快手" to listOf("passToken", "kuaishou.server.web_st", "userId", "kuaishou.api_st", "passToken"),
        "快手本地生活" to listOf("passToken", "kuaishou.server.web_st", "userId"),
        "淘宝直播" to listOf("cookie2", "unb", "sgcookie", "csg", "munb"),
        "淘宝直播中控" to listOf("cookie2", "unb", "sgcookie", "csg", "munb"),
        "拼多多" to listOf("PDDAccessToken", "EPassportToken", "api_uid", "mall.fe.pc_ssoid"),
        "多多直播中控" to listOf("PDDAccessToken", "EPassportToken", "api_uid"),
        "小红书" to listOf("web_session", "a1", "webId", "gid"),
        "小红书买手" to listOf("web_session", "a1", "webId", "gid"),
        "京东直播" to listOf("pin", "thor", "3AB9D23F7A4B3CSS", "light_key"),
        "视频号" to listOf("finder_login_token", "finder_login_token_id", "mmfinderassistant_token", "mmfinderassistant_token_id"),
        "B站" to listOf("SESSDATA", "bili_jct", "DedeUserID", "sid"),
        "斗鱼直播" to listOf("acf_uid", "acf_auth", "acf_nickname"),
        "虎牙直播" to listOf("udb_uid", "udb_auth", "__ysid"),
    )

    /** 默认会话 cookie 名（未单独配置的平台用） */
    private val DEFAULT_SESSION_COOKIES = listOf(
        "sessionid", "sessionid_ss", "sid_tt", "passport_csrf_token", "passToken",
        "web_session", "cookie2", "unb", "PDDAccessToken", "SESSDATA", "bili_jct",
        "finder_login_token", "acf_uid", "udb_uid", "token", "sso_token", "user_id"
    )

    /**
     * 探测页面是否已登录。
     * 只认「会话类 cookie」——页面自带的埋点/设备 cookie（Hm_lvt、sessionid 之类）不算。
     */
    fun loginProbeJs(platformName: String = ""): String {
        val names = (SESSION_COOKIES[platformName] ?: DEFAULT_SESSION_COOKIES).map { it.replace("'", "\\'") }
        val jsArr = names.joinToString(",") { "'$it'" }
        return """
(function(){
  var body = document.body ? (document.body.innerText||'') : '';
  var loginWords = ['立即登录','扫码登录','密码登录','短信登录','请先登录','登录/注册','Sign in','Log in','登录后','请在电脑上','请在电脑端'];
  var hasLogin = false;
  for (var i=0;i<loginWords.length;i++) if (body.indexOf(loginWords[i])>=0) hasLogin = true;
  var ck = document.cookie || '';
  var names = [$jsArr];
  var hit = [];
  for (var i=0;i<names.length;i++){
    var n = names[i];
    var re = new RegExp('(?:^|;\\s*)'+n.replace(/[.*+?^\\${}()|[\\]\\\\]/g,'\\\\\\$&')+'=([^;]*)');
    var m = ck.match(re);
    if (m && m[1] && m[1].length>0) hit.push(n);
  }
  return JSON.stringify({hasLogin:hasLogin, hit:hit, url:location.href});
})()
""".trimIndent()
    }

    /** 解析探测结果；只认会话 cookie 命中 */
    fun isLoggedIn(result: String?, loginUrl: String? = null): Boolean {
        if (result.isNullOrBlank() || result == "null") return false
        return try {
            var raw = result.trim()
            if (raw.startsWith("\"") && raw.endsWith("\"")) {
                raw = raw.removePrefix("\"").removeSuffix("\"").replace("\\\"", "\"")
            }
            val o = JSONObject(raw)
            val hasLogin = o.optBoolean("hasLogin", false)
            // 会话 cookie 命中（新格式）；旧格式兼容
            val hit = o.optJSONArray("hit")
            val sessionHit = hit != null && hit.length() > 0
            val url = o.optString("url", "")
            // 登录组件页（如 qrconnect 授权页）自带会话类 cookie，不能采信，
            // 否则没扫码就显示「已登录」。
            val inLoginComponent = if (url.isBlank()) false else {
                try {
                    val u = URL(url)
                    Regex("(^|[.-])(weixin|qq)\\.com$", RegexOption.IGNORE_CASE).containsMatchIn(u.host) &&
                        Regex("(^|[/-])(connect|qrconnect|login|passport|signin|mobile)", RegexOption.IGNORE_CASE)
                            .containsMatchIn(u.path)
                } catch (_: Exception) { false }
            }
            // 只认会话 cookie 命中；不再用「离开登录页」「页面有头像」这类弱信号，
            // 否则没登录也会被打勾。
            (sessionHit && !hasLogin && !inLoginComponent)
        } catch (_: Exception) { false }
    }
}
