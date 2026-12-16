package android.icu.util;

import java.util.Date;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class SimpleDateRule implements DateRule {
    private Calendar calendar;
    private int dayOfMonth;
    private int dayOfWeek;
    private int month;

    public SimpleDateRule(int month, int dayOfMonth) {
        this.calendar = new GregorianCalendar();
        this.month = month;
        this.dayOfMonth = dayOfMonth;
        this.dayOfWeek = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SimpleDateRule(int month, int dayOfMonth, Calendar cal) {
        this.calendar = new GregorianCalendar();
        this.month = month;
        this.dayOfMonth = dayOfMonth;
        this.dayOfWeek = 0;
        this.calendar = cal;
    }

    public SimpleDateRule(int month, int dayOfMonth, int dayOfWeek, boolean after) {
        this.calendar = new GregorianCalendar();
        this.month = month;
        this.dayOfMonth = dayOfMonth;
        this.dayOfWeek = after ? dayOfWeek : -dayOfWeek;
    }

    @Override // android.icu.util.DateRule
    public Date firstAfter(Date start) {
        return doFirstBetween(start, null);
    }

    @Override // android.icu.util.DateRule
    public Date firstBetween(Date start, Date end) {
        return doFirstBetween(start, end);
    }

    @Override // android.icu.util.DateRule
    public boolean isOn(Date date) {
        boolean z;
        Calendar c = this.calendar;
        synchronized (c) {
            c.setTime(date);
            int dayOfYear = c.get(6);
            z = true;
            c.setTime(computeInYear(c.get(1), c));
            if (c.get(6) != dayOfYear) {
                z = false;
            }
        }
        return z;
    }

    @Override // android.icu.util.DateRule
    public boolean isBetween(Date start, Date end) {
        return firstBetween(start, end) != null;
    }

    private Date doFirstBetween(Date start, Date end) {
        Calendar c = this.calendar;
        synchronized (c) {
            c.setTime(start);
            int year = c.get(1);
            int mon = c.get(2);
            if (mon > this.month) {
                year++;
            }
            Date result = computeInYear(year, c);
            if (mon == this.month && result.before(start)) {
                result = computeInYear(year + 1, c);
            }
            if (end == null || !result.after(end)) {
                return result;
            }
            return null;
        }
    }

    private Date computeInYear(int year, Calendar c) {
        Date time;
        synchronized (c) {
            c.clear();
            c.set(0, c.getMaximum(0));
            c.set(1, year);
            c.set(2, this.month);
            c.set(5, this.dayOfMonth);
            if (this.dayOfWeek != 0) {
                c.setTime(c.getTime());
                int weekday = c.get(7);
                int delta = this.dayOfWeek > 0 ? ((this.dayOfWeek - weekday) + 7) % 7 : -(((this.dayOfWeek + weekday) + 7) % 7);
                c.add(5, delta);
            }
            time = c.getTime();
        }
        return time;
    }
}
