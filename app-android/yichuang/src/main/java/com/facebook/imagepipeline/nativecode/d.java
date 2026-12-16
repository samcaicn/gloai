package com.facebook.imagepipeline.nativecode;

/* compiled from: StaticWebpNativeLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private static boolean a;

    public static synchronized void a() {
        synchronized (d.class) {
            if (!a) {
                com.facebook.imageutils.b.a("static-webp");
                a = true;
            }
        }
    }
}
