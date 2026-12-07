package com.yunke.home.model.request;
public final class GetReplyConfigRequest {
    private final int pageNum;
    private final int pageSize;

    public GetReplyConfigRequest(int p1, int p2)
    {
        this.pageNum = p1;
        this.pageSize = p2;
        return;
    }

    public static synthetic com.yunke.home.model.request.GetReplyConfigRequest copy$default(com.yunke.home.model.request.GetReplyConfigRequest p0, int p1, int p2, int p3, Object p4)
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

    public final com.yunke.home.model.request.GetReplyConfigRequest copy(int p1, int p2)
    {
        this = new com.yunke.home.model.request.GetReplyConfigRequest;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetReplyConfigRequest)) {
                if (this.pageNum == ((com.yunke.home.model.request.GetReplyConfigRequest) p5).pageNum) {
                    if (this.pageSize == ((com.yunke.home.model.request.GetReplyConfigRequest) p5).pageSize) {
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

    public String toString()
    {
        String v0_0 = this.pageNum;
        String v3_1 = this.pageSize;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("GetReplyConfigRequest(pageNum=");
        v1_1.append(v0_0);
        v1_1.append(", pageSize=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
