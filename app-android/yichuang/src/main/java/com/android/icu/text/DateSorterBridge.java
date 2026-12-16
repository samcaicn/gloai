package com.android.icu.text;

import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.text.BreakIterator;
import android.icu.text.CaseMap;
import android.icu.util.UResourceBundle;
import java.util.Locale;
import java.util.MissingResourceException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class DateSorterBridge {
    private final String today;
    private final String yesterday;

    public static DateSorterBridge createInstance(Locale locale) throws AssertionError {
        return new DateSorterBridge(locale);
    }

    private DateSorterBridge(Locale locale) throws AssertionError {
        try {
            ICUResourceBundle rb = ((ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, locale)).getWithFallback("fields/day/relative");
            String yesterdayStr = rb.getStringWithFallback("-1");
            String todayStr = rb.getStringWithFallback("0");
            BreakIterator breakIterator = BreakIterator.getSentenceInstance(locale);
            CaseMap.Title caseMap = CaseMap.toTitle().noLowercase().noBreakAdjustment();
            this.yesterday = caseMap.apply(locale, breakIterator, yesterdayStr);
            this.today = caseMap.apply(locale, breakIterator, todayStr);
        } catch (MissingResourceException e) {
            throw new AssertionError(e);
        }
    }

    public String getYesterday() {
        return this.yesterday;
    }

    public String getToday() {
        return this.today;
    }
}
