package com.bytedance.android.livesdk.utils;

/* compiled from: DoubleClickUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class s {
    private static int a = -1;
    private static long b = 0;
    private static long c = 500;

    private static void b(int i) {
        if (a != i) {
            a = i;
            b = 0L;
        }
    }

    public static boolean a(int i) {
        b(i);
        return a(c);
    }

    public static boolean a(int i, long j) {
        b(i);
        return a(j);
    }

    private static boolean a(long j) {
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = currentTimeMillis - b < j;
        if (!z) {
            b = currentTimeMillis;
        }
        return z;
    }
}
