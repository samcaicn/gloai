package com.yunke.home.model.vo;
public final class GetWorksModel {
    private int pageNum;
    private int pageSize;

    public GetWorksModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public GetWorksModel(int p1, int p2)
    {
        this.pageNum = p1;
        this.pageSize = p2;
        return;
    }

    public synthetic GetWorksModel(int p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        if ((p3 & 2) != 0) {
            p2 = 100;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.home.model.vo.GetWorksModel copy$default(com.yunke.home.model.vo.GetWorksModel p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.pageNum;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.pageSize;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.pageNum;
    }

    public final int component2()
    {
        return this.pageSize;
    }

    public final com.yunke.home.model.vo.GetWorksModel copy(int p1, int p2)
    {
        this = new com.yunke.home.model.vo.GetWorksModel;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.GetWorksModel)) {
                if (this.pageNum == ((com.yunke.home.model.vo.GetWorksModel) p5).pageNum) {
                    if (this.pageSize == ((com.yunke.home.model.vo.GetWorksModel) p5).pageSize) {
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
        return ((Integer.hashCode(this.pageNum) * 31) + Integer.hashCode(this.pageSize));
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
        String v0_0 = this.pageNum;
        String v3_1 = this.pageSize;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("GetWorksModel(pageNum=");
        v1_1.append(v0_0);
        v1_1.append(", pageSize=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
