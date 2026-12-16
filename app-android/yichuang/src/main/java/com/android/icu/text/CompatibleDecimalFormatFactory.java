package com.android.icu.text;

import android.icu.impl.number.DecimalFormatProperties;
import android.icu.text.DecimalFormat;
import android.icu.text.DecimalFormatSymbols;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class CompatibleDecimalFormatFactory {
    private CompatibleDecimalFormatFactory() {
    }

    public static DecimalFormat create(String pattern, DecimalFormatSymbols dfs) {
        DecimalFormat df = new DecimalFormat(pattern, dfs);
        df.setParseStrictMode(DecimalFormatProperties.ParseMode.JAVA_COMPATIBILITY);
        return df;
    }
}
