package com.bytedance.zoin.zstd.a;

/* compiled from: Native.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static boolean a = false;

    public static synchronized void a() {
        synchronized (a.class) {
            if (a) {
                return;
            }
            System.loadLibrary("zstd-jni-decompress");
            a = true;
        }
    }
}
