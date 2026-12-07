package com.yunke.common.net.request;
public final class NoReplyCusBody implements com.yunke.common.net.request.Body {
    private int pageNum;
    private int pageSize;
    private int type;
    private String userWxId;

    public NoReplyCusBody()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public NoReplyCusBody(int p2, int p3, int p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userWxId");
        this.type = p2;
        this.pageNum = p3;
        this.pageSize = p4;
        this.userWxId = p5;
        return;
    }

    public synthetic NoReplyCusBody(int p2, int p3, int p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 1;
        }
        if ((p6 & 2) != 0) {
            p3 = 1;
        }
        if ((p6 & 4) != 0) {
            p4 = 10;
        }
        if ((p6 & 8) != 0) {
            p5 = "";
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.common.net.request.NoReplyCusBody copy$default(com.yunke.common.net.request.NoReplyCusBody p0, int p1, int p2, int p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.pageNum;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.pageSize;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.userWxId;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.type;
    }

    public final int component2()
    {
        return this.pageNum;
    }

    public final int component3()
    {
        return this.pageSize;
    }

    public final String component4()
    {
        return this.userWxId;
    }

    public final com.yunke.common.net.request.NoReplyCusBody copy(int p2, int p3, int p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userWxId");
        return new com.yunke.common.net.request.NoReplyCusBody(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.NoReplyCusBody)) {
                if (this.type == ((com.yunke.common.net.request.NoReplyCusBody) p5).type) {
                    if (this.pageNum == ((com.yunke.common.net.request.NoReplyCusBody) p5).pageNum) {
                        if (this.pageSize == ((com.yunke.common.net.request.NoReplyCusBody) p5).pageSize) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userWxId, ((com.yunke.common.net.request.NoReplyCusBody) p5).userWxId)) {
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

    public final int getType()
    {
        return this.type;
    }

    public final String getUserWxId()
    {
        return this.userWxId;
    }

    public int hashCode()
    {
        return ((((((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.pageNum)) * 31) + Integer.hashCode(this.pageSize)) * 31) + this.userWxId.hashCode());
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

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public final void setUserWxId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userWxId = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("NoReplyCusBody(type=");
        v0_1.append(this.type);
        v0_1.append(", pageNum=");
        v0_1.append(this.pageNum);
        v0_1.append(", pageSize=");
        v0_1.append(this.pageSize);
        v0_1.append(", userWxId=");
        v0_1.append(this.userWxId);
        v0_1.append(41);
        return v0_1.toString();
    }
}
