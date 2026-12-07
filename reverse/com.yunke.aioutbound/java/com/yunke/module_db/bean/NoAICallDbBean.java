package com.yunke.module_db.bean;
public final class NoAICallDbBean implements java.io.Serializable {
    private long endTime;
    private long id;
    private final String phone;
    private final long startTime;

    public NoAICallDbBean(String p1, long p2, long p4)
    {
        p1.getClass();
        this.phone = p1;
        this.startTime = p2;
        this.endTime = p4;
        return;
    }

    public synthetic NoAICallDbBean(String p7, long p8, long p10, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 4) != 0) {
            p10 = 0;
        }
        this(p7, p8, p10);
        return;
    }

    public static synthetic com.yunke.module_db.bean.NoAICallDbBean copy$default(com.yunke.module_db.bean.NoAICallDbBean p0, String p1, long p2, long p4, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.phone;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.startTime;
        }
        if ((p6 & 4) != 0) {
            p4 = p0.endTime;
        }
        return p0.copy(p1, p2, p4);
    }

    public final String component1()
    {
        return this.phone;
    }

    public final long component2()
    {
        return this.startTime;
    }

    public final long component3()
    {
        return this.endTime;
    }

    public final com.yunke.module_db.bean.NoAICallDbBean copy(String p1, long p2, long p4)
    {
        p1.getClass();
        return new com.yunke.module_db.bean.NoAICallDbBean(p1, p2, p4);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_db.bean.NoAICallDbBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.module_db.bean.NoAICallDbBean) p8).phone)) {
                    if (this.startTime == ((com.yunke.module_db.bean.NoAICallDbBean) p8).startTime) {
                        if (this.endTime == ((com.yunke.module_db.bean.NoAICallDbBean) p8).endTime) {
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

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final long getStartTime()
    {
        return this.startTime;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.endTime) + ee.b((this.phone.hashCode() * 31), 31, this.startTime));
    }

    public final void setEndTime(long p1)
    {
        this.endTime = p1;
        return;
    }

    public final void setId(long p1)
    {
        this.id = p1;
        return;
    }

    public String toString()
    {
        long v3 = this.endTime;
        String v6_3 = ec4.g(this.startTime, "NoAICallDbBean(phone=", this.phone, ", startTime=");
        v6_3.append(", endTime=");
        v6_3.append(v3);
        v6_3.append(")");
        return v6_3.toString();
    }
}
