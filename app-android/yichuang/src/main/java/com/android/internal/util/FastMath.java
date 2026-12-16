package com.android.internal.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class FastMath {
    public static int round(float value) {
        long lx = 1.6777216E7f * value;
        return (int) ((8388608 + lx) >> 24);
    }
}
