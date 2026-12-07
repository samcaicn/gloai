package com.yunke.module_api.bean;
public final class TimelinePage implements java.io.Serializable {
    private final java.util.List list;
    private final String nextEndTime;

    public TimelinePage()
    {
        this(0, 0, 3, 0);
        return;
    }

    public TimelinePage(java.util.List p1, String p2)
    {
        p1.getClass();
        this.list = p1;
        this.nextEndTime = p2;
        return;
    }

    public synthetic TimelinePage(java.util.List p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.module_api.bean.TimelinePage copy$default(com.yunke.module_api.bean.TimelinePage p0, java.util.List p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.list;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.nextEndTime;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.list;
    }

    public final String component2()
    {
        return this.nextEndTime;
    }

    public final com.yunke.module_api.bean.TimelinePage copy(java.util.List p1, String p2)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.TimelinePage;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TimelinePage)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.module_api.bean.TimelinePage) p5).list)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nextEndTime, ((com.yunke.module_api.bean.TimelinePage) p5).nextEndTime)) {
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

    public final java.util.List getList()
    {
        return this.list;
    }

    public final String getNextEndTime()
    {
        return this.nextEndTime;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (this.list.hashCode() * 31);
        int v1_1 = this.nextEndTime;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public String toString()
    {
        String v0_0 = this.list;
        String v3_1 = this.nextEndTime;
        StringBuilder v1_1 = new StringBuilder("TimelinePage(list=");
        v1_1.append(v0_0);
        v1_1.append(", nextEndTime=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
