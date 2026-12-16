package android.icu.util;

import android.icu.util.ULocale;
import java.util.Date;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class IndianCalendar extends Calendar {
    public static final int AGRAHAYANA = 8;
    public static final int ASADHA = 3;
    public static final int ASVINA = 6;
    public static final int BHADRA = 5;
    public static final int CHAITRA = 0;
    public static final int IE = 0;
    private static final int INDIAN_ERA_START = 78;
    private static final int INDIAN_YEAR_START = 80;
    public static final int JYAISTHA = 2;
    public static final int KARTIKA = 7;
    private static final int[][] LIMITS = {new int[]{0, 0, 0, 0}, new int[]{-5000000, -5000000, 5000000, 5000000}, new int[]{0, 0, 11, 11}, new int[]{1, 1, 52, 53}, new int[0], new int[]{1, 1, 30, 31}, new int[]{1, 1, 365, 366}, new int[0], new int[]{-1, -1, 5, 5}, new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[]{-5000000, -5000000, 5000000, 5000000}, new int[0], new int[]{-5000000, -5000000, 5000000, 5000000}, new int[0], new int[0], new int[0], new int[]{0, 0, 11, 11}};
    public static final int MAGHA = 10;
    public static final int PAUSA = 9;
    public static final int PHALGUNA = 11;
    public static final int SRAVANA = 4;
    public static final int VAISAKHA = 1;
    private static final long serialVersionUID = 3617859668165014834L;

    public IndianCalendar() {
        this(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
    }

    public IndianCalendar(TimeZone zone) {
        this(zone, ULocale.getDefault(ULocale.Category.FORMAT));
    }

    public IndianCalendar(Locale aLocale) {
        this(TimeZone.forLocaleOrDefault(aLocale), aLocale);
    }

    public IndianCalendar(ULocale locale) {
        this(TimeZone.forULocaleOrDefault(locale), locale);
    }

    public IndianCalendar(TimeZone zone, Locale aLocale) {
        super(zone, aLocale);
        setTimeInMillis(System.currentTimeMillis());
    }

    public IndianCalendar(TimeZone zone, ULocale locale) {
        super(zone, locale);
        setTimeInMillis(System.currentTimeMillis());
    }

    public IndianCalendar(Date date) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        setTime(date);
    }

    public IndianCalendar(int year, int month, int date) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        set(1, year);
        set(2, month);
        set(5, date);
    }

    public IndianCalendar(int year, int month, int date, int hour, int minute, int second) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        set(1, year);
        set(2, month);
        set(5, date);
        set(11, hour);
        set(12, minute);
        set(13, second);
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.Calendar
    public int handleGetYearLength(int extendedYear) {
        return super.handleGetYearLength(extendedYear);
    }

    @Override // android.icu.util.Calendar
    protected int handleGetMonthLength(int extendedYear, int month) {
        if (month < 0 || month > 11) {
            int[] remainder = new int[1];
            extendedYear += floorDivide(month, 12, remainder);
            month = remainder[0];
        }
        if (isGregorianLeapYear(extendedYear + 78) && month == 0) {
            return 31;
        }
        return (month < 1 || month > 5) ? 30 : 31;
    }

    @Override // android.icu.util.Calendar
    protected void handleComputeFields(int julianDay) {
        int leapMonth;
        int yday;
        int mday;
        int IndianMonth;
        computeGregorianFields(julianDay);
        int gregorianYear = getGregorianYear();
        int IndianYear = gregorianYear - 78;
        double jdAtStartOfGregYear = gregorianToJD(gregorianYear, 0, 1);
        int yday2 = (int) (julianDay - jdAtStartOfGregYear);
        if (yday2 < 80) {
            IndianYear--;
            leapMonth = isGregorianLeapYear(gregorianYear + (-1)) ? 31 : 30;
            yday = yday2 + leapMonth + 155 + 90 + 10;
        } else {
            leapMonth = isGregorianLeapYear(gregorianYear) ? 31 : 30;
            yday = yday2 - 80;
        }
        if (yday < leapMonth) {
            mday = 0;
            IndianMonth = yday + 1;
        } else {
            int IndianMonth2 = yday - leapMonth;
            if (IndianMonth2 < 155) {
                int i = (IndianMonth2 % 31) + 1;
                mday = (IndianMonth2 / 31) + 1;
                IndianMonth = i;
            } else {
                int mday2 = IndianMonth2 - 155;
                int i2 = (mday2 % 30) + 1;
                mday = (mday2 / 30) + 6;
                IndianMonth = i2;
            }
        }
        internalSet(0, 0);
        internalSet(19, IndianYear);
        internalSet(1, IndianYear);
        internalSet(2, mday);
        internalSet(23, mday);
        internalSet(5, IndianMonth);
        internalSet(6, yday + 1);
    }

    @Override // android.icu.util.Calendar
    protected int handleGetLimit(int field, int limitType) {
        return LIMITS[field][limitType];
    }

    @Override // android.icu.util.Calendar
    protected int handleComputeMonthStart(int year, int month, boolean useMonth) {
        if (month < 0 || month > 11) {
            year += month / 12;
            month %= 12;
        }
        int imonth = month + 1;
        double jd = IndianToJD(year, imonth, 1);
        return (int) jd;
    }

    private double IndianToJD(int year, int month, int date) {
        int leapMonth;
        double start;
        int gyear = year + 78;
        if (isGregorianLeapYear(gyear)) {
            leapMonth = 31;
            start = gregorianToJD(gyear, 2, 21);
        } else {
            leapMonth = 30;
            start = gregorianToJD(gyear, 2, 22);
        }
        if (month == 1) {
            return (date - 1) + start;
        }
        int m = month - 2;
        double jd = leapMonth + start + (Math.min(m, 5) * 31);
        if (month >= 8) {
            int m2 = month - 7;
            jd += m2 * 30;
        }
        return jd + (date - 1);
    }

    private double gregorianToJD(int year, int month, int date) {
        return (computeGregorianMonthStart(year, month) + date) - 0.5d;
    }

    @Override // android.icu.util.Calendar
    public String getType() {
        return "indian";
    }
}
