package com.bytedance.android.live.core.utils;

/* compiled from: LiveCountDisplayUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ag {
    public static String a(long j) {
        return com.bytedance.android.live.uikit.c.a.a(j, "w");
    }

    public static String b(long j) {
        if (j < 10000) {
            return String.valueOf(j);
        }
        if (j < 1000000) {
            return r.a(Double.valueOf((j * 1.0d) / 10000.0d)) + "w";
        }
        return r.a(Double.valueOf((j * 1.0d) / 10000.0d)) + "w";
    }
}
