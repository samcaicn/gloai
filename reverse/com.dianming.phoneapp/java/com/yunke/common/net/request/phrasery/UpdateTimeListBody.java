package com.yunke.common.net.request.phrasery;
public final class UpdateTimeListBody implements com.yunke.common.net.request.Body {
    private String cursor;
    private String updateTimeGt;

    public UpdateTimeListBody()
    {
        this(0, 0, 3, 0);
        return;
    }

    public UpdateTimeListBody(String p1, String p2)
    {
        this.updateTimeGt = p1;
        this.cursor = p2;
        return;
    }

    public synthetic UpdateTimeListBody(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.common.net.request.phrasery.UpdateTimeListBody copy$default(com.yunke.common.net.request.phrasery.UpdateTimeListBody p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.updateTimeGt;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.cursor;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.updateTimeGt;
    }

    public final String component2()
    {
        return this.cursor;
    }

    public final com.yunke.common.net.request.phrasery.UpdateTimeListBody copy(String p2, String p3)
    {
        return new com.yunke.common.net.request.phrasery.UpdateTimeListBody(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.phrasery.UpdateTimeListBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTimeGt, ((com.yunke.common.net.request.phrasery.UpdateTimeListBody) p5).updateTimeGt)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.cursor, ((com.yunke.common.net.request.phrasery.UpdateTimeListBody) p5).cursor)) {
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

    public final String getCursor()
    {
        return this.cursor;
    }

    public final String getUpdateTimeGt()
    {
        return this.updateTimeGt;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.updateTimeGt;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2 = this.cursor;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (v0_3 + v1);
    }

    public final void setCursor(String p1)
    {
        this.cursor = p1;
        return;
    }

    public final void setUpdateTimeGt(String p1)
    {
        this.updateTimeGt = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("UpdateTimeListBody(updateTimeGt=");
        v0_1.append(this.updateTimeGt);
        v0_1.append(", cursor=");
        v0_1.append(this.cursor);
        v0_1.append(41);
        return v0_1.toString();
    }
}
