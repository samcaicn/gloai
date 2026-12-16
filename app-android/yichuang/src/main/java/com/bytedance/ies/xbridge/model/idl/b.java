package com.bytedance.ies.xbridge.model.idl;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[XDynamicType.values().length];
        a = iArr;
        iArr[XDynamicType.String.ordinal()] = 1;
        iArr[XDynamicType.Number.ordinal()] = 2;
        iArr[XDynamicType.Boolean.ordinal()] = 3;
        iArr[XDynamicType.Long.ordinal()] = 4;
        iArr[XDynamicType.Int.ordinal()] = 5;
        iArr[XDynamicType.Map.ordinal()] = 6;
        iArr[XDynamicType.Array.ordinal()] = 7;
        iArr[XDynamicType.ByteArray.ordinal()] = 8;
        iArr[XDynamicType.Null.ordinal()] = 9;
    }
}
