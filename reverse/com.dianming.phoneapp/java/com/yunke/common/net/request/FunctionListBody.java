package com.yunke.common.net.request;
public final class FunctionListBody implements com.yunke.common.net.request.Body {
    private boolean isPage;
    private int pageNum;
    private int pageSize;
    private int type;

    public FunctionListBody()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public FunctionListBody(int p1, int p2, int p3, boolean p4)
    {
        this.type = p1;
        this.pageNum = p2;
        this.pageSize = p3;
        this.isPage = p4;
        return;
    }

    public synthetic FunctionListBody(int p2, int p3, int p4, boolean p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 1;
        }
        if ((p6 & 4) != 0) {
            p4 = 5;
        }
        if ((p6 & 8) != 0) {
            p5 = 1;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.common.net.request.FunctionListBody copy$default(com.yunke.common.net.request.FunctionListBody p0, int p1, int p2, int p3, boolean p4, int p5, Object p6)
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
            p4 = p0.isPage;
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

    public final boolean component4()
    {
        return this.isPage;
    }

    public final com.yunke.common.net.request.FunctionListBody copy(int p2, int p3, int p4, boolean p5)
    {
        return new com.yunke.common.net.request.FunctionListBody(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.FunctionListBody)) {
                if (this.type == ((com.yunke.common.net.request.FunctionListBody) p5).type) {
                    if (this.pageNum == ((com.yunke.common.net.request.FunctionListBody) p5).pageNum) {
                        if (this.pageSize == ((com.yunke.common.net.request.FunctionListBody) p5).pageSize) {
                            if (this.isPage == ((com.yunke.common.net.request.FunctionListBody) p5).isPage) {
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

    public int hashCode()
    {
        int v0_1 = ((((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.pageNum)) * 31) + Integer.hashCode(this.pageSize));
        int v1_1 = this.isPage;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        return ((v0_1 * 31) + v1_1);
    }

    public final boolean isPage()
    {
        return this.isPage;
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

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("FunctionListBody(type=");
        v0_1.append(this.type);
        v0_1.append(", pageNum=");
        v0_1.append(this.pageNum);
        v0_1.append(", pageSize=");
        v0_1.append(this.pageSize);
        v0_1.append(", isPage=");
        v0_1.append(this.isPage);
        v0_1.append(41);
        return v0_1.toString();
    }
}
