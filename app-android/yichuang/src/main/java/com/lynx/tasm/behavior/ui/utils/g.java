package com.lynx.tasm.behavior.ui.utils;

import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.lynx.tasm.behavior.shadow.m;

/* compiled from: Spacing.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    private static final int[] a = {1, 2, 4, 8, 16, 32, 64, RoomErrorKt.ERROR_CODE_TEEN_MODE, 256};
    private final float[] b;
    private int c;
    private float d;
    private boolean e;

    public g() {
        this(0.0f);
    }

    public g(float f) {
        this.b = a();
        this.c = 0;
        this.d = f;
    }

    public boolean a(int i, float f) {
        if (com.lynx.tasm.utils.d.a(this.b[i], f)) {
            return false;
        }
        this.b[i] = f;
        if (m.a(f)) {
            this.c = (~a[i]) & this.c;
        } else {
            this.c = a[i] | this.c;
        }
        int i2 = this.c;
        int[] iArr = a;
        this.e = ((iArr[8] & i2) == 0 && (iArr[7] & i2) == 0 && (i2 & iArr[6]) == 0) ? false : true;
        return true;
    }

    public float a(int i) {
        float f = (i == 4 || i == 5) ? 1.0E21f : this.d;
        int i2 = this.c;
        if (i2 == 0) {
            return f;
        }
        int[] iArr = a;
        if ((iArr[i] & i2) != 0) {
            return this.b[i];
        }
        if (this.e) {
            char c = (i == 1 || i == 3) ? (char) 7 : (char) 6;
            if ((iArr[c] & i2) != 0) {
                return this.b[c];
            }
            if ((i2 & iArr[8]) != 0) {
                return this.b[8];
            }
        }
        return f;
    }

    public float b(int i) {
        return this.b[i];
    }

    private static float[] a() {
        return new float[]{1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f};
    }
}
