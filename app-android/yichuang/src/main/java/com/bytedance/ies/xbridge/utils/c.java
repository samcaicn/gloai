package com.bytedance.ies.xbridge.utils;

import com.bytedance.ies.xbridge.XReadableType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* synthetic */ class c {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[XReadableType.values().length];
        a = iArr;
        iArr[XReadableType.Array.ordinal()] = 1;
        iArr[XReadableType.Map.ordinal()] = 2;
        iArr[XReadableType.String.ordinal()] = 3;
        iArr[XReadableType.Number.ordinal()] = 4;
        iArr[XReadableType.Int.ordinal()] = 5;
        iArr[XReadableType.Boolean.ordinal()] = 6;
        int[] iArr2 = new int[XReadableType.values().length];
        b = iArr2;
        iArr2[XReadableType.Array.ordinal()] = 1;
        iArr2[XReadableType.Map.ordinal()] = 2;
        iArr2[XReadableType.String.ordinal()] = 3;
        iArr2[XReadableType.Boolean.ordinal()] = 4;
        iArr2[XReadableType.Int.ordinal()] = 5;
        iArr2[XReadableType.Number.ordinal()] = 6;
    }
}
