package com.lvmuzhibo.app.license

import android.content.Context
import android.util.Log
import com.lvmuzhibo.app.device.DeviceAuth

/**
 * 授权门（L0 签名+到期 / L1 设备绑定 / L2 防回拨）。
 *
 * 由易到难的叠加关系：
 *  - L0：签名校验 + 包名匹配 + 到期时间（无签名/篡改/过期即拒）
 *  - L1：许可证 device 字段（签发时绑定）或首次激活时的本机绑定（LicenseStore.boundDevice）
 *  - L2：lastSeen 单调记录，检测系统时间大幅回拨（>24h）
 *
 * 信任根在客户端（离线授权的固有上限）：可提高成本，无法做到不可破；
 * 关键能力请始终以服务端为准（见账号/额度链路）。
 */
object LicenseGate {

    private const val TAG = "LicenseGate"

    /** 允许的时间偏差：小于该值视为正常（用户手动小调时钟），超过判定回拨 */
    private const val ROLLBACK_TOLERANCE_SEC = 24L * 3600L

    enum class Reason {
        OK,                  // 已授权且在有效期内
        NONE,               // 尚未激活
        BAD_FORMAT,         // 无法解析/字段缺失
        BAD_SIGNATURE,      // 签名验不过（伪造/篡改/错误密钥）
        WRONG_PACKAGE,      // 许可证面向其他包名
        EXPIRED,            // 已过到期时间
        NOT_YET,            // 未到生效时间
        DEVICE_MISMATCH,    // 设备不匹配（L1）
        TIME_ROLLBACK,      // 检测到时钟大幅回拨（L2）
    }

    data class Status(
        val licensed: Boolean,
        val reason: Reason,
        val exp: Long = 0L,
        val features: List<String> = emptyList(),
    )

    /** 只读校验当前落盘的许可证；不修改状态。 */
    fun status(ctx: Context): Status {
        val store = LicenseStore.get(ctx)
        val blob = store.load() ?: return Status(false, Reason.NONE)
        val parsed = LicenseCodec.parse(blob.code)
            ?: return Status(false, Reason.BAD_FORMAT)
        return evaluate(ctx, parsed, blob.boundDevice, blob.lastSeen)
    }

    /**
     * 激活：校验输入的卡密（=完整许可证）并落盘。
     * 首次激活会把本机设备摘要写入 boundDevice，此后换机/换绑会命中 DEVICE_MISMATCH。
     */
    fun activate(ctx: Context, codeRaw: String): Status {
        val code = codeRaw.trim().replace("\n", "").replace("\r", "").replace(" ", "")
        if (code.isEmpty()) return Status(false, Reason.BAD_FORMAT)

        val parsed = LicenseCodec.parse(code) ?: return Status(false, Reason.BAD_FORMAT)
        val now = System.currentTimeMillis() / 1000

        if (!parsed.signatureOk) {
            Log.w(TAG, "activate: bad signature")
            return Status(false, Reason.BAD_SIGNATURE)
        }
        if (parsed.pkg != ctx.packageName && parsed.appId != ctx.packageName) {
            Log.w(TAG, "activate: pkg mismatch parsed=${parsed.pkg}/${parsed.appId} self=${ctx.packageName}")
            return Status(false, Reason.WRONG_PACKAGE)
        }
        if (parsed.exp in 1..now) {
            Log.w(TAG, "activate: already expired exp=${parsed.exp}")
            return Status(false, Reason.EXPIRED)
        }
        if (parsed.iat > now) {
            Log.w(TAG, "activate: not yet valid iat=${parsed.iat}")
            return Status(false, Reason.NOT_YET)
        }

        val localDev = DeviceAuth.deviceDigest(ctx)
        val bound = parsed.device
        if (bound != null && localDev != null && bound != localDev) {
            Log.w(TAG, "activate: device mismatch")
            return Status(false, Reason.DEVICE_MISMATCH)
        }

        LicenseStore.get(ctx).save(
            LicenseStore.Blob(
                code = code,
                boundDevice = bound ?: localDev,
                lastSeen = now,
            )
        )
        Log.i(TAG, "activate ok exp=${parsed.exp}")
        return Status(true, Reason.OK, parsed.exp, parsed.features)
    }

    /** 启动时调用：刷新防回拨基准。 */
    fun noteNow(ctx: Context) {
        val store = LicenseStore.get(ctx)
        val blob = store.load() ?: return
        val now = System.currentTimeMillis() / 1000
        if (now >= blob.lastSeen) store.save(blob.copy(lastSeen = now))
    }

    /** 功能位查询（features 数组；空数组=不区分功能）。 */
    fun hasFeature(ctx: Context, name: String): Boolean =
        status(ctx).let { it.licensed && (it.features.isEmpty() || it.features.contains(name)) }

    // ── 内部 ────────────────────────────────────────────────────────────────

    private fun evaluate(
        ctx: Context,
        parsed: LicenseCodec.Parsed,
        boundDevice: String?,
        lastSeen: Long,
    ): Status {
        if (!parsed.signatureOk) return Status(false, Reason.BAD_SIGNATURE, parsed.exp, parsed.features)
        if (parsed.pkg != ctx.packageName && parsed.appId != ctx.packageName)
            return Status(false, Reason.WRONG_PACKAGE, parsed.exp, parsed.features)

        val now = System.currentTimeMillis() / 1000
        if (parsed.exp in 1..now) return Status(false, Reason.EXPIRED, parsed.exp, parsed.features)
        if (parsed.iat > now) return Status(false, Reason.NOT_YET, parsed.exp, parsed.features)

        // L1 设备绑定：许可证自带 device 或激活时落盘的绑定，二者任一命中即校验
        val expect = parsed.device ?: boundDevice
        if (expect != null) {
            val cur = DeviceAuth.deviceDigest(ctx)
            if (cur != null && cur != expect) {
                Log.w(TAG, "status: device mismatch")
                return Status(false, Reason.DEVICE_MISMATCH, parsed.exp, parsed.features)
            }
        }

        // L2 防回拨：上次见到的时间比现在早一天以上，判定时钟被大幅回调
        if (lastSeen > 0 && now + ROLLBACK_TOLERANCE_SEC < lastSeen) {
            Log.w(TAG, "status: clock rollback detected lastSeen=$lastSeen now=$now")
            return Status(false, Reason.TIME_ROLLBACK, parsed.exp, parsed.features)
        }

        return Status(true, Reason.OK, parsed.exp, parsed.features)
    }
}
