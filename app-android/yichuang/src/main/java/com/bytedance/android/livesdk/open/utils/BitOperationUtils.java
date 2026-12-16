package com.bytedance.android.livesdk.open.utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BitOperationUtils {
    public static int clearFlag(int i, int i2) {
        return i & (~i2);
    }

    public static long clearFlag(long j, long j2) {
        return j & (~j2);
    }

    public static boolean hasFlag(int i, int i2) {
        return (i & i2) == i2;
    }

    public static boolean hasFlag(long j, long j2) {
        return (j & j2) == j2;
    }

    public static int setFlag(int i, int i2) {
        return i | i2;
    }

    public static long setFlag(long j, long j2) {
        return j | j2;
    }
}
