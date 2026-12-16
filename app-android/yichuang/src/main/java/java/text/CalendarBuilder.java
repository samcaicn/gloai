package java.text;

import java.util.Calendar;
import java.util.StringJoiner;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class CalendarBuilder {
    private static final int COMPUTED = 1;
    public static final int ISO_DAY_OF_WEEK = 1000;
    private static final int MAX_FIELD = 18;
    private static final int MINIMUM_USER_STAMP = 2;
    private static final int UNSET = 0;
    public static final int WEEK_YEAR = 17;
    private final int[] field = new int[36];
    private int nextStamp = 2;
    private int maxFieldIndex = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CalendarBuilder set(int index, int value) {
        if (index == 1000) {
            index = 7;
            value = toCalendarDayOfWeek(value);
        }
        int[] iArr = this.field;
        int i = this.nextStamp;
        this.nextStamp = i + 1;
        iArr[index] = i;
        this.field[index + 18] = value;
        if (index > this.maxFieldIndex && index < 17) {
            this.maxFieldIndex = index;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CalendarBuilder addYear(int value) {
        int[] iArr = this.field;
        iArr[19] = iArr[19] + value;
        int[] iArr2 = this.field;
        iArr2[35] = iArr2[35] + value;
        return this;
    }

    boolean isSet(int index) {
        if (index == 1000) {
            index = 7;
        }
        return this.field[index] > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CalendarBuilder clear(int index) {
        if (index == 1000) {
            index = 7;
        }
        this.field[index] = 0;
        this.field[index + 18] = 0;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Calendar establish(Calendar cal) {
        int dayOfWeek;
        boolean weekDate = isSet(17) && this.field[17] > this.field[1];
        if (weekDate && !cal.isWeekDateSupported()) {
            if (!isSet(1)) {
                set(1, this.field[35]);
            }
            weekDate = false;
        }
        cal.clear();
        for (int stamp = 2; stamp < this.nextStamp; stamp++) {
            int index = 0;
            while (true) {
                if (index > this.maxFieldIndex) {
                    break;
                }
                if (this.field[index] != stamp) {
                    index++;
                } else {
                    cal.set(index, this.field[index + 18]);
                    break;
                }
            }
        }
        if (weekDate) {
            int weekOfYear = isSet(3) ? this.field[21] : 1;
            int dayOfWeek2 = isSet(7) ? this.field[25] : cal.getFirstDayOfWeek();
            if (!isValidDayOfWeek(dayOfWeek2) && cal.isLenient()) {
                if (dayOfWeek2 >= 8) {
                    int dayOfWeek3 = dayOfWeek2 - 1;
                    weekOfYear += dayOfWeek3 / 7;
                    dayOfWeek = (dayOfWeek3 % 7) + 1;
                } else {
                    while (dayOfWeek2 <= 0) {
                        dayOfWeek2 += 7;
                        weekOfYear--;
                    }
                    dayOfWeek = dayOfWeek2;
                }
                dayOfWeek2 = toCalendarDayOfWeek(dayOfWeek);
            }
            cal.setWeekDate(this.field[35], weekOfYear, dayOfWeek2);
        }
        return cal;
    }

    public String toString() {
        StringJoiner sj = new StringJoiner(",", "CalendarBuilder:[", "]");
        for (int i = 0; i < 18; i++) {
            if (isSet(i)) {
                sj.add(i + "=" + this.field[i] + ":" + this.field[i + 18]);
            }
        }
        return sj.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int toISODayOfWeek(int calendarDayOfWeek) {
        if (calendarDayOfWeek == 1) {
            return 7;
        }
        return calendarDayOfWeek - 1;
    }

    static int toCalendarDayOfWeek(int isoDayOfWeek) {
        if (!isValidDayOfWeek(isoDayOfWeek)) {
            return isoDayOfWeek;
        }
        if (isoDayOfWeek == 7) {
            return 1;
        }
        return isoDayOfWeek + 1;
    }

    static boolean isValidDayOfWeek(int dayOfWeek) {
        return dayOfWeek > 0 && dayOfWeek <= 7;
    }
}
