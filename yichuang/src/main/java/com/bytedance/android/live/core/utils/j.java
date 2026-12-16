package com.bytedance.android.live.core.utils;

/* compiled from: CountDisplayUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class j {
    public static boolean h(long j) {
        return j >= 10000;
    }

    public static String a(long j) {
        return c(j);
    }

    public static String b(long j) {
        return d(j);
    }

    public static String c(long j) {
        if (j < 10000) {
            return String.valueOf(j);
        }
        return com.bytedance.android.livesdk.utils.w.a("%.1f", new Object[]{Double.valueOf((j * 1.0d) / 10000.0d)}) + "w";
    }

    public static String d(long j) {
        if (j < 10000) {
            return String.valueOf(j);
        }
        return com.bytedance.android.livesdk.utils.w.a(Double.valueOf((j * 1.0d) / 10000.0d)) + "w";
    }

    public static String e(long j) {
        if (j < 10000) {
            return String.valueOf(j);
        }
        if (j < 100000000) {
            return com.bytedance.android.livesdk.utils.w.a("%.1f", new Object[]{Double.valueOf((j * 1.0d) / 10000.0d)}) + "万";
        }
        return com.bytedance.android.livesdk.utils.w.a("%.1f", new Object[]{Double.valueOf((j * 1.0d) / 1.0E8d)}) + "亿";
    }

    public static String f(long j) {
        if (j < 10000) {
            return String.valueOf(j);
        }
        if (j < 100000000) {
            return com.bytedance.android.livesdk.utils.w.a(Double.valueOf((j * 1.0d) / 10000.0d)) + "万";
        }
        return com.bytedance.android.livesdk.utils.w.a(Double.valueOf((j * 1.0d) / 1.0E8d)) + "亿";
    }

    public static String g(long j) {
        return c(j);
    }

    public static String i(long j) {
        if (j >= 10000000) {
            return com.bytedance.android.livesdk.utils.w.a("%.0f", new Object[]{Double.valueOf((j * 1.0d) / 10000.0d)}) + "万";
        }
        return String.valueOf(j);
    }

    public static String j(long j) {
        if (j >= 100000000) {
            return com.bytedance.android.livesdk.utils.w.a("%.1f", new Object[]{Double.valueOf((j * 1.0d) / 1.0E8d)}) + "亿";
        }
        if (j >= 10000) {
            return com.bytedance.android.livesdk.utils.w.a("%.1f", new Object[]{Double.valueOf((j * 1.0d) / 10000.0d)}) + "万";
        }
        return String.valueOf(j);
    }
}
