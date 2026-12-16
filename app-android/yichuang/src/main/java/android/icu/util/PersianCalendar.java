package android.icu.util;

import android.icu.lang.UCharacter;
import android.icu.util.ULocale;
import java.util.Date;
import java.util.Locale;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class PersianCalendar extends Calendar {
    private static final int PERSIAN_EPOCH = 1948320;
    private static final long serialVersionUID = -6727306982975111643L;
    private static final int[][] MONTH_COUNT = {new int[]{31, 31, 0}, new int[]{31, 31, 31}, new int[]{31, 31, 62}, new int[]{31, 31, 93}, new int[]{31, 31, 124}, new int[]{31, 31, 155}, new int[]{30, 30, 186}, new int[]{30, 30, UCharacter.UnicodeBlock.MIAO_ID}, new int[]{30, 30, UCharacter.UnicodeBlock.PSALTER_PAHLAVI_ID}, new int[]{30, 30, UCharacter.UnicodeBlock.MASARAM_GONDI_ID}, new int[]{30, 30, UCharacter.UnicodeBlock.SYMBOLS_FOR_LEGACY_COMPUTING_ID}, new int[]{29, 30, 336}};
    private static final int[][] LIMITS = {new int[]{0, 0, 0, 0}, new int[]{-5000000, -5000000, 5000000, 5000000}, new int[]{0, 0, 11, 11}, new int[]{1, 1, 52, 53}, new int[0], new int[]{1, 1, 29, 31}, new int[]{1, 1, 365, 366}, new int[0], new int[]{-1, -1, 5, 5}, new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[]{-5000000, -5000000, 5000000, 5000000}, new int[0], new int[]{-5000000, -5000000, 5000000, 5000000}, new int[0], new int[0], new int[0], new int[]{0, 0, 11, 11}};

    @Deprecated
    public PersianCalendar() {
        this(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
    }

    @Deprecated
    public PersianCalendar(TimeZone zone) {
        this(zone, ULocale.getDefault(ULocale.Category.FORMAT));
    }

    @Deprecated
    public PersianCalendar(Locale aLocale) {
        this(TimeZone.forLocaleOrDefault(aLocale), aLocale);
    }

    @Deprecated
    public PersianCalendar(ULocale locale) {
        this(TimeZone.forULocaleOrDefault(locale), locale);
    }

    @Deprecated
    public PersianCalendar(TimeZone zone, Locale aLocale) {
        super(zone, aLocale);
        setTimeInMillis(System.currentTimeMillis());
    }

    @Deprecated
    public PersianCalendar(TimeZone zone, ULocale locale) {
        super(zone, locale);
        setTimeInMillis(System.currentTimeMillis());
    }

    @Deprecated
    public PersianCalendar(Date date) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        setTime(date);
    }

    @Deprecated
    public PersianCalendar(int year, int month, int date) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        set(1, year);
        set(2, month);
        set(5, date);
    }

    @Deprecated
    public PersianCalendar(int year, int month, int date, int hour, int minute, int second) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        set(1, year);
        set(2, month);
        set(5, date);
        set(11, hour);
        set(12, minute);
        set(13, second);
    }

    @Override // android.icu.util.Calendar
    @Deprecated
    protected int handleGetLimit(int field, int limitType) {
        return LIMITS[field][limitType];
    }

    private static final boolean isLeapYear(int year) {
        int[] remainder = new int[1];
        floorDivide((year * 25) + 11, 33, remainder);
        if (remainder[0] < 8) {
            return true;
        }
        return false;
    }

    @Override // android.icu.util.Calendar
    @Deprecated
    protected int handleGetMonthLength(int i, int i2) {
        if (i2 < 0 || i2 > 11) {
            int[] iArr = new int[1];
            i += floorDivide(i2, 12, iArr);
            i2 = iArr[0];
        }
        return MONTH_COUNT[i2][isLeapYear(i) ? 1 : 0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.Calendar
    @Deprecated
    public int handleGetYearLength(int extendedYear) {
        return isLeapYear(extendedYear) ? 366 : 365;
    }

    @Override // android.icu.util.Calendar
    @Deprecated
    protected int handleComputeMonthStart(int eyear, int month, boolean useMonth) {
        if (month < 0 || month > 11) {
            int[] rem = new int[1];
            eyear += floorDivide(month, 12, rem);
            month = rem[0];
        }
        int julianDay = ((eyear - 1) * 365) + 1948319 + floorDivide((eyear * 8) + 21, 33);
        if (month != 0) {
            return julianDay + MONTH_COUNT[month][2];
        }
        return julianDay;
    }

    @Override // android.icu.util.Calendar
    @Deprecated
    protected int handleGetExtendedYear() {
        if (newerField(19, 1) == 19) {
            int year = internalGet(19, 1);
            return year;
        }
        int year2 = internalGet(1, 1);
        return year2;
    }

    @Override // android.icu.util.Calendar
    @Deprecated
    protected void handleComputeFields(int julianDay) {
        int month;
        long daysSinceEpoch = julianDay - PERSIAN_EPOCH;
        int year = ((int) floorDivide((daysSinceEpoch * 33) + 3, 12053L)) + 1;
        long farvardin1 = ((year - 1) * 365) + floorDivide((year * 8) + 21, 33L);
        int dayOfYear = (int) (daysSinceEpoch - farvardin1);
        if (dayOfYear < 216) {
            month = dayOfYear / 31;
        } else {
            int month2 = dayOfYear - 6;
            month = month2 / 30;
        }
        int dayOfMonth = (dayOfYear - MONTH_COUNT[month][2]) + 1;
        internalSet(0, 0);
        internalSet(1, year);
        internalSet(19, year);
        internalSet(2, month);
        internalSet(23, month);
        internalSet(5, dayOfMonth);
        internalSet(6, dayOfYear + 1);
    }

    @Override // android.icu.util.Calendar
    @Deprecated
    public String getType() {
        return "persian";
    }
}
