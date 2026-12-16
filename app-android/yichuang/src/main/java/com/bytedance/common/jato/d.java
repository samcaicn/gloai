package com.bytedance.common.jato;

/* compiled from: JatoNativeLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private static int a;

    public static synchronized boolean a() {
        synchronized (d.class) {
            int i = a;
            if (i != 0) {
                return i > 0;
            }
            try {
                System.loadLibrary("jato");
                a = 1;
            } catch (Throwable th) {
                th.printStackTrace();
                a = -1;
            }
            return a > 0;
        }
    }
}
