package com.yunke.common.net.request.phrasery;
public final class GroupListBody implements com.yunke.common.net.request.Body {
    private Integer groupId;
    private boolean isPage;
    private int pageNum;
    private int pageSize;

    public GroupListBody()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public GroupListBody(int p1, int p2, boolean p3, Integer p4)
    {
        this.pageNum = p1;
        this.pageSize = p2;
        this.isPage = p3;
        this.groupId = p4;
        return;
    }

    public synthetic GroupListBody(int p2, int p3, boolean p4, Integer p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 1;
        }
        if ((p6 & 2) != 0) {
            p3 = 5;
        }
        if ((p6 & 4) != 0) {
            p4 = 1;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.common.net.request.phrasery.GroupListBody copy$default(com.yunke.common.net.request.phrasery.GroupListBody p0, int p1, int p2, boolean p3, Integer p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.pageNum;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.pageSize;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.isPage;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.groupId;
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

    public final boolean component3()
    {
        return this.isPage;
    }

    public final Integer component4()
    {
        return this.groupId;
    }

    public final com.yunke.common.net.request.phrasery.GroupListBody copy(int p2, int p3, boolean p4, Integer p5)
    {
        return new com.yunke.common.net.request.phrasery.GroupListBody(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.phrasery.GroupListBody)) {
                if (this.pageNum == ((com.yunke.common.net.request.phrasery.GroupListBody) p5).pageNum) {
                    if (this.pageSize == ((com.yunke.common.net.request.phrasery.GroupListBody) p5).pageSize) {
                        if (this.isPage == ((com.yunke.common.net.request.phrasery.GroupListBody) p5).isPage) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.common.net.request.phrasery.GroupListBody) p5).groupId)) {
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

    public final Integer getGroupId()
    {
        return this.groupId;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public int hashCode()
    {
        int v0_6 = ((Integer.hashCode(this.pageNum) * 31) + Integer.hashCode(this.pageSize));
        int v1_0 = this.isPage;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        int v1_2;
        int v0_2 = (((v0_6 * 31) + v1_0) * 31);
        int v1_1 = this.groupId;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public final boolean isPage()
    {
        return this.isPage;
    }

    public final void setGroupId(Integer p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setPage(boolean p1)
    {
        this.isPage = p1;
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

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("GroupListBody(pageNum=");
        v0_1.append(this.pageNum);
        v0_1.append(", pageSize=");
        v0_1.append(this.pageSize);
        v0_1.append(", isPage=");
        v0_1.append(this.isPage);
        v0_1.append(", groupId=");
        v0_1.append(this.groupId);
        v0_1.append(41);
        return v0_1.toString();
    }
}
