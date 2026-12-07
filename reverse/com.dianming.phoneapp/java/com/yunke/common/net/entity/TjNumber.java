package com.yunke.common.net.entity;
public final class TjNumber {
    private String cumulative;
    private String today;

    public TjNumber()
    {
        this(0, 0, 3, 0);
        return;
    }

    public TjNumber(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "cumulative");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "today");
        this.cumulative = p2;
        this.today = p3;
        return;
    }

    public synthetic TjNumber(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "0";
        }
        if ((p4 & 2) != 0) {
            p3 = "0";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.common.net.entity.TjNumber copy$default(com.yunke.common.net.entity.TjNumber p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.cumulative;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.today;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.cumulative;
    }

    public final String component2()
    {
        return this.today;
    }

    public final com.yunke.common.net.entity.TjNumber copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "cumulative");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "today");
        return new com.yunke.common.net.entity.TjNumber(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.TjNumber)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cumulative, ((com.yunke.common.net.entity.TjNumber) p5).cumulative)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.today, ((com.yunke.common.net.entity.TjNumber) p5).today)) {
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

    public final String getCumulative()
    {
        return this.cumulative;
    }

    public final String getToday()
    {
        return this.today;
    }

    public int hashCode()
    {
        return ((this.cumulative.hashCode() * 31) + this.today.hashCode());
    }

    public final void setCumulative(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.cumulative = p2;
        return;
    }

    public final void setToday(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.today = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TjNumber(cumulative=");
        v0_1.append(this.cumulative);
        v0_1.append(", today=");
        v0_1.append(this.today);
        v0_1.append(41);
        return v0_1.toString();
    }
}
