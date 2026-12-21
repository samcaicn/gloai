package com.tuptup.speech.device

import android.content.Context
import android.provider.Settings
import android.os.Build
import android.util.Base64
import java.security.KeyStore
import java.security.MessageDigest
import javax.crypto.KeyGenerator
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

/**
 * 硬件唯一ID自动注册/登录（复用 sso 项目「卸载后恢复」设备指纹技术，见 /Volumes/d/ai/sso/sdk）。
 *
 * 原理（隐私红线与官方 SSO SDK 完全一致）：
 *  - 主力分量 seed：AndroidKeyStore 里不可导出的持久密钥（别名 kzb_device_seed_v1），
 *    卸载重装 App 不变（恢复出厂才清除），是 Android 上最接近"设备唯一"的合规标识；
 *  - 兜底分量 machine：SSAID（Settings.Secure.ANDROID_ID）；
 *  - 弱分量 cpu：机型信息（仅辅助匹配）；
 *  - 每个分量先 SHA-256 固定盐摘要（原始值不出设备），服务端再 HMAC(pepper) 落库。
 *
 * 服务端：POST https://kuai-zhibo.pages.dev/admin/api/device-register
 *  - 首次：自动创建会员账号（随机凭据，用户永远无需输入）并返回会员 token；
 *  - 再次（含卸载重装）：命中指纹 → 复用同一账号（reactivated=true），返回新 token。
 * token 即会员系统 token（HMAC，7 天有效），用于 /api/tts、/api/voices、/api/quota；
 * 过期/401 时静默重新注册（幂等）即可续期，无需任何用户交互。
 */
object DeviceAuth {

    private const val TAG = "DeviceAuth"
    private const val BASE = "https://kuai-zhibo.pages.dev"
    private const val DIGEST_SALT = "kzb-device-v1:"
    private const val KEY_ALIAS = "kzb_device_seed_v1"
    private const val PREFS = "kzb_member_auth"
    private const val TOKEN_TTL_MS = 6L * 24 * 3600 * 1000 // 服务端 7 天，本地提前 1 天换新

    data class Account(
        val token: String,
        val username: String,
        val nickname: String,
        val deviceId: String?,
    )

    @Volatile private var cached: Account? = null

    // ── 指纹采集（照搬 sso/sdk/android/SsoFingerprint.kt，仅换盐与别名）────────

    fun sha256Hex(input: String): String =
        MessageDigest.getInstance("SHA-256").digest(input.toByteArray())
            .joinToString("") { "%02x".format(it) }

    /** 分量摘要：固定盐 + SHA-256，确定性（同设备每次同值） */
    private fun digest(value: String): String = sha256Hex(DIGEST_SALT + value.trim())

    /** 主力分量：AndroidKeyStore 持久密钥对固定串做 HMAC → 稳定且不暴露密钥本身 */
    private fun keystoreSeed(ctx: Context): String? = try {
        val ks = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        if (!ks.containsAlias(KEY_ALIAS)) {
            val kg = KeyGenerator.getInstance("HmacSHA256", "AndroidKeyStore")
            kg.init(
                android.security.keystore.KeyGenParameterSpec.Builder(
                    KEY_ALIAS,
                    android.security.keystore.KeyProperties.PURPOSE_SIGN or
                        android.security.keystore.KeyProperties.PURPOSE_VERIFY
                ).setDigests(android.security.keystore.KeyProperties.DIGEST_SHA256).build()
            )
            kg.generateKey()
        }
        val key = (ks.getEntry(KEY_ALIAS, null) as? KeyStore.SecretKeyEntry)?.secretKey ?: return null
        val mac = Mac.getInstance("HmacSHA256").apply { init(key) }
        Base64.encodeToString(mac.doFinal("kzb-device-seed".toByteArray()), Base64.NO_WRAP)
    } catch (e: Exception) {
        null
    }

    /** 兜底分量：SSAID（按签名 key+用户唯一，卸载重装不变，恢复出厂/重装系统会变） */
    private fun ssaid(ctx: Context): String? = try {
        Settings.Secure.getString(ctx.contentResolver, Settings.Secure.ANDROID_ID)
            ?.takeIf { it.isNotBlank() && it != "9774d56d682e549c" }
    } catch (e: Exception) { null }

    /** 弱分量：机型信息 */
    private fun boardInfo(): String =
        listOf(Build.MANUFACTURER, Build.MODEL, Build.BOARD, Build.HARDWARE, Build.SOC_MODEL)
            .joinToString("|")

    private fun components(ctx: Context): JSONObject {
        val comps = JSONObject()
        keystoreSeed(ctx)?.let { comps.put("seed", digest(it)) }
        ssaid(ctx)?.let { comps.put("machine", digest(it)) }
        comps.put("cpu", digest(boardInfo()))
        return comps
    }

    // ── token 安全存储（AES-GCM + AndroidKeyStore，与 SsoTokenStore 同策略）────

