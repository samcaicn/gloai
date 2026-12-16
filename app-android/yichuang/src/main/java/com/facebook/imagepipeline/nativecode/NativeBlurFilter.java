package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import com.facebook.common.internal.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class NativeBlurFilter {
    private static native void nativeIterativeBoxBlur(Bitmap bitmap, int i, int i2);

    static {
        b.a();
    }

    public static void a(Bitmap bitmap, int i, int i2) {
        h.a(bitmap);
        h.a(i > 0);
        h.a(i2 > 0);
        nativeIterativeBoxBlur(bitmap, i, i2);
    }
}
