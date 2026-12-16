package com.lynx.fresco;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.lynx.b.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FrescoBlur implements c {
    @Override // com.lynx.b.c
    public void blur(Bitmap bitmap, int i) {
        NativeBlurFilter.a(bitmap, 3, i);
    }
}
