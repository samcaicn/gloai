package com.facebook.imagepipeline.memory;

/* compiled from: MemoryChunkUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class v {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i, int i2, int i3) {
        return Math.min(Math.max(0, i3 - i), i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(int i, int i2, int i3, int i4, int i5) {
        com.facebook.common.internal.h.a(i4 >= 0);
        com.facebook.common.internal.h.a(i >= 0);
        com.facebook.common.internal.h.a(i3 >= 0);
        com.facebook.common.internal.h.a(i + i4 <= i5);
        com.facebook.common.internal.h.a(i3 + i4 <= i2);
    }
}
