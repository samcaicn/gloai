package com.yunke.module_api.bean;
public final class TakeoverPeriodBean implements java.io.Serializable {
    private String endTime;
    private String startTime;
    private java.util.List weekdays;

    public TakeoverPeriodBean(java.util.List p1, String p2, String p3)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        this.weekdays = p1;
        this.startTime = p2;
        this.endTime = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.TakeoverPeriodBean copy$default(com.yunke.module_api.bean.TakeoverPeriodBean p0, java.util.List p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.weekdays;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.startTime;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.endTime;
        }
        return p0.copy(p1, p2, p3);
    }

    public final java.util.List component1()
    {
        return this.weekdays;
    }

    public final String component2()
    {
        return this.startTime;
    }

    public final String component3()
    {
        return this.endTime;
    }

    public final com.yunke.module_api.bean.TakeoverPeriodBean copy(java.util.List p1, String p2, String p3)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        this = new com.yunke.module_api.bean.TakeoverPeriodBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TakeoverPeriodBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.weekdays, ((com.yunke.module_api.bean.TakeoverPeriodBean) p5).weekdays)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.startTime, ((com.yunke.module_api.bean.TakeoverPeriodBean) p5).startTime)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.endTime, ((com.yunke.module_api.bean.TakeoverPeriodBean) p5).endTime)) {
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
            return 1;
        }
    }

    public final String getEndTime()
    {
        return this.endTime;
    }

    public final String getStartTime()
    {
        return this.startTime;
    }

    public final java.util.List getWeekdays()
    {
        return this.weekdays;
    }

    public int hashCode()
    {
        return (this.endTime.hashCode() + ax3.b((this.weekdays.hashCode() * 31), 31, this.startTime));
    }

    public final void setEndTime(String p1)
    {
        p1.getClass();
        this.endTime = p1;
        return;
    }

    public final void setStartTime(String p1)
    {
        p1.getClass();
        this.startTime = p1;
        return;
    }

    public final void setWeekdays(java.util.List p1)
    {
        p1.getClass();
        this.weekdays = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.weekdays;
        String v1 = this.startTime;
        String v4_2 = this.endTime;
        StringBuilder v2_1 = new StringBuilder("TakeoverPeriodBean(weekdays=");
        v2_1.append(v0_0);
        v2_1.append(", startTime=");
        v2_1.append(v1);
        v2_1.append(", endTime=");
        return ee.k(v2_1, v4_2, ")");
    }
}
