package com.bytedance.common.jato.scheduler;

/* compiled from: JatoVLinkerOpt.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static boolean a = false;

    public static synchronized boolean a() {
        synchronized (b.class) {
            if (com.bytedance.common.jato.b.b.d()) {
                return false;
            }
            if (a) {
                return true;
            }
            d.a.a.b();
            try {
                System.loadLibrary("jatolinker");
                a = true;
            } catch (Throwable unused) {
            }
            return a;
        }
    }
}
