package com.yunke.common.net.request;
public final class TodayAccountsBody implements com.yunke.common.net.request.Body {
    private String date;
    private String userId;

    public TodayAccountsBody()
    {
        this(0, 0, 3, 0);
        return;
    }

    public TodayAccountsBody(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "date");
        this.userId = p2;
        this.date = p3;
        return;
    }

    public synthetic TodayAccountsBody(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic com.yunke.common.net.request.TodayAccountsBody copy$default(com.yunke.common.net.request.TodayAccountsBody p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.userId;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.date;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.userId;
    }

    public final String component2()
    {
        return this.date;
    }

    public final com.yunke.common.net.request.TodayAccountsBody copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "date");
        return new com.yunke.common.net.request.TodayAccountsBody(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.TodayAccountsBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.common.net.request.TodayAccountsBody) p5).userId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.date, ((com.yunke.common.net.request.TodayAccountsBody) p5).date)) {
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

    public final String getDate()
    {
        return this.date;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        return ((this.userId.hashCode() * 31) + this.date.hashCode());
    }

    public final void setDate(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.date = p2;
        return;
    }

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TodayAccountsBody(userId=");
        v0_1.append(this.userId);
        v0_1.append(", date=");
        v0_1.append(this.date);
        v0_1.append(41);
        return v0_1.toString();
    }
}
