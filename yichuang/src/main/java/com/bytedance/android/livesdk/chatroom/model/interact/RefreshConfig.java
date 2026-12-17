package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: RefreshConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0004J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/model/interact/RefreshConfig;", "", "()V", "hasInvited", "", "getHasInvited", "()Z", "setHasInvited", "(Z)V", "hasScroll", "getHasScroll", "setHasScroll", "pkListDisplayTime", "", "getPkListDisplayTime", "()J", "setPkListDisplayTime", "(J)V", "isUseLastRecommendResult", "currentTime", "isRefresh", "reset", "", "time", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.model.interact.RefreshConfig, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RefreshConfig {
    private long a;
    private boolean b;
    private boolean c;

    public final void a(boolean z) {
        this.b = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    public final void b(boolean z) {
        this.c = z;
    }

    public final void a(long j) {
        this.a = j;
        this.b = false;
        this.c = false;
    }

    public final boolean a(long j, boolean z) {
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_PK_RIVALS_RECOMMEND_OPT;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_PK_RIVALS_RECOMMEND_OPT");
        if (((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !z) {
            long j2 = (j - this.a) / 1000;
            SettingKey<Integer> settingKey2 = LiveSettingKeys.LIVE_PK_RIVALS_RECOMMEND_OPT_INTERVAL;
            kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_PK_…LS_RECOMMEND_OPT_INTERVAL");
            Object value = settingKey2.getValue();
            kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_PK_…OMMEND_OPT_INTERVAL.value");
            if (j2 < ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).longValue() && (this.b || !this.c)) {
                return true;
            }
        }
        return false;
    }
}
