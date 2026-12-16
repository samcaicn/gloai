package com.android.icu.util;

import android.icu.util.Calendar;
import android.icu.util.ULocale;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ExtendedCalendar {
    private final Calendar calendar;
    private final ULocale uLocale;

    private ExtendedCalendar(ULocale uLocale) {
        this.uLocale = uLocale;
        this.calendar = Calendar.getInstance(uLocale);
    }

    public static ExtendedCalendar getInstance(ULocale uLocale) {
        Objects.requireNonNull(uLocale);
        return new ExtendedCalendar(uLocale);
    }

    public String getDateTimePattern(int dateStyle, int timeStyle) {
        return Calendar.getDateTimeFormatString(this.uLocale, this.calendar.getType(), dateStyle, timeStyle);
    }
}
