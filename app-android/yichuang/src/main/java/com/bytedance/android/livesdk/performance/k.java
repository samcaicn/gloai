package com.bytedance.android.livesdk.performance;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* synthetic */ class k {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[LiveMode.values().length];
        a = iArr;
        iArr[LiveMode.MEDIA.ordinal()] = 1;
        iArr[LiveMode.OFFICIAL_ACTIVITY.ordinal()] = 2;
        iArr[LiveMode.SCREEN_RECORD.ordinal()] = 3;
        iArr[LiveMode.AUDIO.ordinal()] = 4;
        iArr[LiveMode.THIRD_PARTY.ordinal()] = 5;
        iArr[LiveMode.ACQUAINTANCE.ordinal()] = 6;
    }
}
