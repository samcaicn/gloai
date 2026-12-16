package com.android.icu.text;

import android.icu.text.DecimalFormatSymbols;
import android.icu.text.NumberingSystem;
import android.icu.util.ULocale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ExtendedDecimalFormatSymbols {
    private final NumberingSystem numberingSystem;
    private final ULocale uLocale;

    private ExtendedDecimalFormatSymbols(ULocale uLocale, NumberingSystem ns) {
        this.uLocale = uLocale;
        this.numberingSystem = ns;
    }

    public static ExtendedDecimalFormatSymbols getInstance(ULocale uLocale, NumberingSystem ns) {
        return new ExtendedDecimalFormatSymbols(uLocale, ns);
    }

    public String getLocalizedPatternSeparator() {
        return DecimalFormatSymbols.getLocalizedPatternSeparator(this.uLocale, this.numberingSystem);
    }
}
