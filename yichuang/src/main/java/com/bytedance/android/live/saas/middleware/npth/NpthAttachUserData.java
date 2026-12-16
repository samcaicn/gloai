package com.bytedance.android.live.saas.middleware.npth;

import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: NpthInitTask2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0007\u001a\u0012\u0012\u0006\b\u0001\u0012\u00020\t\u0012\u0006\b\u0001\u0012\u00020\t0\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/npth/NpthAttachUserData;", "Lcom/apm/insight/AttachUserData;", "config", "Lcom/bytedance/android/live/saas/middleware/npth/NpthConfig;", "(Lcom/bytedance/android/live/saas/middleware/npth/NpthConfig;)V", "getConfig", "()Lcom/bytedance/android/live/saas/middleware/npth/NpthConfig;", "getUserData", "", "", "p0", "Lcom/apm/insight/CrashType;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NpthAttachUserData implements AttachUserData {
    private final NpthConfig config;

    public NpthAttachUserData(NpthConfig npthConfig) {
        l.d(npthConfig, "config");
        this.config = npthConfig;
    }

    public final NpthConfig getConfig() {
        return this.config;
    }

    public Map<? extends String, ? extends String> getUserData(CrashType p0) {
        Map<? extends String, ? extends String> b = ak.b(new n[]{t.a("app_version_code", String.valueOf(BDLiveSdk.getAppInfo().versionCode())), t.a("app_version_name", BDLiveSdk.getAppInfo().versionName())});
        if (this.config.getAppId() != null) {
            b.put("host_appid", this.config.getAppId());
        }
        return b;
    }
}
