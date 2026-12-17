package com.android.org.bouncycastle.asn1;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class DateUtil {
    public static final Map localeCache = new HashMap();

    static {
        if ("en".equalsIgnoreCase(Locale.getDefault().getLanguage())) {
            Locale.getDefault();
            return;
        }
        Locale[] availableLocales = Locale.getAvailableLocales();
        for (int i = 0; i != availableLocales.length; i++) {
            if ("en".equalsIgnoreCase(availableLocales[i].getLanguage())) {
                Locale locale = availableLocales[i];
                return;
            }
        }
        Locale.getDefault();
    }

    public static Date epochAdjust(Date date) {
        Locale locale = Locale.getDefault();
        if (locale == null) {
            return date;
        }
        Map map = localeCache;
        synchronized (map) {
            try {
                Long l = (Long) ((HashMap) map).get(locale);
                if (l == null) {
                    long time = new SimpleDateFormat("yyyyMMddHHmmssz").parse("19700101000000GMT+00:00").getTime();
                    if (time == 0) {
                        l = 0L;
                    } else {
                        l = Long.valueOf(time);
                    }
                    ((HashMap) map).put(locale, l);
                }
                if (l != 0L) {
                    return new Date(date.getTime() - l.longValue());
                }
                return date;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
