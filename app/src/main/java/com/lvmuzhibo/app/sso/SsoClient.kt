package com.lvmuzhibo.app.sso

import android.content.Context
import android.net.Uri
import org.json.JSONObject
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL
import java.security.SecureRandom
import java.util.concurrent.TimeUnit

/**
 * SSO 设备登录客户端（Android）。
 *
 * 用法（Activity 里）：
 *   val client = SsoClient(context, issuerUrl = "https://sso.lvmuzhibo.top", clientId = "myapp")
 *   // 1) 拿授权 URL，用 Custom Tab / 浏览器打开，redirectUri 填你注册的 deep link
 *   val auth = client.createAuthorization(redirectUri = "myapp://sso/callback")
 *   startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(auth.authorizeUrl)))
 *   // 2) deep link 回调拿到 code
 *   val tokens = client.exchangeCode(code, auth.verifier, auth.redirectUri)
 *
 * 依赖：零第三方库（全部用 HttpURLConnection / javax.crypto）。
 */
class SsoClient(
    private val context: Context,
    private val issuerUrl: String,
    private val clientId: String,
) {
    private val store = SsoStore(context, clientId)

    companion object {
        /** SDK 版本号（与服务端 src/version.ts / /sdk/version.json 同一发版列车） */
        const val SDK_VERSION = "1.16.1"
        /** 设备签名协议版本（独立版本线，不随 SDK 升版） */
        const val SIG_VERSION = "SSO1"
        /**
         * 线上版本清单（no-store）。原生 SDK 是本地拷贝，无法运行时自替换：
         * App 启动时在子线程 GET 本 URL，读 version 与 SDK_VERSION 比对，不一致就弹升级提示。
         * 一键升级（在电脑上跑）：
         *   node check-sdk-update.mjs --issuer https://sso.lvmuzhibo.top --dir <SDK目录> --write --all
         * 这里刻意只给常量、不内置网络代码，避免给 SDK 增加额外依赖/权限。
         */
        const val SDK_MANIFEST_URL = "https://sso.lvmuzhibo.top/sdk/version.json"
    }

    data class Authorization(
        val authorizeUrl: String,
        val verifier: String,
        val redirectUri: String,
        /** 设备已绑定到的用户（人类账号）。非空 = 设备登录直接解析为该账号 */
        val userId: String? = null,
    )

    /** 一步接入的分支：设备登录（已绑定）还是人类账号登录（需先绑定） */
    sealed class LoginStep {
        abstract val authorizeUrl: String
        abstract val verifier: String
        abstract val redirectUri: String
        class Device(
            override val authorizeUrl: String,
            override val verifier: String,
            override val redirectUri: String,
        ) : LoginStep()

        class Human(
            override val authorizeUrl: String,
            override val verifier: String,
            override val redirectUri: String,
        ) : LoginStep()
    }

    private fun base(): String = issuerUrl.trimEnd('/')

    private fun nonce(): String {
        val b = ByteArray(16)
        SecureRandom().nextBytes(b)
        return b.joinToString("") { "%02x".format(it) }
    }

    private fun pkce(): Pair<String, String> {
        val verifier = nonce() + nonce()
        val challengeBytes = java.security.MessageDigest.getInstance("SHA-256")
            .digest(verifier.toByteArray())
        val challenge = android.util.Base64.encodeToString(
            challengeBytes,
            android.util.Base64.URL_SAFE or android.util.Base64.NO_PADDING or android.util.Base64.NO_WRAP
        )
        return verifier to challenge
    }

    private fun http(url: String, method: String, headers: Map<String, String>, body: String?): String {
        val conn = URL(url).openConnection() as HttpURLConnection
        conn.requestMethod = method
        conn.connectTimeout = TimeUnit.SECONDS.toMillis(10).toInt()
        conn.readTimeout = TimeUnit.SECONDS.toMillis(15).toInt()
        headers.forEach { (k, v) -> conn.setRequestProperty(k, v) }
        if (body != null) {
            conn.doOutput = true
            conn.setRequestProperty("Content-Type", "application/json")
            OutputStreamWriter(conn.outputStream).use { it.write(body) }
        }
        val code = conn.responseCode
        val stream = if (code in 200..299) conn.inputStream else conn.errorStream
        val text = stream?.bufferedReader()?.use { it.readText() } ?: ""
        if (code !in 200..299) throw IllegalStateException("HTTP $code: $text")
        return text
    }

    /** 已注册就返回缓存，否则注册新设备（唯一一次返回 deviceSecret） */
    fun ensureDevice(): SsoStore.Credentials {
        store.load()?.let { return it }
        val components = SsoFingerprint.collect(context)
        val payload = JSONObject().apply {
            put("clientId", clientId)
            put("platform", "android")
            put("components", JSONObject(components))
        }.toString()
        val res = JSONObject(http("${base()}/device/register", "POST", emptyMap(), payload))
        val cred = SsoStore.Credentials(res.getString("deviceId"), res.getString("deviceSecret"))
        store.save(cred)
        return cred
    }

    /**
     * 登录前置：HMAC 签名请求 → 换取一次性 ticket + authorizeUrl。
     * 打开 authorizeUrl 后，服务端会 302 到 redirectUri?code=xxx（App 的 deep link）。
     */
    fun createAuthorization(redirectUri: String, state: String = nonce()): Authorization {
        val cred = ensureDevice()
        val (verifier, challenge) = pkce()
        val payload = JSONObject().apply {
            put("client_id", clientId)
            put("redirect_uri", redirectUri)
            put("state", state)
            put("code_challenge", challenge)
            put("code_challenge_method", "S256")
        }.toString()

        val ts = (System.currentTimeMillis() / 1000).toString()
        val n = nonce()
        val canonical = listOf("SSO1", "POST", "/device/challenge", ts, n,
            SsoFingerprint.sha256Hex(payload), cred.deviceId).joinToString("\n")
        val sig = SsoFingerprint.hmacHex(cred.deviceSecret, canonical)

        val res = JSONObject(
            http(
                "${base()}/device/challenge", "POST",
                mapOf(
                    "x-sso-device-id" to cred.deviceId,
                    "x-sso-timestamp" to ts,
                    "x-sso-nonce" to n,
                    "x-sso-signature" to sig
                ),
                payload
            )
        )
        val userId = if (res.isNull("userId")) null else res.getString("userId")
        return Authorization(res.getString("authorizeUrl"), verifier, redirectUri, userId)
    }

    /**
     * 人类账号登录授权（邮箱 + 验证码）。用于「设备未绑定人类账号」时——
     * 例如删除 App → 重装系统 → 重装 App，本机设备凭据已丢失，新设备必须先让用户
     * 以真实账号登录一次，再在 [completeHumanLogin] 里把本设备归并到该账号，
     * 从而实现「重装系统后用户识别不变」。
     */
    fun createPasswordAuthorization(redirectUri: String, state: String = nonce()): Authorization {
        val (verifier, challenge) = pkce()
        val query = listOf(
            "response_type" to "code",
            "client_id" to clientId,
            "redirect_uri" to redirectUri,
            "state" to state,
            "code_challenge" to challenge,
            "code_challenge_method" to "S256",
            "provider" to "password",
        ).joinToString("&") { (k, v) -> "${Uri.encode(k)}=${Uri.encode(v)}" }
        return Authorization("${base()}/authorize?$query", verifier, redirectUri)
    }

    /**
     * 用已登录的 access_token 把当前设备归并到该人类账号（重装系统后识别不变的关键）。
     * 调用前需先 [ensureDevice] 拿到本机设备凭据；本方法用相同指纹重新注册，
     * 命中既有设备 → reactivate（deviceId 不变）+ 写入 token 里的 userId。
     */
    fun registerWithToken(accessToken: String) {
        val components = SsoFingerprint.collect(context)
        val payload = JSONObject().apply {
            put("clientId", clientId)
            put("platform", "android")
            put("components", JSONObject(components))
        }.toString()
        val res = JSONObject(
            http(
                "${base()}/device/register", "POST",
                mapOf("Authorization" to "Bearer $accessToken"),
                payload,
            )
        )
        val cred = SsoStore.Credentials(res.getString("deviceId"), res.getString("deviceSecret"))
        store.save(cred)
    }

    /**
     * 一步接入：决定走「设备登录」还是「人类账号登录」。
     *  - 返回 [LoginStep.Device]：直接打开 authorizeUrl，deep link 回来用 [exchangeCode] 换 token。
     *  - 返回 [LoginStep.Human]：打开 authorizeUrl（邮箱+验证码），deep link 回来用 [completeHumanLogin]。
     * 判断依据：/device/challenge 返回的 userId（设备是否已绑定到人类账号）。
     */
    fun beginLoginOrBind(redirectUri: String, state: String = nonce()): LoginStep {
        val cred = ensureDevice()
        val (verifier, challenge) = pkce()
        val payload = JSONObject().apply {
            put("client_id", clientId)
            put("redirect_uri", redirectUri)
            put("state", state)
            put("code_challenge", challenge)
            put("code_challenge_method", "S256")
        }.toString()
        val ts = (System.currentTimeMillis() / 1000).toString()
        val n = nonce()
        val canonical = listOf("SSO1", "POST", "/device/challenge", ts, n,
            SsoFingerprint.sha256Hex(payload), cred.deviceId).joinToString("\n")
        val sig = SsoFingerprint.hmacHex(cred.deviceSecret, canonical)
        val res = JSONObject(
            http(
                "${base()}/device/challenge", "POST",
                mapOf(
                    "x-sso-device-id" to cred.deviceId,
                    "x-sso-timestamp" to ts,
                    "x-sso-nonce" to n,
                    "x-sso-signature" to sig
                ),
                payload
            )
        )
        val userId = if (res.isNull("userId")) null else res.getString("userId")
        return if (userId != null) {
            LoginStep.Device(res.getString("authorizeUrl"), verifier, redirectUri)
        } else {
            val pwQuery = listOf(
                "response_type" to "code",
                "client_id" to clientId,
                "redirect_uri" to redirectUri,
                "state" to state,
                "code_challenge" to challenge,
                "code_challenge_method" to "S256",
                "provider" to "password",
            ).joinToString("&") { (k, v) -> "${Uri.encode(k)}=${Uri.encode(v)}" }
            LoginStep.Human("${base()}/authorize?$pwQuery", verifier, redirectUri)
        }
    }

    /** 人类账号登录：deep link 拿到的 code → 换 token，并自动把本设备归并到该账号 */
    fun completeHumanLogin(code: String, verifier: String, redirectUri: String): JSONObject {
        val tokens = exchangeCode(code, verifier, redirectUri)
        val accessToken = tokens.optString("access_token")
        if (accessToken.isNotEmpty()) {
            try {
                registerWithToken(accessToken)
            } catch (e: Exception) {
                // 归并失败不影响本次登录（下次登录会重试）
                android.util.Log.w("SsoClient", "设备归并失败：$e")
            }
        }
        return tokens
    }

    /**
     * 原生 headless 密码登录（不走 H5 登录页，App 内直接出原生表单）：
     * POST /password/authorize（带 Accept: application/json 进 JSON 模式）
     * → {"ok":true,"redirect":"lvmuzhibo://callback?code=..&state=.."}
     * 返回 (code, verifier)；调用方用 completeHumanLogin(code, verifier, redirectUri) 换 token。
     * 🔴 Origin 必须命中服务端 ALLOWED_ORIGINS（*.lvmuzhibo.top），否则 403 origin_not_allowed。
     * JSON 模式（非表单流）服务端跳过人机验证字段校验，限流照常生效。
     */
    fun headlessPasswordLogin(email: String, password: String, redirectUri: String): Pair<String, String> {
        ensureDevice()
        val (verifier, challenge) = pkce()
        val state = nonce()
        val q = listOf(
            "client_id" to clientId,
            "redirect_uri" to redirectUri,
            "response_type" to "code",
            "code_challenge" to challenge,
            "code_challenge_method" to "S256",
            "state" to state,
        ).joinToString("&") { (k, v) -> "${Uri.encode(k)}=${Uri.encode(v)}" }
        val form = listOf(
            "email" to email,
            "password" to password,
        ).joinToString("&") { (k, v) -> "${Uri.encode(k)}=${Uri.encode(v)}" }
        val conn = URL("${base()}/password/authorize?$q").openConnection() as HttpURLConnection
        conn.requestMethod = "POST"
        conn.doOutput = true
        conn.connectTimeout = TimeUnit.SECONDS.toMillis(10).toInt()
        conn.readTimeout = TimeUnit.SECONDS.toMillis(15).toInt()
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded")
        conn.setRequestProperty("Accept", "application/json")
        conn.setRequestProperty("Origin", "https://zhibo.lvmuzhibo.top")
        OutputStreamWriter(conn.outputStream).use { it.write(form) }
        val code = conn.responseCode
        val text = (if (code in 200..299) conn.inputStream else conn.errorStream)
            ?.bufferedReader()?.use { it.readText() } ?: ""
        val j = try {
            JSONObject(text)
        } catch (_: Exception) {
            throw IllegalStateException("SSO 服务响应异常（HTTP $code）")
        }
        if (!j.optBoolean("ok") || j.optString("redirect").isBlank()) {
            throw IllegalStateException(
                j.optString("message").ifBlank { j.optString("error", "登录失败（HTTP $code）") }
            )
        }
        val authCode = Uri.parse(j.getString("redirect")).getQueryParameter("code")
            ?: throw IllegalStateException("SSO 未返回授权码")
        return authCode to verifier
    }

    /**
     * 原生 headless 注册（复刻 sso-ui 注册页，不走 H5）：
     * POST /password/register（Accept: application/json）
     *   - 用户名（非邮箱）注册：一步成功 → {"ok":true,"redirect":"...code=.."}
     *   - 邮箱注册：返回 {"ok":true,"step":"verify","tx":"..."} 需再走 [headlessRegisterVerify]
     * 返回 RegisterStep；PKCE verifier 由调用方保存，verify/换 token 时沿用。
     */
    fun headlessRegister(username: String, password: String, redirectUri: String): RegisterStep {
        ensureDevice()
        val (verifier, challenge) = pkce()
        val state = nonce()
        val q = listOf(
            "client_id" to clientId,
            "redirect_uri" to redirectUri,
            "response_type" to "code",
            "code_challenge" to challenge,
            "code_challenge_method" to "S256",
            "state" to state,
        ).joinToString("&") { (k, v) -> "${Uri.encode(k)}=${Uri.encode(v)}" }
        val form = listOf(
            "action" to "register",
            "username" to username,
            "password" to password,
            "repeat" to password,
        ).joinToString("&") { (k, v) -> "${Uri.encode(k)}=${Uri.encode(v)}" }
        val j = postPasswordJson("${base()}/password/register?$q", form, null)
        if (!j.optBoolean("ok")) {
            throw IllegalStateException(j.optString("message").ifBlank { j.optString("error", "注册失败") })
        }
        if (j.optString("step", "") == "verify") {
            return RegisterStep.Verify(tx = j.optString("tx"), verifier = verifier, email = username)
        }
        val authCode = Uri.parse(j.optString("redirect")).getQueryParameter("code")
            ?: throw IllegalStateException("注册未返回授权码")
        return RegisterStep.Done(code = authCode, verifier = verifier)
    }

    /** 邮箱验证码：把上一轮 tx 用 X-SSO-TX 回传，POST action=verify 完成建号并拿 code */
    fun headlessRegisterVerify(email: String, code: String, tx: String, verifier: String, redirectUri: String): String {
        val q = listOf(
            "client_id" to clientId,
            "redirect_uri" to redirectUri,
            "response_type" to "code",
            "state" to nonce(),
        ).joinToString("&") { (k, v) -> "${Uri.encode(k)}=${Uri.encode(v)}" }
        val form = listOf(
            "action" to "verify",
            "email" to email,
            "code" to code,
        ).joinToString("&") { (k, v) -> "${Uri.encode(k)}=${Uri.encode(v)}" }
        val j = postPasswordJson("${base()}/password/register?$q", form, tx)
        if (!j.optBoolean("ok")) {
            throw IllegalStateException(j.optString("message").ifBlank { j.optString("error", "验证码错误") })
        }
        return Uri.parse(j.optString("redirect")).getQueryParameter("code")
            ?: throw IllegalStateException("验证通过但未返回授权码")
    }

    /** password 端点 headless JSON 公共 POST：带 Origin、可选 X-SSO-TX 接力 */
    private fun postPasswordJson(url: String, form: String, tx: String?): JSONObject {
        val conn = URL(url).openConnection() as HttpURLConnection
        conn.requestMethod = "POST"
        conn.doOutput = true
        conn.connectTimeout = TimeUnit.SECONDS.toMillis(10).toInt()
        conn.readTimeout = TimeUnit.SECONDS.toMillis(15).toInt()
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded")
        conn.setRequestProperty("Accept", "application/json")
        conn.setRequestProperty("Origin", "https://zhibo.lvmuzhibo.top")
        if (!tx.isNullOrBlank()) conn.setRequestProperty("X-SSO-TX", tx)
        OutputStreamWriter(conn.outputStream).use { it.write(form) }
        val code = conn.responseCode
        val text = (if (code in 200..299) conn.inputStream else conn.errorStream)
            ?.bufferedReader()?.use { it.readText() } ?: ""
        return try {
            JSONObject(text)
        } catch (_: Exception) {
            throw IllegalStateException("SSO 服务响应异常（HTTP $code）")
        }
    }

    sealed class RegisterStep {
        data class Done(val code: String, val verifier: String) : RegisterStep()
        data class Verify(val tx: String, val verifier: String, val email: String) : RegisterStep()
    }

    /** deep link 里取到的 code → token */
    fun exchangeCode(code: String, verifier: String, redirectUri: String): JSONObject {
        val form = listOf(
            "grant_type" to "authorization_code",
            "code" to code,
            "redirect_uri" to redirectUri,
            "client_id" to clientId,
            "code_verifier" to verifier
        ).joinToString("&") { (k, v) -> "${Uri.encode(k)}=${Uri.encode(v)}" }
        // /token 固定走 application/x-www-form-urlencoded
        return JSONObject(httpForm("${base()}/token", form))
    }

    private fun httpForm(url: String, form: String): String {
        val conn = URL(url).openConnection() as HttpURLConnection
        conn.requestMethod = "POST"
        conn.doOutput = true
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded")
        OutputStreamWriter(conn.outputStream).use { it.write(form) }
        val code = conn.responseCode
        val text = (if (code in 200..299) conn.inputStream else conn.errorStream)
            ?.bufferedReader()?.use { it.readText() } ?: ""
        if (code !in 200..299) throw IllegalStateException("HTTP $code: $text")
        return text
    }

    fun refresh(refreshToken: String): JSONObject = httpForm(
        "${base()}/token",
        listOf(
            "grant_type" to "refresh_token",
            "refresh_token" to refreshToken,
            "client_id" to clientId
        ).joinToString("&") { (k, v) -> "${Uri.encode(k)}=${Uri.encode(v)}" }
    ).let { JSONObject(it) }

    /** 吊销本设备（只能吊销自己） */
    fun revoke() {
        val cred = ensureDevice()
        val payload = "{}"
        val ts = (System.currentTimeMillis() / 1000).toString()
        val n = nonce()
        val canonical = listOf("SSO1", "POST", "/device/revoke", ts, n,
            SsoFingerprint.sha256Hex(payload), cred.deviceId).joinToString("\n")
        val sig = SsoFingerprint.hmacHex(cred.deviceSecret, canonical)
        http(
            "${base()}/device/revoke", "POST",
            mapOf(
                "x-sso-device-id" to cred.deviceId,
                "x-sso-timestamp" to ts,
                "x-sso-nonce" to n,
                "x-sso-signature" to sig
            ),
            payload
        )
        store.clear()
    }
}
