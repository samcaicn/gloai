package com.bytedance.android.livesdk.utils;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* synthetic */ class as {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[LiveMode.values().length];
        a = iArr;
        iArr[LiveMode.VIDEO.ordinal()] = 1;
        iArr[LiveMode.SCREEN_RECORD.ordinal()] = 2;
        iArr[LiveMode.THIRD_PARTY.ordinal()] = 3;
        iArr[LiveMode.AUDIO.ordinal()] = 4;
    }
}
