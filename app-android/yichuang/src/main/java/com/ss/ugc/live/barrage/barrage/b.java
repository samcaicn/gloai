package com.ss.ugc.live.barrage.barrage;

import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[AbsBarrage.d.values().length];
        a = iArr;
        iArr[AbsBarrage.d.CREATED.ordinal()] = 1;
        iArr[AbsBarrage.d.ADDED.ordinal()] = 2;
        iArr[AbsBarrage.d.PREPARING.ordinal()] = 3;
        iArr[AbsBarrage.d.VISIBLE.ordinal()] = 4;
        iArr[AbsBarrage.d.HIDDEN.ordinal()] = 5;
    }
}
