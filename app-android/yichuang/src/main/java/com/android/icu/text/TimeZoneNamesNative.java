package com.android.icu.text;

import java.lang.reflect.Array;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class TimeZoneNamesNative {
    private static native void fillZoneStringsNative(String str, String[][] strArr);

    private TimeZoneNamesNative() {
    }

    public static String[][] getFilledZoneStrings(Locale locale, String[] tzIds) {
        String[][] result = (String[][]) Array.newInstance((Class<?>) String.class, tzIds.length, 5);
        for (int i = 0; i < tzIds.length; i++) {
            result[i][0] = tzIds[i];
        }
        fillZoneStringsNative(locale.toLanguageTag(), result);
        return result;
    }
}
