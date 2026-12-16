package com.bytedance.forest.chain;

import com.bytedance.forest.model.FetcherType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[FetcherType.values().length];
        a = iArr;
        iArr[FetcherType.GECKO.ordinal()] = 1;
        iArr[FetcherType.MEMORY.ordinal()] = 2;
        iArr[FetcherType.BUILTIN.ordinal()] = 3;
        iArr[FetcherType.CDN.ordinal()] = 4;
    }
}
