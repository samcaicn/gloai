package android.icu.util;

import android.icu.util.ULocale;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class CECalendar extends Calendar {
    private static final int[][] LIMITS = {new int[]{0, 0, 1, 1}, new int[]{1, 1, 5000000, 5000000}, new int[]{0, 0, 12, 12}, new int[]{1, 1, 52, 53}, new int[0], new int[]{1, 1, 5, 30}, new int[]{1, 1, 365, 366}, new int[0], new int[]{-1, -1, 1, 5}, new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[]{-5000000, -5000000, 5000000, 5000000}, new int[0], new int[]{-5000000, -5000000, 5000000, 5000000}, new int[0], new int[0], new int[0], new int[]{0, 0, 12, 12}};
    private static final long serialVersionUID = -999547623066414271L;

    protected abstract int getJDEpochOffset();

    /* JADX INFO: Access modifiers changed from: protected */
    public CECalendar() {
        this(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CECalendar(TimeZone zone) {
        this(zone, ULocale.getDefault(ULocale.Category.FORMAT));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CECalendar(Locale aLocale) {
        this(TimeZone.forLocaleOrDefault(aLocale), aLocale);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CECalendar(ULocale locale) {
        this(TimeZone.forULocaleOrDefault(locale), locale);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CECalendar(TimeZone zone, Locale aLocale) {
        super(zone, aLocale);
        setTimeInMillis(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CECalendar(TimeZone zone, ULocale locale) {
        super(zone, locale);
        setTimeInMillis(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CECalendar(int year, int month, int date) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        set(year, month, date);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CECalendar(Date date) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        setTime(date);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CECalendar(int year, int month, int date, int hour, int minute, int second) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        set(year, month, date, hour, minute, second);
    }

    @Override // android.icu.util.Calendar
    protected int handleComputeMonthStart(int eyear, int emonth, boolean useMonth) {
        return ceToJD(eyear, emonth, 0, getJDEpochOffset());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.Calendar
    public int handleGetLimit(int field, int limitType) {
        return LIMITS[field][limitType];
    }

    @Override // android.icu.util.Calendar
    protected int handleGetMonthLength(int extendedYear, int month) {
        if ((month + 1) % 13 != 0) {
            return 30;
        }
        return ((extendedYear % 4) / 3) + 5;
    }

    public static int ceToJD(long year, int month, int day, int jdEpochOffset) {
        long year2;
        int month2;
        if (month >= 0) {
            year2 = year + (month / 13);
            month2 = month % 13;
        } else {
            year2 = year + ((r6 / 13) - 1);
            month2 = ((month + 1) % 13) + 12;
        }
        return (int) (((((jdEpochOffset + (365 * year2)) + floorDivide(year2, 4L)) + (month2 * 30)) + day) - 1);
    }

    public static void jdToCE(int julianDay, int jdEpochOffset, int[] fields) {
        int[] r4 = new int[1];
        int c4 = floorDivide(julianDay - jdEpochOffset, 1461, r4);
        fields[0] = (c4 * 4) + ((r4[0] / 365) - (r4[0] / 1460));
        int doy = r4[0] != 1460 ? r4[0] % 365 : 365;
        fields[1] = doy / 30;
        fields[2] = (doy % 30) + 1;
    }

    @Override // android.icu.util.Calendar
    public String getTemporalMonthCode() {
        return get(2) == 12 ? "M13" : super.getTemporalMonthCode();
    }

    @Override // android.icu.util.Calendar
    public void setTemporalMonthCode(String temporalMonth) {
        if (temporalMonth.equals("M13")) {
            set(2, 12);
            set(22, 0);
        } else {
            super.setTemporalMonthCode(temporalMonth);
        }
    }
}
