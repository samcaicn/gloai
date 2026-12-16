package com.bytedance.common.jato.shrinker;

import com.bytedance.common.jato.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class ShrinkerNativeHolder {
    private static boolean a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int shrinkHeapNative(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int shrinkMallocNative(int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int shrinkRegionNative(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int shrinkWebviewNative();

    ShrinkerNativeHolder() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized boolean a() {
        boolean z;
        synchronized (ShrinkerNativeHolder.class) {
            if (!a && d.a()) {
                a = true;
            }
            z = a;
        }
        return z;
    }
}
