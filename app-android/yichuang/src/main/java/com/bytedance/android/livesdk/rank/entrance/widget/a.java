package com.bytedance.android.livesdk.rank.entrance.widget;

import com.bytedance.android.livesdk.rank.entrance.animator.Action;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Action.values().length];
        a = iArr;
        iArr[Action.CHANGE_TO_STATIC.ordinal()] = 1;
        iArr[Action.UPDATE_STATIC_DATA.ordinal()] = 2;
        iArr[Action.CHANGE_TO_LOOP.ordinal()] = 3;
        iArr[Action.UPDATE_LOOP_DATA.ordinal()] = 4;
    }
}
