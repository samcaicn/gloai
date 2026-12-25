package com.lvmuzhibo.app.data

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
     * 探测页面是否已登录。
     * 除了用户标识/会话 Cookie，还看「是否从登录页跳走」——视频号扫码成功后会跳到
     * /platform/...，这是最可靠的信号。
     */
    fun loginProbeJs(): String = """
(function(){
  var body = document.body ? (document.body.innerText||'') : '';
  var loginWords = ['立即登录','扫码登录','密码登录','短信登录','请先登录','登录/注册','Sign in','Log in','登录后','请在电脑上','请在电脑端'];
  var userWords = ['退出登录','账号设置','个人中心设置','Sign out','Logout'];
  var hasLogin = false, hasUser = false;
  for (var i=0;i<loginWords.length;i++) if (body.indexOf(loginWords[i])>=0) hasLogin = true;
  for (var j=0;j<userWords.length;j++) if (body.indexOf(userWords[j])>=0) hasUser = true;
  // 不再序列化整个 outerHTML（视频号页面很大，反复序列化会拖死渲染线程），
  // 改用轻量 DOM 查询判断头像/退出入口。
  try {
    if (document.querySelectorAll('[class*=avatar],[class*=user-info],[class*=userName],[class*=logout]').length > 0) hasUser = true;
  } catch (e) {}
  var ck = document.cookie || '';
  var sessionish = /(session|token|user_id|passport_auth|sso_token)/i.test(ck);
  return JSON.stringify({hasLogin:hasLogin, hasUser:hasUser, sessionish:sessionish, url:location.href});
})()
""".trimIndent()

    /** 解析探测结果；loginUrl 用于判断「已离开登录页」 */
    fun isLoggedIn(result: String?, loginUrl: String? = null): Boolean {
        if (result.isNullOrBlank() || result == "null") return false
        return try {
            var raw = result.trim()
            if (raw.startsWith("\"") && raw.endsWith("\"")) {
                raw = raw.removePrefix("\"").removeSuffix("\"").replace("\\\"", "\"")
            }
            val o = JSONObject(raw)
            val hasLogin = o.optBoolean("hasLogin", false)
            val hasUser = o.optBoolean("hasUser", false)
            val sessionish = o.optBoolean("sessionish", false)
            val url = o.optString("url", "")
            val leftLoginPage = if (loginUrl.isNullOrBlank() || url.isBlank()) false else {
                try {
                    val a = URL(url).host
                    val b = URL(loginUrl).host
                    // 按主域判断（passport.kuaishou.com → www.kuaishou.com 也算同一站）
                    val site = { h: String -> h.split(".").takeLast(2).joinToString(".") }
                    val sameSite = site(a) == site(b)
                    // qrconnect/connect 也是登录组件路径：视频号扫码前停在 open.weixin.qq.com/connect/qrconnect，
                    // 不能算「已离开登录页」，否则没扫码就被误判成已登录。
                    val stillLogin =
                        Regex("(^|[/-])(login|passport|signin|mobile|qrconnect|connect)", RegexOption.IGNORE_CASE)
                            .containsMatchIn(URL(url).path)
                    sameSite && !stillLogin
                } catch (_: Exception) { false }
            }
            // stillLogin 页面（如 qrconnect 授权页）自带会话类 cookie，不能被 sessionish/hasUser 采信，
            // 否则没扫码就显示「已登录」。只有真正离开登录组件页后才认账。
            val inLoginComponent = if (url.isBlank()) false else {
                try {
                    val u = URL(url)
                    Regex("(^|[.-])(weixin|qq)\\.com$", RegexOption.IGNORE_CASE).containsMatchIn(u.host) &&
                        Regex("(^|[/-])(connect|qrconnect|login|passport|signin|mobile)", RegexOption.IGNORE_CASE)
                            .containsMatchIn(u.path)
                } catch (_: Exception) { false }
            }
            ((hasUser || sessionish || leftLoginPage) && !hasLogin && !inLoginComponent)
        } catch (_: Exception) { false }
    }
}
