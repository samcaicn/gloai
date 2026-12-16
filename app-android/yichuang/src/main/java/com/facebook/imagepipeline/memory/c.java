package com.facebook.imagepipeline.memory;

/* compiled from: BitmapCounterProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static volatile b d;
    private static final Class<?> b = c.class;
    public static final int a = b();
    private static int c = 384;

    private static int b() {
        int min = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (min > 16777216) {
            return (min / 4) * 3;
        }
        return min / 2;
    }

    public static b a() {
        if (d == null) {
            synchronized (c.class) {
                if (d == null) {
                    d = new b(c, a);
                }
            }
        }
        return d;
    }
}
