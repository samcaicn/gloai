package com.yunke.repository.model;
public final class SZYGTWOKEYModelTwo {
    private String Authorization;
    private String expireTime;

    public SZYGTWOKEYModelTwo()
    {
        this(0, 0, 3, 0);
        return;
    }

    public SZYGTWOKEYModelTwo(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "Authorization");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "expireTime");
        this.Authorization = p2;
        this.expireTime = p3;
        return;
    }

    public synthetic SZYGTWOKEYModelTwo(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.SZYGTWOKEYModelTwo copy$default(com.yunke.repository.model.SZYGTWOKEYModelTwo p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.Authorization;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.expireTime;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.Authorization;
    }

    public final String component2()
    {
        return this.expireTime;
    }

    public final com.yunke.repository.model.SZYGTWOKEYModelTwo copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "Authorization");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "expireTime");
        return new com.yunke.repository.model.SZYGTWOKEYModelTwo(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.SZYGTWOKEYModelTwo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.Authorization, ((com.yunke.repository.model.SZYGTWOKEYModelTwo) p5).Authorization)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.expireTime, ((com.yunke.repository.model.SZYGTWOKEYModelTwo) p5).expireTime)) {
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

    public final String getAuthorization()
    {
        return this.Authorization;
    }

    public final String getExpireTime()
    {
        return this.expireTime;
    }

    public int hashCode()
    {
        return ((this.Authorization.hashCode() * 31) + this.expireTime.hashCode());
    }

    public final void setAuthorization(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.Authorization = p2;
        return;
    }

    public final void setExpireTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.expireTime = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.Authorization;
        String v1 = this.expireTime;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("SZYGTWOKEYModelTwo(Authorization=");
        v2_1.append(v0_0);
        v2_1.append(", expireTime=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
