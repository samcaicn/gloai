package android.icu.util;

import android.icu.impl.CalendarAstronomer;
import android.icu.impl.CalendarCache;
import android.icu.text.DateFormat;
import android.icu.util.ULocale;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Date;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ChineseCalendar extends Calendar {
    private static final int CHINESE_EPOCH_YEAR = -2636;
    private static final int SYNODIC_GAP = 25;
    private static final long serialVersionUID = 7312110751940929420L;
    private int epochYear;
    private transient boolean hasLeapMonthBetweenWinterSolstices;
    private transient CalendarCache newYearCache;
    private transient CalendarCache winterSolsticeCache;
    private TimeZone zoneAstro;
    private static final int[][] LIMITS = {new int[]{1, 1, 83333, 83333}, new int[]{1, 1, 60, 60}, new int[]{0, 0, 11, 11}, new int[]{1, 1, 50, 55}, new int[0], new int[]{1, 1, 29, 30}, new int[]{1, 1, 353, 385}, new int[0], new int[]{-1, -1, 5, 5}, new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[]{-5000000, -5000000, 5000000, 5000000}, new int[0], new int[]{-5000000, -5000000, 5000000, 5000000}, new int[0], new int[0], new int[]{0, 0, 1, 1}, new int[]{0, 0, 11, 12}};
    static final int[][][] CHINESE_DATE_PRECEDENCE = {new int[][]{new int[]{5}, new int[]{3, 7}, new int[]{4, 7}, new int[]{8, 7}, new int[]{3, 18}, new int[]{4, 18}, new int[]{8, 18}, new int[]{6}, new int[]{37, 22}}, new int[][]{new int[]{3}, new int[]{4}, new int[]{8}, new int[]{40, 7}, new int[]{40, 18}}};
    private static final TimeZone CHINA_ZONE = new SimpleTimeZone(28800000, "CHINA_ZONE").freeze();
    private static String[] gTemporalLeapMonthCodes = {"M01L", "M02L", "M03L", "M04L", "M05L", "M06L", "M07L", "M08L", "M09L", "M10L", "M11L", "M12L"};

    public ChineseCalendar() {
        this(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT), CHINESE_EPOCH_YEAR, CHINA_ZONE);
    }

    public ChineseCalendar(Date date) {
        this(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT), CHINESE_EPOCH_YEAR, CHINA_ZONE);
        setTime(date);
    }

    public ChineseCalendar(int year, int month, int isLeapMonth, int date) {
        this(year, month, isLeapMonth, date, 0, 0, 0);
    }

    public ChineseCalendar(int year, int month, int isLeapMonth, int date, int hour, int minute, int second) {
        this(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT), CHINESE_EPOCH_YEAR, CHINA_ZONE);
        set(14, 0);
        set(1, year);
        set(2, month);
        set(22, isLeapMonth);
        set(5, date);
        set(11, hour);
        set(12, minute);
        set(13, second);
    }

    public ChineseCalendar(int era, int year, int month, int isLeapMonth, int date) {
        this(era, year, month, isLeapMonth, date, 0, 0, 0);
    }

    public ChineseCalendar(int era, int year, int month, int isLeapMonth, int date, int hour, int minute, int second) {
        this(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT), CHINESE_EPOCH_YEAR, CHINA_ZONE);
        set(14, 0);
        set(0, era);
        set(1, year);
        set(2, month);
        set(22, isLeapMonth);
        set(5, date);
        set(11, hour);
        set(12, minute);
        set(13, second);
    }

    public ChineseCalendar(Locale aLocale) {
        this(TimeZone.forLocaleOrDefault(aLocale), ULocale.forLocale(aLocale), CHINESE_EPOCH_YEAR, CHINA_ZONE);
    }

    public ChineseCalendar(TimeZone zone) {
        this(zone, ULocale.getDefault(ULocale.Category.FORMAT), CHINESE_EPOCH_YEAR, CHINA_ZONE);
    }

    public ChineseCalendar(TimeZone zone, Locale aLocale) {
        this(zone, ULocale.forLocale(aLocale), CHINESE_EPOCH_YEAR, CHINA_ZONE);
    }

    public ChineseCalendar(ULocale locale) {
        this(TimeZone.forULocaleOrDefault(locale), locale, CHINESE_EPOCH_YEAR, CHINA_ZONE);
    }

    public ChineseCalendar(TimeZone zone, ULocale locale) {
        this(zone, locale, CHINESE_EPOCH_YEAR, CHINA_ZONE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public ChineseCalendar(TimeZone zone, ULocale locale, int epochYear, TimeZone zoneAstroCalc) {
        super(zone, locale);
        this.winterSolsticeCache = new CalendarCache();
        this.newYearCache = new CalendarCache();
        this.epochYear = epochYear;
        this.zoneAstro = zoneAstroCalc;
        setTimeInMillis(System.currentTimeMillis());
    }

    @Override // android.icu.util.Calendar
    protected int handleGetLimit(int field, int limitType) {
        return LIMITS[field][limitType];
    }

    @Override // android.icu.util.Calendar
    protected int handleGetExtendedYear() {
        if (newestStamp(0, 1, 0) <= getStamp(19)) {
            int year = internalGet(19, 1);
            return year;
        }
        int year2 = internalGet(0, 1);
        int cycle = year2 - 1;
        int year3 = ((cycle * 60) + internalGet(1, 1)) - (this.epochYear + 2636);
        return year3;
    }

    @Override // android.icu.util.Calendar
    protected int handleGetMonthLength(int extendedYear, int month) {
        int thisStart = (handleComputeMonthStart(extendedYear, month, true) - 2440588) + 1;
        int nextStart = newMoonNear(thisStart + 25, true);
        return nextStart - thisStart;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.Calendar
    public DateFormat handleGetDateFormat(String pattern, String override, ULocale locale) {
        return super.handleGetDateFormat(pattern, override, locale);
    }

    @Override // android.icu.util.Calendar
    protected int[][][] getFieldResolutionTable() {
        return CHINESE_DATE_PRECEDENCE;
    }

    private void offsetMonth(int newMoon, int dom, int delta) {
        int jd = ((2440588 + newMoonNear(newMoon + ((int) ((delta - 0.5d) * 29.530588853d)), true)) - 1) + dom;
        if (dom > 29) {
            set(20, jd - 1);
            complete();
            if (getActualMaximum(5) >= dom) {
                set(20, jd);
                return;
            }
            return;
        }
        set(20, jd);
    }

    @Override // android.icu.util.Calendar
    public void add(int field, int amount) {
        switch (field) {
            case 2:
            case 23:
                if (amount != 0) {
                    int dom = get(5);
                    int day = get(20) - 2440588;
                    int moon = (day - dom) + 1;
                    offsetMonth(moon, dom, amount);
                    return;
                }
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
                if (amount != 0) {
                    int dom = get(5);
                    int day = get(20) - 2440588;
                    int moon = (day - dom) + 1;
                    int m = get(2);
                    if (this.hasLeapMonthBetweenWinterSolstices) {
                        if (get(22) == 1) {
                            m++;
                        } else {
                            int moon1 = moon - ((int) ((m - 0.5d) * 29.530588853d));
                            if (isLeapMonthBetween(newMoonNear(moon1, true), moon)) {
                                m++;
                            }
                        }
                    }
                    int n = this.hasLeapMonthBetweenWinterSolstices ? 13 : 12;
                    int newM = (m + amount) % n;
                    if (newM < 0) {
                        newM += n;
                    }
                    if (newM != m) {
                        offsetMonth(moon, dom, newM - m);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.roll(field, amount);
                return;
        }
    }

    private final long daysToMillis(int days) {
        long millis = days * CalendarAstronomer.DAY_MS;
        return millis - this.zoneAstro.getOffset(millis);
    }

    private final int millisToDays(long millis) {
        return (int) floorDivide(this.zoneAstro.getOffset(millis) + millis, CalendarAstronomer.DAY_MS);
    }

    private int winterSolstice(int gyear) {
        long cacheValue = this.winterSolsticeCache.get(gyear);
        if (cacheValue == CalendarCache.EMPTY) {
            long ms = daysToMillis((computeGregorianMonthStart(gyear, 11) + 1) - 2440588);
            long solarLong = new CalendarAstronomer(ms).getSunTime(CalendarAstronomer.WINTER_SOLSTICE, true);
            cacheValue = millisToDays(solarLong);
            this.winterSolsticeCache.put(gyear, cacheValue);
        }
        return (int) cacheValue;
    }

    private int newMoonNear(int days, boolean after) {
        long newMoon = new CalendarAstronomer(daysToMillis(days)).getMoonTime(CalendarAstronomer.NEW_MOON, after);
        return millisToDays(newMoon);
    }

    private int synodicMonthsBetween(int day1, int day2) {
        return (int) Math.round((day2 - day1) / 29.530588853d);
    }

    private int majorSolarTerm(int days) {
        int term = (((int) Math.floor((new CalendarAstronomer(daysToMillis(days)).getSunLongitude() * 6.0d) / 3.141592653589793d)) + 2) % 12;
        if (term < 1) {
            return term + 12;
        }
        return term;
    }

    private boolean hasNoMajorSolarTerm(int newMoon) {
        int mst = majorSolarTerm(newMoon);
        int nmn = newMoonNear(newMoon + 25, true);
        int mstt = majorSolarTerm(nmn);
        return mst == mstt;
    }

    private boolean isLeapMonthBetween(int newMoon1, int newMoon2) {
        if (synodicMonthsBetween(newMoon1, newMoon2) >= 50) {
            throw new IllegalArgumentException("isLeapMonthBetween(" + newMoon1 + ", " + newMoon2 + "): Invalid parameters");
        }
        if (newMoon2 >= newMoon1) {
            return isLeapMonthBetween(newMoon1, newMoonNear(newMoon2 + (-25), false)) || hasNoMajorSolarTerm(newMoon2);
        }
        return false;
    }

    @Override // android.icu.util.Calendar
    protected void handleComputeFields(int julianDay) {
        computeChineseFields(julianDay - 2440588, getGregorianYear(), getGregorianMonth(), true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
    
        if (r24 < 6) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void computeChineseFields(int r22, int r23, int r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.util.ChineseCalendar.computeChineseFields(int, int, int, boolean):void");
    }

    private int newYear(int gyear) {
        long cacheValue = this.newYearCache.get(gyear);
        if (cacheValue == CalendarCache.EMPTY) {
            int solsticeBefore = winterSolstice(gyear - 1);
            int solsticeAfter = winterSolstice(gyear);
            int newMoon1 = newMoonNear(solsticeBefore + 1, true);
            int newMoon2 = newMoonNear(newMoon1 + 25, true);
            int newMoon11 = newMoonNear(solsticeAfter + 1, false);
            if (synodicMonthsBetween(newMoon1, newMoon11) == 12 && (hasNoMajorSolarTerm(newMoon1) || hasNoMajorSolarTerm(newMoon2))) {
                cacheValue = newMoonNear(newMoon2 + 25, true);
            } else {
                cacheValue = newMoon2;
            }
            this.newYearCache.put(gyear, cacheValue);
        }
        int solsticeBefore2 = (int) cacheValue;
        return solsticeBefore2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0064, code lost:
    
        if (r18 == internalGet(22)) goto L20;
     */
    @Override // android.icu.util.Calendar
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected int handleComputeMonthStart(int r18, int r19, boolean r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = 0
            r3 = 1
            if (r1 < 0) goto L10
            r4 = 11
            if (r1 <= r4) goto Ld
            goto L10
        Ld:
            r5 = r18
            goto L1c
        L10:
            int[] r4 = new int[r3]
            r5 = 12
            int r5 = floorDivide(r1, r5, r4)
            int r5 = r18 + r5
            r1 = r4[r2]
        L1c:
            int r4 = r0.epochYear
            int r4 = r4 + r5
            int r4 = r4 - r3
            int r6 = r0.newYear(r4)
            int r7 = r1 * 29
            int r7 = r7 + r6
            int r7 = r0.newMoonNear(r7, r3)
            r8 = 2440588(0x253d8c, float:3.419992E-39)
            int r9 = r7 + r8
            r10 = 2
            int r11 = r0.internalGet(r10)
            r12 = 23
            int r13 = r0.internalGet(r12)
            r14 = 22
            int r15 = r0.internalGet(r14)
            if (r20 == 0) goto L46
            r16 = r15
            goto L48
        L46:
            r16 = r2
        L48:
            r18 = r16
            r0.computeGregorianFields(r9)
            int r12 = r17.getGregorianYear()
            int r8 = r17.getGregorianMonth()
            r0.computeChineseFields(r7, r12, r8, r2)
            int r2 = r0.internalGet(r10)
            if (r1 != r2) goto L67
            int r2 = r0.internalGet(r14)
            r8 = r18
            if (r8 == r2) goto L74
            goto L69
        L67:
            r8 = r18
        L69:
            int r2 = r7 + 25
            int r7 = r0.newMoonNear(r2, r3)
            r2 = 2440588(0x253d8c, float:3.419992E-39)
            int r9 = r7 + r2
        L74:
            r0.internalSet(r10, r11)
            r2 = 23
            r0.internalSet(r2, r13)
            r0.internalSet(r14, r15)
            int r2 = r9 + (-1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.util.ChineseCalendar.handleComputeMonthStart(int, int, boolean):int");
    }

    @Override // android.icu.util.Calendar
    public String getType() {
        return "chinese";
    }

    @Override // android.icu.util.Calendar
    @Deprecated
    public boolean haveDefaultCentury() {
        return false;
    }

    private void readObject(ObjectInputStream stream) throws IOException, ClassNotFoundException {
        this.epochYear = CHINESE_EPOCH_YEAR;
        this.zoneAstro = CHINA_ZONE;
        stream.defaultReadObject();
        this.winterSolsticeCache = new CalendarCache();
        this.newYearCache = new CalendarCache();
    }

    @Override // android.icu.util.Calendar
    public boolean inTemporalLeapYear() {
        return getActualMaximum(6) > 360;
    }

    @Override // android.icu.util.Calendar
    public String getTemporalMonthCode() {
        int is_leap = get(22);
        if (is_leap != 0) {
            return gTemporalLeapMonthCodes[get(2)];
        }
        return super.getTemporalMonthCode();
    }

    @Override // android.icu.util.Calendar
    public void setTemporalMonthCode(String temporalMonth) {
        if (temporalMonth.length() != 4 || temporalMonth.charAt(0) != 'M' || temporalMonth.charAt(3) != 'L') {
            set(22, 0);
            super.setTemporalMonthCode(temporalMonth);
            return;
        }
        for (int m = 0; m < gTemporalLeapMonthCodes.length; m++) {
            if (temporalMonth.equals(gTemporalLeapMonthCodes[m])) {
                set(2, m);
                set(22, 1);
                return;
            }
        }
        throw new IllegalArgumentException("Incorrect temporal Month code: " + temporalMonth);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.Calendar
    @Deprecated
    public int internalGetMonth() {
        if (resolveFields(MONTH_PRECEDENCE) == 2) {
            return internalGet(2);
        }
        Calendar temp = (Calendar) clone();
        temp.set(2, 0);
        temp.set(22, 0);
        temp.set(5, 1);
        temp.roll(2, internalGet(23));
        internalSet(22, temp.get(22));
        int month = temp.get(2);
        internalSet(2, month);
        return month;
    }

    @Override // android.icu.util.Calendar
    @Deprecated
    protected int internalGetMonth(int defaultValue) {
        if (resolveFields(MONTH_PRECEDENCE) == 2) {
            return internalGet(2, defaultValue);
        }
        return internalGetMonth();
    }
}
