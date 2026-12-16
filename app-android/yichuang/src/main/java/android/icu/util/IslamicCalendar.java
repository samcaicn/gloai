package android.icu.util;

import android.icu.impl.CalendarAstronomer;
import android.icu.impl.CalendarCache;
import android.icu.impl.CalendarUtil;
import android.icu.util.ULocale;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Date;
import java.util.Locale;
import java.util.function.IntConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class IslamicCalendar extends Calendar {
    private static final long ASTRONOMICAL_EPOCH = 1948439;
    private static final long CIVIL_EPOCH = 1948440;
    public static final int DHU_AL_HIJJAH = 11;
    public static final int DHU_AL_QIDAH = 10;
    private static final long HIJRA_MILLIS = -42521587200000L;
    public static final int JUMADA_1 = 4;
    public static final int JUMADA_2 = 5;
    public static final int MUHARRAM = 0;
    public static final int RABI_1 = 2;
    public static final int RABI_2 = 3;
    public static final int RAJAB = 6;
    public static final int RAMADAN = 8;
    public static final int SAFAR = 1;
    public static final int SHABAN = 7;
    public static final int SHAWWAL = 9;
    private static final int UMALQURA_YEAR_END = 1600;
    private static final int UMALQURA_YEAR_START = 1300;
    private static final long serialVersionUID = -6253365474073869325L;
    private transient Algorithm algorithm;
    private CalculationType cType;
    private boolean civil;
    private static Algorithm ISLAMIC_ALGORITHM = new IslamicAlgorithm();
    private static Algorithm CIVIL_ALGORITHM = new CivilAlgorithm();
    private static Algorithm TBLA_ALGORITHM = new TBLAAlgorithm();
    private static Algorithm UMALQURA_ALGORITHM = new UmalquraAlgorithm();
    private static final int[][] LIMITS = {new int[]{0, 0, 0, 0}, new int[]{1, 1, 5000000, 5000000}, new int[]{0, 0, 11, 11}, new int[]{1, 1, 50, 51}, new int[0], new int[]{1, 1, 29, 30}, new int[]{1, 1, 354, 355}, new int[0], new int[]{-1, -1, 5, 5}, new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[]{1, 1, 5000000, 5000000}, new int[0], new int[]{1, 1, 5000000, 5000000}, new int[0], new int[0], new int[0], new int[]{0, 0, 11, 11}};
    private static final int[] UMALQURA_MONTHLENGTH = {2730, 3412, 3785, 1748, 1770, 876, 2733, 1365, 1705, 1938, 2985, 1492, 2778, 1372, 3373, 1685, 1866, 2900, 2922, 1453, 1198, 2639, 1303, 1675, 1701, 2773, 726, 2395, 1181, 2637, 3366, 3477, 1452, 2486, 698, 2651, 1323, 2709, 1738, 2793, 756, 2422, 694, 2390, 2762, 2980, 3026, 1497, 732, 2413, 1357, 2725, 2898, 2981, 1460, 2486, 1367, 663, 1355, 1699, 1874, 2917, 1386, 2731, 1323, 3221, 3402, 3493, 1482, 2774, 2391, 1195, 2379, 2725, 2898, 2922, 1397, 630, 2231, 1115, 1365, 1449, 1460, 2522, 1245, 622, 2358, 2730, 3412, 3506, 1493, 730, 2395, 1195, 2645, 2889, 2916, 2929, 1460, 2741, 2645, 3365, 3730, 3785, 1748, 2793, 2411, 1195, 2707, 3401, 3492, 3506, 2745, 1210, 2651, 1323, 2709, 2858, 2901, 1372, 1213, 573, 2333, 2709, 2890, 2906, 1389, 694, 2363, 1179, 1621, 1705, 1876, 2922, 1388, 2733, 1365, 2857, 2962, 2985, 1492, 2778, 1370, 2731, 1429, 1865, 1892, 2986, 1461, 694, 2646, 3661, 2853, 2898, 2922, 1453, 686, 2351, 1175, 1611, 1701, 1708, 2774, 1373, 1181, 2637, 3350, 3477, 1450, 1461, 730, 2395, 1197, 1429, 1738, 1764, 2794, 1269, 694, 2390, 2730, 2900, 3026, 1497, 746, 2413, 1197, 2709, 2890, 2981, 1458, 2485, 1238, 2711, 1351, 1683, 1865, 2901, 1386, 2667, 1323, 2699, 3398, 3491, 1482, 2774, 1243, 619, 2379, 2725, 2898, 2921, 1397, 374, 2231, 603, 1323, 1381, 1460, 2522, 1261, 365, 2230, 2726, 3410, 3497, 1492, 2778, 2395, 1195, 1619, 1833, 1890, 2985, 1458, 2741, 1365, 2853, 3474, 3785, 1746, 2793, 1387, 1195, 2645, 3369, 3412, 3498, 2485, 1210, 2619, 1179, 2637, 2730, 2773, 730, 2397, 1118, 2606, 3226, 3413, 1714, 1721, 1210, 2653, 1325, 2709, 2898, 2984, 2996, 1465, 730, 2394, 2890, 3492, 3793, 1768, 2922, 1389, 1333, 1685, 3402, 3496, 3540, 1754, 1371, 669, 1579, 2837, 2890, 2965, 1450, 2734, 2350, 3215, 1319, 1685, 1706, 2774, 1373, 669};
    private static final byte[] UMALQURA_YEAR_START_ESTIMATE_FIX = {0, 0, -1, 0, -1, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, -1, 0, 1, 0, 1, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, -1, -1, 0, 0, 0, 1, 0, 0, -1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 1, 1, 0, 0, -1, 0, 1, 0, 1, 1, 0, 0, -1, 0, 1, 0, 0, 0, -1, 0, 1, 0, 1, 0, 0, 0, -1, 0, 0, 0, 0, -1, -1, 0, -1, 0, 1, 0, 0, 0, -1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, -1, -1, 0, 0, 0, 1, 0, 0, -1, -1, 0, -1, 0, 0, -1, -1, 0, -1, 0, -1, 0, 0, -1, -1, 0, 0, 0, 0, 0, 0, -1, 0, 1, 0, 1, 1, 0, 0, -1, 0, 1, 0, 0, 0, 0, 0, 1, 0, 1, 0, 0, 0, -1, 0, 1, 0, 0, -1, -1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, -1, 0, 0, 0, 1, 1, 0, 0, -1, 0, 1, 0, 1, 1, 0, 0, 0, 0, 1, 0, 0, 0, -1, 0, 0, 0, 1, 0, 0, 0, -1, 0, 0, 0, 0, 0, -1, 0, -1, 0, 1, 0, 0, 0, -1, 0, 1, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, -1, 0, 0, 0, 0, 1, 0, 0, 0, -1, 0, 0, 0, 0, -1, -1, 0, -1, 0, 1, 0, 0, -1, -1, 0, 0, 1, 1, 0, 0, -1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1};
    private static CalendarCache cache = new CalendarCache();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public interface Algorithm {
        void compute(long j, long j2, IntConsumer intConsumer, IntConsumer intConsumer2, IntConsumer intConsumer3, IntConsumer intConsumer4);

        long epoch();

        CalculationType getType();

        boolean isCivil();

        int monthLength(int i, int i2);

        long monthStart(int i, int i2);

        int yearLength(int i);

        long yearStart(int i);
    }

    public IslamicCalendar() {
        this(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
    }

    public IslamicCalendar(TimeZone zone) {
        this(zone, ULocale.getDefault(ULocale.Category.FORMAT));
    }

    public IslamicCalendar(Locale aLocale) {
        this(TimeZone.forLocaleOrDefault(aLocale), aLocale);
    }

    public IslamicCalendar(ULocale locale) {
        this(TimeZone.forULocaleOrDefault(locale), locale);
    }

    public IslamicCalendar(TimeZone zone, Locale aLocale) {
        this(zone, ULocale.forLocale(aLocale));
    }

    public IslamicCalendar(TimeZone zone, ULocale locale) {
        super(zone, locale);
        this.civil = true;
        this.cType = CalculationType.ISLAMIC_CIVIL;
        this.algorithm = CIVIL_ALGORITHM;
        setCalcTypeForLocale(locale);
        setTimeInMillis(System.currentTimeMillis());
    }

    public IslamicCalendar(Date date) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        this.civil = true;
        this.cType = CalculationType.ISLAMIC_CIVIL;
        this.algorithm = CIVIL_ALGORITHM;
        setTime(date);
    }

    public IslamicCalendar(int year, int month, int date) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        this.civil = true;
        this.cType = CalculationType.ISLAMIC_CIVIL;
        this.algorithm = CIVIL_ALGORITHM;
        set(1, year);
        set(2, month);
        set(5, date);
    }

    public IslamicCalendar(int year, int month, int date, int hour, int minute, int second) {
        super(TimeZone.getDefault(), ULocale.getDefault(ULocale.Category.FORMAT));
        this.civil = true;
        this.cType = CalculationType.ISLAMIC_CIVIL;
        this.algorithm = CIVIL_ALGORITHM;
        set(1, year);
        set(2, month);
        set(5, date);
        set(11, hour);
        set(12, minute);
        set(13, second);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class IslamicAlgorithm implements Algorithm {
        private IslamicAlgorithm() {
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public boolean isCivil() {
            return false;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public CalculationType getType() {
            return CalculationType.ISLAMIC;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public long epoch() {
            return IslamicCalendar.CIVIL_EPOCH;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public long yearStart(int year) {
            return monthStart(year, 0);
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public long monthStart(int year, int month) {
            return IslamicCalendar.trueMonthStart(((((month / 12) + year) - 1) * 12) + (month % 12));
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public int monthLength(int year, int month) {
            return (int) (IslamicCalendar.trueMonthStart(r6 + 1) - IslamicCalendar.trueMonthStart(month + ((year - 1) * 12)));
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public int yearLength(int year) {
            int month = (year - 1) * 12;
            return (int) (IslamicCalendar.trueMonthStart(month + 12) - IslamicCalendar.trueMonthStart(month));
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public void compute(long julianDays, long current, IntConsumer yearConsumer, IntConsumer monthConsumer, IntConsumer dayOfMonthConsumer, IntConsumer dayOfYearConsumer) {
            long days = julianDays - epoch();
            int month = (int) Math.floor(days / 29.530588853d);
            long monthStart = (long) Math.floor((month * 29.530588853d) - 1.0d);
            if (days - monthStart >= 25 && IslamicCalendar.moonAge(current) > 0.0d) {
                month++;
            }
            while (IslamicCalendar.trueMonthStart(month) > days) {
                month--;
            }
            int year = month >= 0 ? (month / 12) + 1 : (month + 1) / 12;
            int month2 = ((month % 12) + 12) % 12;
            yearConsumer.accept(year);
            monthConsumer.accept(month2);
            dayOfMonthConsumer.accept(((int) (days - monthStart(year, month2))) + 1);
            dayOfYearConsumer.accept((int) ((days - yearStart(year)) + 1));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class CivilAlgorithm implements Algorithm {
        private CivilAlgorithm() {
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public boolean isCivil() {
            return true;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public CalculationType getType() {
            return CalculationType.ISLAMIC_CIVIL;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public long epoch() {
            return IslamicCalendar.CIVIL_EPOCH;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public long yearStart(int year) {
            return ((year - 1) * 354) + ((long) Math.floor(((year * 11) + 3) / 30.0d));
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public long monthStart(int year, int month) {
            return ((long) Math.ceil((month % 12) * 29.5d)) + yearStart((month / 12) + year);
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public int monthLength(int year, int month) {
            int length = 29;
            if (month % 2 == 0) {
                length = 29 + 1;
            }
            if (month == 11 && IslamicCalendar.civilLeapYear(year)) {
                return length + 1;
            }
            return length;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public int yearLength(int i) {
            return (IslamicCalendar.civilLeapYear(i) ? 1 : 0) + 354;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public void compute(long julianDays, long current, IntConsumer yearConsumer, IntConsumer monthConsumer, IntConsumer dayOfMonthConsumer, IntConsumer dayOfYearConsumer) {
            long days = julianDays - epoch();
            int year = (int) Math.floor(((30 * days) + 10646) / 10631.0d);
            int month = Math.min((int) Math.ceil(((days - 29) - yearStart(year)) / 29.5d), 11);
            yearConsumer.accept(year);
            monthConsumer.accept(month);
            dayOfMonthConsumer.accept(((int) (days - monthStart(year, month))) + 1);
            dayOfYearConsumer.accept((int) ((days - yearStart(year)) + 1));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class TBLAAlgorithm extends CivilAlgorithm {
        private TBLAAlgorithm() {
            super();
        }

        @Override // android.icu.util.IslamicCalendar.CivilAlgorithm, android.icu.util.IslamicCalendar.Algorithm
        public boolean isCivil() {
            return false;
        }

        @Override // android.icu.util.IslamicCalendar.CivilAlgorithm, android.icu.util.IslamicCalendar.Algorithm
        public CalculationType getType() {
            return CalculationType.ISLAMIC_TBLA;
        }

        @Override // android.icu.util.IslamicCalendar.CivilAlgorithm, android.icu.util.IslamicCalendar.Algorithm
        public long epoch() {
            return IslamicCalendar.ASTRONOMICAL_EPOCH;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class UmalquraAlgorithm implements Algorithm {
        private UmalquraAlgorithm() {
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public boolean isCivil() {
            return false;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public CalculationType getType() {
            return CalculationType.ISLAMIC_UMALQURA;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public long epoch() {
            return IslamicCalendar.CIVIL_EPOCH;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public long yearStart(int year) {
            if (year < IslamicCalendar.UMALQURA_YEAR_START || year > IslamicCalendar.UMALQURA_YEAR_END) {
                return IslamicCalendar.CIVIL_ALGORITHM.yearStart(year);
            }
            int index = year - 1300;
            int yrStartLinearEstimate = (int) ((index * 354.3672d) + 460322.05d + 0.5d);
            return IslamicCalendar.UMALQURA_YEAR_START_ESTIMATE_FIX[index] + yrStartLinearEstimate;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public long monthStart(int year, int month) {
            int year2 = year + (month / 12);
            int month2 = month % 12;
            if (year2 < IslamicCalendar.UMALQURA_YEAR_START) {
                return IslamicCalendar.CIVIL_ALGORITHM.monthStart(year2, month2);
            }
            long ms = yearStart(year2);
            for (int i = 0; i < month2; i++) {
                ms += monthLength(year2, i);
            }
            return ms;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public int monthLength(int year, int month) {
            if (year < IslamicCalendar.UMALQURA_YEAR_START || year > IslamicCalendar.UMALQURA_YEAR_END) {
                return IslamicCalendar.CIVIL_ALGORITHM.monthLength(year, month);
            }
            int index = year - 1300;
            int mask = 1 << (11 - month);
            if ((IslamicCalendar.UMALQURA_MONTHLENGTH[index] & mask) != 0) {
                return 30;
            }
            return 29;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public int yearLength(int year) {
            if (year < IslamicCalendar.UMALQURA_YEAR_START || year > IslamicCalendar.UMALQURA_YEAR_END) {
                return IslamicCalendar.CIVIL_ALGORITHM.yearLength(year);
            }
            int length = 0;
            for (int i = 0; i < 12; i++) {
                length += monthLength(year, i);
            }
            return length;
        }

        @Override // android.icu.util.IslamicCalendar.Algorithm
        public void compute(long julianDays, long current, IntConsumer yearConsumer, IntConsumer monthConsumer, IntConsumer dayOfMonthConsumer, IntConsumer dayOfYearConsumer) {
            long days = julianDays - epoch();
            if (days >= yearStart(IslamicCalendar.UMALQURA_YEAR_START)) {
                int year = (((int) ((days - 460322.55d) / 354.3672d)) + IslamicCalendar.UMALQURA_YEAR_START) - 1;
                int month = 0;
                long d = 1;
                while (true) {
                    if (d <= 0) {
                        break;
                    }
                    year++;
                    d = (days - yearStart(year)) + 1;
                    int yearLength = yearLength(year);
                    if (d == yearLength) {
                        month = 11;
                        break;
                    } else if (d < yearLength) {
                        int monthLen = monthLength(year, 0);
                        month = 0;
                        while (d > monthLen) {
                            d -= monthLen;
                            month++;
                            monthLen = monthLength(year, month);
                        }
                    }
                }
                yearConsumer.accept(year);
                monthConsumer.accept(month);
                dayOfMonthConsumer.accept(((int) (days - monthStart(year, month))) + 1);
                dayOfYearConsumer.accept((int) ((days - yearStart(year)) + 1));
                return;
            }
            IslamicCalendar.CIVIL_ALGORITHM.compute(julianDays, current, yearConsumer, monthConsumer, dayOfMonthConsumer, dayOfYearConsumer);
        }
    }

    public void setCivil(boolean beCivil) {
        if (beCivil && this.cType != CalculationType.ISLAMIC_CIVIL) {
            long m = getTimeInMillis();
            this.cType = CalculationType.ISLAMIC_CIVIL;
            this.algorithm = CIVIL_ALGORITHM;
            clear();
            setTimeInMillis(m);
        } else if (!beCivil && this.cType != CalculationType.ISLAMIC) {
            long m2 = getTimeInMillis();
            this.cType = CalculationType.ISLAMIC;
            this.algorithm = ISLAMIC_ALGORITHM;
            clear();
            setTimeInMillis(m2);
        }
        this.civil = this.algorithm.isCivil();
    }

    public boolean isCivil() {
        return this.algorithm.isCivil();
    }

    @Override // android.icu.util.Calendar
    protected int handleGetLimit(int field, int limitType) {
        return LIMITS[field][limitType];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean civilLeapYear(int year) {
        return ((year * 11) + 14) % 30 < 11;
    }

    private long yearStart(int year) {
        return this.algorithm.yearStart(year);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        r2 = r2 + android.icu.impl.CalendarAstronomer.DAY_MS;
        r8 = moonAge(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        if (r8 < 0.0d) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x002e, code lost:
    
        if (moonAge(r2) >= 0.0d) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0030, code lost:
    
        r2 = r2 - android.icu.impl.CalendarAstronomer.DAY_MS;
        r8 = moonAge(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0037, code lost:
    
        if (r8 >= 0.0d) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0043, code lost:
    
        r0 = ((r2 - android.icu.util.IslamicCalendar.HIJRA_MILLIS) / android.icu.impl.CalendarAstronomer.DAY_MS) + 1;
        android.icu.util.IslamicCalendar.cache.put(r14, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004f, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long trueMonthStart(long r14) {
        /*
            android.icu.impl.CalendarCache r0 = android.icu.util.IslamicCalendar.cache
            long r0 = r0.get(r14)
            long r2 = android.icu.impl.CalendarCache.EMPTY
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L4f
            double r2 = (double) r14
            r4 = 4629005339491779029(0x403d87d4abcb41d5, double:29.530588853)
            double r2 = r2 * r4
            double r2 = java.lang.Math.floor(r2)
            long r2 = (long) r2
            r4 = 86400000(0x5265c00, double:4.2687272E-316)
            long r2 = r2 * r4
            r6 = -42521587200000(0xffffd953abe65000, double:NaN)
            long r2 = r2 + r6
            double r8 = moonAge(r2)
            double r10 = moonAge(r2)
            r12 = 0
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 < 0) goto L3a
        L30:
            long r2 = r2 - r4
            double r8 = moonAge(r2)
            int r10 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r10 >= 0) goto L30
            goto L43
        L3a:
            long r2 = r2 + r4
            double r8 = moonAge(r2)
            int r10 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r10 < 0) goto L3a
        L43:
            long r6 = r2 - r6
            long r6 = r6 / r4
            r4 = 1
            long r0 = r6 + r4
            android.icu.impl.CalendarCache r4 = android.icu.util.IslamicCalendar.cache
            r4.put(r14, r0)
        L4f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.util.IslamicCalendar.trueMonthStart(long):long");
    }

    static final double moonAge(long time) {
        double age = (new CalendarAstronomer(time).getMoonAge() * 180.0d) / 3.141592653589793d;
        if (age > 180.0d) {
            return age - 360.0d;
        }
        return age;
    }

    @Override // android.icu.util.Calendar
    protected int handleGetMonthLength(int extendedYear, int month) {
        return this.algorithm.monthLength(extendedYear, month);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.Calendar
    public int handleGetYearLength(int extendedYear) {
        return this.algorithm.yearLength(extendedYear);
    }

    @Override // android.icu.util.Calendar
    protected int handleComputeMonthStart(int eyear, int month, boolean useMonth) {
        return (int) ((this.algorithm.monthStart(eyear, month) + this.algorithm.epoch()) - 1);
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
    protected void handleComputeFields(int julianDay) {
        this.algorithm.compute(julianDay, internalGetTimeInMillis(), new IntConsumer() { // from class: android.icu.util.IslamicCalendar$$ExternalSyntheticLambda0
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                IslamicCalendar.this.lambda$handleComputeFields$0(i);
            }
        }, new IntConsumer() { // from class: android.icu.util.IslamicCalendar$$ExternalSyntheticLambda1
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                IslamicCalendar.this.lambda$handleComputeFields$1(i);
            }
        }, new IntConsumer() { // from class: android.icu.util.IslamicCalendar$$ExternalSyntheticLambda2
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                IslamicCalendar.this.lambda$handleComputeFields$2(i);
            }
        }, new IntConsumer() { // from class: android.icu.util.IslamicCalendar$$ExternalSyntheticLambda3
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                IslamicCalendar.this.lambda$handleComputeFields$3(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleComputeFields$0(int year) {
        internalSet(0, 0);
        internalSet(1, year);
        internalSet(19, year);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleComputeFields$1(int month) {
        internalSet(2, month);
        internalSet(23, month);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleComputeFields$2(int dayOfMonth) {
        internalSet(5, dayOfMonth);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleComputeFields$3(int dayOfYear) {
        internalSet(6, dayOfYear);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum CalculationType {
        ISLAMIC("islamic"),
        ISLAMIC_CIVIL("islamic-civil"),
        ISLAMIC_UMALQURA("islamic-umalqura"),
        ISLAMIC_TBLA("islamic-tbla");

        private String bcpType;

        CalculationType(String bcpType) {
            this.bcpType = bcpType;
        }

        String bcpType() {
            return this.bcpType;
        }
    }

    public void setCalculationType(CalculationType type) {
        this.cType = type;
        switch (this.cType) {
            case ISLAMIC:
                this.algorithm = ISLAMIC_ALGORITHM;
                break;
            case ISLAMIC_CIVIL:
            default:
                this.algorithm = CIVIL_ALGORITHM;
                break;
            case ISLAMIC_UMALQURA:
                this.algorithm = UMALQURA_ALGORITHM;
                break;
            case ISLAMIC_TBLA:
                this.algorithm = TBLA_ALGORITHM;
                break;
        }
        this.civil = this.algorithm.isCivil();
    }

    public CalculationType getCalculationType() {
        return this.algorithm.getType();
    }

    private void setCalcTypeForLocale(ULocale locale) {
        String localeCalType = CalendarUtil.getCalendarType(locale);
        if ("islamic-civil".equals(localeCalType)) {
            setCalculationType(CalculationType.ISLAMIC_CIVIL);
            return;
        }
        if ("islamic-umalqura".equals(localeCalType)) {
            setCalculationType(CalculationType.ISLAMIC_UMALQURA);
            return;
        }
        if ("islamic-tbla".equals(localeCalType)) {
            setCalculationType(CalculationType.ISLAMIC_TBLA);
        } else if (localeCalType.startsWith("islamic")) {
            setCalculationType(CalculationType.ISLAMIC);
        } else {
            setCalculationType(CalculationType.ISLAMIC_CIVIL);
        }
    }

    @Override // android.icu.util.Calendar
    public String getType() {
        return this.algorithm.getType().bcpType();
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        if (this.cType == null) {
            this.cType = this.civil ? CalculationType.ISLAMIC_CIVIL : CalculationType.ISLAMIC;
        }
        setCalculationType(this.cType);
    }

    @Override // android.icu.util.Calendar
    public boolean inTemporalLeapYear() {
        return getActualMaximum(6) == 355;
    }
}
