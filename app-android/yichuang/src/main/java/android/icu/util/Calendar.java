package android.icu.util;

import android.icu.impl.CalType;
import android.icu.impl.CalendarUtil;
import android.icu.impl.ICUCache;
import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.SimpleCache;
import android.icu.impl.SimpleFormatterImpl;
import android.icu.impl.SoftCache;
import android.icu.impl.locale.BaseLocale;
import android.icu.impl.number.RoundingUtils;
import android.icu.impl.units.UnitsData;
import android.icu.lang.UCharacter;
import android.icu.text.DateFormat;
import android.icu.text.DateFormatSymbols;
import android.icu.text.DateTimePatternGenerator;
import android.icu.text.SimpleDateFormat;
import android.icu.util.BasicTimeZone;
import android.icu.util.ULocale;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.MissingResourceException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class Calendar implements Serializable, Cloneable, Comparable<Calendar> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int AM = 0;
    public static final int AM_PM = 9;
    public static final int APRIL = 3;
    public static final int AUGUST = 7;
    public static final int DATE = 5;
    public static final int DAY_OF_MONTH = 5;
    public static final int DAY_OF_WEEK = 7;
    public static final int DAY_OF_WEEK_IN_MONTH = 8;
    public static final int DAY_OF_YEAR = 6;
    public static final int DECEMBER = 11;
    public static final int DOW_LOCAL = 18;
    public static final int DST_OFFSET = 16;
    protected static final int EPOCH_JULIAN_DAY = 2440588;
    public static final int ERA = 0;
    public static final int EXTENDED_YEAR = 19;
    public static final int FEBRUARY = 1;
    private static final int FIELD_DIFF_MAX_INT = Integer.MAX_VALUE;
    public static final int FRIDAY = 6;
    protected static final int GREATEST_MINIMUM = 1;
    public static final int HOUR = 10;
    public static final int HOUR_OF_DAY = 11;
    protected static final int INTERNALLY_SET = 1;
    public static final int IS_LEAP_MONTH = 22;
    public static final int JANUARY = 0;
    protected static final int JAN_1_1_JULIAN_DAY = 1721426;
    public static final int JULIAN_DAY = 20;
    public static final int JULY = 6;
    public static final int JUNE = 5;
    protected static final int LEAST_MAXIMUM = 2;
    public static final int MARCH = 2;
    protected static final int MAXIMUM = 3;

    @Deprecated
    protected static final int MAX_FIELD_COUNT = 32;
    private static final int MAX_HOURS = 548;
    protected static final int MAX_JULIAN = 2130706432;
    protected static final long MAX_MILLIS = 183882168921600000L;
    public static final int MAY = 4;
    public static final int MILLISECOND = 14;
    public static final int MILLISECONDS_IN_DAY = 21;
    protected static final int MINIMUM = 0;
    protected static final int MINIMUM_USER_STAMP = 2;
    public static final int MINUTE = 12;
    protected static final long MIN_MILLIS = -184303902528000000L;
    public static final int MONDAY = 2;
    public static final int MONTH = 2;
    public static final int NOVEMBER = 10;
    public static final int OCTOBER = 9;
    protected static final long ONE_DAY = 86400000;
    protected static final int ONE_HOUR = 3600000;
    protected static final int ONE_MINUTE = 60000;
    protected static final int ONE_SECOND = 1000;
    protected static final long ONE_WEEK = 604800000;
    public static final int ORDINAL_MONTH = 23;
    public static final int PM = 1;
    private static final char QUOTE = '\'';
    protected static final int RESOLVE_REMAP = 32;
    public static final int SATURDAY = 7;
    public static final int SECOND = 13;
    public static final int SEPTEMBER = 8;
    public static final int SUNDAY = 1;
    public static final int THURSDAY = 5;
    public static final int TUESDAY = 3;
    public static final int UNDECIMBER = 12;
    protected static final int UNSET = 0;
    public static final int WALLTIME_FIRST = 1;
    public static final int WALLTIME_LAST = 0;
    public static final int WALLTIME_NEXT_VALID = 2;
    public static final int WEDNESDAY = 4;

    @Deprecated
    public static final int WEEKDAY = 0;

    @Deprecated
    public static final int WEEKEND = 1;

    @Deprecated
    public static final int WEEKEND_CEASE = 3;

    @Deprecated
    public static final int WEEKEND_ONSET = 2;
    public static final int WEEK_OF_MONTH = 4;
    public static final int WEEK_OF_YEAR = 3;
    public static final int YEAR = 1;
    public static final int YEAR_WOY = 17;
    public static final int ZONE_OFFSET = 15;
    private static final long serialVersionUID = 6222646104888790989L;
    private ULocale actualLocale;
    private transient boolean areAllFieldsSet;
    private transient boolean areFieldsSet;
    private transient boolean areFieldsVirtuallySet;
    private transient int[] fields;
    private int firstDayOfWeek;
    private transient int gregorianDayOfMonth;
    private transient int gregorianDayOfYear;
    private transient int gregorianMonth;
    private transient int gregorianYear;
    private transient int internalSetMask;
    private transient boolean isTimeSet;
    private boolean lenient;
    private int minimalDaysInFirstWeek;
    private transient int nextStamp;
    private int repeatedWallTime;
    private int skippedWallTime;
    private transient int[] stamp;
    private long time;
    private ULocale validLocale;
    private int weekendCease;
    private int weekendCeaseMillis;
    private int weekendOnset;
    private int weekendOnsetMillis;
    private TimeZone zone;

    @Deprecated
    protected static final int BASE_FIELD_COUNT = 24;
    protected static final Date MIN_DATE = new Date(-184303902528000000L);
    protected static final Date MAX_DATE = new Date(183882168921600000L);
    private static int STAMP_MAX = 10000;
    private static String[] gTemporalMonthCodes = {"M01", "M02", "M03", "M04", "M05", "M06", "M07", "M08", "M09", "M10", "M11", "M12"};
    private static final ICUCache<String, PatternData> PATTERN_CACHE = new SimpleCache();
    private static final String[] DEFAULT_PATTERNS = {"HH:mm:ss z", "HH:mm:ss z", "HH:mm:ss", "HH:mm", "y MMMM d, EEEE", "y MMMM d", "y MMM d", "y-MM-dd", "{1} {0}", "{1} {0}", "{1} {0}", "{1} {0}", "{1} {0}"};
    private static final String[] DEFAULT_ATTIME_PATTERNS = {"{1} {0}", "{1} {0}", "{1} {0}", "{1} {0}"};
    private static final String[] TIME_SKELETONS = {"jmmsszzzz", "jmmssz", "jmmss", "jmm"};
    protected static final int MIN_JULIAN = -2130706432;
    private static final int[][] LIMITS = {new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[]{1, 1, 7, 7}, new int[0], new int[]{0, 0, 1, 1}, new int[]{0, 0, 11, 11}, new int[]{0, 0, 23, 23}, new int[]{0, 0, 59, 59}, new int[]{0, 0, 59, 59}, new int[]{0, 0, RoundingUtils.MAX_INT_FRAC_SIG, RoundingUtils.MAX_INT_FRAC_SIG}, new int[]{-86400000, -57600000, 43200000, 108000000}, new int[]{0, 0, 7200000, 7200000}, new int[0], new int[]{1, 1, 7, 7}, new int[0], new int[]{MIN_JULIAN, MIN_JULIAN, 2130706432, 2130706432}, new int[]{0, 0, 86399999, 86399999}, new int[]{0, 0, 1, 1}, new int[]{0, 0, 12, 12}};
    private static final WeekDataCache WEEK_DATA_CACHE = new WeekDataCache();
    static final int[][][] DATE_PRECEDENCE = {new int[][]{new int[]{5}, new int[]{3, 7}, new int[]{4, 7}, new int[]{8, 7}, new int[]{3, 18}, new int[]{4, 18}, new int[]{8, 18}, new int[]{6}, new int[]{37, 1}, new int[]{35, 17}}, new int[][]{new int[]{3}, new int[]{4}, new int[]{8}, new int[]{40, 7}, new int[]{40, 18}}};
    static final int[][][] DOW_PRECEDENCE = {new int[][]{new int[]{7}, new int[]{18}}};
    static final int[][][] MONTH_PRECEDENCE = {new int[][]{new int[]{2}, new int[]{23}}};
    private static final int[] FIND_ZONE_TRANSITION_TIME_UNITS = {3600000, 1800000, 60000, 1000};
    private static final int[][] GREGORIAN_MONTH_COUNT = {new int[]{31, 31, 0, 0}, new int[]{28, 29, 31, 31}, new int[]{31, 31, 59, 60}, new int[]{30, 30, 90, 91}, new int[]{31, 31, 120, 121}, new int[]{30, 30, 151, 152}, new int[]{31, 31, 181, 182}, new int[]{31, 31, UCharacter.UnicodeBlock.CHAKMA_ID, UCharacter.UnicodeBlock.MEETEI_MAYEK_EXTENSIONS_ID}, new int[]{30, 30, UCharacter.UnicodeBlock.PAHAWH_HMONG_ID, UCharacter.UnicodeBlock.PALMYRENE_ID}, new int[]{31, 31, UCharacter.UnicodeBlock.TANGUT_COMPONENTS_ID, UCharacter.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_F_ID}, new int[]{30, 30, UCharacter.UnicodeBlock.KHITAN_SMALL_SCRIPT_ID, UCharacter.UnicodeBlock.LISU_SUPPLEMENT_ID}, new int[]{31, 31, 334, 335}};
    private static final String[] FIELD_NAME = {"ERA", "YEAR", "MONTH", "WEEK_OF_YEAR", "WEEK_OF_MONTH", "DAY_OF_MONTH", "DAY_OF_YEAR", "DAY_OF_WEEK", "DAY_OF_WEEK_IN_MONTH", "AM_PM", "HOUR", "HOUR_OF_DAY", "MINUTE", "SECOND", "MILLISECOND", "ZONE_OFFSET", "DST_OFFSET", "YEAR_WOY", "DOW_LOCAL", "EXTENDED_YEAR", "JULIAN_DAY", "MILLISECONDS_IN_DAY", "IS_LEAP_MONTH", "ORDINAL_MONTH"};

    protected abstract int handleComputeMonthStart(int i, int i2, boolean z);

    protected abstract int handleGetExtendedYear();

    protected abstract int handleGetLimit(int i, int i2);

    protected Calendar() {
        this(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Calendar(TimeZone zone, Locale aLocale) {
        this(zone, ULocale.forLocale(aLocale));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        if (r3.equals("mon") != false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Calendar(android.icu.util.TimeZone r7, android.icu.util.ULocale r8) {
        /*
            r6 = this;
            r6.<init>()
            r0 = 1
            r6.lenient = r0
            r1 = 0
            r6.repeatedWallTime = r1
            r6.skippedWallTime = r1
            r2 = 2
            r6.nextStamp = r2
            r6.zone = r7
            java.lang.String r3 = getRegionForCalendar(r8)
            r6.setWeekData(r3)
            java.lang.String r3 = "fw"
            java.lang.String r3 = r8.getKeywordValue(r3)
            if (r3 == 0) goto L85
            int r4 = r3.hashCode()
            r5 = -1
            switch(r4) {
                case 101661: goto L63;
                case 108300: goto L5a;
                case 113638: goto L50;
                case 114252: goto L46;
                case 114817: goto L3c;
                case 115204: goto L32;
                case 117590: goto L28;
                default: goto L27;
            }
        L27:
            goto L6d
        L28:
            java.lang.String r0 = "wed"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L27
            r0 = 3
            goto L6e
        L32:
            java.lang.String r0 = "tue"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L27
            r0 = r2
            goto L6e
        L3c:
            java.lang.String r0 = "thu"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L27
            r0 = 4
            goto L6e
        L46:
            java.lang.String r0 = "sun"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L27
            r0 = r1
            goto L6e
        L50:
            java.lang.String r0 = "sat"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L27
            r0 = 6
            goto L6e
        L5a:
            java.lang.String r1 = "mon"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L27
            goto L6e
        L63:
            java.lang.String r0 = "fri"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L27
            r0 = 5
            goto L6e
        L6d:
            r0 = r5
        L6e:
            switch(r0) {
                case 0: goto L7f;
                case 1: goto L7d;
                case 2: goto L7b;
                case 3: goto L79;
                case 4: goto L77;
                case 5: goto L75;
                case 6: goto L73;
                default: goto L71;
            }
        L71:
            r0 = -1
            goto L80
        L73:
            r0 = 7
            goto L80
        L75:
            r0 = 6
            goto L80
        L77:
            r0 = 5
            goto L80
        L79:
            r0 = 4
            goto L80
        L7b:
            r0 = 3
            goto L80
        L7d:
            r0 = 2
            goto L80
        L7f:
            r0 = 1
        L80:
            if (r0 == r5) goto L85
            r6.setFirstDayOfWeek(r0)
        L85:
            r6.setCalendarLocale(r8)
            r6.initInternal()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.util.Calendar.<init>(android.icu.util.TimeZone, android.icu.util.ULocale):void");
    }

    private void setCalendarLocale(ULocale locale) {
        ULocale calLocale = locale;
        if (locale.getVariant().length() != 0 || locale.getKeywords() != null) {
            StringBuilder buf = new StringBuilder();
            buf.append(locale.getLanguage());
            String script = locale.getScript();
            if (script.length() > 0) {
                buf.append(BaseLocale.SEP).append(script);
            }
            String region = locale.getCountry();
            if (region.length() > 0) {
                buf.append(BaseLocale.SEP).append(region);
            }
            String calType = locale.getKeywordValue("calendar");
            if (calType != null) {
                buf.append("@calendar=").append(calType);
            }
            calLocale = new ULocale(buf.toString());
        }
        setLocale(calLocale, calLocale);
    }

    private void recalculateStamp() {
        this.nextStamp = 1;
        for (int j = 0; j < this.stamp.length; j++) {
            int currentValue = STAMP_MAX;
            int index = -1;
            for (int i = 0; i < this.stamp.length; i++) {
                if (this.stamp[i] > this.nextStamp && this.stamp[i] < currentValue) {
                    currentValue = this.stamp[i];
                    index = i;
                }
            }
            if (index < 0) {
                break;
            }
            int[] iArr = this.stamp;
            int i2 = this.nextStamp + 1;
            this.nextStamp = i2;
            iArr[index] = i2;
        }
        int currentValue2 = this.nextStamp;
        this.nextStamp = currentValue2 + 1;
    }

    private void initInternal() {
        this.fields = handleCreateFields();
        if (this.fields == null || this.fields.length < BASE_FIELD_COUNT || this.fields.length > 32) {
            throw new IllegalStateException("Invalid fields[]");
        }
        this.stamp = new int[this.fields.length];
        int mask = 13107303;
        for (int i = BASE_FIELD_COUNT; i < this.fields.length; i++) {
            mask |= 1 << i;
        }
        this.internalSetMask = mask;
    }

    public static Calendar getInstance() {
        return getInstanceInternal(null, null);
    }

    public static Calendar getInstance(TimeZone zone) {
        return getInstanceInternal(zone, null);
    }

    public static Calendar getInstance(Locale aLocale) {
        return getInstanceInternal(null, ULocale.forLocale(aLocale));
    }

    public static Calendar getInstance(ULocale locale) {
        return getInstanceInternal(null, locale);
    }

    public static Calendar getInstance(TimeZone zone, Locale aLocale) {
        return getInstanceInternal(zone, ULocale.forLocale(aLocale));
    }

    public static Calendar getInstance(TimeZone zone, ULocale locale) {
        return getInstanceInternal(zone, locale);
    }

    private static Calendar getInstanceInternal(TimeZone tz, ULocale locale) {
        if (locale == null) {
            locale = ULocale.getDefault(ULocale.Category.FORMAT);
        }
        if (tz == null) {
            tz = TimeZone.forULocaleOrDefault(locale);
        }
        Calendar cal = createInstance(locale);
        cal.setTimeZone(tz);
        cal.setTimeInMillis(System.currentTimeMillis());
        return cal;
    }

    private static String getRegionForCalendar(ULocale loc) {
        String region = ULocale.getRegionForSupplementalData(loc, true);
        if (region.length() == 0) {
            return UnitsData.Constants.DEFAULT_REGION;
        }
        return region;
    }

    private static CalType getCalendarTypeForLocale(ULocale l) {
        String s = CalendarUtil.getCalendarType(l);
        if (s != null) {
            String s2 = s.toLowerCase(Locale.ENGLISH);
            for (CalType type : CalType.values()) {
                if (s2.equals(type.getId())) {
                    return type;
                }
            }
            return null;
        }
        return null;
    }

    private static Calendar createInstance(ULocale locale) {
        TimeZone zone = TimeZone.forULocaleOrDefault(locale);
        CalType calType = getCalendarTypeForLocale(locale);
        if (calType == null) {
            calType = CalType.GREGORIAN;
        }
        switch (calType) {
            case GREGORIAN:
                return new GregorianCalendar(zone, locale);
            case ISO8601:
                Calendar cal = new GregorianCalendar(zone, locale);
                if (locale.getUnicodeLocaleType("fw") == null && locale.getUnicodeLocaleType("rg") == null) {
                    cal.setFirstDayOfWeek(2);
                }
                cal.setMinimalDaysInFirstWeek(4);
                return cal;
            case BUDDHIST:
                return new BuddhistCalendar(zone, locale);
            case CHINESE:
                return new ChineseCalendar(zone, locale);
            case COPTIC:
                return new CopticCalendar(zone, locale);
            case DANGI:
                return new DangiCalendar(zone, locale);
            case ETHIOPIC:
                return new EthiopicCalendar(zone, locale);
            case ETHIOPIC_AMETE_ALEM:
                Calendar cal2 = new EthiopicCalendar(zone, locale);
                ((EthiopicCalendar) cal2).setAmeteAlemEra(true);
                return cal2;
            case HEBREW:
                return new HebrewCalendar(zone, locale);
            case INDIAN:
                return new IndianCalendar(zone, locale);
            case ISLAMIC_CIVIL:
            case ISLAMIC_UMALQURA:
            case ISLAMIC_TBLA:
            case ISLAMIC_RGSA:
            case ISLAMIC:
                return new IslamicCalendar(zone, locale);
            case JAPANESE:
                return new JapaneseCalendar(zone, locale);
            case PERSIAN:
                return new PersianCalendar(zone, locale);
            case ROC:
                return new TaiwanCalendar(zone, locale);
            default:
                throw new IllegalArgumentException("Unknown calendar type");
        }
    }

    public static Locale[] getAvailableLocales() {
        return ICUResourceBundle.getAvailableLocales();
    }

    public static ULocale[] getAvailableULocales() {
        return ICUResourceBundle.getAvailableULocales();
    }

    public static final String[] getKeywordValuesForLocale(String key, ULocale locale, boolean commonlyUsed) {
        UResourceBundle order;
        String prefRegion = ULocale.getRegionForSupplementalData(locale, true);
        ArrayList<String> values = new ArrayList<>();
        UResourceBundle rb = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "supplementalData", ICUResourceBundle.ICU_DATA_CLASS_LOADER);
        UResourceBundle calPref = rb.get("calendarPreferenceData");
        try {
            order = calPref.get(prefRegion);
        } catch (MissingResourceException e) {
            order = calPref.get(UnitsData.Constants.DEFAULT_REGION);
        }
        String[] caltypes = order.getStringArray();
        if (commonlyUsed) {
            return caltypes;
        }
        for (String str : caltypes) {
            values.add(str);
        }
        for (CalType t : CalType.values()) {
            if (!values.contains(t.getId())) {
                values.add(t.getId());
            }
        }
        return (String[]) values.toArray(new String[values.size()]);
    }

    public final Date getTime() {
        return new Date(getTimeInMillis());
    }

    public final void setTime(Date date) {
        setTimeInMillis(date.getTime());
    }

    public long getTimeInMillis() {
        if (!this.isTimeSet) {
            updateTime();
        }
        return this.time;
    }

    public void setTimeInMillis(long millis) {
        if (millis > 183882168921600000L) {
            if (isLenient()) {
                millis = 183882168921600000L;
            } else {
                throw new IllegalArgumentException("millis value greater than upper bounds for a Calendar : " + millis);
            }
        } else if (millis < -184303902528000000L) {
            if (isLenient()) {
                millis = -184303902528000000L;
            } else {
                throw new IllegalArgumentException("millis value less than lower bounds for a Calendar : " + millis);
            }
        }
        this.time = millis;
        this.areAllFieldsSet = false;
        this.areFieldsSet = false;
        this.areFieldsVirtuallySet = true;
        this.isTimeSet = true;
        for (int i = 0; i < this.fields.length; i++) {
            int[] iArr = this.fields;
            this.stamp[i] = 0;
            iArr[i] = 0;
        }
    }

    public boolean inTemporalLeapYear() {
        return getActualMaximum(6) == 366;
    }

    public String getTemporalMonthCode() {
        int month = get(2);
        return gTemporalMonthCodes[month];
    }

    public void setTemporalMonthCode(String temporalMonth) {
        if (temporalMonth.length() == 3 && temporalMonth.charAt(0) == 'M') {
            for (int m = 0; m < gTemporalMonthCodes.length; m++) {
                if (temporalMonth.equals(gTemporalMonthCodes[m])) {
                    set(2, m);
                    set(22, 0);
                    return;
                }
            }
        }
        throw new IllegalArgumentException("Incorrect temporal Month code: " + temporalMonth);
    }

    public final int get(int field) {
        complete();
        return this.fields[field];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int internalGet(int field) {
        return this.fields[field];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int internalGet(int field, int defaultValue) {
        return this.stamp[field] > 0 ? this.fields[field] : defaultValue;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public int internalGetMonth() {
        if (resolveFields(MONTH_PRECEDENCE) == 2) {
            return internalGet(2);
        }
        return internalGet(23);
    }

    @Deprecated
    protected int internalGetMonth(int defaultValue) {
        if (resolveFields(MONTH_PRECEDENCE) == 2) {
            return internalGet(2, defaultValue);
        }
        return internalGet(23, defaultValue);
    }

    public final void set(int field, int value) {
        if (this.areFieldsVirtuallySet) {
            computeFields();
        }
        this.fields[field] = value;
        if (this.nextStamp == STAMP_MAX) {
            recalculateStamp();
        }
        int[] iArr = this.stamp;
        int i = this.nextStamp;
        this.nextStamp = i + 1;
        iArr[field] = i;
        this.areFieldsVirtuallySet = false;
        this.areFieldsSet = false;
        this.isTimeSet = false;
    }

    public final void set(int year, int month, int date) {
        set(1, year);
        set(2, month);
        set(5, date);
    }

    public final void set(int year, int month, int date, int hour, int minute) {
        set(1, year);
        set(2, month);
        set(5, date);
        set(11, hour);
        set(12, minute);
    }

    public final void set(int year, int month, int date, int hour, int minute, int second) {
        set(1, year);
        set(2, month);
        set(5, date);
        set(11, hour);
        set(12, minute);
        set(13, second);
    }

    private static int gregoYearFromIslamicStart(int year) {
        int shift;
        if (year >= 1397) {
            int cycle = (year - 1397) / 67;
            int offset = (year - 1397) % 67;
            shift = (cycle * 2) + (offset >= 33 ? 1 : 0);
        } else {
            int cycle2 = year - 1396;
            int offset2 = (-(year - 1396)) % 67;
            shift = (((cycle2 / 67) - 1) * 2) + (offset2 <= 33 ? 1 : 0);
        }
        int shift2 = year + 579;
        return shift2 - shift;
    }

    @Deprecated
    public final int getRelatedYear() {
        int year = get(19);
        CalType type = CalType.GREGORIAN;
        String typeString = getType();
        CalType[] values = CalType.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            CalType testType = values[i];
            if (!typeString.equals(testType.getId())) {
                i++;
            } else {
                type = testType;
                break;
            }
        }
        switch (type) {
            case CHINESE:
                return year - 2637;
            case COPTIC:
                return year + UCharacter.UnicodeBlock.GUNJALA_GONDI_ID;
            case DANGI:
                return year - 2333;
            case ETHIOPIC:
                return year + 8;
            case ETHIOPIC_AMETE_ALEM:
                return year - 5492;
            case HEBREW:
                return year - 3760;
            case INDIAN:
                return year + 79;
            case ISLAMIC_CIVIL:
            case ISLAMIC_UMALQURA:
            case ISLAMIC_TBLA:
            case ISLAMIC_RGSA:
            case ISLAMIC:
                return gregoYearFromIslamicStart(year);
            case JAPANESE:
            default:
                return year;
            case PERSIAN:
                return year + 622;
        }
    }

    private static int firstIslamicStartYearFromGrego(int year) {
        int shift;
        if (year >= 1977) {
            int cycle = (year - 1977) / 65;
            int offset = (year - 1977) % 65;
            shift = (cycle * 2) + (offset >= 32 ? 1 : 0);
        } else {
            int cycle2 = year - 1976;
            int offset2 = (-(year - 1976)) % 65;
            shift = (((cycle2 / 65) - 1) * 2) + (offset2 <= 32 ? 1 : 0);
        }
        int shift2 = year - 579;
        return shift2 + shift;
    }

    @Deprecated
    public final void setRelatedYear(int year) {
        CalType type = CalType.GREGORIAN;
        String typeString = getType();
        CalType[] values = CalType.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            CalType testType = values[i];
            if (!typeString.equals(testType.getId())) {
                i++;
            } else {
                type = testType;
                break;
            }
        }
        switch (type) {
            case CHINESE:
                year += 2637;
                break;
            case COPTIC:
                year -= 284;
                break;
            case DANGI:
                year += 2333;
                break;
            case ETHIOPIC:
                year -= 8;
                break;
            case ETHIOPIC_AMETE_ALEM:
                year += 5492;
                break;
            case HEBREW:
                year += 3760;
                break;
            case INDIAN:
                year -= 79;
                break;
            case ISLAMIC_CIVIL:
            case ISLAMIC_UMALQURA:
            case ISLAMIC_TBLA:
            case ISLAMIC_RGSA:
            case ISLAMIC:
                year = firstIslamicStartYearFromGrego(year);
                break;
            case PERSIAN:
                year -= 622;
                break;
        }
        set(19, year);
    }

    public final void clear() {
        for (int i = 0; i < this.fields.length; i++) {
            int[] iArr = this.fields;
            this.stamp[i] = 0;
            iArr[i] = 0;
        }
        this.areFieldsVirtuallySet = false;
        this.areAllFieldsSet = false;
        this.areFieldsSet = false;
        this.isTimeSet = false;
    }

    public final void clear(int field) {
        if (this.areFieldsVirtuallySet) {
            computeFields();
        }
        this.fields[field] = 0;
        this.stamp[field] = 0;
        if (field == 2) {
            this.fields[23] = 0;
            this.stamp[23] = 0;
        }
        if (field == 23) {
            this.fields[2] = 0;
            this.stamp[2] = 0;
        }
        this.areFieldsVirtuallySet = false;
        this.areAllFieldsSet = false;
        this.areFieldsSet = false;
        this.isTimeSet = false;
    }

    public final boolean isSet(int field) {
        return this.areFieldsVirtuallySet || this.stamp[field] != 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void complete() {
        if (!this.isTimeSet) {
            updateTime();
        }
        if (!this.areFieldsSet) {
            computeFields();
            this.areFieldsSet = true;
            this.areAllFieldsSet = true;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        Calendar that = (Calendar) obj;
        if (!isEquivalentTo(that) || getTimeInMillis() != that.getTime().getTime()) {
            return false;
        }
        return true;
    }

    public boolean isEquivalentTo(Calendar other) {
        return getClass() == other.getClass() && isLenient() == other.isLenient() && getFirstDayOfWeek() == other.getFirstDayOfWeek() && getMinimalDaysInFirstWeek() == other.getMinimalDaysInFirstWeek() && getTimeZone().equals(other.getTimeZone()) && getRepeatedWallTimeOption() == other.getRepeatedWallTimeOption() && getSkippedWallTimeOption() == other.getSkippedWallTimeOption();
    }

    public int hashCode() {
        boolean z = this.lenient;
        return (z ? 1 : 0) | (this.firstDayOfWeek << 1) | (this.minimalDaysInFirstWeek << 4) | (this.repeatedWallTime << 7) | (this.skippedWallTime << 9) | (this.zone.hashCode() << 11);
    }

    private long compare(Object that) {
        long thatMs;
        if (that instanceof Calendar) {
            thatMs = ((Calendar) that).getTimeInMillis();
        } else if (that instanceof Date) {
            thatMs = ((Date) that).getTime();
        } else {
            throw new IllegalArgumentException(that + "is not a Calendar or Date");
        }
        return getTimeInMillis() - thatMs;
    }

    public boolean before(Object when) {
        return compare(when) < 0;
    }

    public boolean after(Object when) {
        return compare(when) > 0;
    }

    public int getActualMaximum(int field) {
        switch (field) {
            case 0:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 20:
            case 21:
                int result = getMaximum(field);
                return result;
            case 1:
            case 2:
            case 3:
            case 4:
            case 8:
            case 17:
            case 19:
            case 22:
            default:
                int result2 = getActualHelper(field, getLeastMaximum(field), getMaximum(field));
                return result2;
            case 5:
                Calendar cal = (Calendar) clone();
                cal.setLenient(true);
                cal.prepareGetActual(field, false);
                int result3 = handleGetMonthLength(cal.get(19), cal.get(2));
                return result3;
            case 6:
                Calendar cal2 = (Calendar) clone();
                cal2.setLenient(true);
                cal2.prepareGetActual(field, false);
                int result4 = handleGetYearLength(cal2.get(19));
                return result4;
            case 23:
                if (inTemporalLeapYear()) {
                    int result5 = getMaximum(23);
                    return result5;
                }
                int result6 = getLeastMaximum(23);
                return result6;
        }
    }

    public int getActualMinimum(int field) {
        switch (field) {
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 20:
            case 21:
                int result = getMinimum(field);
                return result;
            case 8:
            case 17:
            case 19:
            default:
                int result2 = getActualHelper(field, getGreatestMinimum(field), getMinimum(field));
                return result2;
        }
    }

    protected void prepareGetActual(int field, boolean isMinimum) {
        set(21, 0);
        switch (field) {
            case 1:
            case 19:
                set(6, getGreatestMinimum(6));
                break;
            case 2:
                set(5, getGreatestMinimum(5));
                break;
            case 3:
            case 4:
                int dow = this.firstDayOfWeek;
                if (isMinimum && (dow = (dow + 6) % 7) < 1) {
                    dow += 7;
                }
                set(7, dow);
                break;
            case 8:
                set(5, 1);
                set(7, get(7));
                break;
            case 17:
                set(3, getGreatestMinimum(3));
                break;
        }
        set(field, getGreatestMinimum(field));
    }

    private int getActualHelper(int field, int startValue, int endValue) {
        if (startValue == endValue) {
            return startValue;
        }
        int delta = endValue > startValue ? 1 : -1;
        Calendar work = (Calendar) clone();
        work.complete();
        work.setLenient(true);
        work.prepareGetActual(field, delta < 0);
        work.set(field, startValue);
        if (work.get(field) != startValue && field != 4 && delta > 0) {
            return startValue;
        }
        int result = startValue;
        do {
            startValue += delta;
            work.add(field, delta);
            if (work.get(field) != startValue) {
                break;
            }
            result = startValue;
        } while (startValue != endValue);
        return result;
    }

    public final void roll(int field, boolean up) {
        roll(field, up ? 1 : -1);
    }

    public void roll(int field, int amount) {
        int start;
        int start2;
        int amount2 = amount;
        if (amount2 == 0) {
            return;
        }
        complete();
        switch (field) {
            case 0:
            case 5:
            case 9:
            case 12:
            case 13:
            case 14:
            case 21:
                int min = getActualMinimum(field);
                int gap = (getActualMaximum(field) - min) + 1;
                int value = ((internalGet(field) + amount2) - min) % gap;
                if (value < 0) {
                    value += gap;
                }
                set(field, value + min);
                return;
            case 1:
            case 17:
                int era = get(0);
                if (era == 0 && isEra0CountingBackward()) {
                    amount2 = -amount2;
                }
                int newYear = internalGet(field) + amount2;
                if (era > 0 || newYear >= 1) {
                    int maxYear = getActualMaximum(field);
                    if (maxYear < 32768) {
                        if (newYear < 1) {
                            newYear = maxYear - ((-newYear) % maxYear);
                        } else if (newYear > maxYear) {
                            newYear = ((newYear - 1) % maxYear) + 1;
                        }
                    } else if (newYear < 1) {
                        newYear = 1;
                    }
                } else if (era == 0 && isEra0CountingBackward()) {
                    newYear = 1;
                }
                set(field, newYear);
                pinField(2);
                pinField(5);
                return;
            case 2:
            case 23:
                int max = getActualMaximum(2);
                int mon = (internalGetMonth() + amount2) % (max + 1);
                if (mon < 0) {
                    mon += max + 1;
                }
                set(2, mon);
                pinField(5);
                return;
            case 3:
                int dow = internalGet(7) - getFirstDayOfWeek();
                if (dow < 0) {
                    dow += 7;
                }
                int fdy = ((dow - internalGet(6)) + 1) % 7;
                if (fdy < 0) {
                    fdy += 7;
                }
                if (7 - fdy < getMinimalDaysInFirstWeek()) {
                    start = 8 - fdy;
                } else {
                    start = 1 - fdy;
                }
                int yearLen = getActualMaximum(6);
                int ldy = ((yearLen - internalGet(6)) + dow) % 7;
                int limit = (yearLen + 7) - ldy;
                int gap2 = limit - start;
                int day_of_year = ((internalGet(6) + (amount2 * 7)) - start) % gap2;
                if (day_of_year < 0) {
                    day_of_year += gap2;
                }
                int day_of_year2 = day_of_year + start;
                if (day_of_year2 < 1) {
                    day_of_year2 = 1;
                }
                if (day_of_year2 > yearLen) {
                    day_of_year2 = yearLen;
                }
                set(6, day_of_year2);
                clear(2);
                clear(23);
                return;
            case 4:
                int dow2 = internalGet(7) - getFirstDayOfWeek();
                if (dow2 < 0) {
                    dow2 += 7;
                }
                int fdm = ((dow2 - internalGet(5)) + 1) % 7;
                if (fdm < 0) {
                    fdm += 7;
                }
                if (7 - fdm < getMinimalDaysInFirstWeek()) {
                    start2 = 8 - fdm;
                } else {
                    start2 = 1 - fdm;
                }
                int monthLen = getActualMaximum(5);
                int ldm = ((monthLen - internalGet(5)) + dow2) % 7;
                int limit2 = (monthLen + 7) - ldm;
                int gap3 = limit2 - start2;
                int day_of_month = ((internalGet(5) + (amount2 * 7)) - start2) % gap3;
                if (day_of_month < 0) {
                    day_of_month += gap3;
                }
                int day_of_month2 = day_of_month + start2;
                if (day_of_month2 < 1) {
                    day_of_month2 = 1;
                }
                if (day_of_month2 > monthLen) {
                    day_of_month2 = monthLen;
                }
                set(5, day_of_month2);
                return;
            case 6:
                long delta = amount2 * 86400000;
                long min2 = this.time - ((internalGet(6) - 1) * 86400000);
                int yearLength = getActualMaximum(6);
                this.time = ((this.time + delta) - min2) % (yearLength * 86400000);
                if (this.time < 0) {
                    this.time += yearLength * 86400000;
                }
                setTimeInMillis(this.time + min2);
                return;
            case 7:
            case 18:
                long delta2 = amount2 * 86400000;
                int leadDays = internalGet(field) - (field == 7 ? getFirstDayOfWeek() : 1);
                if (leadDays < 0) {
                    leadDays += 7;
                }
                long min22 = this.time - (leadDays * 86400000);
                this.time = ((this.time + delta2) - min22) % ONE_WEEK;
                if (this.time < 0) {
                    this.time += ONE_WEEK;
                }
                setTimeInMillis(this.time + min22);
                return;
            case 8:
                long delta3 = amount2 * ONE_WEEK;
                int preWeeks = (internalGet(5) - 1) / 7;
                int postWeeks = (getActualMaximum(5) - internalGet(5)) / 7;
                long min23 = this.time - (preWeeks * ONE_WEEK);
                long gap22 = (preWeeks + postWeeks + 1) * ONE_WEEK;
                this.time = ((this.time + delta3) - min23) % gap22;
                if (this.time < 0) {
                    this.time += gap22;
                }
                setTimeInMillis(this.time + min23);
                return;
            case 10:
            case 11:
                long start3 = getTimeInMillis();
                int oldHour = internalGet(field);
                int max2 = getMaximum(field);
                int newHour = (oldHour + amount2) % (max2 + 1);
                if (newHour < 0) {
                    newHour += max2 + 1;
                }
                setTimeInMillis(((newHour - oldHour) * 3600000) + start3);
                return;
            case 15:
            case 16:
            case 22:
            default:
                throw new IllegalArgumentException("Calendar.roll(" + fieldName(field) + ") not supported");
            case 19:
                set(field, internalGet(field) + amount2);
                pinField(2);
                pinField(5);
                return;
            case 20:
                set(field, internalGet(field) + amount2);
                return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x000f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0125 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void add(int r23, int r24) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.util.Calendar.add(int, int):void");
    }

    public String getDisplayName(Locale loc) {
        return getClass().getName();
    }

    public String getDisplayName(ULocale loc) {
        return getClass().getName();
    }

    @Override // java.lang.Comparable
    public int compareTo(Calendar that) {
        long v = getTimeInMillis() - that.getTimeInMillis();
        if (v < 0) {
            return -1;
        }
        return v > 0 ? 1 : 0;
    }

    public DateFormat getDateTimeFormat(int dateStyle, int timeStyle, Locale loc) {
        return formatHelper(this, ULocale.forLocale(loc), dateStyle, timeStyle);
    }

    public DateFormat getDateTimeFormat(int dateStyle, int timeStyle, ULocale loc) {
        return formatHelper(this, loc, dateStyle, timeStyle);
    }

    protected DateFormat handleGetDateFormat(String pattern, Locale locale) {
        return handleGetDateFormat(pattern, (String) null, ULocale.forLocale(locale));
    }

    protected DateFormat handleGetDateFormat(String pattern, String override, Locale locale) {
        return handleGetDateFormat(pattern, override, ULocale.forLocale(locale));
    }

    protected DateFormat handleGetDateFormat(String pattern, ULocale locale) {
        return handleGetDateFormat(pattern, (String) null, locale);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DateFormat handleGetDateFormat(String pattern, String override, ULocale locale) {
        FormatConfiguration fmtConfig = new FormatConfiguration();
        fmtConfig.pattern = pattern;
        fmtConfig.override = override;
        fmtConfig.formatData = new DateFormatSymbols(this, locale);
        fmtConfig.loc = locale;
        fmtConfig.cal = this;
        return SimpleDateFormat.getInstance(fmtConfig);
    }

    private static DateFormat formatHelper(Calendar cal, ULocale loc, int dateStyle, int timeStyle) {
        String pattern;
        if (timeStyle < -1 || timeStyle > 3) {
            throw new IllegalArgumentException("Illegal time style " + timeStyle);
        }
        if (dateStyle < -1 || dateStyle > 3) {
            throw new IllegalArgumentException("Illegal date style " + dateStyle);
        }
        PatternData patternData = PatternData.make(cal, loc);
        String override = null;
        if (timeStyle >= 0 && dateStyle >= 0) {
            pattern = SimpleFormatterImpl.formatRawPattern(patternData.getDateAtTimePattern(dateStyle), 2, 2, patternData.patterns[timeStyle], patternData.patterns[dateStyle + 4]);
            if (patternData.overrides != null) {
                String dateOverride = patternData.overrides[dateStyle + 4];
                String timeOverride = patternData.overrides[timeStyle];
                override = mergeOverrideStrings(patternData.patterns[dateStyle + 4], patternData.patterns[timeStyle], dateOverride, timeOverride);
            }
        } else if (timeStyle >= 0) {
            pattern = patternData.patterns[timeStyle];
            if (patternData.overrides != null) {
                override = patternData.overrides[timeStyle];
            }
        } else if (dateStyle >= 0) {
            pattern = patternData.patterns[dateStyle + 4];
            if (patternData.overrides != null) {
                override = patternData.overrides[dateStyle + 4];
            }
        } else {
            throw new IllegalArgumentException("No date or time style specified");
        }
        DateFormat result = cal.handleGetDateFormat(pattern, override, loc);
        result.setCalendar(cal);
        return result;
    }

    public static String getDateTimeFormatString(ULocale loc, String calType, int dateStyle, int timeStyle) {
        if (timeStyle < -1 || timeStyle > 3) {
            throw new IllegalArgumentException("Illegal time style " + timeStyle);
        }
        if (dateStyle < -1 || dateStyle > 3) {
            throw new IllegalArgumentException("Illegal date style " + dateStyle);
        }
        PatternData patternData = PatternData.make(loc, calType);
        if (timeStyle >= 0 && dateStyle >= 0) {
            String pattern = SimpleFormatterImpl.formatRawPattern(patternData.getDateAtTimePattern(dateStyle), 2, 2, patternData.patterns[timeStyle], patternData.patterns[dateStyle + 4]);
            return pattern;
        }
        if (timeStyle >= 0) {
            String pattern2 = patternData.patterns[timeStyle];
            return pattern2;
        }
        if (dateStyle >= 0) {
            String pattern3 = patternData.patterns[dateStyle + 4];
            return pattern3;
        }
        throw new IllegalArgumentException("No date or time style specified");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class PatternData {
        private String[] atTimePatterns;
        private String[] overrides;
        private String[] patterns;

        public PatternData(String[] patterns, String[] overrides, String[] atTimePatterns) {
            this.patterns = patterns;
            this.overrides = overrides;
            this.atTimePatterns = atTimePatterns;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getDateTimePattern(int dateStyle) {
            int glueIndex = this.patterns.length >= 13 ? 8 + dateStyle + 1 : 8;
            String dateTimePattern = this.patterns[glueIndex];
            return dateTimePattern;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getDateAtTimePattern(int dateStyle) {
            if (this.atTimePatterns != null && this.atTimePatterns.length >= 4) {
                String dateTimePattern = this.atTimePatterns[dateStyle];
                return dateTimePattern;
            }
            String dateTimePattern2 = getDateTimePattern(dateStyle);
            return dateTimePattern2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static PatternData make(Calendar cal, ULocale loc) {
            return make(loc, cal.getType());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static PatternData make(ULocale loc, String calType) {
            String key = loc.getBaseName() + "+" + calType;
            PatternData patternData = null;
            boolean hasHourCycleKeywords = (loc.getKeywordValue("rg") == null && loc.getKeywordValue("hours") == null) ? false : true;
            if (!hasHourCycleKeywords) {
                patternData = (PatternData) Calendar.PATTERN_CACHE.get(key);
            }
            if (patternData == null) {
                try {
                    patternData = Calendar.getPatternData(loc, calType);
                } catch (MissingResourceException e) {
                    patternData = new PatternData(Calendar.DEFAULT_PATTERNS, null, Calendar.DEFAULT_ATTIME_PATTERNS);
                }
                if (!hasHourCycleKeywords) {
                    Calendar.PATTERN_CACHE.put(key, patternData);
                }
            }
            return patternData;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PatternData getPatternData(ULocale locale, String calType) {
        ULocale baseLoc;
        ULocale validLoc;
        ICUResourceBundle rb = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, locale);
        ICUResourceBundle dtPatternsRb = rb.findWithFallback("calendar/" + calType + "/DateTimePatterns");
        if (dtPatternsRb == null) {
            dtPatternsRb = rb.getWithFallback("calendar/gregorian/DateTimePatterns");
        }
        int patternsSize = dtPatternsRb.getSize();
        String[] dateTimePatterns = new String[patternsSize];
        String[] dateTimePatternsOverrides = new String[patternsSize];
        int i = 0;
        boolean useDTPG = false;
        if (locale.getKeywordValue("rg") != null || locale.getKeywordValue("hours") != null) {
            useDTPG = true;
        } else {
            String baseLocID = locale.getBaseName();
            if (!baseLocID.isEmpty() && !baseLocID.equals("und") && (validLoc = ULocale.addLikelySubtags(dtPatternsRb.getULocale())) != (baseLoc = new ULocale(baseLocID))) {
                String baseReg = baseLoc.getCountry();
                if ((!baseReg.isEmpty() && !baseReg.equals(validLoc.getCountry())) || !baseLoc.getLanguage().equals(validLoc.getLanguage())) {
                    useDTPG = true;
                }
            }
        }
        if (useDTPG) {
            DateTimePatternGenerator dtpg = DateTimePatternGenerator.getInstanceNoStdPat(locale);
            while (i < TIME_SKELETONS.length) {
                dateTimePatterns[i] = dtpg.getBestPattern(TIME_SKELETONS[i]);
                i++;
            }
        }
        while (i < patternsSize) {
            ICUResourceBundle concatenationPatternRb = (ICUResourceBundle) dtPatternsRb.get(i);
            switch (concatenationPatternRb.getType()) {
                case 0:
                    dateTimePatterns[i] = concatenationPatternRb.getString();
                    break;
                case 8:
                    dateTimePatterns[i] = concatenationPatternRb.getString(0);
                    dateTimePatternsOverrides[i] = concatenationPatternRb.getString(1);
                    break;
            }
            i++;
        }
        ICUResourceBundle dtPatternsRb2 = rb.findWithFallback("calendar/" + calType + "/DateTimePatterns%atTime");
        if (dtPatternsRb2 == null) {
            dtPatternsRb2 = rb.findWithFallback("calendar/gregorian/DateTimePatterns%atTime");
        }
        String[] atTimePatterns = null;
        if (dtPatternsRb2 != null) {
            int patternsSize2 = dtPatternsRb2.getSize();
            atTimePatterns = new String[patternsSize2];
            if (patternsSize2 >= 4) {
                for (int i2 = 0; i2 < 4; i2++) {
                    ICUResourceBundle concatenationPatternRb2 = (ICUResourceBundle) dtPatternsRb2.get(i2);
                    if (concatenationPatternRb2.getType() == 0) {
                        atTimePatterns[i2] = concatenationPatternRb2.getString();
                    }
                }
            }
        }
        return new PatternData(dateTimePatterns, dateTimePatternsOverrides, atTimePatterns);
    }

    @Deprecated
    public static String getDateTimePattern(Calendar cal, ULocale uLocale, int dateStyle) {
        PatternData patternData = PatternData.make(cal, uLocale);
        return patternData.getDateTimePattern(dateStyle);
    }

    @Deprecated
    public static String getDateAtTimePattern(Calendar cal, ULocale uLocale, int dateStyle) {
        PatternData patternData = PatternData.make(cal, uLocale);
        return patternData.getDateAtTimePattern(dateStyle);
    }

    private static String mergeOverrideStrings(String datePattern, String timePattern, String dateOverride, String timeOverride) {
        if (dateOverride == null && timeOverride == null) {
            return null;
        }
        if (dateOverride == null) {
            return expandOverride(timePattern, timeOverride);
        }
        if (timeOverride == null) {
            return expandOverride(datePattern, dateOverride);
        }
        if (dateOverride.equals(timeOverride)) {
            return dateOverride;
        }
        return expandOverride(datePattern, dateOverride) + ";" + expandOverride(timePattern, timeOverride);
    }

    private static String expandOverride(String pattern, String override) {
        if (override.indexOf(61) >= 0) {
            return override;
        }
        boolean inQuotes = false;
        char prevChar = ' ';
        StringBuilder result = new StringBuilder();
        StringCharacterIterator it = new StringCharacterIterator(pattern);
        for (char c = it.first(); c != 65535; c = it.next()) {
            if (c == '\'') {
                inQuotes = !inQuotes;
            } else if (!inQuotes && c != prevChar) {
                if (result.length() > 0) {
                    result.append(";");
                }
                result.append(c);
                result.append("=");
                result.append(override);
            }
            prevChar = c;
        }
        return result.toString();
    }

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class FormatConfiguration {
        private Calendar cal;
        private DateFormatSymbols formatData;
        private ULocale loc;
        private String override;
        private String pattern;

        private FormatConfiguration() {
        }

        @Deprecated
        public String getPatternString() {
            return this.pattern;
        }

        @Deprecated
        public String getOverrideString() {
            return this.override;
        }

        @Deprecated
        public Calendar getCalendar() {
            return this.cal;
        }

        @Deprecated
        public ULocale getLocale() {
            return this.loc;
        }

        @Deprecated
        public DateFormatSymbols getDateFormatSymbols() {
            return this.formatData;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void pinField(int field) {
        int max = getActualMaximum(field);
        int min = getActualMinimum(field);
        if (this.fields[field] > max) {
            set(field, max);
        } else if (this.fields[field] < min) {
            set(field, min);
        }
    }

    @Deprecated
    protected boolean isEra0CountingBackward() {
        return false;
    }

    protected int weekNumber(int desiredDay, int dayOfPeriod, int dayOfWeek) {
        int periodStartDayOfWeek = (((dayOfWeek - getFirstDayOfWeek()) - dayOfPeriod) + 1) % 7;
        if (periodStartDayOfWeek < 0) {
            periodStartDayOfWeek += 7;
        }
        int weekNo = ((desiredDay + periodStartDayOfWeek) - 1) / 7;
        return 7 - periodStartDayOfWeek >= getMinimalDaysInFirstWeek() ? weekNo + 1 : weekNo;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int weekNumber(int dayOfPeriod, int dayOfWeek) {
        return weekNumber(dayOfPeriod, dayOfPeriod, dayOfWeek);
    }

    public int fieldDifference(Date when, int field) {
        int min = 0;
        long startMs = getTimeInMillis();
        long targetMs = when.getTime();
        if (startMs < targetMs) {
            int max = 1;
            while (true) {
                setTimeInMillis(startMs);
                add(field, max);
                long ms = getTimeInMillis();
                if (ms == targetMs) {
                    return max;
                }
                if (ms <= targetMs) {
                    if (max < Integer.MAX_VALUE) {
                        min = max;
                        max <<= 1;
                        if (max < 0) {
                            max = Integer.MAX_VALUE;
                        }
                    } else {
                        throw new RuntimeException();
                    }
                } else {
                    while (max - min > 1) {
                        int t = ((max - min) / 2) + min;
                        setTimeInMillis(startMs);
                        add(field, t);
                        long ms2 = getTimeInMillis();
                        if (ms2 == targetMs) {
                            return t;
                        }
                        if (ms2 > targetMs) {
                            max = t;
                        } else {
                            min = t;
                        }
                    }
                }
            }
        } else if (startMs > targetMs) {
            int max2 = -1;
            do {
                setTimeInMillis(startMs);
                add(field, max2);
                long ms3 = getTimeInMillis();
                if (ms3 == targetMs) {
                    return max2;
                }
                if (ms3 >= targetMs) {
                    min = max2;
                    max2 <<= 1;
                } else {
                    while (min - max2 > 1) {
                        int t2 = ((max2 - min) / 2) + min;
                        setTimeInMillis(startMs);
                        add(field, t2);
                        long ms4 = getTimeInMillis();
                        if (ms4 == targetMs) {
                            return t2;
                        }
                        if (ms4 < targetMs) {
                            max2 = t2;
                        } else {
                            min = t2;
                        }
                    }
                }
            } while (max2 != 0);
            throw new RuntimeException();
        }
        setTimeInMillis(startMs);
        add(field, min);
        return min;
    }

    public void setTimeZone(TimeZone value) {
        this.zone = value;
        this.areFieldsSet = false;
    }

    public TimeZone getTimeZone() {
        return this.zone;
    }

    public void setLenient(boolean lenient) {
        this.lenient = lenient;
    }

    public boolean isLenient() {
        return this.lenient;
    }

    public void setRepeatedWallTimeOption(int option) {
        if (option != 0 && option != 1) {
            throw new IllegalArgumentException("Illegal repeated wall time option - " + option);
        }
        this.repeatedWallTime = option;
    }

    public int getRepeatedWallTimeOption() {
        return this.repeatedWallTime;
    }

    public void setSkippedWallTimeOption(int option) {
        if (option != 0 && option != 1 && option != 2) {
            throw new IllegalArgumentException("Illegal skipped wall time option - " + option);
        }
        this.skippedWallTime = option;
    }

    public int getSkippedWallTimeOption() {
        return this.skippedWallTime;
    }

    public void setFirstDayOfWeek(int value) {
        if (this.firstDayOfWeek != value) {
            if (value < 1 || value > 7) {
                throw new IllegalArgumentException("Invalid day of week");
            }
            this.firstDayOfWeek = value;
            this.areFieldsSet = false;
        }
    }

    public int getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    public void setMinimalDaysInFirstWeek(int value) {
        if (value < 1) {
            value = 1;
        } else if (value > 7) {
            value = 7;
        }
        if (this.minimalDaysInFirstWeek != value) {
            this.minimalDaysInFirstWeek = value;
            this.areFieldsSet = false;
        }
    }

    public int getMinimalDaysInFirstWeek() {
        return this.minimalDaysInFirstWeek;
    }

    protected int getLimit(int field, int limitType) {
        switch (field) {
            case 4:
                if (limitType == 0) {
                    return getMinimalDaysInFirstWeek() == 1 ? 1 : 0;
                }
                if (limitType == 1) {
                    return 1;
                }
                int minDaysInFirst = getMinimalDaysInFirstWeek();
                int daysInMonth = handleGetLimit(5, limitType);
                if (limitType == 2) {
                    int limit = ((7 - minDaysInFirst) + daysInMonth) / 7;
                    return limit;
                }
                int limit2 = daysInMonth + 6;
                return (limit2 + (7 - minDaysInFirst)) / 7;
            case 5:
            case 6:
            case 8:
            case 17:
            case 19:
            default:
                return handleGetLimit(field, limitType);
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 20:
            case 21:
            case 22:
                return LIMITS[field][limitType];
        }
    }

    public final int getMinimum(int field) {
        return getLimit(field, 0);
    }

    public final int getMaximum(int field) {
        return getLimit(field, 3);
    }

    public final int getGreatestMinimum(int field) {
        return getLimit(field, 1);
    }

    public final int getLeastMaximum(int field) {
        return getLimit(field, 2);
    }

    @Deprecated
    public int getDayOfWeekType(int dayOfWeek) {
        if (dayOfWeek < 1 || dayOfWeek > 7) {
            throw new IllegalArgumentException("Invalid day of week");
        }
        if (this.weekendOnset == this.weekendCease) {
            if (dayOfWeek != this.weekendOnset) {
                return 0;
            }
            return this.weekendOnsetMillis == 0 ? 1 : 2;
        }
        if (this.weekendOnset < this.weekendCease) {
            if (dayOfWeek < this.weekendOnset || dayOfWeek > this.weekendCease) {
                return 0;
            }
        } else if (dayOfWeek > this.weekendCease && dayOfWeek < this.weekendOnset) {
            return 0;
        }
        return dayOfWeek == this.weekendOnset ? this.weekendOnsetMillis == 0 ? 1 : 2 : (dayOfWeek != this.weekendCease || this.weekendCeaseMillis >= 86400000) ? 1 : 3;
    }

    @Deprecated
    public int getWeekendTransition(int dayOfWeek) {
        if (dayOfWeek == this.weekendOnset) {
            return this.weekendOnsetMillis;
        }
        if (dayOfWeek == this.weekendCease) {
            return this.weekendCeaseMillis;
        }
        throw new IllegalArgumentException("Not weekend transition day");
    }

    public boolean isWeekend(Date date) {
        setTime(date);
        return isWeekend();
    }

    public boolean isWeekend() {
        int dow = get(7);
        int dowt = getDayOfWeekType(dow);
        switch (dowt) {
            case 0:
                return false;
            case 1:
                return true;
            default:
                int millisInDay = internalGet(14) + ((internalGet(13) + ((internalGet(12) + (internalGet(11) * 60)) * 60)) * 1000);
                int transition = getWeekendTransition(dow);
                return dowt == 2 ? millisInDay >= transition : millisInDay < transition;
        }
    }

    public Object clone() {
        try {
            Calendar other = (Calendar) super.clone();
            other.fields = new int[this.fields.length];
            other.stamp = new int[this.fields.length];
            System.arraycopy(this.fields, 0, other.fields, 0, this.fields.length);
            System.arraycopy(this.stamp, 0, other.stamp, 0, this.fields.length);
            other.zone = (TimeZone) this.zone.clone();
            return other;
        } catch (CloneNotSupportedException e) {
            throw new ICUCloneNotSupportedException(e);
        }
    }

    public String toString() {
        StringBuilder buffer = new StringBuilder();
        buffer.append(getClass().getName());
        buffer.append("[time=");
        buffer.append(this.isTimeSet ? String.valueOf(this.time) : "?");
        buffer.append(",areFieldsSet=");
        buffer.append(this.areFieldsSet);
        buffer.append(",areAllFieldsSet=");
        buffer.append(this.areAllFieldsSet);
        buffer.append(",lenient=");
        buffer.append(this.lenient);
        buffer.append(",zone=");
        buffer.append(this.zone);
        buffer.append(",firstDayOfWeek=");
        buffer.append(this.firstDayOfWeek);
        buffer.append(",minimalDaysInFirstWeek=");
        buffer.append(this.minimalDaysInFirstWeek);
        buffer.append(",repeatedWallTime=");
        buffer.append(this.repeatedWallTime);
        buffer.append(",skippedWallTime=");
        buffer.append(this.skippedWallTime);
        for (int i = 0; i < this.fields.length; i++) {
            buffer.append(',').append(fieldName(i)).append('=');
            buffer.append(isSet(i) ? String.valueOf(this.fields[i]) : "?");
        }
        buffer.append(']');
        return buffer.toString();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class WeekData {
        public final int firstDayOfWeek;
        public final int minimalDaysInFirstWeek;
        public final int weekendCease;
        public final int weekendCeaseMillis;
        public final int weekendOnset;
        public final int weekendOnsetMillis;

        public WeekData(int fdow, int mdifw, int weekendOnset, int weekendOnsetMillis, int weekendCease, int weekendCeaseMillis) {
            this.firstDayOfWeek = fdow;
            this.minimalDaysInFirstWeek = mdifw;
            this.weekendOnset = weekendOnset;
            this.weekendOnsetMillis = weekendOnsetMillis;
            this.weekendCease = weekendCease;
            this.weekendCeaseMillis = weekendCeaseMillis;
        }

        public int hashCode() {
            return (((((((((this.firstDayOfWeek * 37) + this.minimalDaysInFirstWeek) * 37) + this.weekendOnset) * 37) + this.weekendOnsetMillis) * 37) + this.weekendCease) * 37) + this.weekendCeaseMillis;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WeekData)) {
                return false;
            }
            WeekData that = (WeekData) other;
            return this.firstDayOfWeek == that.firstDayOfWeek && this.minimalDaysInFirstWeek == that.minimalDaysInFirstWeek && this.weekendOnset == that.weekendOnset && this.weekendOnsetMillis == that.weekendOnsetMillis && this.weekendCease == that.weekendCease && this.weekendCeaseMillis == that.weekendCeaseMillis;
        }

        public String toString() {
            return "{" + this.firstDayOfWeek + ", " + this.minimalDaysInFirstWeek + ", " + this.weekendOnset + ", " + this.weekendOnsetMillis + ", " + this.weekendCease + ", " + this.weekendCeaseMillis + "}";
        }
    }

    public static WeekData getWeekDataForRegion(String region) {
        return WEEK_DATA_CACHE.createInstance(region, region);
    }

    public WeekData getWeekData() {
        return new WeekData(this.firstDayOfWeek, this.minimalDaysInFirstWeek, this.weekendOnset, this.weekendOnsetMillis, this.weekendCease, this.weekendCeaseMillis);
    }

    public Calendar setWeekData(WeekData wdata) {
        setFirstDayOfWeek(wdata.firstDayOfWeek);
        setMinimalDaysInFirstWeek(wdata.minimalDaysInFirstWeek);
        this.weekendOnset = wdata.weekendOnset;
        this.weekendOnsetMillis = wdata.weekendOnsetMillis;
        this.weekendCease = wdata.weekendCease;
        this.weekendCeaseMillis = wdata.weekendCeaseMillis;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static WeekData getWeekDataForRegionInternal(String region) {
        UResourceBundle weekDataBundle;
        if (region == null) {
            region = UnitsData.Constants.DEFAULT_REGION;
        }
        UResourceBundle rb = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "supplementalData", ICUResourceBundle.ICU_DATA_CLASS_LOADER);
        UResourceBundle weekDataInfo = rb.get("weekData");
        try {
            weekDataBundle = weekDataInfo.get(region);
        } catch (MissingResourceException mre) {
            if (!region.equals(UnitsData.Constants.DEFAULT_REGION)) {
                weekDataBundle = weekDataInfo.get(UnitsData.Constants.DEFAULT_REGION);
            } else {
                throw mre;
            }
        }
        int[] wdi = weekDataBundle.getIntVector();
        return new WeekData(wdi[0], wdi[1], wdi[2], wdi[3], wdi[4], wdi[5]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class WeekDataCache extends SoftCache<String, WeekData, String> {
        private WeekDataCache() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.icu.impl.CacheBase
        public WeekData createInstance(String key, String data) {
            return Calendar.getWeekDataForRegionInternal(key);
        }
    }

    private void setWeekData(String region) {
        if (region == null) {
            region = UnitsData.Constants.DEFAULT_REGION;
        }
        WeekData wdata = WEEK_DATA_CACHE.getInstance(region, region);
        setWeekData(wdata);
    }

    private void updateTime() {
        computeTime();
        if (isLenient() || !this.areAllFieldsSet) {
            this.areFieldsSet = false;
        }
        this.isTimeSet = true;
        this.areFieldsVirtuallySet = false;
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        if (!this.isTimeSet) {
            try {
                updateTime();
            } catch (IllegalArgumentException e) {
            }
        }
        stream.defaultWriteObject();
    }

    private void readObject(ObjectInputStream stream) throws IOException, ClassNotFoundException {
        stream.defaultReadObject();
        initInternal();
        this.isTimeSet = true;
        this.areAllFieldsSet = false;
        this.areFieldsSet = false;
        this.areFieldsVirtuallySet = true;
        this.nextStamp = 2;
    }

    protected void computeFields() {
        int[] offsets = new int[2];
        getTimeZone().getOffset(this.time, false, offsets);
        long localMillis = this.time + offsets[0] + offsets[1];
        int mask = this.internalSetMask;
        for (int i = 0; i < this.fields.length; i++) {
            if ((mask & 1) == 0) {
                this.stamp[i] = 1;
            } else {
                this.stamp[i] = 0;
            }
            mask >>= 1;
        }
        long days = floorDivide(localMillis, 86400000L);
        this.fields[20] = ((int) days) + EPOCH_JULIAN_DAY;
        computeGregorianAndDOWFields(this.fields[20]);
        handleComputeFields(this.fields[20]);
        computeWeekFields();
        int millisInDay = (int) (localMillis - (86400000 * days));
        this.fields[21] = millisInDay;
        this.fields[14] = millisInDay % 1000;
        int millisInDay2 = millisInDay / 1000;
        this.fields[13] = millisInDay2 % 60;
        int millisInDay3 = millisInDay2 / 60;
        this.fields[12] = millisInDay3 % 60;
        int millisInDay4 = millisInDay3 / 60;
        this.fields[11] = millisInDay4;
        this.fields[9] = millisInDay4 / 12;
        this.fields[10] = millisInDay4 % 12;
        this.fields[15] = offsets[0];
        this.fields[16] = offsets[1];
    }

    private final void computeGregorianAndDOWFields(int julianDay) {
        computeGregorianFields(julianDay);
        int[] iArr = this.fields;
        int dow = julianDayToDayOfWeek(julianDay);
        iArr[7] = dow;
        int dowLocal = (dow - getFirstDayOfWeek()) + 1;
        if (dowLocal < 1) {
            dowLocal += 7;
        }
        this.fields[18] = dowLocal;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void computeGregorianFields(int julianDay) {
        int i;
        long gregorianEpochDay = julianDay - JAN_1_1_JULIAN_DAY;
        int[] rem = new int[1];
        int n400 = floorDivide(gregorianEpochDay, 146097, rem);
        boolean isLeap = false;
        int n100 = floorDivide(rem[0], 36524, rem);
        int n4 = floorDivide(rem[0], 1461, rem);
        int n1 = floorDivide(rem[0], 365, rem);
        int year = (n400 * 400) + (n100 * 100) + (n4 * 4) + n1;
        int dayOfYear = rem[0];
        if (n100 == 4 || n1 == 4) {
            dayOfYear = 365;
        } else {
            year++;
        }
        if ((year & 3) == 0 && (year % 100 != 0 || year % 400 == 0)) {
            isLeap = true;
        }
        int correction = 0;
        int march1 = isLeap ? 60 : 59;
        if (dayOfYear >= march1) {
            if (isLeap) {
                i = 1;
            } else {
                i = 2;
            }
            correction = i;
        }
        int month = (((dayOfYear + correction) * 12) + 6) / 367;
        int dayOfMonth = (dayOfYear - GREGORIAN_MONTH_COUNT[month][isLeap ? (char) 3 : (char) 2]) + 1;
        this.gregorianYear = year;
        this.gregorianMonth = month;
        this.gregorianDayOfMonth = dayOfMonth;
        this.gregorianDayOfYear = dayOfYear + 1;
    }

    private final void computeWeekFields() {
        int eyear = this.fields[19];
        int dayOfWeek = this.fields[7];
        int dayOfYear = this.fields[6];
        int yearOfWeekOfYear = eyear;
        int relDow = ((dayOfWeek + 7) - getFirstDayOfWeek()) % 7;
        int relDowJan1 = (((dayOfWeek - dayOfYear) + 7001) - getFirstDayOfWeek()) % 7;
        int woy = ((dayOfYear - 1) + relDowJan1) / 7;
        if (7 - relDowJan1 >= getMinimalDaysInFirstWeek()) {
            woy++;
        }
        if (woy == 0) {
            int prevDoy = handleGetYearLength(eyear - 1) + dayOfYear;
            woy = weekNumber(prevDoy, dayOfWeek);
            yearOfWeekOfYear--;
        } else {
            int lastDoy = handleGetYearLength(eyear);
            if (dayOfYear >= lastDoy - 5) {
                int lastRelDow = ((relDow + lastDoy) - dayOfYear) % 7;
                if (lastRelDow < 0) {
                    lastRelDow += 7;
                }
                if (6 - lastRelDow >= getMinimalDaysInFirstWeek() && (dayOfYear + 7) - relDow > lastDoy) {
                    woy = 1;
                    yearOfWeekOfYear++;
                }
            }
        }
        this.fields[3] = woy;
        this.fields[17] = yearOfWeekOfYear;
        int dayOfMonth = this.fields[5];
        this.fields[4] = weekNumber(dayOfMonth, dayOfWeek);
        this.fields[8] = ((dayOfMonth - 1) / 7) + 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int resolveFields(int[][][] precedenceTable) {
        int bestField = -1;
        for (int g = 0; g < precedenceTable.length && bestField < 0; g++) {
            int[][] group = precedenceTable[g];
            int bestStamp = 0;
            for (int[] line : group) {
                int lineStamp = 0;
                int i = line[0] >= 32 ? 1 : 0;
                while (true) {
                    if (i < line.length) {
                        int s = this.stamp[line[i]];
                        if (s == 0) {
                            break;
                        }
                        lineStamp = Math.max(lineStamp, s);
                        i++;
                    } else if (lineStamp > bestStamp) {
                        int tempBestField = line[0];
                        if (tempBestField >= 32) {
                            tempBestField &= 31;
                            if (tempBestField != 5 || this.stamp[4] < this.stamp[tempBestField]) {
                                bestField = tempBestField;
                            }
                        } else {
                            bestField = tempBestField;
                        }
                        if (bestField == tempBestField) {
                            bestStamp = lineStamp;
                        }
                    }
                }
            }
        }
        return bestField >= 32 ? bestField & 31 : bestField;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int newestStamp(int first, int last, int bestStampSoFar) {
        int bestStamp = bestStampSoFar;
        for (int i = first; i <= last; i++) {
            if (this.stamp[i] > bestStamp) {
                bestStamp = this.stamp[i];
            }
        }
        return bestStamp;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int getStamp(int field) {
        return this.stamp[field];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int newerField(int defaultField, int alternateField) {
        if (this.stamp[alternateField] > this.stamp[defaultField]) {
            return alternateField;
        }
        return defaultField;
    }

    protected void validateFields() {
        for (int field = 0; field < this.fields.length; field++) {
            if (this.stamp[field] >= 2) {
                validateField(field);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void validateField(int field) {
        switch (field) {
            case 5:
                int y = handleGetExtendedYear();
                validateField(field, 1, handleGetMonthLength(y, internalGetMonth()));
                return;
            case 6:
                int y2 = handleGetExtendedYear();
                validateField(field, 1, handleGetYearLength(y2));
                return;
            case 7:
            default:
                validateField(field, getMinimum(field), getMaximum(field));
                return;
            case 8:
                if (internalGet(field) == 0) {
                    throw new IllegalArgumentException("DAY_OF_WEEK_IN_MONTH cannot be zero");
                }
                validateField(field, getMinimum(field), getMaximum(field));
                return;
        }
    }

    protected final void validateField(int field, int min, int max) {
        int value = this.fields[field];
        if (value < min || value > max) {
            throw new IllegalArgumentException(fieldName(field) + '=' + value + ", valid range=" + min + ".." + max);
        }
    }

    protected void computeTime() {
        long millisInDay;
        if (!isLenient()) {
            validateFields();
        }
        int julianDay = computeJulianDay();
        long millis = julianDayToMillis(julianDay);
        if (this.stamp[21] >= 2 && newestStamp(9, 14, 0) <= this.stamp[21]) {
            millisInDay = internalGet(21);
        } else {
            int hour = Math.abs(internalGet(11));
            if (Math.max(hour, Math.abs(internalGet(10))) > MAX_HOURS) {
                millisInDay = computeMillisInDayLong();
            } else {
                millisInDay = computeMillisInDay();
            }
        }
        if (this.stamp[15] >= 2 || this.stamp[16] >= 2) {
            this.time = (millis + millisInDay) - (internalGet(15) + internalGet(16));
            return;
        }
        if (!this.lenient || this.skippedWallTime == 2) {
            int zoneOffset = computeZoneOffset(millis, millisInDay);
            long tmpTime = (millis + millisInDay) - zoneOffset;
            int zoneOffset1 = this.zone.getOffset(tmpTime);
            if (zoneOffset != zoneOffset1) {
                if (!this.lenient) {
                    throw new IllegalArgumentException("The specified wall time does not exist due to time zone offset transition.");
                }
                Long immediatePrevTransition = getImmediatePreviousZoneTransition(tmpTime);
                if (immediatePrevTransition == null) {
                    throw new RuntimeException("Could not locate a time zone transition before " + tmpTime);
                }
                this.time = immediatePrevTransition.longValue();
                return;
            }
            this.time = tmpTime;
            return;
        }
        this.time = (millis + millisInDay) - computeZoneOffset(millis, millisInDay);
    }

    private Long getImmediatePreviousZoneTransition(long base) {
        if (this.zone instanceof BasicTimeZone) {
            TimeZoneTransition transition = ((BasicTimeZone) this.zone).getPreviousTransition(base, true);
            if (transition == null) {
                return null;
            }
            return Long.valueOf(transition.getTime());
        }
        Long transitionTime = getPreviousZoneTransitionTime(this.zone, base, 7200000L);
        if (transitionTime == null) {
            return getPreviousZoneTransitionTime(this.zone, base, 108000000L);
        }
        return transitionTime;
    }

    private static Long getPreviousZoneTransitionTime(TimeZone tz, long base, long duration) {
        long lower = (base - duration) - 1;
        int offsetU = tz.getOffset(base);
        int offsetL = tz.getOffset(lower);
        if (offsetU == offsetL) {
            return null;
        }
        return findPreviousZoneTransitionTime(tz, offsetU, base, lower);
    }

    private static Long findPreviousZoneTransitionTime(TimeZone tz, int upperOffset, long upper, long lower) {
        boolean onUnitTime;
        long mid;
        long mid2;
        long upper2;
        long upper3;
        long mid3 = 0;
        int[] iArr = FIND_ZONE_TRANSITION_TIME_UNITS;
        int length = iArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                onUnitTime = false;
                break;
            }
            int unit = iArr[i];
            long lunits = lower / unit;
            long uunits = upper / unit;
            if (uunits <= lunits) {
                i++;
            } else {
                mid3 = (((lunits + uunits) + 1) >>> 1) * unit;
                onUnitTime = true;
                break;
            }
        }
        if (onUnitTime) {
            mid = mid3;
        } else {
            long mid4 = (upper + lower) >>> 1;
            mid = mid4;
        }
        if (onUnitTime) {
            if (mid == upper) {
                upper3 = upper;
            } else {
                int midOffset = tz.getOffset(mid);
                if (midOffset != upperOffset) {
                    return findPreviousZoneTransitionTime(tz, upperOffset, upper, mid);
                }
                upper3 = mid;
            }
            mid2 = mid - 1;
            upper2 = upper3;
        } else {
            mid2 = (upper + lower) >>> 1;
            upper2 = upper;
        }
        if (mid2 == lower) {
            return Long.valueOf(upper2);
        }
        int midOffset2 = tz.getOffset(mid2);
        if (midOffset2 != upperOffset) {
            if (onUnitTime) {
                return Long.valueOf(upper2);
            }
            return findPreviousZoneTransitionTime(tz, upperOffset, upper2, mid2);
        }
        return findPreviousZoneTransitionTime(tz, upperOffset, mid2, lower);
    }

    @Deprecated
    protected int computeMillisInDay() {
        int millisInDay = 0;
        int hourOfDayStamp = this.stamp[11];
        int hourStamp = Math.max(this.stamp[10], this.stamp[9]);
        int bestStamp = hourStamp > hourOfDayStamp ? hourStamp : hourOfDayStamp;
        if (bestStamp != 0) {
            if (bestStamp == hourOfDayStamp) {
                millisInDay = 0 + internalGet(11);
            } else {
                int millisInDay2 = 0 + internalGet(10);
                millisInDay = millisInDay2 + (internalGet(9) * 12);
            }
        }
        return (((((millisInDay * 60) + internalGet(12)) * 60) + internalGet(13)) * 1000) + internalGet(14);
    }

    @Deprecated
    protected long computeMillisInDayLong() {
        long millisInDay = 0;
        int hourOfDayStamp = this.stamp[11];
        int hourStamp = Math.max(this.stamp[10], this.stamp[9]);
        int bestStamp = hourStamp > hourOfDayStamp ? hourStamp : hourOfDayStamp;
        if (bestStamp != 0) {
            if (bestStamp == hourOfDayStamp) {
                millisInDay = 0 + internalGet(11);
            } else {
                long millisInDay2 = 0 + internalGet(10);
                millisInDay = millisInDay2 + (internalGet(9) * 12);
            }
        }
        return (((((millisInDay * 60) + internalGet(12)) * 60) + internalGet(13)) * 1000) + internalGet(14);
    }

    @Deprecated
    protected int computeZoneOffset(long millis, int millisInDay) {
        int[] offsets = new int[2];
        long wall = millis + millisInDay;
        if (this.zone instanceof BasicTimeZone) {
            BasicTimeZone.LocalOption nonExistingTimeOpt = this.skippedWallTime == 1 ? BasicTimeZone.LocalOption.LATTER : BasicTimeZone.LocalOption.FORMER;
            BasicTimeZone.LocalOption duplicatedTimeOpt = this.repeatedWallTime == 1 ? BasicTimeZone.LocalOption.FORMER : BasicTimeZone.LocalOption.LATTER;
            ((BasicTimeZone) this.zone).getOffsetFromLocal(wall, nonExistingTimeOpt, duplicatedTimeOpt, offsets);
        } else {
            this.zone.getOffset(wall, true, offsets);
            boolean sawRecentNegativeShift = false;
            if (this.repeatedWallTime == 1) {
                long tgmt = wall - (offsets[0] + offsets[1]);
                int offsetBefore6 = this.zone.getOffset(tgmt - 21600000);
                int offsetDelta = (offsets[0] + offsets[1]) - offsetBefore6;
                if (offsetDelta < 0) {
                    sawRecentNegativeShift = true;
                    this.zone.getOffset(offsetDelta + wall, true, offsets);
                }
            }
            if (!sawRecentNegativeShift && this.skippedWallTime == 1) {
                long tgmt2 = wall - (offsets[0] + offsets[1]);
                this.zone.getOffset(tgmt2, false, offsets);
            }
        }
        return offsets[0] + offsets[1];
    }

    @Deprecated
    protected int computeZoneOffset(long millis, long millisInDay) {
        int[] offsets = new int[2];
        long wall = millis + millisInDay;
        if (this.zone instanceof BasicTimeZone) {
            BasicTimeZone.LocalOption nonExistingTimeOpt = this.skippedWallTime == 1 ? BasicTimeZone.LocalOption.LATTER : BasicTimeZone.LocalOption.FORMER;
            BasicTimeZone.LocalOption duplicatedTimeOpt = this.repeatedWallTime == 1 ? BasicTimeZone.LocalOption.FORMER : BasicTimeZone.LocalOption.LATTER;
            ((BasicTimeZone) this.zone).getOffsetFromLocal(wall, nonExistingTimeOpt, duplicatedTimeOpt, offsets);
        } else {
            this.zone.getOffset(wall, true, offsets);
            boolean sawRecentNegativeShift = false;
            if (this.repeatedWallTime == 1) {
                long tgmt = wall - (offsets[0] + offsets[1]);
                int offsetBefore6 = this.zone.getOffset(tgmt - 21600000);
                int offsetDelta = (offsets[0] + offsets[1]) - offsetBefore6;
                if (offsetDelta < 0) {
                    sawRecentNegativeShift = true;
                    this.zone.getOffset(offsetDelta + wall, true, offsets);
                }
            }
            if (!sawRecentNegativeShift && this.skippedWallTime == 1) {
                long tgmt2 = wall - (offsets[0] + offsets[1]);
                this.zone.getOffset(tgmt2, false, offsets);
            }
        }
        return offsets[0] + offsets[1];
    }

    protected int computeJulianDay() {
        if (this.stamp[20] >= 2) {
            int bestStamp = newestStamp(0, 8, 0);
            if (newestStamp(23, 23, newestStamp(17, 19, bestStamp)) <= this.stamp[20]) {
                return internalGet(20);
            }
        }
        int bestField = resolveFields(getFieldResolutionTable());
        if (bestField < 0) {
            bestField = 5;
        }
        return handleComputeJulianDay(bestField);
    }

    protected int[][][] getFieldResolutionTable() {
        return DATE_PRECEDENCE;
    }

    protected int handleGetMonthLength(int extendedYear, int month) {
        return handleComputeMonthStart(extendedYear, month + 1, true) - handleComputeMonthStart(extendedYear, month, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int handleGetYearLength(int eyear) {
        return handleComputeMonthStart(eyear + 1, 0, false) - handleComputeMonthStart(eyear, 0, false);
    }

    protected int[] handleCreateFields() {
        return new int[BASE_FIELD_COUNT];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getDefaultMonthInYear(int extendedYear) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getDefaultDayInMonth(int extendedYear, int month) {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int handleComputeJulianDay(int bestField) {
        int year;
        int date;
        boolean useMonth = bestField == 5 || bestField == 4 || bestField == 8;
        if (bestField == 3 && newerField(17, 1) == 17) {
            year = internalGet(17);
        } else {
            year = handleGetExtendedYear();
        }
        internalSet(19, year);
        if (year > 23058430092136939L) {
            throw new IllegalArgumentException("year is too large");
        }
        int month = useMonth ? internalGetMonth(getDefaultMonthInYear(year)) : 0;
        int julianDay = handleComputeMonthStart(year, month, useMonth);
        if (bestField == 5) {
            if (isSet(5)) {
                return internalGet(5, getDefaultDayInMonth(year, month)) + julianDay;
            }
            return getDefaultDayInMonth(year, month) + julianDay;
        }
        if (bestField == 6) {
            return internalGet(6) + julianDay;
        }
        int firstDOW = getFirstDayOfWeek();
        int first = julianDayToDayOfWeek(julianDay + 1) - firstDOW;
        if (first < 0) {
            first += 7;
        }
        int dowLocal = 0;
        switch (resolveFields(DOW_PRECEDENCE)) {
            case 7:
                dowLocal = internalGet(7) - firstDOW;
                break;
            case 18:
                dowLocal = internalGet(18) - 1;
                break;
        }
        int dowLocal2 = dowLocal % 7;
        if (dowLocal2 < 0) {
            dowLocal2 += 7;
        }
        int date2 = (1 - first) + dowLocal2;
        if (bestField == 8) {
            if (date2 < 1) {
                date2 += 7;
            }
            int dim = internalGet(8, 1);
            if (dim >= 0) {
                date = date2 + ((dim - 1) * 7);
            } else {
                int m = internalGetMonth(0);
                int monthLength = handleGetMonthLength(year, m);
                date = date2 + ((((monthLength - date2) / 7) + dim + 1) * 7);
            }
        } else {
            if (7 - first < getMinimalDaysInFirstWeek()) {
                date2 += 7;
            }
            date = date2 + ((internalGet(bestField) - 1) * 7);
        }
        return julianDay + date;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int computeGregorianMonthStart(int year, int month) {
        boolean isLeap = false;
        if (month < 0 || month > 11) {
            int[] rem = new int[1];
            year += floorDivide(month, 12, rem);
            month = rem[0];
        }
        if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {
            isLeap = true;
        }
        int y = year - 1;
        int julianDay = (((((y * 365) + floorDivide(y, 4)) - floorDivide(y, 100)) + floorDivide(y, 400)) + JAN_1_1_JULIAN_DAY) - 1;
        if (month != 0) {
            return julianDay + GREGORIAN_MONTH_COUNT[month][isLeap ? (char) 3 : (char) 2];
        }
        return julianDay;
    }

    protected void handleComputeFields(int julianDay) {
        int gmonth = getGregorianMonth();
        internalSet(2, gmonth);
        internalSet(23, gmonth);
        internalSet(5, getGregorianDayOfMonth());
        internalSet(6, getGregorianDayOfYear());
        int eyear = getGregorianYear();
        internalSet(19, eyear);
        int era = 1;
        if (eyear < 1) {
            era = 0;
            eyear = 1 - eyear;
        }
        internalSet(0, era);
        internalSet(1, eyear);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int getGregorianYear() {
        return this.gregorianYear;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int getGregorianMonth() {
        return this.gregorianMonth;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int getGregorianDayOfYear() {
        return this.gregorianDayOfYear;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int getGregorianDayOfMonth() {
        return this.gregorianDayOfMonth;
    }

    public final int getFieldCount() {
        return this.fields.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void internalSet(int field, int value) {
        if (((1 << field) & this.internalSetMask) == 0) {
            throw new IllegalStateException("Subclass cannot set " + fieldName(field));
        }
        this.fields[field] = value;
        this.stamp[field] = 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final boolean isGregorianLeapYear(int year) {
        return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
    }

    protected static final int gregorianMonthLength(int i, int i2) {
        return GREGORIAN_MONTH_COUNT[i2][isGregorianLeapYear(i) ? 1 : 0];
    }

    protected static final int gregorianPreviousMonthLength(int y, int m) {
        if (m > 0) {
            return gregorianMonthLength(y, m - 1);
        }
        return 31;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final long floorDivide(long numerator, long denominator) {
        if (numerator >= 0) {
            return numerator / denominator;
        }
        return ((numerator + 1) / denominator) - 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final int floorDivide(int numerator, int denominator) {
        if (numerator >= 0) {
            return numerator / denominator;
        }
        return ((numerator + 1) / denominator) - 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final int floorDivide(int numerator, int denominator, int[] remainder) {
        if (numerator >= 0) {
            remainder[0] = numerator % denominator;
            return numerator / denominator;
        }
        int quotient = ((numerator + 1) / denominator) - 1;
        remainder[0] = numerator - (quotient * denominator);
        return quotient;
    }

    protected static final int floorDivide(long numerator, int denominator, int[] remainder) {
        if (numerator >= 0) {
            remainder[0] = (int) (numerator % denominator);
            return (int) (numerator / denominator);
        }
        int quotient = (int) (((numerator + 1) / denominator) - 1);
        remainder[0] = (int) (numerator - (quotient * denominator));
        return quotient;
    }

    protected String fieldName(int field) {
        try {
            return FIELD_NAME[field];
        } catch (ArrayIndexOutOfBoundsException e) {
            return "Field " + field;
        }
    }

    protected static final int millisToJulianDay(long millis) {
        return (int) (floorDivide(millis, 86400000L) + 2440588);
    }

    protected static final long julianDayToMillis(int julian) {
        return (julian - EPOCH_JULIAN_DAY) * 86400000;
    }

    protected static final int julianDayToDayOfWeek(int julian) {
        int dayOfWeek = (julian + 2) % 7;
        if (dayOfWeek < 1) {
            return dayOfWeek + 7;
        }
        return dayOfWeek;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final long internalGetTimeInMillis() {
        return this.time;
    }

    public String getType() {
        return "unknown";
    }

    @Deprecated
    public boolean haveDefaultCentury() {
        return true;
    }

    public final ULocale getLocale(ULocale.Type type) {
        return type == ULocale.ACTUAL_LOCALE ? this.actualLocale : this.validLocale;
    }

    final void setLocale(ULocale valid, ULocale actual) {
        if ((valid == null) != (actual == null)) {
            throw new IllegalArgumentException();
        }
        this.validLocale = valid;
        this.actualLocale = actual;
    }
}
