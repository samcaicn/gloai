package com.bytedance.android.livesdk.rank.entrance.animator;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: RankEntranceState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/animator/RankEntranceAnimState;", "", "(Ljava/lang/String;I)V", "ANIM_STATE_UNKNOWN", "ANIM_STATE_STATIC", "ANIM_STATE_LOOP", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.a.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum RankEntranceAnimState {
    ANIM_STATE_UNKNOWN,
    ANIM_STATE_STATIC,
    ANIM_STATE_LOOP;

    public static RankEntranceAnimState valueOf(String str) {
        return (RankEntranceAnimState) ZeusTransformUtils.preCheckCast(Enum.valueOf(RankEntranceAnimState.class, str), RankEntranceAnimState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
