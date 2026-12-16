package com.bytedance.lighten.a;

import java.util.Locale;

/* compiled from: ImageInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m {
    private int a;
    private int b;

    public m(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public String toString() {
        return String.format(Locale.US, "image width=%d, height=%d", Integer.valueOf(this.a), Integer.valueOf(this.b));
    }
}
