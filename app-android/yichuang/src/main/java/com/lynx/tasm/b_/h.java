package com.lynx.tasm.b_;

import com.lynx.tasm.utils.DisplayMetricsHolder;

/* compiled from: LynxScrollEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h extends c {
    public h(int i, String str) {
        super(i, str);
    }

    public static h a(int i, String str) {
        return new h(i, str);
    }

    public void a(int i, int i2, int i3, int i4, int i5, int i6) {
        if (DisplayMetricsHolder.b() == null) {
            return;
        }
        a("scrollLeft", Float.valueOf(i / DisplayMetricsHolder.b().density));
        a("scrollTop", Float.valueOf(i2 / DisplayMetricsHolder.b().density));
        a("scrollHeight", Float.valueOf(i3 / DisplayMetricsHolder.b().density));
        a("scrollWidth", Float.valueOf(i4 / DisplayMetricsHolder.b().density));
        a("deltaX", Float.valueOf(i5 / DisplayMetricsHolder.b().density));
        a("deltaY", Float.valueOf(i6 / DisplayMetricsHolder.b().density));
    }
}
