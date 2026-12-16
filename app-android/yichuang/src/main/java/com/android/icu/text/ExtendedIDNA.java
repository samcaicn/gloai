package com.android.icu.text;

import android.icu.text.IDNA;
import android.icu.text.StringPrepParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ExtendedIDNA {
    private ExtendedIDNA() {
    }

    public static StringBuffer convertIDNToASCII(String src, int options) throws StringPrepParseException {
        return IDNA.convertIDNToASCII(src, options);
    }

    public static StringBuffer convertIDNToUnicode(String src, int options) throws StringPrepParseException {
        return IDNA.convertIDNToUnicode(src, options);
    }
}
