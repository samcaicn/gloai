package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;

/* compiled from: DefaultByteArrayPoolParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l {
    public static af a() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(16384, 5);
        return new af(81920, 1048576, sparseIntArray);
    }
}
