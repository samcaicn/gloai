package com.bytedance.android.livesdk.rank.entrance.repository;

import com.bytedance.android.livesdk.rank.entrance.animator.RankEntranceAnimState;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* synthetic */ class d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[RankEntranceAnimState.values().length];
        a = iArr;
        iArr[RankEntranceAnimState.ANIM_STATE_UNKNOWN.ordinal()] = 1;
        iArr[RankEntranceAnimState.ANIM_STATE_STATIC.ordinal()] = 2;
        iArr[RankEntranceAnimState.ANIM_STATE_LOOP.ordinal()] = 3;
    }
}
