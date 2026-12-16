package com.lynx.tasm.utils;

import android.util.TypedValue;

/* compiled from: PixelUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h {
    public static float a(float f2) {
        return TypedValue.applyDimension(1, f2, DisplayMetricsHolder.b());
    }

    public static float a(double d2) {
        return a((float) d2);
    }

    public static float b(float f2) {
        return TypedValue.applyDimension(2, f2, DisplayMetricsHolder.b());
    }

    public static float c(float f2) {
        return f2 / DisplayMetricsHolder.b().density;
    }
}
