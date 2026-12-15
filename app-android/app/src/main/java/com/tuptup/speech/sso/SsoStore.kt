package com.tuptup.speech.sso

import android.content.Context
import android.content.SharedPreferences
import android.util.Base64
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import org.json.JSONObject

/**
 * 凭据安全存储（Android）。
 *
 * 双层保护：
 *   1. AES-GCM 加密，密钥放 AndroidKeyStore（不可导出）
 *   2. 密文 + IV 存 SharedPreferences（MODE_PRIVATE）
 *
 * 这样即使 root 后导出 sp 文件，也拿不到明文 deviceSecret。
 */
class SsoStore(private val context: Context, private val clientId: String) {

    private val prefs: SharedPreferences by lazy {
        context.getSharedPreferences("sso_device_$clientId", Context.MODE_PRIVATE)
    }
    private val keyAlias = "sso_device_store_$clientId"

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

    data class Credentials(val deviceId: String, val deviceSecret: String)

    fun save(cred: Credentials) {
        val json = JSONObject().apply {
            put("deviceId", cred.deviceId)
            put("deviceSecret", cred.deviceSecret)
            put("clientId", clientId)
            put("savedAt", System.currentTimeMillis())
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

    fun load(): Credentials? {
        val enc = prefs.getString("enc", null) ?: return null
        val iv = prefs.getString("iv", null) ?: return null
        return try {
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(
                Cipher.DECRYPT_MODE,
                getOrCreateKey(),
                GCMParameterSpec(128, Base64.decode(iv, Base64.NO_WRAP))
            )
            val json = String(cipher.doFinal(Base64.decode(enc, Base64.NO_WRAP)))
            val o = JSONObject(json)
            Credentials(o.getString("deviceId"), o.getString("deviceSecret"))
        } catch (e: Exception) {
            null
        }
    }

    fun clear() {
        prefs.edit().clear().apply()
    }
}
