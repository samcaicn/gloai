package com.oplus.wrapper.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DisplayMetrics {
    private final android.util.DisplayMetrics mDisplayMetrics;

    public DisplayMetrics(android.util.DisplayMetrics displayMetrics) {
        this.mDisplayMetrics = displayMetrics;
    }

    public int getNoncompatDensityDpi() {
        return this.mDisplayMetrics.noncompatDensityDpi;
    }
}