    private fun keystoreKey(ctx: Context): javax.crypto.SecretKey {
        val alias = "kzb_member_token_key"
        val ks = java.security.KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        if (!ks.containsAlias(alias)) {
            val kg = javax.crypto.KeyGenerator.getInstance("AES", "AndroidKeyStore")
            kg.init(
                android.security.keystore.KeyGenParameterSpec.Builder(
                    alias,
                    android.security.keystore.KeyProperties.PURPOSE_ENCRYPT or
                        android.security.keystore.KeyProperties.PURPOSE_DECRYPT
                )
                    .setBlockModes(android.security.keystore.KeyProperties.BLOCK_MODE_GCM)
                    .setEncryptionPaddings(android.security.keystore.KeyProperties.ENCRYPTION_PADDING_NONE)
                    .setKeySize(256)
                    .build()
            )
            return kg.generateKey()
        }
        return (ks.getEntry(alias, null) as KeyStore.SecretKeyEntry).secretKey
    }

    private fun saveLocal(ctx: Context, a: Account) {
        val json = JSONObject().apply {
            put("token", a.token); put("username", a.username)
            put("nickname", a.nickname); put("deviceId", a.deviceId ?: "")
            put("savedAt", System.currentTimeMillis())
        }.toString()
        val cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(javax.crypto.Cipher.ENCRYPT_MODE, keystoreKey(ctx))
        val iv = cipher.iv
        val ct = cipher.doFinal(json.toByteArray())
        ctx.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString("ct", Base64.encodeToString(ct, Base64.NO_WRAP))
            .putString("iv", Base64.encodeToString(iv, Base64.NO_WRAP))
            .apply()
        cached = a
    }

    private fun loadLocal(ctx: Context): Account? = try {
        val p = ctx.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val ctB64 = p.getString("ct", null) ?: return null
        val ivB64 = p.getString("iv", null) ?: return null
        val cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(
            javax.crypto.Cipher.DECRYPT_MODE, keystoreKey(ctx),
            javax.crypto.spec.GCMParameterSpec(128, Base64.decode(ivB64, Base64.NO_WRAP))
        )
        val json = JSONObject(String(cipher.doFinal(Base64.decode(ctB64, Base64.NO_WRAP))))
        val savedAt = json.optLong("savedAt", 0)
        if (System.currentTimeMillis() - savedAt > TOKEN_TTL_MS) null
        else Account(
            token = json.getString("token"),
            username = json.optString("username"),
            nickname = json.optString("nickname"),
            deviceId = json.optString("deviceId").takeIf { it.isNotBlank() },
        )
    } catch (e: Exception) { null }

    fun isLoggedIn(ctx: Context): Boolean = loadLocal(ctx) != null
    fun localUsername(ctx: Context): String? = loadLocal(ctx)?.username

    fun logoutLocal(ctx: Context) {
        ctx.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().clear().apply()
        cached = null
    }

    // ── 注册/登录（幂等）：设备指纹 → 会员 token ─────────────────────────────

    /**
     * 确保有可用 token：本地有效直接返回；否则静默调设备注册（幂等，自动找回账号）。
     * 失败返回 null（不抛异常，调用方按未登录处理，下次再试）。
     */
    suspend fun ensureToken(ctx: Context, force: Boolean = false): Account? =
        withContext(Dispatchers.IO) {
            cached?.let { if (!force) return@withContext it }
            loadLocal(ctx)?.let { if (!force) { cached = it; return@withContext it } }
            register(ctx)
        }

    /** 强制重新注册（= 登录）：成功返回账号，失败 null */
    suspend fun register(ctx: Context): Account? = withContext(Dispatchers.IO) {
        try {
            val body = JSONObject().apply {
                put("platform", "android")
                put("components", components(ctx))
            }.toString()
            val conn = URL("$BASE/admin/api/device-register").openConnection() as HttpURLConnection
            conn.requestMethod = "POST"
            conn.connectTimeout = 10_000
            conn.readTimeout = 15_000
            conn.setRequestProperty("Content-Type", "application/json; charset=utf-8")
            conn.doOutput = true
            conn.outputStream.use { it.write(body.toByteArray()) }
            val code = conn.responseCode
            val text = (if (code in 200..299) conn.inputStream else conn.errorStream)
                ?.bufferedReader()?.readText() ?: ""
            if (code !in 200..299) {
                android.util.Log.w(TAG, "device-register http=$code ${text.take(120)}")
                return@withContext null
            }
            val d = JSONObject(text)
            if (!d.optBoolean("ok")) return@withContext null
            val token = d.optString("token")
            if (token.isBlank()) return@withContext null
            val acc = Account(token, d.optString("username"), d.optString("nickname"), d.optString("device_id").takeIf { it.isNotBlank() })
            saveLocal(ctx, acc)
            android.util.Log.d(TAG, "device ok user=${acc.username} reactivated=${d.optBoolean("reactivated")}")
            acc
        } catch (e: Exception) {
            android.util.Log.w(TAG, "device-register failed: ${e.message}")
            null
        }
    }

