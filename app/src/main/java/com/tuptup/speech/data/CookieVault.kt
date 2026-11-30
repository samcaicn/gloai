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
  var loginWords = ['登录','登陆','扫码登录','立即登录','Sign in','Log in','请先登录'];
  var userWords = ['退出登录','个人中心','我的账号','我的主页','账号设置','登出','Sign out','我的直播'];
  var hasLogin = false, hasUser = false;
  for (var i=0;i<loginWords.length;i++) if (body.indexOf(loginWords[i])>=0) hasLogin = true;
  for (var j=0;j<userWords.length;j++) if (body.indexOf(userWords[j])>=0) hasUser = true;
  // cookie 里是否有常见会话字段
  var ck = document.cookie || '';
  var sessionish = /(session|token|uid|user_id|passport|sso|sid|auth)/i.test(ck);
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
