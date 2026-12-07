package com.yunke.module_api.bean;
public final class StatisticsDataBean implements java.io.Serializable {
    private final String number;
    private final String title;

    public StatisticsDataBean(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.title = p1;
        this.number = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.StatisticsDataBean copy$default(com.yunke.module_api.bean.StatisticsDataBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.number;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.title;
    }

    public final String component2()
    {
        return this.number;
    }

    public final com.yunke.module_api.bean.StatisticsDataBean copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_api.bean.StatisticsDataBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.StatisticsDataBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.module_api.bean.StatisticsDataBean) p5).title)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.number, ((com.yunke.module_api.bean.StatisticsDataBean) p5).number)) {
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
            return 1;
        }
    }

    public final String getNumber()
    {
        return this.number;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        return (this.number.hashCode() + (this.title.hashCode() * 31));
    }

    public String toString()
    {
        return s12.k("StatisticsDataBean(title=", this.title, ", number=", this.number, ")");
    }
}
