package com.bytedance.forest.model;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* synthetic */ class r {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[ResourceFrom.values().length];
        a = iArr;
        iArr[ResourceFrom.BUILTIN.ordinal()] = 1;
        int[] iArr2 = new int[ResourceFrom.values().length];
        b = iArr2;
        iArr2[ResourceFrom.BUILTIN.ordinal()] = 1;
        iArr2[ResourceFrom.GECKO.ordinal()] = 2;
        iArr2[ResourceFrom.CDN.ordinal()] = 3;
        iArr2[ResourceFrom.MEMORY.ordinal()] = 4;
        int[] iArr3 = new int[ResourceFrom.values().length];
        c = iArr3;
        iArr3[ResourceFrom.MEMORY.ordinal()] = 1;
        iArr3[ResourceFrom.GECKO.ordinal()] = 2;
        iArr3[ResourceFrom.BUILTIN.ordinal()] = 3;
        iArr3[ResourceFrom.CDN.ordinal()] = 4;
    }
}
