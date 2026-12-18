package com.bytedance.common.jato.boost;

import com.bytedance.common.jato.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MemoryManager {
    private static native void nativePagePreFault(int i, int i2, boolean z, boolean z2);

    public static void a(int i, int i2, boolean z, boolean z2) {
        if (d.a()) {
            d.a_.a.a();
            nativePagePreFault(i, i2, z, z2);
        }
    }
}
