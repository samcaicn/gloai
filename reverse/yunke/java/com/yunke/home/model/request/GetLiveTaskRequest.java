package com.yunke.home.model.request;
public final class GetLiveTaskRequest {
    private final int pageNum;
    private final int pageSize;
    private final int status;

    public GetLiveTaskRequest(int p1, int p2, int p3)
    {
        this.status = p1;
        this.pageNum = p2;
        this.pageSize = p3;
        return;
    }

    public static synthetic com.yunke.home.model.request.GetLiveTaskRequest copy$default(com.yunke.home.model.request.GetLiveTaskRequest p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.status;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.pageNum;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.pageSize;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.status;
    }

    public final int component2()
    {
        return this.pageNum;
    }

    public final int component3()
    {
        return this.pageSize;
    }

    public final com.yunke.home.model.request.GetLiveTaskRequest copy(int p1, int p2, int p3)
    {
        this = new com.yunke.home.model.request.GetLiveTaskRequest;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetLiveTaskRequest)) {
                if (this.status == ((com.yunke.home.model.request.GetLiveTaskRequest) p5).status) {
                    if (this.pageNum == ((com.yunke.home.model.request.GetLiveTaskRequest) p5).pageNum) {
                        if (this.pageSize == ((com.yunke.home.model.request.GetLiveTaskRequest) p5).pageSize) {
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

    public final int getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.status) * 31) + Integer.hashCode(this.pageNum)) * 31) + Integer.hashCode(this.pageSize));
    }

    public String toString()
    {
        String v0_0 = this.status;
        int v1 = this.pageNum;
        String v4_3 = this.pageSize;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("GetLiveTaskRequest(status=");
        v2_1.append(v0_0);
        v2_1.append(", pageNum=");
        v2_1.append(v1);
        v2_1.append(", pageSize=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
