package com.android.icu.charset;

import java.nio.charset.Charset;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class CharsetFactory {
    private CharsetFactory() {
    }

    public static String[] getAvailableCharsetNames() {
        return NativeConverter.getAvailableCharsetNames();
    }

    public static Charset create(String charsetName) {
        return NativeConverter.charsetForName(charsetName);
    }
}
