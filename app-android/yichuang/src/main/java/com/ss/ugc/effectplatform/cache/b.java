package com.ss.ugc.effectplatform.cache;

import com.ss.ugc.effectplatform.model.algorithm.FetchModelType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[FetchModelType.values().length];
        a = iArr;
        iArr[FetchModelType.ORIGIN.ordinal()] = 1;
        iArr[FetchModelType.ZIP.ordinal()] = 2;
    }
}
