package com.yunke.common.net.request;
public final class TodayFriendsBody implements com.yunke.common.net.request.Body {
    private int pageNum;
    private int pageSize;
    private String type;
    private String wxId;

    public TodayFriendsBody()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public TodayFriendsBody(String p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        this.wxId = p2;
        this.type = p3;
        this.pageNum = p4;
        this.pageSize = p5;
        return;
    }

    public synthetic TodayFriendsBody(String p2, String p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "";
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = 1;
        }
        if ((p6 & 8) != 0) {
            p5 = 10;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.common.net.request.TodayFriendsBody copy$default(com.yunke.common.net.request.TodayFriendsBody p0, String p1, String p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.wxId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.pageNum;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.pageSize;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.wxId;
    }

    public final String component2()
    {
        return this.type;
    }

    public final int component3()
    {
        return this.pageNum;
    }

    public final int component4()
    {
        return this.pageSize;
    }

    public final com.yunke.common.net.request.TodayFriendsBody copy(String p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        return new com.yunke.common.net.request.TodayFriendsBody(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.TodayFriendsBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxId, ((com.yunke.common.net.request.TodayFriendsBody) p5).wxId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.common.net.request.TodayFriendsBody) p5).type)) {
                        if (this.pageNum == ((com.yunke.common.net.request.TodayFriendsBody) p5).pageNum) {
                            if (this.pageSize == ((com.yunke.common.net.request.TodayFriendsBody) p5).pageSize) {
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

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final String getType()
    {
        return this.type;
    }

    public final String getWxId()
    {
        return this.wxId;
    }

    public int hashCode()
    {
        return ((((((this.wxId.hashCode() * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.pageNum)) * 31) + Integer.hashCode(this.pageSize));
    }

    public final void setPageNum(int p1)
    {
        this.pageNum = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.pageSize = p1;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public final void setWxId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wxId = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TodayFriendsBody(wxId=");
        v0_1.append(this.wxId);
        v0_1.append(", type=");
        v0_1.append(this.type);
        v0_1.append(", pageNum=");
        v0_1.append(this.pageNum);
        v0_1.append(", pageSize=");
        v0_1.append(this.pageSize);
        v0_1.append(41);
        return v0_1.toString();
    }
}
