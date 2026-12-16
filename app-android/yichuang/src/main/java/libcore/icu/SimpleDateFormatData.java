package libcore.icu;

import com.android.icu.util.ExtendedCalendar;
import java.text.DateFormat;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import sun.util.locale.LanguageTag;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class SimpleDateFormatData {
    private static final ConcurrentHashMap<String, SimpleDateFormatData> CACHE = new ConcurrentHashMap<>(3);
    private final String fullDateFormat;
    private final String fullTimeFormat;
    private final Locale locale;
    private final String longDateFormat;
    private final String longTimeFormat;
    private final String mediumDateFormat;
    private final String mediumTimeFormat;
    private final String shortDateFormat;
    private final String shortTimeFormat;
    private final boolean usesAsciiSpace;

    private SimpleDateFormatData(Locale locale) {
        this.locale = locale;
        this.usesAsciiSpace = isBug266731719Locale(locale);
        ExtendedCalendar calendar = ICU.getExtendedCalendar(locale, "gregorian");
        String tmpFullTimeFormat = getDateTimePattern(calendar, -1, 0);
        this.fullTimeFormat = tmpFullTimeFormat != null ? tmpFullTimeFormat.replace('v', 'z') : tmpFullTimeFormat;
        this.longTimeFormat = getDateTimePattern(calendar, -1, 1);
        this.mediumTimeFormat = getDateTimePattern(calendar, -1, 2);
        this.shortTimeFormat = getDateTimePattern(calendar, -1, 3);
        this.fullDateFormat = getDateTimePattern(calendar, 0, -1);
        this.longDateFormat = getDateTimePattern(calendar, 1, -1);
        this.mediumDateFormat = getDateTimePattern(calendar, 2, -1);
        this.shortDateFormat = getDateTimePattern(calendar, 3, -1);
    }

    public static SimpleDateFormatData getInstance(Locale locale) {
        Objects.requireNonNull(locale, "locale can't be null");
        Locale locale2 = LocaleData.getCompatibleLocaleForBug159514442(locale);
        String languageTag = locale2.toLanguageTag();
        SimpleDateFormatData data = CACHE.get(languageTag);
        if (data != null) {
            return data;
        }
        SimpleDateFormatData data2 = new SimpleDateFormatData(locale2);
        SimpleDateFormatData prev = CACHE.putIfAbsent(languageTag, data2);
        return prev != null ? prev : data2;
    }

    public static void initializeCacheInZygote() {
        getInstance(Locale.ROOT);
        getInstance(Locale.US);
        getInstance(Locale.getDefault());
    }

    public String getDateFormat(int style) {
        switch (style) {
            case 0:
                return this.fullDateFormat;
            case 1:
                return this.longDateFormat;
            case 2:
                return this.mediumDateFormat;
            case 3:
                return this.shortDateFormat;
            default:
                throw new AssertionError();
        }
    }

    public String getTimeFormat(int style) {
        switch (style) {
            case 0:
                return this.fullTimeFormat;
            case 1:
                return this.longTimeFormat;
            case 2:
                if (DateFormat.is24Hour == null) {
                    return this.mediumTimeFormat;
                }
                return getTimePattern(DateFormat.is24Hour.booleanValue(), true);
            case 3:
                if (DateFormat.is24Hour == null) {
                    return this.shortTimeFormat;
                }
                return getTimePattern(DateFormat.is24Hour.booleanValue(), false);
            default:
                throw new AssertionError();
        }
    }

    private String getDateTimePattern(ExtendedCalendar calendar, int dateStyle, int timeStyle) {
        String pattern = ICU.transformIcuDateTimePattern_forJavaText(calendar.getDateTimePattern(dateStyle, timeStyle));
        return postProcessPattern(pattern);
    }

    private String getTimePattern(boolean is24Hour, boolean withSecond) {
        String pattern = ICU.getTimePattern(this.locale, is24Hour, withSecond);
        return postProcessPattern(pattern);
    }

    private String postProcessPattern(String pattern) {
        if (pattern == null || !this.usesAsciiSpace) {
            return pattern;
        }
        return pattern.replace((char) 8239, ' ');
    }

    private static boolean isBug266731719Locale(Locale locale) {
        String language;
        if (locale == null || (language = locale.getLanguage()) == null || !"en".equals(LanguageTag.canonicalizeLanguage(language))) {
            return false;
        }
        String region = locale.getCountry();
        if (region == null || region.isEmpty()) {
            return true;
        }
        return "US".equals(LanguageTag.canonicalizeRegion(region));
    }
}
