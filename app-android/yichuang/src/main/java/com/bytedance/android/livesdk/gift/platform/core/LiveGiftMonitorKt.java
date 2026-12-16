package com.bytedance.android.livesdk.gift.platform.core;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: LiveGiftMonitorKt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/LiveGiftMonitorKt;", "", "()V", "KEY_ASSET_ID", "", "KEY_ASSET_SIZE", "KEY_ASSET_TYPE", "KEY_GIFT_ID", "KEY_PROP_ID", "onPropOnlineStatus", "", "status", "", "propId", "", "giftId", "assetId", "isInSandBox", "", "source", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.core.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGiftMonitorKt {
    public static final LiveGiftMonitorKt a = new LiveGiftMonitorKt();

    private LiveGiftMonitorKt() {
    }

    public final void a(int i, long j, long j2, long j3, boolean z, int i2) {
        if (i == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("asset_id", String.valueOf(j3));
        jSONObject.put("gift_id", String.valueOf(j2));
        jSONObject.put("prop_id", String.valueOf(j));
        jSONObject.put("error_code", String.valueOf(i));
        jSONObject.put("is_in_beta_testing", String.valueOf(z));
        jSONObject.put("source", i2);
        com.bytedance.android.live.core.c.f.a(com.bytedance.android.live.core.c.e.b("ttlive_prop_online_status"), 1, jSONObject);
    }
}
