package com.lvmuzhibo.app.sso

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject

/**
 * LvMuZhibo App 的 SSO 接入层：
 * - 设备静默登录（已绑定设备）或人类账号登录（首次绑定）；
 * - token 存 AndroidKeyStore 加密的 SsoTokenStore，自动刷新；
 * - TTS Worker 每次请求取这里的短时效 access_token。
 */
object SsoManager {
    private const val ISSUER = "https://sso.lvmuzhibo.top"
    private const val CLIENT_ID = "app_mobile"
    private const val REDIRECT_URI = "lvmuzhibo://callback"
    private const val PAY_BASE = "https://sso.lvmuzhibo.top/pay"

    @Volatile private var tokenStore: SsoTokenStore? = null
    @Volatile private var pendingVerifier: String? = null
    @Volatile private var pendingHuman = false

    private fun store(ctx: Context): SsoTokenStore =
        tokenStore ?: synchronized(this) {
            tokenStore ?: SsoTokenStore(ctx.applicationContext, CLIENT_ID).also { tokenStore = it }
        }

    private fun client(ctx: Context): SsoClient =
        SsoClient(ctx.applicationContext, ISSUER, CLIENT_ID)

    fun isLoggedIn(ctx: Context): Boolean = store(ctx).get() != null

    /** 取可用的 access_token；过期自动用 refresh_token 续期，失败返回 null */
    suspend fun accessToken(ctx: Context): String? = withContext(Dispatchers.IO) {
        val st = store(ctx)
        val cur = st.get() ?: return@withContext null
        if (cur.valid()) return@withContext cur.access
        if (cur.refresh.isBlank()) return@withContext null
        try {
            val fresh = client(ctx).refresh(cur.refresh)
            val access = fresh.optString("access_token")
            if (access.isBlank()) {
                st.clear()
                return@withContext null
            }
            st.save(
                access,
                fresh.optString("refresh_token", cur.refresh),
                fresh.optLong("expires_in", 3600)
            )
            access
        } catch (_: Exception) {
            null
        }
    }

    /** 返回登录页 URL；调用方用 WebView/Custom Tab 打开，回调走 lvmuzhibo://callback?code= */
    suspend fun beginLogin(ctx: Context): String = withContext(Dispatchers.IO) {
        val step = client(ctx).beginLoginOrBind(REDIRECT_URI)
        pendingVerifier = step.verifier
        pendingHuman = step is SsoClient.LoginStep.Human
        step.authorizeUrl
    }

    /**
     * 原生账号密码登录（headless JSON，不经过 H5 登录页）：
     * 设备归并、token 落 AndroidKeyStore 加密存储，与 WebView 路径完全一致。
     * 失败抛 IllegalStateException（message 为服务端返回的中文错误）。
     */
    suspend fun loginPassword(ctx: Context, email: String, password: String): Unit =
        withContext(Dispatchers.IO) {
            val (code, verifier) = client(ctx).headlessPasswordLogin(email, password, REDIRECT_URI)
            val tokens = client(ctx).completeHumanLogin(code, verifier, REDIRECT_URI)
            val access = tokens.optString("access_token")
            if (access.isBlank()) throw IllegalStateException("token 交换失败")
            store(ctx).save(
                access,
                tokens.optString("refresh_token"),
                tokens.optLong("expires_in", 3600)
            )
        }

    /**
     * 原生账号注册：用户名一步成功直接换 token；邮箱则返回"需要验证码"，
     * 由调用方弹验证码框后再调 [registerVerify]。失败抛 IllegalStateException（中文错误）。
     */
    suspend fun registerPassword(ctx: Context, username: String, password: String): Result = withContext(Dispatchers.IO) {
        when (val step = client(ctx).headlessRegister(username.trim(), password, REDIRECT_URI)) {
            is SsoClient.RegisterStep.Done -> {
                val tokens = client(ctx).completeHumanLogin(step.code, step.verifier, REDIRECT_URI)
                persist(ctx, tokens)
                Result.Done
            }
            is SsoClient.RegisterStep.Verify -> Result.NeedVerify(step.tx, step.verifier, step.email)
        }
    }

    /** 邮箱注册验证码 → 换 token 落安全存储 */
    suspend fun registerVerify(ctx: Context, email: String, code: String, tx: String, verifier: String): Unit =
        withContext(Dispatchers.IO) {
            val authCode = client(ctx).headlessRegisterVerify(email, code, tx, verifier, REDIRECT_URI)
            val tokens = client(ctx).completeHumanLogin(authCode, verifier, REDIRECT_URI)
            persist(ctx, tokens)
        }

    private fun persist(ctx: Context, tokens: org.json.JSONObject) {
        val access = tokens.optString("access_token")
        if (access.isBlank()) throw IllegalStateException("token 交换失败")
        store(ctx).save(
            access,
            tokens.optString("refresh_token"),
            tokens.optLong("expires_in", 3600)
        )
    }

    sealed class Result {
        object Done : Result()
        data class NeedVerify(val tx: String, val verifier: String, val email: String) : Result()
    }

    /** deep link 拿到的 code 换 token 并落安全存储 */
    suspend fun completeLogin(ctx: Context, code: String): Boolean = withContext(Dispatchers.IO) {
        val verifier = pendingVerifier ?: return@withContext false
        try {
            val tokens = if (pendingHuman) {
                client(ctx).completeHumanLogin(code, verifier, REDIRECT_URI)
            } else {
                client(ctx).exchangeCode(code, verifier, REDIRECT_URI)
            }
            val access = tokens.optString("access_token")
            if (access.isBlank()) return@withContext false
            store(ctx).save(
                access,
                tokens.optString("refresh_token"),
                tokens.optLong("expires_in", 3600)
            )
            true
        } catch (_: Exception) {
            false
        }
    }

    fun logout(ctx: Context) {
        try { client(ctx).revoke() } catch (_: Exception) {}
        store(ctx).clear()
        pendingVerifier = null
    }

    /** 支付页：同域 sso_sess + Bearer 双通道，WebView 登录后可直接使用 */
    fun payUrl(path: String = "/wallet"): String = PAY_BASE + path

    /** 找回密码页：交给系统默认浏览器打开（独立流程，不需要 deep link 回跳） */
    fun forgotPasswordUrl(): String = ISSUER + "/password/change"
}
