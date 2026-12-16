package com.lynx.tasm.utils;

import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class ColorUtils {
    private static native int nativeParse(String str);

    private static native boolean nativeValidate(String str);

    public static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return nativeParse(str);
    }
}
