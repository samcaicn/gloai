package com.bytedance.applog.util;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DateUtils {
    public static SimpleDateFormat getDateFormat() {
        return getFormat("yyyy-MM-dd");
    }

    public static SimpleDateFormat getDateTimeFormat() {
        return getFormat("yyyy-MM-dd HH:mm:ss");
    }

    public static SimpleDateFormat getFormat(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC+8"));
        return simpleDateFormat;
    }
}
