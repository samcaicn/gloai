package com.bytedance.android.annie.util;

/* compiled from: BitOperationUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class c {
    public static boolean a(int i, int i2) {
        return (i & i2) == i2;
    }

    public static int b(int i, int i2) {
        return i & (~i2);
    }
}
