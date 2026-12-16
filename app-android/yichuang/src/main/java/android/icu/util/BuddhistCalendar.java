package android.icu.util;

import java.util.Date;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class BuddhistCalendar extends GregorianCalendar {
    public static final int BE = 0;
    private static final int BUDDHIST_ERA_START = -543;
    private static final int GREGORIAN_EPOCH = 1970;
    private static final long serialVersionUID = 2583005278132380631L;

    public BuddhistCalendar() {
    }

    public BuddhistCalendar(TimeZone zone) {
        super(zone);
    }

    public BuddhistCalendar(Locale aLocale) {
        super(aLocale);
    }

    public BuddhistCalendar(ULocale locale) {
        super(locale);
    }

    public BuddhistCalendar(TimeZone zone, Locale aLocale) {
        super(zone, aLocale);
    }

    public BuddhistCalendar(TimeZone zone, ULocale locale) {
        super(zone, locale);
    }

    public BuddhistCalendar(Date date) {
        this();
        setTime(date);
    }

    public BuddhistCalendar(int year, int month, int date) {
        super(year, month, date);
    }

    public BuddhistCalendar(int year, int month, int date, int hour, int minute, int second) {
        super(year, month, date, hour, minute, second);
    }

    @Override // android.icu.util.GregorianCalendar, android.icu.util.Calendar
    protected int handleGetExtendedYear() {
        if (newerField(19, 1) == 19) {
            int year = internalGet(19, GREGORIAN_EPOCH);
            return year;
        }
        int year2 = internalGet(1, 2513) + BUDDHIST_ERA_START;
        return year2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.GregorianCalendar, android.icu.util.Calendar
    public int handleComputeMonthStart(int eyear, int month, boolean useMonth) {
        return super.handleComputeMonthStart(eyear, month, useMonth);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.GregorianCalendar, android.icu.util.Calendar
    public void handleComputeFields(int julianDay) {
        super.handleComputeFields(julianDay);
        int y = internalGet(19) + 543;
        internalSet(0, 0);
        internalSet(1, y);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.GregorianCalendar, android.icu.util.Calendar
    public int handleGetLimit(int field, int limitType) {
        if (field == 0) {
            return 0;
        }
        return super.handleGetLimit(field, limitType);
    }

    @Override // android.icu.util.GregorianCalendar, android.icu.util.Calendar
    public String getType() {
        return "buddhist";
    }

    @Override // android.icu.util.GregorianCalendar, android.icu.util.Calendar
    @Deprecated
    protected boolean isEra0CountingBackward() {
        return false;
    }
}
