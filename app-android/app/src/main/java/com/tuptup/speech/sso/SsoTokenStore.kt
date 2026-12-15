package com.tuptup.speech.sso

import android.content.Context
import android.content.SharedPreferences
import android.util.Base64
import org.json.JSONObject
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

/**
 * SSO access_token / refresh_token 的安全存储。
 * 与官方 SDK 的 SsoStore 同策略：AES-GCM + AndroidKeyStore（密钥不可导出），
 * 即使 root 导出 SharedPreferences 也拿不到明文 token。
 */
class SsoTokenStore(context: Context, clientId: String) {
    private val prefs: SharedPreferences = context.applicationContext
        .getSharedPreferences("sso_token_$clientId", Context.MODE_PRIVATE)
    private val keyAlias = "sso_token_key_$clientId"

    data class Tokens(
        val access: String,
        val refresh: String,
        val expiresAt: Long,
    ) {
        fun valid(): Boolean = access.isNotBlank() && expiresAt > System.currentTimeMillis() + 30_000
    }

    private fun getOrCreateKey(): SecretKey {
        val ks = java.security.KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        if (!ks.containsAlias(keyAlias)) {
            val kg = KeyGenerator.getInstance("AES", "AndroidKeyStore")
            kg.init(
                android.security.keystore.KeyGenParameterSpec.Builder(
                    keyAlias,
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
        return (ks.getEntry(keyAlias, null) as java.security.KeyStore.SecretKeyEntry).secretKey
    }

    fun save(access: String, refresh: String, expiresIn: Long) {
        val json = JSONObject().apply {
            put("access", access)
            put("refresh", refresh)
            put("expiresAt", System.currentTimeMillis() + expiresIn * 1000)
        }.toString()
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        // AndroidKeyStore 的 AES-GCM key 默认 randomizedEncryptionRequired=true，
        // 加密时禁止调用方自带 IV（会抛 "Caller-provided IV not permitted"）。
        // 由 Keystore 生成 IV，再从 cipher.iv 取出和密文一起持久化，解密时显式传入。
        cipher.init(Cipher.ENCRYPT_MODE, getOrCreateKey())
        val iv = cipher.iv
        val enc = cipher.doFinal(json.toByteArray())
        prefs.edit()
            .putString("enc", Base64.encodeToString(enc, Base64.NO_WRAP))
            .putString("iv", Base64.encodeToString(iv, Base64.NO_WRAP))
            .apply()
    }

    fun get(): Tokens? {
        val enc = prefs.getString("enc", null) ?: return null
        val iv = prefs.getString("iv", null) ?: return null
        return try {
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(Cipher.DECRYPT_MODE, getOrCreateKey(), GCMParameterSpec(128, Base64.decode(iv, Base64.NO_WRAP)))
            val o = JSONObject(String(cipher.doFinal(Base64.decode(enc, Base64.NO_WRAP))))
            Tokens(
                o.getString("access"),
                o.optString("refresh"),
                o.optLong("expiresAt", 0)
            )
        } catch (_: Exception) {
            null
        }
    }

    fun clear() = prefs.edit().clear().apply()
}