    // ── 业务调用辅助 ────────────────────────────────────────────────────────

    /** 带会员 token 的 POST；401 时自动重注册一次后重试 */
    suspend fun authorizedPost(ctx: Context, path: String, body: JSONObject): Pair<Int, String>? =
        withContext(Dispatchers.IO) {
            val acc = ensureToken(ctx) ?: return@withContext null
            var (code, text) = post(path, body, acc.token)
            if (code == 401) {
                val fresh = register(ctx) ?: return@withContext code to text
                val r2 = post(path, body, fresh.token)
                code = r2.first; text = r2.second
            }
            code to text
        }

    private fun post(path: String, body: JSONObject, token: String): Pair<Int, String> = try {
        val conn = URL(BASE + path).openConnection() as HttpURLConnection
        conn.requestMethod = "POST"
        conn.connectTimeout = 10_000; conn.readTimeout = 30_000
        conn.setRequestProperty("Authorization", "Bearer $token")
        conn.setRequestProperty("Content-Type", "application/json; charset=utf-8")
        conn.doOutput = true
        conn.outputStream.use { it.write(body.toString().toByteArray()) }
        val code = conn.responseCode
        val text = (if (code in 200..299) conn.inputStream else conn.errorStream)
            ?.bufferedReader()?.readText() ?: ""
        code to text
    } catch (e: Exception) {
        -1 to (e.message ?: "network error")
    }

    /** 查额度：/api/quota → {balance, used, expires_at} 或 null */
    suspend fun quota(ctx: Context): JSONObject? = withContext(Dispatchers.IO) {
        val acc = ensureToken(ctx) ?: return@withContext null
        try {
            val conn = URL("$BASE/api/quota").openConnection() as HttpURLConnection
            conn.connectTimeout = 10_000; conn.readTimeout = 15_000
            conn.setRequestProperty("Authorization", "Bearer ${acc.token}")
            val code = conn.responseCode
            val text = (if (code in 200..299) conn.inputStream else conn.errorStream)
                ?.bufferedReader()?.readText() ?: ""
            if (code !in 200..299) return@withContext null
            JSONObject(text).takeIf { it.optBoolean("ok") }
        } catch (e: Exception) { null }
    }

    /** 兑换码兑换 → 成功返回 null，失败返回错误信息 */
    suspend fun redeem(ctx: Context, code: String): String? = withContext(Dispatchers.IO) {
        val acc = ensureToken(ctx) ?: return@withContext "网络异常，请稍后再试"
        val (http, text) = post("/admin/api/redeem", JSONObject().put("code", code.trim()), acc.token)
        if (http !in 200..299) {
            val msg = try { JSONObject(text).optString("error") } catch (e: Exception) { "" }
            return@withContext msg.ifBlank { "兑换失败 http=$http" }
        }
        null
    }

    /**
     * ealive 兼容层接口（萤瓴 fastadmin 风格）：请求头用 `token`（不是 Bearer）。
     * 响应 {code:1/0, msg, time, data}，取 data 返回。
     */
    private suspend fun ealivePost(ctx: Context, path: String, body: JSONObject = JSONObject()): org.json.JSONArray? =
        withContext(Dispatchers.IO) {
            val acc = ensureToken(ctx) ?: return@withContext null
            try {
                val conn = URL(BASE + path).openConnection() as HttpURLConnection
                conn.requestMethod = "POST"
                conn.connectTimeout = 10_000; conn.readTimeout = 20_000
                conn.setRequestProperty("token", acc.token)
                conn.setRequestProperty("Content-Type", "application/json; charset=utf-8")
                conn.doOutput = true
                conn.outputStream.use { it.write(body.toString().toByteArray()) }
                val code = conn.responseCode
                val text = (if (code in 200..299) conn.inputStream else conn.errorStream)
                    ?.bufferedReader()?.readText() ?: ""
                if (code !in 200..299) return@withContext null
                val root = JSONObject(text)
                if (root.optInt("code", 0) != 1) return@withContext null
                val d = root.opt("data")
                when (d) {
                    is org.json.JSONArray -> d
                    is org.json.JSONObject -> org.json.JSONArray().put(d)
                    else -> null
                }
            } catch (e: Exception) { null }
        }

    /** 算力明细：api/ealive.score_record/index → [{id,date,score,memo}] */
    suspend fun scoreRecords(ctx: Context): org.json.JSONArray? =
        ealivePost(ctx, "/api/ealive.score_record/index")

    /** 我的克隆音色：api/ealive.voice_character/getCloneVoices → [{id,name,voice,demo_url,...}] */
    suspend fun cloneVoices(ctx: Context): org.json.JSONArray? =
        ealivePost(ctx, "/api/ealive.voice_character/getCloneVoices")
}
