package com.tuptup.speech.sso

import android.content.Context
import android.provider.Settings
import android.os.Build
import android.util.Base64
import java.security.KeyStore
import java.security.MessageDigest
import java.security.SecureRandom
import javax.crypto.KeyGenerator
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

/**
 * 设备指纹采集（Android）。
 *
 * 隐私红线：
 *   ❌ 不读 IMEI / MEID / 序列号（Android 10+ 已禁止非系统应用读取，且属个人设备标识）
 *   ❌ 不读 MAC 地址（Android 6+ 已返回固定值 02:00:00:00:00:00，且违规）
 *   ❌ 不用广告 ID（AAID）——被判定为追踪标识，上架审核风险
 *   ✅ 只用：AndroidKeyStore 里不可导出的持久密钥对公钥 + SSAID + 机型信息
 *
 * 平台现实（必须如实告知业务方）：
 *   - Android 系统层面禁止第三方 App 读取硬件序列号，因此**无法保证"恢复出厂设置后不变"**。
 *   - 能做到的：重装 App 不变（Keystore 密钥别名持久化）、升级系统不变。
 *   - 恢复出厂后视为新设备 → 需要用户走一次邮箱/验证码登录重新绑定（SDK 层面无解）。
 */
object SsoFingerprint {

    private const val DIGEST_SALT = "sso-device-v1:"
    private const val KEY_ALIAS = "sso_device_seed_v1"

    fun sha256Hex(input: String): String {
        val d = MessageDigest.getInstance("SHA-256").digest(input.toByteArray())
        return d.joinToString("") { "%02x".format(it) }
    }

    /** 分量摘要：与服务端、其它平台 SDK 完全一致的算法 */
    fun digest(value: String): String = sha256Hex(DIGEST_SALT + value.trim())

    fun hmacHex(secret: String, msg: String): String {
        val mac = Mac.getInstance("HmacSHA256")
        mac.init(SecretKeySpec(secret.toByteArray(), "HmacSHA256"))
        return mac.doFinal(msg.toByteArray()).joinToString("") { "%02x".format(it) }
    }

    /**
     * 主力分量：AndroidKeyStore 中生成/读取一个不可导出的持久密钥。
     * 密钥别名在重装 App 后依然存在（恢复出厂才清除），是 Android 上最接近"设备唯一"的合规标识。
     */
    private fun keystoreSeed(context: Context): String? {
        return try {
            val ks = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
            if (!ks.containsAlias(KEY_ALIAS)) {
                val kg = KeyGenerator.getInstance("HmacSHA256", "AndroidKeyStore")
                // 注意：这里只为拿到一个稳定的密钥材料；真正的 deviceSecret 由服务端下发
                kg.init(
                    android.security.keystore.KeyGenParameterSpec.Builder(
                        KEY_ALIAS,
                        android.security.keystore.KeyProperties.PURPOSE_SIGN or android.security.keystore.KeyProperties.PURPOSE_VERIFY
                    )
                        .setDigests(android.security.keystore.KeyProperties.DIGEST_SHA256)
                        .build()
                )
                kg.generateKey()
            }
            val entry = ks.getEntry(KEY_ALIAS, null) as? KeyStore.SecretKeyEntry
            val key = entry?.secretKey ?: return null
            // 用该密钥对一个固定串做 HMAC，得到稳定且不暴露密钥本身的指纹
            val mac = Mac.getInstance("HmacSHA256").apply { init(key) }
            Base64.encodeToString(mac.doFinal("sso-device-seed".toByteArray()), Base64.NO_WRAP)
        } catch (e: Exception) {
            null
        }
    }

    /** 兜底：SSAID（Settings.Secure.ANDROID_ID），按签名 key + 用户唯一 */
    private fun ssaid(context: Context): String? {
        return try {
            Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
                ?.takeIf { it.isNotBlank() && it != "9774d56d682e549c" } // 排除已知坏值
        } catch (e: Exception) {
            null
        }
    }

    /** 机型信息（弱分量，仅用于辅助匹配，撞库概率高所以权重低） */
    private fun boardInfo(): String =
        listOf(Build.MANUFACTURER, Build.MODEL, Build.BOARD, Build.HARDWARE, Build.SOC_MODEL)
            .joinToString("|")

    /**
     * 采集指纹分量（已摘要化，可直接上报）。
     * 返回的 map 里每个值都是 SHA-256("sso-device-v1:"+原始值)，原始值不出设备。
     */
    fun collect(context: Context): Map<String, String> {
        val out = mutableMapOf<String, String>()
        keystoreSeed(context)?.let { out["seed"] = digest(it) }
        ssaid(context)?.let { out["machine"] = digest(it) }
        out["cpu"] = digest(boardInfo())
        return out
    }
}
