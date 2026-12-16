package com.android.icu.text;

import android.icu.text.DateFormatSymbols;
import android.icu.util.ULocale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ExtendedDateFormatSymbols {
    private final DateFormatSymbols.AospExtendedDateFormatSymbols aospExtendedDfs;

    private ExtendedDateFormatSymbols(DateFormatSymbols.AospExtendedDateFormatSymbols extendedDfs) {
        this.aospExtendedDfs = extendedDfs;
    }

    public static ExtendedDateFormatSymbols getInstance(ULocale locale) {
        return new ExtendedDateFormatSymbols(DateFormatSymbols.getExtendedInstance(locale));
    }

    public DateFormatSymbols getDateFormatSymbols() {
        return this.aospExtendedDfs.getDateFormatSymbols();
    }

    public String[] getNarrowQuarters(int context) {
        return this.aospExtendedDfs.getNarrowQuarters(context);
    }
}
