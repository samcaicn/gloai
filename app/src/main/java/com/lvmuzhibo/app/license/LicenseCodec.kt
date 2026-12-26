package com.lvmuzhibo.app.license

import android.util.Base64
import org.json.JSONObject
import java.security.KeyFactory
import java.security.PublicKey
import java.security.Signature
import java.security.spec.X509EncodedKeySpec

/**
 * 离线 License 编解码与验签（L0）。
 *
 * 形态：code = payload_b64url + "." + sig_b64url
 *   payload(JSON, UTF-8)：{"v":1,"appId":..,"pkg":..,"device":..(可选),"iat":..,"exp":..,"features":[..]}
 *   sig：ECDSA P-256 / SHA-256（DER）对 payload 段 base64url 字符串（US-ASCII 字节）的签名。
 *
 * 私钥只在签发侧（脚本/CI secret），App 内只有公钥；公钥泄露无碍，私钥不可导出。
 * Base64 统一 URL-safe / 无填充 / 无换行，便于粘贴与卡密展示。
 */
object LicenseCodec {

    /** P-256 SPKI(DER) Base64。对应私钥仅存于签发脚本/CI secret，严禁入库。 */
    const val PUBLIC_KEY_SPKI_B64 =
        "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEUDsX2bNhkjfRD71Tg7ksKCSineXsG4qAk92boy0VWU31OiXZutSlDyHaXsKKHtSitfGTrkM7ZbGqHuVXN6GiDQ=="

    private const val B64 = Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING

    data class Parsed(
        val payloadText: String,
        val payload: JSONObject,
        val signatureOk: Boolean,
    ) {
        val pkg: String get() = payload.optString("pkg", "")
        val appId: String get() = payload.optString("appId", "")
        val device: String? get() = payload.optString("device", "").takeIf { it.isNotEmpty() }
        val iat: Long get() = payload.optLong("iat", 0L)
        val exp: Long get() = payload.optLong("exp", 0L)
        val features: List<String>
            get() = payload.optJSONArray("features")?.let { a ->
                (0 until a.length()).mapNotNull { a.optString(it, null) }
            } ?: emptyList()
    }

    /** 解析+验签。格式非法返回 null；格式合法但签名错误返回 signatureOk=false。 */
    fun parse(code: String): Parsed? {
        val parts = code.trim().split('.')
        if (parts.size != 2 || parts[0].isEmpty() || parts[1].isEmpty()) return null
        val payloadBytes = try {
            Base64.decode(parts[0], B64)
        } catch (e: IllegalArgumentException) {
            return null
        }
        val payloadText = String(payloadBytes, Charsets.UTF_8)
        val json = try {
            JSONObject(payloadText)
        } catch (e: Exception) {
            return null
        }
        val sigOk = try {
            verify(parts[0], parts[1])
        } catch (e: Exception) {
            false
        }
        return Parsed(payloadText, json, sigOk)
    }

    /** 验签对象是 payload 段的 ASCII 字节（不是解码后的 JSON 再序列化），保证与签发端一致。 */
    fun verify(payloadB64Url: String, sigB64Url: String): Boolean {
        val pub = publicKey()
        val sig = Signature.getInstance("SHA256withECDSA")
        sig.initVerify(pub)
        sig.update(payloadB64Url.toByteArray(Charsets.US_ASCII))
        return sig.verify(Base64.decode(sigB64Url, B64))
    }

    fun publicKey(): PublicKey {
        val der = Base64.decode(PUBLIC_KEY_SPKI_B64, Base64.NO_WRAP)
        return KeyFactory.getInstance("EC").generatePublic(X509EncodedKeySpec(der))
    }
}
