package libcore.icu;

import android.icu.text.DateFormatSymbols;
import android.icu.util.Calendar;
import android.icu.util.GregorianCalendar;
import dalvik.system.VMRuntime;
import java.util.HashMap;
import java.util.Locale;
import libcore.util.Objects;
import sun.util.locale.provider.CalendarDataUtility;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class LocaleData {
    public static final long USE_REAL_ROOT_LOCALE = 159047832;
    public String[] amPm;
    public String[] eras;
    public Integer firstDayOfWeek;
    public String[] longMonthNames;
    public String[] longStandAloneMonthNames;
    public String[] longStandAloneWeekdayNames;
    public String[] longWeekdayNames;
    public Integer minimalDaysInFirstWeek;
    public String[] shortMonthNames;
    public String[] shortStandAloneMonthNames;
    public String[] shortStandAloneWeekdayNames;
    public String[] shortWeekdayNames;
    public String[] tinyMonthNames;
    public String[] tinyStandAloneMonthNames;
    public String[] tinyStandAloneWeekdayNames;
    public String[] tinyWeekdayNames;
    private static final Locale LOCALE_EN_US_POSIX = new Locale("en", "US", "POSIX");
    private static final HashMap<String, LocaleData> localeDataCache = new HashMap<>();
    public String today = "Today";
    public String tomorrow = "Tomorrow";
    public char zeroDigit = '0';
    public String timeFormat_hm = "h:mm a";
    public String timeFormat_Hm = "HH:mm";

    static {
        get(Locale.ROOT);
        get(Locale.US);
        get(Locale.getDefault());
    }

    private LocaleData() {
    }

    public static Locale mapInvalidAndNullLocales(Locale locale) {
        if (locale == null) {
            return Locale.getDefault();
        }
        if ("und".equals(locale.toLanguageTag())) {
            return Locale.ROOT;
        }
        return locale;
    }

    public static Locale getCompatibleLocaleForBug159514442(Locale locale) {
        if (Locale.ROOT.equals(locale)) {
            int targetSdkVersion = VMRuntime.getRuntime().getTargetSdkVersion();
            if (targetSdkVersion <= 29) {
                return LOCALE_EN_US_POSIX;
            }
            return locale;
        }
        return locale;
    }

    public static LocaleData get(Locale locale) {
        if (locale == null) {
            throw new NullPointerException("locale == null");
        }
        Locale locale2 = getCompatibleLocaleForBug159514442(locale);
        String languageTag = locale2.toLanguageTag();
        synchronized (localeDataCache) {
            LocaleData localeData = localeDataCache.get(languageTag);
            if (localeData != null) {
                return localeData;
            }
            LocaleData newLocaleData = initLocaleData(locale2);
            synchronized (localeDataCache) {
                LocaleData localeData2 = localeDataCache.get(languageTag);
                if (localeData2 != null) {
                    return localeData2;
                }
                localeDataCache.put(languageTag, newLocaleData);
                return newLocaleData;
            }
        }
    }

    public String toString() {
        return Objects.toString(this);
    }

    public static LocaleData initLocaleData(Locale locale) {
        LocaleData localeData = new LocaleData();
        localeData.initializeDateFormatData(locale);
        localeData.initializeCalendarData(locale);
        return localeData;
    }

    private void initializeDateFormatData(Locale locale) {
        DateFormatSymbols dfs = new DateFormatSymbols((Class<? extends Calendar>) GregorianCalendar.class, locale);
        this.longMonthNames = dfs.getMonths(0, 1);
        this.shortMonthNames = dfs.getMonths(0, 0);
        this.tinyMonthNames = dfs.getMonths(0, 2);
        this.longWeekdayNames = dfs.getWeekdays(0, 1);
        this.shortWeekdayNames = dfs.getWeekdays(0, 0);
        this.tinyWeekdayNames = dfs.getWeekdays(0, 2);
        this.longStandAloneMonthNames = dfs.getMonths(1, 1);
        this.shortStandAloneMonthNames = dfs.getMonths(1, 0);
        this.tinyStandAloneMonthNames = dfs.getMonths(1, 2);
        this.longStandAloneWeekdayNames = dfs.getWeekdays(1, 1);
        this.shortStandAloneWeekdayNames = dfs.getWeekdays(1, 0);
        this.tinyStandAloneWeekdayNames = dfs.getWeekdays(1, 2);
        this.amPm = dfs.getAmPmStrings();
        this.eras = dfs.getEras();
    }

    private void initializeCalendarData(Locale locale) {
        Calendar calendar = Calendar.getInstance(locale);
        this.firstDayOfWeek = Integer.valueOf(CalendarDataUtility.retrieveFirstDayOfWeek(locale, calendar.getFirstDayOfWeek()));
        this.minimalDaysInFirstWeek = Integer.valueOf(calendar.getMinimalDaysInFirstWeek());
    }
}
