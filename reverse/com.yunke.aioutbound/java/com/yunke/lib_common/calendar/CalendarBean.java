package com.yunke.lib_common.calendar;
public final class CalendarBean implements java.io.Serializable {
    private final String date;
    private final String dateCN;
    private boolean isInterval;
    private boolean isSelect;
    private long timeStamp;

    public CalendarBean(String p1, String p2, long p3, boolean p5)
    {
        p1.getClass();
        p2.getClass();
        this.date = p1;
        this.dateCN = p2;
        this.timeStamp = p3;
        this.isSelect = p5;
        return;
    }

    public static synthetic com.yunke.lib_common.calendar.CalendarBean copy$default(com.yunke.lib_common.calendar.CalendarBean p0, String p1, String p2, long p3, boolean p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.date;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.dateCN;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.timeStamp;
        }
        if ((p6 & 8) != 0) {
            p5 = p0.isSelect;
        }
        return p0.copy(p1, p2, p3, p5);
    }

    public final String component1()
    {
        return this.date;
    }

    public final String component2()
    {
        return this.dateCN;
    }

    public final long component3()
    {
        return this.timeStamp;
    }

    public final boolean component4()
    {
        return this.isSelect;
    }

    public final com.yunke.lib_common.calendar.CalendarBean copy(String p1, String p2, long p3, boolean p5)
    {
        p1.getClass();
        p2.getClass();
        return new com.yunke.lib_common.calendar.CalendarBean(p1, p2, p3, p5);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_common.calendar.CalendarBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.date, ((com.yunke.lib_common.calendar.CalendarBean) p8).date)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.dateCN, ((com.yunke.lib_common.calendar.CalendarBean) p8).dateCN)) {
                        if (this.timeStamp == ((com.yunke.lib_common.calendar.CalendarBean) p8).timeStamp) {
                            if (this.isSelect == ((com.yunke.lib_common.calendar.CalendarBean) p8).isSelect) {
                                return 1;
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getDate()
    {
        return this.date;
    }

    public final String getDateCN()
    {
        return this.dateCN;
    }

    public final long getTimeStamp()
    {
        return this.timeStamp;
    }

    public int hashCode()
    {
        return (Boolean.hashCode(this.isSelect) + ee.b(ax3.b((this.date.hashCode() * 31), 31, this.dateCN), 31, this.timeStamp));
    }

    public final boolean isInterval()
    {
        return this.isInterval;
    }

    public final boolean isSelect()
    {
        return this.isSelect;
    }

    public final void setInterval(boolean p1)
    {
        this.isInterval = p1;
        return;
    }

    public final void setSelect(boolean p1)
    {
        this.isSelect = p1;
        return;
    }

    public final void setTimeStamp(long p1)
    {
        this.timeStamp = p1;
        return;
    }

    public String toString()
    {
        long v2 = this.timeStamp;
        String v7_3 = this.isSelect;
        StringBuilder v0_1 = qq0.m("CalendarBean(date=", this.date, ", dateCN=", this.dateCN, ", timeStamp=");
        v0_1.append(v2);
        v0_1.append(", isSelect=");
        v0_1.append(v7_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
