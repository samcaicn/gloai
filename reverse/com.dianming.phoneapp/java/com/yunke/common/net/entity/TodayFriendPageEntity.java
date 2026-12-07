package com.yunke.common.net.entity;
public final class TodayFriendPageEntity implements x2.b {
    private java.util.List data;
    private int pageNum;
    private int pageSize;
    private int total;

    public TodayFriendPageEntity()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public TodayFriendPageEntity(int p1, int p2, int p3, java.util.List p4)
    {
        this.pageNum = p1;
        this.pageSize = p2;
        this.total = p3;
        this.data = p4;
        return;
    }

    public synthetic TodayFriendPageEntity(int p2, int p3, int p4, java.util.List p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.common.net.entity.TodayFriendPageEntity copy$default(com.yunke.common.net.entity.TodayFriendPageEntity p0, int p1, int p2, int p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.pageNum;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.pageSize;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.total;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.data;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.pageNum;
    }

    public final int component2()
    {
        return this.pageSize;
    }

    public final int component3()
    {
        return this.total;
    }

    public final java.util.List component4()
    {
        return this.data;
    }

    public final com.yunke.common.net.entity.TodayFriendPageEntity copy(int p2, int p3, int p4, java.util.List p5)
    {
        return new com.yunke.common.net.entity.TodayFriendPageEntity(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.TodayFriendPageEntity)) {
                if (this.pageNum == ((com.yunke.common.net.entity.TodayFriendPageEntity) p5).pageNum) {
                    if (this.pageSize == ((com.yunke.common.net.entity.TodayFriendPageEntity) p5).pageSize) {
                        if (this.total == ((com.yunke.common.net.entity.TodayFriendPageEntity) p5).total) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.common.net.entity.TodayFriendPageEntity) p5).data)) {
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

    public final java.util.List getData()
    {
        return this.data;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final int getTotal()
    {
        return this.total;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((Integer.hashCode(this.pageNum) * 31) + Integer.hashCode(this.pageSize)) * 31) + Integer.hashCode(this.total)) * 31);
        int v1_1 = this.data;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public final void setData(java.util.List p1)
    {
        this.data = p1;
        return;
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

    public final void setTotal(int p1)
    {
        this.total = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TodayFriendPageEntity(pageNum=");
        v0_1.append(this.pageNum);
        v0_1.append(", pageSize=");
        v0_1.append(this.pageSize);
        v0_1.append(", total=");
        v0_1.append(this.total);
        v0_1.append(", data=");
        v0_1.append(this.data);
        v0_1.append(41);
        return v0_1.toString();
    }
}
