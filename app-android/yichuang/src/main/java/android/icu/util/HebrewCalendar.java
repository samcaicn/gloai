package android.icu.util;

import android.icu.impl.CalendarCache;
import android.icu.impl.coll.CollationFastLatin;
import android.icu.lang.UCharacter;
import android.icu.util.ULocale;
import java.util.Date;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class HebrewCalendar extends Calendar {
    public static final int ADAR = 6;
    public static final int ADAR_1 = 5;
    public static final int AV = 11;
    private static final long BAHARAD = 12084;
    private static final long DAY_PARTS = 25920;
    public static final int ELUL = 12;
    public static final int HESHVAN = 1;
    private static final long HOUR_PARTS = 1080;
    public static final int IYAR = 8;
    public static final int KISLEV = 2;
    private static final int MONTHS_IN_CYCLE = 235;
    private static final int MONTH_DAYS = 29;
    private static final long MONTH_FRACT = 13753;
    private static final long MONTH_PARTS = 765433;
    public static final int NISAN = 7;
    public static final int SHEVAT = 4;
    public static final int SIVAN = 9;
    public static final int TAMUZ = 10;
    public static final int TEVET = 3;
    public static final int TISHRI = 0;
    private static final int YEARS_IN_CYCLE = 19;
    private static final long serialVersionUID = -1952524560588825816L;
    private static final int[][] LIMITS = {new int[]{0, 0, 0, 0}, new int[]{-5000000, -5000000, 5000000, 5000000}, new int[]{0, 0, 12, 12}, new int[]{1, 1, 51, 56}, new int[0], new int[]{1, 1, 29, 30}, new int[]{1, 1, 353, 385}, new int[0], new int[]{-1, -1, 5, 5}, new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[]{-5000000, -5000000, 5000000, 5000000}, new int[0], new int[]{-5000000, -5000000, 5000000, 5000000}, new int[0], new int[0], new int[0], new int[]{0, 0, 11, 12}};
    private static final int[][] MONTH_LENGTH = {new int[]{30, 30, 30}, new int[]{29, 29, 30}, new int[]{29, 30, 30}, new int[]{29, 29, 29}, new int[]{30, 30, 30}, new int[]{30, 30, 30}, new int[]{29, 29, 29}, new int[]{30, 30, 30}, new int[]{29, 29, 29}, new int[]{30, 30, 30}, new int[]{29, 29, 29}, new int[]{30, 30, 30}, new int[]{29, 29, 29}};
    private static final int[][] MONTH_START = {new int[]{0, 0, 0}, new int[]{30, 30, 30}, new int[]{59, 59, 60}, new int[]{88, 89, 90}, new int[]{117, 118, 119}, new int[]{147, 148, 149}, new int[]{147, 148, 149}, new int[]{176, 177, 178}, new int[]{UCharacter.UnicodeBlock.EMOTICONS_ID, UCharacter.UnicodeBlock.TRANSPORT_AND_MAP_SYMBOLS_ID, UCharacter.UnicodeBlock.ALCHEMICAL_SYMBOLS_ID}, new int[]{235, 236, 237}, new int[]{UCharacter.UnicodeBlock.CYRILLIC_EXTENDED_C_ID, UCharacter.UnicodeBlock.GLAGOLITIC_SUPPLEMENT_ID, UCharacter.UnicodeBlock.IDEOGRAPHIC_SYMBOLS_AND_PUNCTUATION_ID}, new int[]{UCharacter.UnicodeBlock.NANDINAGARI_ID, UCharacter.UnicodeBlock.NYIAKENG_PUACHUE_HMONG_ID, UCharacter.UnicodeBlock.OTTOMAN_SIYAQ_NUMBERS_ID}, new int[]{UCharacter.UnicodeBlock.DEVANAGARI_EXTENDED_A_ID, UCharacter.UnicodeBlock.KAKTOVIK_NUMERALS_ID, UCharacter.UnicodeBlock.KAWI_ID}, new int[]{353, 354, 355}};
    private static final int[][] LEAP_MONTH_START = {new int[]{0, 0, 0}, new int[]{30, 30, 30}, new int[]{59, 59, 60}, new int[]{88, 89, 90}, new int[]{117, 118, 119}, new int[]{147, 148, 149}, new int[]{177, 178, 179}, new int[]{UCharacter.UnicodeBlock.EMOTICONS_ID, UCharacter.UnicodeBlock.TRANSPORT_AND_MAP_SYMBOLS_ID, UCharacter.UnicodeBlock.ALCHEMICAL_SYMBOLS_ID}, new int[]{236, 237, 238}, new int[]{UCharacter.UnicodeBlock.CYRILLIC_EXTENDED_C_ID, UCharacter.UnicodeBlock.GLAGOLITIC_SUPPLEMENT_ID, UCharacter.UnicodeBlock.IDEOGRAPHIC_SYMBOLS_AND_PUNCTUATION_ID}, new int[]{UCharacter.UnicodeBlock.NYIAKENG_PUACHUE_HMONG_ID, UCharacter.UnicodeBlock.OTTOMAN_SIYAQ_NUMBERS_ID, UCharacter.UnicodeBlock.SMALL_KANA_EXTENSION_ID}, new int[]{UCharacter.UnicodeBlock.DEVANAGARI_EXTENDED_A_ID, UCharacter.UnicodeBlock.KAKTOVIK_NUMERALS_ID, UCharacter.UnicodeBlock.KAWI_ID}, new int[]{354, 355, 356}, new int[]{CollationFastLatin.LATIN_MAX, CollationFastLatin.LATIN_LIMIT, 385}};
    private static CalendarCache cache = new CalendarCache();
    private static String[] gTemporalMonthCodesForHebrew = {"M01", "M02", "M03", "M04", "M05", "M05L", "M06", "M07", "M08", "M09", "M10", "M11", "M12"};

    public HebrewCalendar() {
        this(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
    }

    public HebrewCalendar(TimeZone zone) {
        this(zone, ULocale.getDefault(ULocale.Category.FORMAT));
    }

    public HebrewCalendar(Locale aLocale) {
        this(TimeZone.forLocaleOrDefault(aLocale), aLocale);
    }

    public HebrewCalendar(ULocale locale) {
        this(TimeZone.forULocaleOrDefault(locale), locale);
    }

    public HebrewCalendar(TimeZone zone, Locale aLocale) {
        super(zone, aLocale);
        setTimeInMillis(System.currentTimeMillis());
    }

    public HebrewCalendar(TimeZone zone, ULocale locale) {
        super(zone, locale);
        setTimeInMillis(System.currentTimeMillis());
    }

    public HebrewCalendar(int year, int month, int date) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        set(1, year);
        set(2, month);
        set(5, date);
    }

    public HebrewCalendar(Date date) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        setTime(date);
    }

    public HebrewCalendar(int year, int month, int date, int hour, int minute, int second) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        set(1, year);
        set(2, month);
        set(5, date);
        set(11, hour);
        set(12, minute);
        set(13, second);
    }

    @Override // android.icu.util.Calendar
    public void add(int field, int amount) {
        int month;
        switch (field) {
            case 2:
            case 23:
                int month2 = get(2);
                int year = get(1);
                boolean acrossAdar1 = false;
                if (amount > 0) {
                    if (month2 < 5) {
                        acrossAdar1 = true;
                    }
                    month = month2 + amount;
                    while (true) {
                        if (acrossAdar1 && month >= 5 && !isLeapYear(year)) {
                            month++;
                        }
                        if (month > 12) {
                            month -= 13;
                            year++;
                            acrossAdar1 = true;
                        }
                    }
                } else {
                    if (month2 > 5) {
                        acrossAdar1 = true;
                    }
                    month = month2 + amount;
                    while (true) {
                        if (acrossAdar1 && month <= 5 && !isLeapYear(year)) {
                            month--;
                        }
                        if (month < 0) {
                            month += 13;
                            year--;
                            acrossAdar1 = true;
                        }
                    }
                }
                set(2, month);
                set(1, year);
                pinField(5);
                return;
            default:
                super.add(field, amount);
                return;
        }
    }

    @Override // android.icu.util.Calendar
    public void roll(int field, int amount) {
        switch (field) {
            case 2:
            case 23:
                int month = get(2);
                int year = get(1);
                boolean leapYear = isLeapYear(year);
                int yearLength = monthsInYear(year);
                int newMonth = (amount % yearLength) + month;
                if (!leapYear) {
                    if (amount > 0 && month < 5 && newMonth >= 5) {
                        newMonth++;
                    } else if (amount < 0 && month > 5 && newMonth <= 5) {
                        newMonth--;
                    }
                }
                set(2, (newMonth + 13) % 13);
                pinField(5);
                return;
            default:
                super.roll(field, amount);
                return;
        }
    }

    private static long startOfYear(int year) {
        long day = cache.get(year);
        if (day == CalendarCache.EMPTY) {
            int months = (int) floorDivide((year * 235) - 234, 19L);
            long frac = (months * MONTH_FRACT) + BAHARAD;
            long day2 = (months * 29) + (frac / DAY_PARTS);
            long frac2 = frac % DAY_PARTS;
            int wd = (int) (day2 % 7);
            if (wd == 2 || wd == 4 || wd == 6) {
                day2++;
                wd = (int) (day2 % 7);
            }
            if (wd == 1 && frac2 > 16404 && !isLeapYear(year)) {
                day = day2 + 2;
            } else if (wd == 0 && frac2 > 23269 && isLeapYear(year - 1)) {
                day = day2 + 1;
            } else {
                day = day2;
            }
            cache.put(year, day);
        }
        return day;
    }

    private final int yearType(int year) {
        int yearLength = handleGetYearLength(year);
        if (yearLength > 380) {
            yearLength -= 30;
        }
        switch (yearLength) {
            case 353:
                return 0;
            case 354:
                return 1;
            case 355:
                return 2;
            default:
                throw new IllegalArgumentException("Illegal year length " + yearLength + " in year " + year);
        }
    }

    @Deprecated
    public static boolean isLeapYear(int year) {
        int x = ((year * 12) + 17) % 19;
        return x >= (x < 0 ? -7 : 12);
    }

    private static int monthsInYear(int year) {
        return isLeapYear(year) ? 13 : 12;
    }

    @Override // android.icu.util.Calendar
    protected int handleGetLimit(int field, int limitType) {
        return LIMITS[field][limitType];
    }

    @Override // android.icu.util.Calendar
    protected int handleGetMonthLength(int extendedYear, int month) {
        if (month <= -235 || 235 <= month) {
            extendedYear += (month / 235) * 19;
            month %= 235;
        }
        while (month < 0) {
            extendedYear--;
            month += monthsInYear(extendedYear);
        }
        while (month > 12) {
            month -= monthsInYear(extendedYear);
            extendedYear++;
        }
        switch (month) {
            case 1:
            case 2:
                return MONTH_LENGTH[month][yearType(extendedYear)];
            default:
                return MONTH_LENGTH[month][0];
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.Calendar
    public int handleGetYearLength(int eyear) {
        return (int) (startOfYear(eyear + 1) - startOfYear(eyear));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.Calendar
    @Deprecated
    public void validateField(int field) {
        if ((field == 2 || field == 23) && !isLeapYear(handleGetExtendedYear()) && internalGetMonth() == 5) {
            throw new IllegalArgumentException("MONTH cannot be ADAR_1(5) except leap years");
        }
        super.validateField(field);
    }

    @Override // android.icu.util.Calendar
    protected void handleComputeFields(int julianDay) {
        long d = julianDay - 347997;
        long m = floorDivide(DAY_PARTS * d, MONTH_PARTS);
        int year = (int) (floorDivide((19 * m) + 234, 235L) + 1);
        long ys = startOfYear(year);
        int dayOfYear = (int) (d - ys);
        while (dayOfYear < 1) {
            year--;
            long ys2 = startOfYear(year);
            dayOfYear = (int) (d - ys2);
        }
        int yearType = yearType(year);
        boolean isLeap = isLeapYear(year);
        int[][] monthStart = isLeap ? LEAP_MONTH_START : MONTH_START;
        int month = 0;
        while (dayOfYear > monthStart[month][yearType]) {
            month++;
        }
        int month2 = month - 1;
        int dayOfMonth = dayOfYear - monthStart[month2][yearType];
        internalSet(0, 0);
        internalSet(1, year);
        internalSet(19, year);
        int ordinal_month = month2;
        if (!isLeap && ordinal_month > 5) {
            ordinal_month--;
        }
        internalSet(23, ordinal_month);
        internalSet(2, month2);
        internalSet(5, dayOfMonth);
        internalSet(6, dayOfYear);
    }

    @Override // android.icu.util.Calendar
    protected int handleGetExtendedYear() {
        if (newerField(19, 1) == 19) {
            int year = internalGet(19, 1);
            return year;
        }
        int year2 = internalGet(1, 1);
        return year2;
    }

    @Override // android.icu.util.Calendar
    protected int handleComputeMonthStart(int eyear, int month, boolean useMonth) {
        if (month <= -235 || 235 <= month) {
            eyear += (month / 235) * 19;
            month %= 235;
        }
        while (month < 0) {
            eyear--;
            month += monthsInYear(eyear);
        }
        while (month > 12) {
            month -= monthsInYear(eyear);
            eyear++;
        }
        long day = startOfYear(eyear);
        if (month != 0) {
            if (isLeapYear(eyear)) {
                day += LEAP_MONTH_START[month][yearType(eyear)];
            } else {
                day += MONTH_START[month][yearType(eyear)];
            }
        }
        return (int) (347997 + day);
    }

    @Override // android.icu.util.Calendar
    public String getType() {
        return "hebrew";
    }

    @Override // android.icu.util.Calendar
    public boolean inTemporalLeapYear() {
        return isLeapYear(get(19));
    }

    @Override // android.icu.util.Calendar
    public String getTemporalMonthCode() {
        return gTemporalMonthCodesForHebrew[get(2)];
    }

    @Override // android.icu.util.Calendar
    public void setTemporalMonthCode(String temporalMonth) {
        if (temporalMonth.length() == 3 || temporalMonth.length() == 4) {
            for (int m = 0; m < gTemporalMonthCodesForHebrew.length; m++) {
                if (temporalMonth.equals(gTemporalMonthCodesForHebrew[m])) {
                    set(2, m);
                    return;
                }
            }
        }
        throw new IllegalArgumentException("Incorrect temporal Month code: " + temporalMonth);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.Calendar
    @Deprecated
    public int internalGetMonth() {
        if (resolveFields(MONTH_PRECEDENCE) == 23) {
            int ordinalMonth = internalGet(23);
            int year = handleGetExtendedYear();
            return ((isLeapYear(year) || ordinalMonth <= 5) ? 0 : 1) + ordinalMonth;
        }
        return super.internalGetMonth();
    }
}
