package com.android.icu.util;

import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class CaseMapperNative {
    private static native String toLowerCase(String str, String str2);

    private static native String toUpperCase(String str, String str2);

    private CaseMapperNative() {
    }

    public static String toLowerCase(String s, Locale locale) {
        return toLowerCase(s, locale.toLanguageTag());
    }

    public static String toUpperCase(String s, Locale locale) {
        return toUpperCase(s, locale.toLanguageTag());
    }
}
