package com.lvmuzhibo.app.license

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import org.json.JSONObject
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

/**
 * License 落盘：AES-GCM + AndroidKeyStore（密钥不可导出，root 导出 prefs 也拿不到明文）。
 * 与 SsoTokenStore 同策略：IV 由 Keystore 生成后与密文一起持久化。
 *
 * Blob 里除许可证原文外还记 boundDevice（首次激活时本机设备摘要）与 lastSeen（防回拨基准）。
 */
class LicenseStore private constructor(ctx: Context) {

    private val prefs = ctx.applicationContext
        .getSharedPreferences("lvmu_license", Context.MODE_PRIVATE)
    private val keyAlias = "lvmu_license_key_v1"

    data class Blob(
        val code: String,
        val boundDevice: String?,
        val lastSeen: Long,
    )

    fun save(blob: Blob) {
        val json = JSONObject().apply {
            put("code", blob.code)
            put("boundDevice", blob.boundDevice ?: "")
            put("lastSeen", blob.lastSeen)
        }.toString()
        prefs.edit().putString(KEY, encrypt(json)).apply()
    }

    fun load(): Blob? = try {
        val enc = prefs.getString(KEY, null) ?: return null
        val json = JSONObject(decrypt(enc))
        Blob(
            code = json.optString("code", ""),
            boundDevice = json.optString("boundDevice", "").takeIf { it.isNotEmpty() },
            lastSeen = json.optLong("lastSeen", 0L),
        )
    } catch (e: Exception) {
        null
    }

    fun clear() = prefs.edit().remove(KEY).apply()

    // ── AES-GCM（AndroidKeyStore）────────────────────────────────────────────

    private fun getOrCreateKey(): SecretKey {
        val ks = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        if (!ks.containsAlias(keyAlias)) {
            val kg = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
            kg.init(
                KeyGenParameterSpec.Builder(
                    keyAlias,
                    KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
                )
                    .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                    .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                    .setKeySize(256)
                    .build()
            )
            return kg.generateKey()
        }
        return (ks.getEntry(keyAlias, null) as KeyStore.SecretKeyEntry).secretKey
    }

    private fun encrypt(text: String): String {
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, getOrCreateKey())
        val iv = cipher.iv
        val ct = cipher.doFinal(text.toByteArray(Charsets.UTF_8))
        val blob = iv + ct
        return Base64.encodeToString(blob, Base64.NO_WRAP)
    }

    private fun decrypt(b64: String): String {
        val blob = Base64.decode(b64, Base64.NO_WRAP)
        require(blob.size > 12) { "blob too short" }
        val iv = blob.copyOfRange(0, 12)
        val ct = blob.copyOfRange(12, blob.size)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, getOrCreateKey(), GCMParameterSpec(128, iv))
        return String(cipher.doFinal(ct), Charsets.UTF_8)
    }

    companion object {
        private const val KEY = "license_blob_v1"
        @Volatile private var instance: LicenseStore? = null
        fun get(ctx: Context): LicenseStore =
            instance ?: synchronized(this) {
                instance ?: LicenseStore(ctx).also { instance = it }
            }
    }
}
