package com.lynx.tasm.c;

import android.graphics.Typeface;

/* compiled from: StyledTypeface.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class d {
    private Typeface a;
    private Typeface[] b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Typeface typeface) {
        Typeface[] typefaceArr = new Typeface[4];
        this.b = typefaceArr;
        this.a = typeface;
        typefaceArr[0] = typeface;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Typeface a(int i) {
        if (i < 0 || i > 3) {
            i = 0;
        }
        Typeface[] typefaceArr = this.b;
        if (typefaceArr[i] == null) {
            typefaceArr[i] = Typeface.create(this.a, i);
        }
        return this.b[i];
    }
}
