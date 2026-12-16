package java.util;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.HttpURLConnection;
import sun.util.calendar.BaseCalendar;
import sun.util.calendar.CalendarDate;
import sun.util.calendar.CalendarSystem;
import sun.util.calendar.CalendarUtils;
import sun.util.calendar.Era;
import sun.util.calendar.Gregorian;
import sun.util.calendar.LocalGregorianCalendar;
import sun.util.locale.provider.CalendarDataUtility;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class JapaneseImperialCalendar extends Calendar {
    public static final int BEFORE_MEIJI = 0;
    private static final int EPOCH_OFFSET = 719163;
    public static final int HEISEI = 4;
    public static final int MEIJI = 1;
    private static final long ONE_DAY = 86400000;
    private static final int ONE_HOUR = 3600000;
    private static final int ONE_MINUTE = 60000;
    private static final int ONE_SECOND = 1000;
    public static final int REIWA = 5;
    public static final int SHOWA = 3;
    public static final int TAISHO = 2;
    private static final int currentEra;
    private static final Era[] eras;
    private static final long serialVersionUID = -3364572813905467929L;
    private static final long[] sinceFixedDates;
    private transient long cachedFixedDate;
    private transient LocalGregorianCalendar.Date jdate;
    private transient int[] originalFields;
    private transient int[] zoneOffsets;
    private static final LocalGregorianCalendar jcal = (LocalGregorianCalendar) CalendarSystem.forName("japanese");
    private static final Gregorian gcal = CalendarSystem.getGregorianCalendar();
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Era BEFORE_MEIJI_ERA = new Era("BeforeMeiji", "BM", Long.MIN_VALUE, $assertionsDisabled);
    static final int[] MIN_VALUES = {0, -292275055, 0, 1, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, -46800000, 0};
    static final int[] LEAST_MAX_VALUES = {0, 0, 0, 0, 4, 28, 0, 7, 4, 1, 11, 23, 59, 59, 999, 50400000, 1200000};
    static final int[] MAX_VALUES = {0, 292278994, 11, 53, 6, 31, 366, 7, 6, 1, 11, 23, 59, 59, 999, 50400000, 7200000};

    static {
        Era[] es = jcal.getEras();
        int length = es.length + 1;
        eras = new Era[length];
        sinceFixedDates = new long[length];
        sinceFixedDates[0] = gcal.getFixedDate(BEFORE_MEIJI_ERA.getSinceDate());
        int index = 0 + 1;
        eras[0] = BEFORE_MEIJI_ERA;
        int length2 = es.length;
        int i = 0;
        while (i < length2) {
            Era e = es[i];
            CalendarDate d = e.getSinceDate();
            sinceFixedDates[index] = gcal.getFixedDate(d);
            eras[index] = e;
            i++;
            index++;
        }
        currentEra = 5;
        int[] iArr = LEAST_MAX_VALUES;
        int[] iArr2 = MAX_VALUES;
        int length3 = eras.length - 1;
        iArr2[0] = length3;
        iArr[0] = length3;
        int year = Integer.MAX_VALUE;
        int dayOfYear = Integer.MAX_VALUE;
        CalendarDate date = gcal.newCalendarDate(TimeZone.NO_TIMEZONE);
        for (int i2 = 1; i2 < eras.length; i2++) {
            long fd = sinceFixedDates[i2];
            CalendarDate transitionDate = eras[i2].getSinceDate();
            date.setDate(transitionDate.getYear(), 1, 1);
            long fdd = gcal.getFixedDate(date);
            if (fd != fdd) {
                dayOfYear = Math.min(((int) (fd - fdd)) + 1, dayOfYear);
            }
            date.setDate(transitionDate.getYear(), 12, 31);
            long fdd2 = gcal.getFixedDate(date);
            if (fd != fdd2) {
                dayOfYear = Math.min(((int) (fdd2 - fd)) + 1, dayOfYear);
            }
            LocalGregorianCalendar.Date lgd = getCalendarDate(fd - 1);
            int y = lgd.getYear();
            if (lgd.getMonth() != 1 || lgd.getDayOfMonth() != 1) {
                y--;
            }
            year = Math.min(y, year);
        }
        LEAST_MAX_VALUES[1] = year;
        LEAST_MAX_VALUES[6] = dayOfYear;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JapaneseImperialCalendar(TimeZone zone, Locale aLocale) {
        super(zone, aLocale);
        this.cachedFixedDate = Long.MIN_VALUE;
        this.jdate = jcal.newCalendarDate(zone);
        setTimeInMillis(System.currentTimeMillis());
    }

    JapaneseImperialCalendar(TimeZone zone, Locale aLocale, boolean flag) {
        super(zone, aLocale);
        this.cachedFixedDate = Long.MIN_VALUE;
        this.jdate = jcal.newCalendarDate(zone);
    }

    @Override // java.util.Calendar
    public String getCalendarType() {
        return "japanese";
    }

    @Override // java.util.Calendar
    public boolean equals(Object obj) {
        if ((obj instanceof JapaneseImperialCalendar) && super.equals(obj)) {
            return true;
        }
        return $assertionsDisabled;
    }

    @Override // java.util.Calendar
    public int hashCode() {
        return super.hashCode() ^ this.jdate.hashCode();
    }

    @Override // java.util.Calendar
    public void add(int field, int amount) {
        if (amount == 0) {
            return;
        }
        if (field < 0 || field >= 15) {
            throw new IllegalArgumentException();
        }
        complete();
        if (field == 1) {
            LocalGregorianCalendar.Date d = (LocalGregorianCalendar.Date) this.jdate.clone();
            d.addYear(amount);
            pinDayOfMonth(d);
            set(0, getEraIndex(d));
            set(1, d.getYear());
            set(2, d.getMonth() - 1);
            set(5, d.getDayOfMonth());
            return;
        }
        if (field == 2) {
            LocalGregorianCalendar.Date d2 = (LocalGregorianCalendar.Date) this.jdate.clone();
            d2.addMonth(amount);
            pinDayOfMonth(d2);
            set(0, getEraIndex(d2));
            set(1, d2.getYear());
            set(2, d2.getMonth() - 1);
            set(5, d2.getDayOfMonth());
            return;
        }
        if (field == 0) {
            int era = internalGet(0) + amount;
            if (era < 0) {
                era = 0;
            } else if (era > eras.length - 1) {
                era = eras.length - 1;
            }
            set(0, era);
            return;
        }
        long delta = amount;
        long timeOfDay = 0;
        switch (field) {
            case 3:
            case 4:
            case 8:
                delta *= 7;
                break;
            case 9:
                delta = amount / 2;
                timeOfDay = (amount % 2) * 12;
                break;
            case 10:
            case 11:
                delta *= 3600000;
                break;
            case 12:
                delta *= 60000;
                break;
            case 13:
                delta *= 1000;
                break;
        }
        if (field >= 10) {
            setTimeInMillis(this.time + delta);
            return;
        }
        long fd = this.cachedFixedDate;
        long delta2 = delta;
        long timeOfDay2 = ((((((timeOfDay + internalGet(11)) * 60) + internalGet(12)) * 60) + internalGet(13)) * 1000) + internalGet(14);
        if (timeOfDay2 >= ONE_DAY) {
            fd++;
            timeOfDay2 -= ONE_DAY;
        } else if (timeOfDay2 < 0) {
            fd--;
            timeOfDay2 += ONE_DAY;
        }
        long fd2 = fd + delta2;
        int zoneOffset = internalGet(15) + internalGet(16);
        setTimeInMillis((((fd2 - 719163) * ONE_DAY) + timeOfDay2) - zoneOffset);
        int zoneOffset2 = zoneOffset - (internalGet(15) + internalGet(16));
        if (zoneOffset2 != 0) {
            setTimeInMillis(this.time + zoneOffset2);
            long fd22 = this.cachedFixedDate;
            if (fd22 != fd2) {
                setTimeInMillis(this.time - zoneOffset2);
            }
        }
    }

    @Override // java.util.Calendar
    public void roll(int field, boolean up) {
        roll(field, up ? 1 : -1);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0021. Please report as an issue. */
    @Override // java.util.Calendar
    public void roll(int field, int amount) {
        int min;
        int max;
        int min2;
        int max2;
        CalendarDate transition;
        int max3;
        int dom;
        long month1;
        int monthLength;
        int weekOfYear;
        if (amount == 0) {
            return;
        }
        if (field < 0 || field >= 15) {
            throw new IllegalArgumentException();
        }
        complete();
        int min3 = getMinimum(field);
        int max4 = getMaximum(field);
        switch (field) {
            case 0:
            case 9:
            case 12:
            case 13:
            case 14:
                min = min3;
                max = max4;
                min2 = min;
                max2 = max;
                set(field, getRolledValue(internalGet(field), amount, min2, max2));
                return;
            case 1:
                min2 = getActualMinimum(field);
                max2 = getActualMaximum(field);
                set(field, getRolledValue(internalGet(field), amount, min2, max2));
                return;
            case 2:
                int min4 = min3;
                if (!isTransitionYear(this.jdate.getNormalizedYear())) {
                    int year = this.jdate.getYear();
                    if (year == getMaximum(1)) {
                        CalendarDate jd = jcal.getCalendarDate(this.time, getZone());
                        CalendarDate d = jcal.getCalendarDate(Long.MAX_VALUE, getZone());
                        int max5 = d.getMonth() - 1;
                        int n = getRolledValue(internalGet(field), amount, min4, max5);
                        if (n == max5) {
                            jd.addYear(-400);
                            jd.setMonth(n + 1);
                            if (jd.getDayOfMonth() > d.getDayOfMonth()) {
                                jd.setDayOfMonth(d.getDayOfMonth());
                                jcal.normalize(jd);
                            }
                            if (jd.getDayOfMonth() == d.getDayOfMonth() && jd.getTimeOfDay() > d.getTimeOfDay()) {
                                jd.setMonth(n + 1);
                                jd.setDayOfMonth(d.getDayOfMonth() - 1);
                                jcal.normalize(jd);
                                n = jd.getMonth() - 1;
                            }
                            set(5, jd.getDayOfMonth());
                        }
                        set(2, n);
                        return;
                    }
                    if (year == getMinimum(1)) {
                        CalendarDate jd2 = jcal.getCalendarDate(this.time, getZone());
                        CalendarDate d2 = jcal.getCalendarDate(Long.MIN_VALUE, getZone());
                        int min5 = d2.getMonth() - 1;
                        int n2 = getRolledValue(internalGet(field), amount, min5, max4);
                        if (n2 == min5) {
                            jd2.addYear(HttpURLConnection.HTTP_BAD_REQUEST);
                            jd2.setMonth(n2 + 1);
                            if (jd2.getDayOfMonth() < d2.getDayOfMonth()) {
                                jd2.setDayOfMonth(d2.getDayOfMonth());
                                jcal.normalize(jd2);
                            }
                            if (jd2.getDayOfMonth() == d2.getDayOfMonth() && jd2.getTimeOfDay() < d2.getTimeOfDay()) {
                                jd2.setMonth(n2 + 1);
                                jd2.setDayOfMonth(d2.getDayOfMonth() + 1);
                                jcal.normalize(jd2);
                                n2 = jd2.getMonth() - 1;
                            }
                            set(5, jd2.getDayOfMonth());
                        }
                        set(2, n2);
                        return;
                    }
                    int mon = (internalGet(2) + amount) % 12;
                    if (mon < 0) {
                        mon += 12;
                    }
                    set(2, mon);
                    int monthLen = monthLength(mon);
                    if (internalGet(5) > monthLen) {
                        set(5, monthLen);
                    }
                    return;
                }
                int eraIndex = getEraIndex(this.jdate);
                if (this.jdate.getYear() == 1) {
                    CalendarDate transition2 = eras[eraIndex].getSinceDate();
                    min4 = transition2.getMonth() - 1;
                    transition = transition2;
                    max3 = max4;
                } else if (eraIndex >= eras.length - 1) {
                    transition = null;
                    max3 = max4;
                } else {
                    CalendarDate transition3 = eras[eraIndex + 1].getSinceDate();
                    if (transition3.getYear() != this.jdate.getNormalizedYear()) {
                        transition = transition3;
                        max3 = max4;
                    } else {
                        int max6 = transition3.getMonth() - 1;
                        if (transition3.getDayOfMonth() != 1) {
                            transition = transition3;
                            max3 = max6;
                        } else {
                            int max7 = max6 - 1;
                            transition = transition3;
                            max3 = max7;
                        }
                    }
                }
                if (min4 == max3) {
                    return;
                }
                int n3 = getRolledValue(internalGet(field), amount, min4, max3);
                set(2, n3);
                if (n3 == min4) {
                    if ((transition.getMonth() != 1 || transition.getDayOfMonth() != 1) && this.jdate.getDayOfMonth() < transition.getDayOfMonth()) {
                        set(5, transition.getDayOfMonth());
                    }
                } else if (n3 == max3 && transition.getMonth() - 1 == n3 && this.jdate.getDayOfMonth() >= (dom = transition.getDayOfMonth())) {
                    set(5, dom - 1);
                }
                return;
            case 3:
                int min6 = min3;
                int y = this.jdate.getNormalizedYear();
                int max8 = getActualMaximum(3);
                set(7, internalGet(7));
                int woy = internalGet(3);
                int value = woy + amount;
                if (isTransitionYear(this.jdate.getNormalizedYear())) {
                    long fd = this.cachedFixedDate;
                    long day1 = fd - ((woy - min6) * 7);
                    LocalGregorianCalendar.Date d3 = getCalendarDate(day1);
                    if (d3.getEra() != this.jdate.getEra() || d3.getYear() != this.jdate.getYear()) {
                        min6++;
                    }
                    jcal.getCalendarDateFromFixedDate(d3, fd + ((max8 - woy) * 7));
                    if (d3.getEra() != this.jdate.getEra() || d3.getYear() != this.jdate.getYear()) {
                        max8--;
                    }
                    LocalGregorianCalendar.Date d4 = getCalendarDate(((getRolledValue(woy, amount, min6, max8) - 1) * 7) + day1);
                    set(2, d4.getMonth() - 1);
                    set(5, d4.getDayOfMonth());
                    return;
                }
                int year2 = this.jdate.getYear();
                if (year2 == getMaximum(1)) {
                    max8 = getActualMaximum(3);
                } else if (year2 == getMinimum(1)) {
                    min6 = getActualMinimum(3);
                    max8 = getActualMaximum(3);
                    if (value > min6 && value < max8) {
                        set(3, value);
                        return;
                    }
                }
                if (value > min6 && value < max8) {
                    set(3, value);
                    return;
                }
                long fd2 = this.cachedFixedDate;
                int max9 = max8;
                long day12 = fd2 - ((woy - min6) * 7);
                if (year2 != getMinimum(1)) {
                    if (gcal.getYearFromFixedDate(day12) != y) {
                        min6++;
                    }
                } else if (day12 < jcal.getFixedDate(jcal.getCalendarDate(Long.MIN_VALUE, getZone()))) {
                    min6++;
                }
                if (gcal.getYearFromFixedDate(fd2 + ((max9 - internalGet(3)) * 7)) == y) {
                    min2 = min6;
                    max2 = max9;
                } else {
                    min2 = min6;
                    max2 = max9 - 1;
                }
                set(field, getRolledValue(internalGet(field), amount, min2, max2));
                return;
            case 4:
                boolean isTransitionYear = isTransitionYear(this.jdate.getNormalizedYear());
                int dow = internalGet(7) - getFirstDayOfWeek();
                if (dow < 0) {
                    dow += 7;
                }
                long fd3 = this.cachedFixedDate;
                if (isTransitionYear) {
                    long month12 = getFixedDateMonth1(this.jdate, fd3);
                    monthLength = actualMonthLength();
                    month1 = month12;
                } else {
                    month1 = (fd3 - internalGet(5)) + 1;
                    monthLength = jcal.getMonthLength(this.jdate);
                }
                long monthDay1st = LocalGregorianCalendar.getDayOfWeekDateOnOrBefore(6 + month1, getFirstDayOfWeek());
                if (((int) (monthDay1st - month1)) >= getMinimalDaysInFirstWeek()) {
                    monthDay1st -= 7;
                }
                long nfd = ((getRolledValue(internalGet(field), amount, 1, getActualMaximum(field)) - 1) * 7) + monthDay1st + dow;
                if (nfd < month1) {
                    nfd = month1;
                } else if (nfd >= monthLength + month1) {
                    nfd = (monthLength + month1) - 1;
                }
                set(5, getCalendarDate(nfd).getDayOfMonth());
                return;
            case 5:
                if (!isTransitionYear(this.jdate.getNormalizedYear())) {
                    max2 = jcal.getMonthLength(this.jdate);
                    min2 = min3;
                    set(field, getRolledValue(internalGet(field), amount, min2, max2));
                    return;
                } else {
                    long month13 = getFixedDateMonth1(this.jdate, this.cachedFixedDate);
                    set(5, getCalendarDate(getRolledValue((int) (this.cachedFixedDate - month13), amount, 0, actualMonthLength() - 1) + month13).getDayOfMonth());
                    return;
                }
            case 6:
                max2 = getActualMaximum(field);
                if (isTransitionYear(this.jdate.getNormalizedYear())) {
                    int value2 = getRolledValue(internalGet(6), amount, min3, max2);
                    long jan0 = this.cachedFixedDate - internalGet(6);
                    LocalGregorianCalendar.Date d5 = getCalendarDate(value2 + jan0);
                    set(2, d5.getMonth() - 1);
                    set(5, d5.getDayOfMonth());
                    return;
                }
                min2 = min3;
                set(field, getRolledValue(internalGet(field), amount, min2, max2));
                return;
            case 7:
                int normalizedYear = this.jdate.getNormalizedYear();
                if (!isTransitionYear(normalizedYear) && !isTransitionYear(normalizedYear - 1) && (weekOfYear = internalGet(3)) > 1 && weekOfYear < 52) {
                    set(3, internalGet(3));
                    max2 = 7;
                    min2 = min3;
                    set(field, getRolledValue(internalGet(field), amount, min2, max2));
                    return;
                }
                int amount2 = amount % 7;
                if (amount2 == 0) {
                    return;
                }
                long fd4 = this.cachedFixedDate;
                long dowFirst = LocalGregorianCalendar.getDayOfWeekDateOnOrBefore(fd4, getFirstDayOfWeek());
                long fd5 = fd4 + amount2;
                if (fd5 < dowFirst) {
                    fd5 += 7;
                } else if (fd5 >= dowFirst + 7) {
                    fd5 -= 7;
                }
                LocalGregorianCalendar.Date d6 = getCalendarDate(fd5);
                set(0, getEraIndex(d6));
                set(d6.getYear(), d6.getMonth() - 1, d6.getDayOfMonth());
                return;
            case 8:
                min2 = 1;
                if (!isTransitionYear(this.jdate.getNormalizedYear())) {
                    int dom2 = internalGet(5);
                    int monthLength2 = jcal.getMonthLength(this.jdate);
                    int lastDays = monthLength2 % 7;
                    max2 = monthLength2 / 7;
                    if ((dom2 - 1) % 7 < lastDays) {
                        max2++;
                    }
                    set(7, internalGet(7));
                    set(field, getRolledValue(internalGet(field), amount, min2, max2));
                    return;
                }
                long fd6 = this.cachedFixedDate;
                long month14 = getFixedDateMonth1(this.jdate, fd6);
                int monthLength3 = actualMonthLength();
                int lastDays2 = monthLength3 % 7;
                int max10 = monthLength3 / 7;
                int x = ((int) (fd6 - month14)) % 7;
                if (x < lastDays2) {
                    max10++;
                }
                set(5, getCalendarDate(((getRolledValue(internalGet(field), amount, 1, max10) - 1) * 7) + month14 + x).getDayOfMonth());
                return;
            case 10:
            case 11:
                int min7 = max4 + 1;
                int h = internalGet(field);
                int nh = (h + amount) % min7;
                if (nh < 0) {
                    nh += min7;
                }
                this.time += (nh - h) * ONE_HOUR;
                CalendarDate d7 = jcal.getCalendarDate(this.time, getZone());
                if (internalGet(5) != d7.getDayOfMonth()) {
                    d7.setEra(this.jdate.getEra());
                    d7.setDate(internalGet(1), internalGet(2) + 1, internalGet(5));
                    if (field == 10) {
                        d7.addHours(12);
                    }
                    this.time = jcal.getTime(d7);
                }
                int hourOfDay = d7.getHours();
                internalSet(field, hourOfDay % min7);
                if (field == 10) {
                    internalSet(11, hourOfDay);
                } else {
                    internalSet(9, hourOfDay / 12);
                    internalSet(10, hourOfDay % 12);
                }
                int zoneOffset = d7.getZoneOffset();
                int saving = d7.getDaylightSaving();
                internalSet(15, zoneOffset - saving);
                internalSet(16, saving);
                return;
            default:
                min = min3;
                max = max4;
                min2 = min;
                max2 = max;
                set(field, getRolledValue(internalGet(field), amount, min2, max2));
                return;
        }
    }

    @Override // java.util.Calendar
    public String getDisplayName(int field, int style, Locale locale) {
        if (!checkDisplayNameParams(field, style, 1, 4, locale, 647)) {
            return null;
        }
        int fieldValue = get(field);
        if (field == 1 && (getBaseStyle(style) != 2 || fieldValue != 1 || get(0) == 0)) {
            return null;
        }
        String name = CalendarDataUtility.retrieveFieldValueName(getCalendarType(), field, fieldValue, style, locale);
        if ((name == null || name.isEmpty()) && field == 0 && fieldValue < eras.length) {
            Era era = eras[fieldValue];
            return style == 1 ? era.getAbbreviation() : era.getName();
        }
        return name;
    }

    @Override // java.util.Calendar
    public Map<String, Integer> getDisplayNames(int field, int style, Locale locale) {
        if (!checkDisplayNameParams(field, style, 0, 4, locale, 647)) {
            return null;
        }
        Map<String, Integer> names = CalendarDataUtility.retrieveFieldValueNames(getCalendarType(), field, style, locale);
        if (names != null && field == 0) {
            int size = names.size();
            if (style == 0) {
                Set<Integer> values = new HashSet<>();
                for (String key : names.keySet()) {
                    values.add(names.get(key));
                }
                size = values.size();
            }
            if (size < eras.length) {
                int baseStyle = getBaseStyle(style);
                for (int i = 0; i < eras.length; i++) {
                    if (!names.values().contains(Integer.valueOf(i))) {
                        Era era = eras[i];
                        if (baseStyle == 0 || baseStyle == 1 || baseStyle == 4) {
                            names.put(era.getAbbreviation(), Integer.valueOf(i));
                        }
                        if (baseStyle == 0 || baseStyle == 2) {
                            names.put(era.getName(), Integer.valueOf(i));
                        }
                    }
                }
            }
        }
        return names;
    }

    @Override // java.util.Calendar
    public int getMinimum(int field) {
        return MIN_VALUES[field];
    }

    @Override // java.util.Calendar
    public int getMaximum(int field) {
        switch (field) {
            case 1:
                LocalGregorianCalendar.Date d = jcal.getCalendarDate(Long.MAX_VALUE, getZone());
                return Math.max(LEAST_MAX_VALUES[1], d.getYear());
            default:
                return MAX_VALUES[field];
        }
    }

    @Override // java.util.Calendar
    public int getGreatestMinimum(int field) {
        if (field == 1) {
            return 1;
        }
        return MIN_VALUES[field];
    }

    @Override // java.util.Calendar
    public int getLeastMaximum(int field) {
        switch (field) {
            case 1:
                return Math.min(LEAST_MAX_VALUES[1], getMaximum(1));
            default:
                return LEAST_MAX_VALUES[field];
        }
    }

    @Override // java.util.Calendar
    public int getActualMinimum(int field) {
        if (!isFieldSet(14, field)) {
            return getMinimum(field);
        }
        JapaneseImperialCalendar jc = getNormalizedCalendar();
        LocalGregorianCalendar.Date jd = jcal.getCalendarDate(jc.getTimeInMillis(), getZone());
        int eraIndex = getEraIndex(jd);
        switch (field) {
            case 1:
                if (eraIndex > 0) {
                    long since = eras[eraIndex].getSince(getZone());
                    CalendarDate d = jcal.getCalendarDate(since, getZone());
                    jd.setYear(d.getYear());
                    jcal.normalize(jd);
                    if (getYearOffsetInMillis(jd) >= getYearOffsetInMillis(d)) {
                        return 1;
                    }
                    return 1 + 1;
                }
                int value = getMinimum(field);
                CalendarDate d2 = jcal.getCalendarDate(Long.MIN_VALUE, getZone());
                int y = d2.getYear();
                if (y > 400) {
                    y -= 400;
                }
                jd.setYear(y);
                jcal.normalize(jd);
                if (getYearOffsetInMillis(jd) < getYearOffsetInMillis(d2)) {
                    return value + 1;
                }
                return value;
            case 2:
                if (eraIndex <= 1 || jd.getYear() != 1) {
                    return 0;
                }
                long since2 = eras[eraIndex].getSince(getZone());
                CalendarDate d3 = jcal.getCalendarDate(since2, getZone());
                int value2 = d3.getMonth() - 1;
                if (jd.getDayOfMonth() >= d3.getDayOfMonth()) {
                    return value2;
                }
                return value2 + 1;
            case 3:
                CalendarDate d4 = jcal.getCalendarDate(Long.MIN_VALUE, getZone());
                d4.addYear(HttpURLConnection.HTTP_BAD_REQUEST);
                jcal.normalize(d4);
                jd.setEra(d4.getEra());
                jd.setYear(d4.getYear());
                jcal.normalize(jd);
                long jan1 = jcal.getFixedDate(d4);
                long fd = jcal.getFixedDate(jd);
                int woy = getWeekNumber(jan1, fd);
                long day1 = fd - ((woy - 1) * 7);
                if (day1 >= jan1 && (day1 != jan1 || jd.getTimeOfDay() >= d4.getTimeOfDay())) {
                    return 1;
                }
                return 1 + 1;
            default:
                return 0;
        }
    }

    @Override // java.util.Calendar
    public int getActualMaximum(int field) {
        CalendarDate d;
        int year;
        if (((1 << field) & 130689) != 0) {
            return getMaximum(field);
        }
        JapaneseImperialCalendar jc = getNormalizedCalendar();
        LocalGregorianCalendar.Date date = jc.jdate;
        switch (field) {
            case 1:
                CalendarDate jd = jcal.getCalendarDate(jc.getTimeInMillis(), getZone());
                int eraIndex = getEraIndex(date);
                if (eraIndex == eras.length - 1) {
                    d = jcal.getCalendarDate(Long.MAX_VALUE, getZone());
                    year = d.getYear();
                    if (year > 400) {
                        jd.setYear(year - 400);
                    }
                } else {
                    d = jcal.getCalendarDate(eras[eraIndex + 1].getSince(getZone()) - 1, getZone());
                    year = d.getYear();
                    jd.setYear(year);
                }
                jcal.normalize(jd);
                if (getYearOffsetInMillis(jd) <= getYearOffsetInMillis(d)) {
                    return year;
                }
                return year - 1;
            case 2:
                int month = 11;
                if (isTransitionYear(date.getNormalizedYear())) {
                    int eraIndex2 = getEraIndex(date);
                    if (date.getYear() != 1) {
                        eraIndex2++;
                    }
                    long transition = sinceFixedDates[eraIndex2];
                    if (jc.cachedFixedDate < transition) {
                        LocalGregorianCalendar.Date ldate = (LocalGregorianCalendar.Date) date.clone();
                        jcal.getCalendarDateFromFixedDate(ldate, transition - 1);
                        month = ldate.getMonth() - 1;
                    }
                    return month;
                }
                LocalGregorianCalendar.Date d2 = jcal.getCalendarDate(Long.MAX_VALUE, getZone());
                if (date.getEra() == d2.getEra() && date.getYear() == d2.getYear()) {
                    return d2.getMonth() - 1;
                }
                return 11;
            case 3:
                if (!isTransitionYear(date.getNormalizedYear())) {
                    LocalGregorianCalendar.Date jd2 = jcal.getCalendarDate(Long.MAX_VALUE, getZone());
                    if (date.getEra() == jd2.getEra() && date.getYear() == jd2.getYear()) {
                        long fd = jcal.getFixedDate(jd2);
                        long jan1 = getFixedDateJan1(jd2, fd);
                        return getWeekNumber(jan1, fd);
                    }
                    if (date.getEra() == null && date.getYear() == getMinimum(1)) {
                        CalendarDate d3 = jcal.getCalendarDate(Long.MIN_VALUE, getZone());
                        d3.addYear(HttpURLConnection.HTTP_BAD_REQUEST);
                        jcal.normalize(d3);
                        jd2.setEra(d3.getEra());
                        jd2.setDate(d3.getYear() + 1, 1, 1);
                        jcal.normalize(jd2);
                        long jan12 = jcal.getFixedDate(d3);
                        long nextJan1 = jcal.getFixedDate(jd2);
                        long nextJan1st = LocalGregorianCalendar.getDayOfWeekDateOnOrBefore(6 + nextJan1, getFirstDayOfWeek());
                        int ndays = (int) (nextJan1st - nextJan1);
                        if (ndays >= getMinimalDaysInFirstWeek()) {
                            nextJan1st -= 7;
                        }
                        return getWeekNumber(jan12, nextJan1st);
                    }
                    CalendarDate d4 = gcal.newCalendarDate(TimeZone.NO_TIMEZONE);
                    d4.setDate(date.getNormalizedYear(), 1, 1);
                    int dayOfWeek = gcal.getDayOfWeek(d4) - getFirstDayOfWeek();
                    if (dayOfWeek < 0) {
                        dayOfWeek += 7;
                    }
                    int magic = (getMinimalDaysInFirstWeek() + dayOfWeek) - 1;
                    if (magic == 6 || (date.isLeapYear() && (magic == 5 || magic == 12))) {
                        return 53;
                    }
                    return 52;
                }
                if (jc == this) {
                    jc = (JapaneseImperialCalendar) jc.clone();
                }
                int max = getActualMaximum(6);
                jc.set(6, max);
                int weekOfYear = jc.get(3);
                if (weekOfYear == 1 && max > 7) {
                    jc.add(3, -1);
                    return jc.get(3);
                }
                return weekOfYear;
            case 4:
                LocalGregorianCalendar.Date jd3 = jcal.getCalendarDate(Long.MAX_VALUE, getZone());
                if (date.getEra() == jd3.getEra() && date.getYear() == jd3.getYear()) {
                    long fd2 = jcal.getFixedDate(jd3);
                    long month1 = (fd2 - jd3.getDayOfMonth()) + 1;
                    return getWeekNumber(month1, fd2);
                }
                CalendarDate d5 = gcal.newCalendarDate(TimeZone.NO_TIMEZONE);
                d5.setDate(date.getNormalizedYear(), date.getMonth(), 1);
                int dayOfWeek2 = gcal.getDayOfWeek(d5);
                int monthLength = actualMonthLength();
                int dayOfWeek3 = dayOfWeek2 - getFirstDayOfWeek();
                if (dayOfWeek3 < 0) {
                    dayOfWeek3 += 7;
                }
                int nDaysFirstWeek = 7 - dayOfWeek3;
                int weekOfMonth = 3;
                if (nDaysFirstWeek >= getMinimalDaysInFirstWeek()) {
                    weekOfMonth = 3 + 1;
                }
                int monthLength2 = monthLength - (nDaysFirstWeek + 21);
                if (monthLength2 <= 0) {
                    return weekOfMonth;
                }
                int year2 = weekOfMonth + 1;
                if (monthLength2 <= 7) {
                    return year2;
                }
                return year2 + 1;
            case 5:
                return jcal.getMonthLength(date);
            case 6:
                int ndays2 = date.getNormalizedYear();
                if (isTransitionYear(ndays2)) {
                    int eraIndex3 = getEraIndex(date);
                    if (date.getYear() != 1) {
                        eraIndex3++;
                    }
                    long transition2 = sinceFixedDates[eraIndex3];
                    long fd3 = jc.cachedFixedDate;
                    CalendarDate d6 = gcal.newCalendarDate(TimeZone.NO_TIMEZONE);
                    d6.setDate(date.getNormalizedYear(), 1, 1);
                    if (fd3 < transition2) {
                        return (int) (transition2 - gcal.getFixedDate(d6));
                    }
                    d6.addYear(1);
                    return (int) (gcal.getFixedDate(d6) - transition2);
                }
                LocalGregorianCalendar.Date d7 = jcal.getCalendarDate(Long.MAX_VALUE, getZone());
                if (date.getEra() != d7.getEra() || date.getYear() != d7.getYear()) {
                    if (date.getYear() == getMinimum(1)) {
                        CalendarDate d1 = jcal.getCalendarDate(Long.MIN_VALUE, getZone());
                        long fd1 = jcal.getFixedDate(d1);
                        d1.addYear(1);
                        d1.setMonth(1).setDayOfMonth(1);
                        jcal.normalize(d1);
                        long fd22 = jcal.getFixedDate(d1);
                        return (int) (fd22 - fd1);
                    }
                    return jcal.getYearLength(date);
                }
                long fd4 = jcal.getFixedDate(d7);
                long jan13 = getFixedDateJan1(d7, fd4);
                return 1 + ((int) (fd4 - jan13));
            case 7:
            default:
                throw new ArrayIndexOutOfBoundsException(field);
            case 8:
                int dow = date.getDayOfWeek();
                BaseCalendar.Date d8 = (BaseCalendar.Date) date.clone();
                int ndays3 = jcal.getMonthLength(d8);
                d8.setDayOfMonth(1);
                jcal.normalize(d8);
                int dow1 = d8.getDayOfWeek();
                int x = dow - dow1;
                if (x < 0) {
                    x += 7;
                }
                return ((ndays3 - x) + 6) / 7;
        }
    }

    private long getYearOffsetInMillis(CalendarDate date) {
        long t = (jcal.getDayOfYear(date) - 1) * ONE_DAY;
        return (date.getTimeOfDay() + t) - date.getZoneOffset();
    }

    @Override // java.util.Calendar
    public Object clone() {
        JapaneseImperialCalendar other = (JapaneseImperialCalendar) super.clone();
        other.jdate = (LocalGregorianCalendar.Date) this.jdate.clone();
        other.originalFields = null;
        other.zoneOffsets = null;
        return other;
    }

    @Override // java.util.Calendar
    public TimeZone getTimeZone() {
        TimeZone zone = super.getTimeZone();
        this.jdate.setZone(zone);
        return zone;
    }

    @Override // java.util.Calendar
    public void setTimeZone(TimeZone zone) {
        super.setTimeZone(zone);
        this.jdate.setZone(zone);
    }

    @Override // java.util.Calendar
    protected void computeFields() {
        int mask;
        if (isPartiallyNormalized()) {
            mask = getSetStateFields();
            int fieldMask = (~mask) & 131071;
            if (fieldMask != 0 || this.cachedFixedDate == Long.MIN_VALUE) {
                mask |= computeFields(fieldMask, 98304 & mask);
            }
        } else {
            mask = 131071;
            computeFields(131071, 0);
        }
        setFieldsComputed(mask);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0232, code lost:
    
        if (r32.jdate.getYear() != 1) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0235, code lost:
    
        if (r10 <= 5) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0237, code lost:
    
        r9 = java.util.JapaneseImperialCalendar.eras[r10 - 1].getSinceDate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0245, code lost:
    
        if (r2 != r9.getYear()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0247, code lost:
    
        r8.setMonth(r9.getMonth()).setDayOfMonth(r9.getDayOfMonth());
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0266, code lost:
    
        java.util.JapaneseImperialCalendar.jcal.normalize(r8);
        r8 = java.util.JapaneseImperialCalendar.jcal.getFixedDate(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x025c, code lost:
    
        r8.setMonth(1).setDayOfMonth(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0275, code lost:
    
        r25 = r6 - 365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x027d, code lost:
    
        if (r8.isLeapYear() == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x027f, code lost:
    
        r8 = r25 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0285, code lost:
    
        r8 = r25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int computeFields(int r33, int r34) {
        /*
            Method dump skipped, instructions count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.JapaneseImperialCalendar.computeFields(int, int):int");
    }

    private int getWeekNumber(long fixedDay1, long fixedDate) {
        long fixedDay1st = LocalGregorianCalendar.getDayOfWeekDateOnOrBefore(6 + fixedDay1, getFirstDayOfWeek());
        int ndays = (int) (fixedDay1st - fixedDay1);
        if (ndays >= getMinimalDaysInFirstWeek()) {
            fixedDay1st -= 7;
        }
        int normalizedDayOfPeriod = (int) (fixedDate - fixedDay1st);
        if (normalizedDayOfPeriod >= 0) {
            return (normalizedDayOfPeriod / 7) + 1;
        }
        return CalendarUtils.floorDivide(normalizedDayOfPeriod, 7) + 1;
    }

    @Override // java.util.Calendar
    protected void computeTime() {
        int era;
        int year;
        long timeOfDay;
        char c;
        if (!isLenient()) {
            if (this.originalFields == null) {
                this.originalFields = new int[17];
            }
            for (int field = 0; field < 17; field++) {
                int value = internalGet(field);
                if (isExternallySet(field) && (value < getMinimum(field) || value > getMaximum(field))) {
                    throw new IllegalArgumentException(getFieldName(field));
                }
                this.originalFields[field] = value;
            }
        }
        int fieldMask = selectFields();
        if (isSet(0)) {
            era = internalGet(0);
            year = isSet(1) ? internalGet(1) : 1;
        } else if (isSet(1)) {
            era = currentEra;
            year = internalGet(1);
        } else {
            era = 3;
            year = 45;
        }
        if (isFieldSet(fieldMask, 11)) {
            timeOfDay = 0 + internalGet(11);
        } else {
            timeOfDay = 0 + internalGet(10);
            if (isFieldSet(fieldMask, 9)) {
                timeOfDay += internalGet(9) * 12;
            }
        }
        long timeOfDay2 = (((((timeOfDay * 60) + internalGet(12)) * 60) + internalGet(13)) * 1000) + internalGet(14);
        long fixedDate = timeOfDay2 / ONE_DAY;
        long timeOfDay3 = timeOfDay2 % ONE_DAY;
        while (timeOfDay3 < 0) {
            timeOfDay3 += ONE_DAY;
            fixedDate--;
        }
        long millis = (((fixedDate + getFixedDate(era, year, fieldMask)) - 719163) * ONE_DAY) + timeOfDay3;
        TimeZone zone = getZone();
        if (this.zoneOffsets == null) {
            this.zoneOffsets = new int[2];
        }
        int tzMask = fieldMask & 98304;
        if (tzMask != 98304) {
            zone.getOffsets(millis - zone.getRawOffset(), this.zoneOffsets);
        }
        if (tzMask == 0) {
            c = 1;
        } else {
            if (isFieldSet(tzMask, 15)) {
                this.zoneOffsets[0] = internalGet(15);
            }
            if (isFieldSet(tzMask, 16)) {
                c = 1;
                this.zoneOffsets[1] = internalGet(16);
            } else {
                c = 1;
            }
        }
        this.time = millis - (this.zoneOffsets[0] + this.zoneOffsets[c]);
        int mask = computeFields(getSetStateFields() | fieldMask, tzMask);
        if (!isLenient()) {
            int field2 = 0;
            for (int i = 17; field2 < i; i = 17) {
                if (!isExternallySet(field2) || this.originalFields[field2] == internalGet(field2)) {
                    field2++;
                } else {
                    int wrongValue = internalGet(field2);
                    System.arraycopy((Object) this.originalFields, 0, (Object) this.fields, 0, this.fields.length);
                    throw new IllegalArgumentException(getFieldName(field2) + "=" + wrongValue + ", expected " + this.originalFields[field2]);
                }
            }
        }
        setFieldsNormalized(mask);
    }

    private long getFixedDate(int era, int year, int fieldMask) {
        int dayOfWeek;
        int dayOfWeek2;
        int dowim;
        long fixedDate;
        int year2 = year;
        int month = 0;
        int firstDayOfMonth = 1;
        if (isFieldSet(fieldMask, 2)) {
            month = internalGet(2);
            if (month > 11) {
                year2 += month / 12;
                month %= 12;
            } else if (month < 0) {
                int[] rem = new int[1];
                year2 += CalendarUtils.floorDivide(month, 12, rem);
                month = rem[0];
            }
        } else if (year2 == 1 && era != 0) {
            CalendarDate d = eras[era].getSinceDate();
            month = d.getMonth() - 1;
            firstDayOfMonth = d.getDayOfMonth();
        }
        if (year2 == MIN_VALUES[1]) {
            CalendarDate dx = jcal.getCalendarDate(Long.MIN_VALUE, getZone());
            int m = dx.getMonth() - 1;
            if (month < m) {
                month = m;
            }
            if (month == m) {
                firstDayOfMonth = dx.getDayOfMonth();
            }
        }
        LocalGregorianCalendar.Date date = jcal.newCalendarDate(TimeZone.NO_TIMEZONE);
        date.setEra(era > 0 ? eras[era] : null);
        date.setDate(year2, month + 1, firstDayOfMonth);
        jcal.normalize(date);
        long fixedDate2 = jcal.getFixedDate(date);
        if (!isFieldSet(fieldMask, 2)) {
            if (isFieldSet(fieldMask, 6)) {
                return ((isTransitionYear(date.getNormalizedYear()) ? getFixedDateJan1(date, fixedDate2) : fixedDate2) + internalGet(6)) - 1;
            }
            long firstDayOfWeek = LocalGregorianCalendar.getDayOfWeekDateOnOrBefore(fixedDate2 + 6, getFirstDayOfWeek());
            if (firstDayOfWeek - fixedDate2 >= getMinimalDaysInFirstWeek()) {
                firstDayOfWeek -= 7;
            }
            if (isFieldSet(fieldMask, 7) && (dayOfWeek = internalGet(7)) != getFirstDayOfWeek()) {
                firstDayOfWeek = LocalGregorianCalendar.getDayOfWeekDateOnOrBefore(6 + firstDayOfWeek, dayOfWeek);
            }
            return firstDayOfWeek + ((internalGet(3) - 1) * 7);
        }
        if (isFieldSet(fieldMask, 5)) {
            if (isSet(5)) {
                return (fixedDate2 + internalGet(5)) - firstDayOfMonth;
            }
            return fixedDate2;
        }
        if (isFieldSet(fieldMask, 4)) {
            long firstDayOfWeek2 = LocalGregorianCalendar.getDayOfWeekDateOnOrBefore(fixedDate2 + 6, getFirstDayOfWeek());
            if (firstDayOfWeek2 - fixedDate2 >= getMinimalDaysInFirstWeek()) {
                firstDayOfWeek2 -= 7;
            }
            if (isFieldSet(fieldMask, 7)) {
                firstDayOfWeek2 = LocalGregorianCalendar.getDayOfWeekDateOnOrBefore(6 + firstDayOfWeek2, internalGet(7));
            }
            return firstDayOfWeek2 + ((internalGet(4) - 1) * 7);
        }
        if (isFieldSet(fieldMask, 7)) {
            dayOfWeek2 = internalGet(7);
        } else {
            dayOfWeek2 = getFirstDayOfWeek();
        }
        if (isFieldSet(fieldMask, 8)) {
            dowim = internalGet(8);
        } else {
            dowim = 1;
        }
        if (dowim >= 0) {
            fixedDate = LocalGregorianCalendar.getDayOfWeekDateOnOrBefore((fixedDate2 + (dowim * 7)) - 1, dayOfWeek2);
        } else {
            int lastDate = monthLength(month, year2) + ((dowim + 1) * 7);
            fixedDate = LocalGregorianCalendar.getDayOfWeekDateOnOrBefore((fixedDate2 + lastDate) - 1, dayOfWeek2);
        }
        return fixedDate;
    }

    private long getFixedDateJan1(LocalGregorianCalendar.Date date, long fixedDate) {
        date.getEra();
        if (date.getEra() != null && date.getYear() == 1) {
            for (int eraIndex = getEraIndex(date); eraIndex > 0; eraIndex--) {
                long fd = gcal.getFixedDate(eras[eraIndex].getSinceDate());
                if (fd <= fixedDate) {
                    return fd;
                }
            }
        }
        CalendarDate d = gcal.newCalendarDate(TimeZone.NO_TIMEZONE);
        d.setDate(date.getNormalizedYear(), 1, 1);
        return gcal.getFixedDate(d);
    }

    private long getFixedDateMonth1(LocalGregorianCalendar.Date date, long fixedDate) {
        int eraIndex = getTransitionEraIndex(date);
        if (eraIndex != -1) {
            long transition = sinceFixedDates[eraIndex];
            if (transition <= fixedDate) {
                return transition;
            }
        }
        return (fixedDate - date.getDayOfMonth()) + 1;
    }

    private static LocalGregorianCalendar.Date getCalendarDate(long fd) {
        LocalGregorianCalendar.Date d = jcal.newCalendarDate(TimeZone.NO_TIMEZONE);
        jcal.getCalendarDateFromFixedDate(d, fd);
        return d;
    }

    private int monthLength(int month, int gregorianYear) {
        return CalendarUtils.isGregorianLeapYear(gregorianYear) ? GregorianCalendar.LEAP_MONTH_LENGTH[month] : GregorianCalendar.MONTH_LENGTH[month];
    }

    private int monthLength(int month) {
        return this.jdate.isLeapYear() ? GregorianCalendar.LEAP_MONTH_LENGTH[month] : GregorianCalendar.MONTH_LENGTH[month];
    }

    private int actualMonthLength() {
        int length = jcal.getMonthLength(this.jdate);
        int eraIndex = getTransitionEraIndex(this.jdate);
        if (eraIndex != -1) {
            long transitionFixedDate = sinceFixedDates[eraIndex];
            CalendarDate d = eras[eraIndex].getSinceDate();
            if (transitionFixedDate <= this.cachedFixedDate) {
                return length - (d.getDayOfMonth() - 1);
            }
            return d.getDayOfMonth() - 1;
        }
        return length;
    }

    private static int getTransitionEraIndex(LocalGregorianCalendar.Date date) {
        int eraIndex = getEraIndex(date);
        CalendarDate transitionDate = eras[eraIndex].getSinceDate();
        if (transitionDate.getYear() == date.getNormalizedYear() && transitionDate.getMonth() == date.getMonth()) {
            return eraIndex;
        }
        if (eraIndex < eras.length - 1) {
            int eraIndex2 = eraIndex + 1;
            CalendarDate transitionDate2 = eras[eraIndex2].getSinceDate();
            if (transitionDate2.getYear() == date.getNormalizedYear() && transitionDate2.getMonth() == date.getMonth()) {
                return eraIndex2;
            }
            return -1;
        }
        return -1;
    }

    private boolean isTransitionYear(int normalizedYear) {
        for (int i = eras.length - 1; i > 0; i--) {
            int transitionYear = eras[i].getSinceDate().getYear();
            if (normalizedYear == transitionYear) {
                return true;
            }
            if (normalizedYear > transitionYear) {
                return $assertionsDisabled;
            }
        }
        return $assertionsDisabled;
    }

    private static int getEraIndex(LocalGregorianCalendar.Date date) {
        Era era = date.getEra();
        for (int i = eras.length - 1; i > 0; i--) {
            if (eras[i] == era) {
                return i;
            }
        }
        return 0;
    }

    private JapaneseImperialCalendar getNormalizedCalendar() {
        if (isFullyNormalized()) {
            return this;
        }
        JapaneseImperialCalendar jc = (JapaneseImperialCalendar) clone();
        jc.setLenient(true);
        jc.complete();
        return jc;
    }

    private void pinDayOfMonth(LocalGregorianCalendar.Date date) {
        int year = date.getYear();
        int dom = date.getDayOfMonth();
        if (year != getMinimum(1)) {
            date.setDayOfMonth(1);
            jcal.normalize(date);
            int monthLength = jcal.getMonthLength(date);
            if (dom > monthLength) {
                date.setDayOfMonth(monthLength);
            } else {
                date.setDayOfMonth(dom);
            }
            jcal.normalize(date);
            return;
        }
        LocalGregorianCalendar.Date d = jcal.getCalendarDate(Long.MIN_VALUE, getZone());
        LocalGregorianCalendar.Date realDate = jcal.getCalendarDate(this.time, getZone());
        long tod = realDate.getTimeOfDay();
        realDate.addYear(HttpURLConnection.HTTP_BAD_REQUEST);
        realDate.setMonth(date.getMonth());
        realDate.setDayOfMonth(1);
        jcal.normalize(realDate);
        int monthLength2 = jcal.getMonthLength(realDate);
        if (dom > monthLength2) {
            realDate.setDayOfMonth(monthLength2);
        } else if (dom < d.getDayOfMonth()) {
            realDate.setDayOfMonth(d.getDayOfMonth());
        } else {
            realDate.setDayOfMonth(dom);
        }
        if (realDate.getDayOfMonth() == d.getDayOfMonth() && tod < d.getTimeOfDay()) {
            realDate.setDayOfMonth(Math.min(dom + 1, monthLength2));
        }
        date.setDate(year, realDate.getMonth(), realDate.getDayOfMonth());
    }

    private static int getRolledValue(int value, int amount, int min, int max) {
        int range = (max - min) + 1;
        int n = value + (amount % range);
        if (n > max) {
            return n - range;
        }
        if (n < min) {
            return n + range;
        }
        return n;
    }

    private int internalGetEra() {
        return isSet(0) ? internalGet(0) : currentEra;
    }

    private void readObject(ObjectInputStream stream) throws IOException, ClassNotFoundException {
        stream.defaultReadObject();
        if (this.jdate == null) {
            this.jdate = jcal.newCalendarDate(getZone());
            this.cachedFixedDate = Long.MIN_VALUE;
        }
    }
}
