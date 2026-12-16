package java.sql;

import sun.util.locale.LanguageTag;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Timestamp extends java.util.Date {
    static final long serialVersionUID = 2745179027874758501L;
    private int nanos;

    @Deprecated
    public Timestamp(int year, int month, int date, int hour, int minute, int second, int nano) {
        super(year, month, date, hour, minute, second);
        if (nano > 999999999 || nano < 0) {
            throw new IllegalArgumentException("nanos > 999999999 or < 0");
        }
        this.nanos = nano;
    }

    public Timestamp(long time) {
        super((time / 1000) * 1000);
        this.nanos = (int) ((time % 1000) * 1000000);
        if (this.nanos < 0) {
            this.nanos += 1000000000;
            super.setTime(((time / 1000) - 1) * 1000);
        }
    }

    @Override // java.util.Date
    public void setTime(long time) {
        super.setTime((time / 1000) * 1000);
        this.nanos = (int) ((time % 1000) * 1000000);
        if (this.nanos < 0) {
            this.nanos += 1000000000;
            super.setTime(((time / 1000) - 1) * 1000);
        }
    }

    @Override // java.util.Date
    public long getTime() {
        long time = super.getTime();
        return (this.nanos / 1000000) + time;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.sql.Timestamp valueOf(java.lang.String r38) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.sql.Timestamp.valueOf(java.lang.String):java.sql.Timestamp");
    }

    @Override // java.util.Date
    public String toString() {
        String yearString;
        String monthString;
        String dayString;
        String hourString;
        String minuteString;
        String secondString;
        String nanosString;
        int year = super.getYear() + 1900;
        int month = super.getMonth() + 1;
        int day = super.getDate();
        int hour = super.getHours();
        int minute = super.getMinutes();
        int second = super.getSeconds();
        if (year < 1000) {
            String yearString2 = String.EMPTY + year;
            yearString = "0000".substring(0, 4 - yearString2.length()) + yearString2;
        } else {
            yearString = String.EMPTY + year;
        }
        if (month < 10) {
            monthString = "0" + month;
        } else {
            monthString = Integer.toString(month);
        }
        if (day < 10) {
            dayString = "0" + day;
        } else {
            dayString = Integer.toString(day);
        }
        if (hour < 10) {
            hourString = "0" + hour;
        } else {
            hourString = Integer.toString(hour);
        }
        if (minute < 10) {
            minuteString = "0" + minute;
        } else {
            minuteString = Integer.toString(minute);
        }
        if (second < 10) {
            secondString = "0" + second;
        } else {
            secondString = Integer.toString(second);
        }
        if (this.nanos == 0) {
            nanosString = "0";
        } else {
            String nanosString2 = Integer.toString(this.nanos);
            String nanosString3 = "000000000".substring(0, 9 - nanosString2.length()) + nanosString2;
            char[] nanosChar = new char[nanosString3.length()];
            nanosString3.getChars(0, nanosString3.length(), nanosChar, 0);
            int truncIndex = 8;
            while (true) {
                String nanosString4 = nanosString3;
                if (nanosChar[truncIndex] != '0') {
                    break;
                }
                truncIndex--;
                nanosString3 = nanosString4;
            }
            nanosString = new String(nanosChar, 0, truncIndex + 1);
        }
        StringBuffer timestampBuf = new StringBuffer(nanosString.length() + 20);
        timestampBuf.append(yearString);
        timestampBuf.append(LanguageTag.SEP);
        timestampBuf.append(monthString);
        timestampBuf.append(LanguageTag.SEP);
        timestampBuf.append(dayString);
        timestampBuf.append(" ");
        timestampBuf.append(hourString);
        timestampBuf.append(":");
        timestampBuf.append(minuteString);
        timestampBuf.append(":");
        timestampBuf.append(secondString);
        timestampBuf.append(".");
        timestampBuf.append(nanosString);
        return timestampBuf.toString();
    }

    public int getNanos() {
        return this.nanos;
    }

    public void setNanos(int n) {
        if (n > 999999999 || n < 0) {
            throw new IllegalArgumentException("nanos > 999999999 or < 0");
        }
        this.nanos = n;
    }

    public boolean equals(Timestamp ts) {
        return super.equals((Object) ts) && this.nanos == ts.nanos;
    }

    @Override // java.util.Date
    public boolean equals(Object ts) {
        if (ts instanceof Timestamp) {
            return equals((Timestamp) ts);
        }
        return false;
    }

    public boolean before(Timestamp ts) {
        return compareTo(ts) < 0;
    }

    public boolean after(Timestamp ts) {
        return compareTo(ts) > 0;
    }

    public int compareTo(Timestamp ts) {
        long thisTime = getTime();
        long anotherTime = ts.getTime();
        int i = thisTime < anotherTime ? -1 : thisTime == anotherTime ? 0 : 1;
        if (i == 0) {
            if (this.nanos > ts.nanos) {
                return 1;
            }
            if (this.nanos < ts.nanos) {
                return -1;
            }
        }
        return i;
    }

    @Override // java.util.Date, java.lang.Comparable
    public int compareTo(java.util.Date o) {
        if (o instanceof Timestamp) {
            return compareTo((Timestamp) o);
        }
        Timestamp ts = new Timestamp(o.getTime());
        return compareTo(ts);
    }

    @Override // java.util.Date
    public int hashCode() {
        return super.hashCode();
    }
}
