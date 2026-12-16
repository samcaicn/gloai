package android.icu.impl;

import android.icu.text.TimeZoneNames;
import android.icu.util.ULocale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class TimeZoneNamesFactoryImpl extends TimeZoneNames.Factory {
    @Override // android.icu.text.TimeZoneNames.Factory
    public TimeZoneNames getTimeZoneNames(ULocale locale) {
        return new TimeZoneNamesImpl(locale);
    }
}
