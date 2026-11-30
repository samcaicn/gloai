package com.tuptup.speech.data

import android.content.Context
import android.util.Log
import android.webkit.CookieManager
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL

/**
 * Cookie 持久化：把 WebView 内存 cookie 导出成快照存 SharedPreferences，
 * 下次进入登录页/开播页时按 URL 恢复。解决两个真实问题：
 *  1) 用户杀进程、系统回收 WebView 后登录态丢失，开播页变未登录；
 *  2) 登录页与开播页是不同 WebView 实例，cookie 需显式同步。
 *
 * 快照格式：JSON 数组，每项 {url, value}，value 是 "k=v; Domain=...; Path=..." 完整串。
 */
object CookieVault {
    private const val TAG = "CookieVault"

    /** 导出指定 URL 的主域 cookie 列表（含 Domain/Path，便于跨子域恢复） */
    fun export(url: String): String {
        return try {
            val mgr = CookieManager.getInstance()
            val raw = mgr.getCookie(url) ?: return ""
            val host = URL(url).host
            val base = host.split(".").takeLast(2).joinToString(".")
            val arr = JSONArray()
            raw.split(";").map { it.trim() }.filter { it.contains("=") }.forEach { kv ->
                val name = kv.substringBefore("=").trim()
                if (name.isEmpty()) return@forEach
                // 保留原始 "k=v"，恢复时按主域下发（HttpOnly/Secure 由 WebView 重新判定）
                val item = JSONObject().apply {
                    put("domain", base)
                    put("pair", kv)
                }
                arr.put(item)
            }
            arr.toString()
        } catch (e: Exception) {
            Log.w(TAG, "export($url) failed: ${e.message}")
            ""
        }
    }

    /** 把快照恢复到 CookieManager：登录页与开播页共用一个 WebView 数据目录，恢复后两处都生效 */
    fun restore(snapshot: String, url: String) {
        if (snapshot.isBlank()) return
        try {
            val mgr = CookieManager.getInstance()
            mgr.setAcceptCookie(true)
            val arr = JSONArray(snapshot)
            val scheme = url.substringBefore("://")
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val pair = o.optString("pair", "")
                if (!pair.contains("=")) continue
                val domain = o.optString("domain", "").ifBlank { URL(url).host }
                // setCookie 需要完整 URL；用主域构造，让 cookie 作用于整个站（含 live 子域）
                mgr.setCookie("$scheme://$domain/", pair)
            }
            mgr.flush()
            Log.d(TAG, "restored ${arr.length()} cookies for $url")
        } catch (e: Exception) {
            Log.w(TAG, "restore($url) failed: ${e.message}")
        }
    }

    /** 探测页面是否已登录：注入 JS 找用户头像/昵称/退出按钮，且不再显示登录入口 */
    fun loginProbeJs(): String = """
(function(){
  var body = document.body ? (document.body.innerText||'') : '';
  var html = document.documentElement ? document.documentElement.outerHTML : '';
  // 「登录」入口：明确的动作词，不含「我的」这种导航词（未登录页也有）
  var loginWords = ['立即登录','扫码登录','密码登录','短信登录','请先登录','登录/注册','Sign in','Log in','登录后'];
  // 「已登录」铁证：退出/账号菜单，或头像 class（各站通用命名）
  var userWords = ['退出登录','账号设置','个人中心设置','Sign out','Logout'];
  var hasLogin = false, hasUser = false;
  for (var i=0;i<loginWords.length;i++) if (body.indexOf(loginWords[i])>=0) hasLogin = true;
  for (var j=0;j<userWords.length;j++) if (body.indexOf(userWords[j])>=0) hasUser = true;
  if (/(avatar|user-?info|user-?name|head-?img|logout)/i.test(html)) hasUser = true;
  // HttpOnly 的会话 cookie 在 document.cookie 里读不到，这里只是辅助信号
  var ck = document.cookie || '';
  var sessionish = /(session|token|user_id|passport_auth|sso_token)/i.test(ck);
  return JSON.stringify({hasLogin:hasLogin, hasUser:hasUser, sessionish:sessionish, url:location.href});
})()
""".trimIndent()

    /** 解析探测结果：有用户标识且无登录入口，或存在会话 cookie 且无登录入口 → 视为已登录 */
    fun isLoggedIn(result: String?): Boolean {
        if (result.isNullOrBlank() || result == "null") return false
        return try {
            val o = JSONObject(result.trim().removePrefix("\"").removeSuffix("\"").replace("\\\"", "\""))
            val hasLogin = o.optBoolean("hasLogin", false)
            val hasUser = o.optBoolean("hasUser", false)
            val sessionish = o.optBoolean("sessionish", false)
            (!hasLogin && (hasUser || sessionish))
        } catch (_: Exception) { false }
    }
}
