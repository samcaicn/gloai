package com.yunke.home.model.request;
public final class GetListByGroupRequest {
    private final int pageNum;
    private final int pageSize;
    private final String pid;
    private final String source;

    public GetListByGroupRequest()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public GetListByGroupRequest(String p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "source");
        this.source = p2;
        this.pid = p3;
        this.pageNum = p4;
        this.pageSize = p5;
        return;
    }

    public synthetic GetListByGroupRequest(String p1, String p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = "2";
        }
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        if ((p5 & 4) != 0) {
            p3 = 20;
        }
        if ((p5 & 8) != 0) {
            p4 = 1;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.request.GetListByGroupRequest copy$default(com.yunke.home.model.request.GetListByGroupRequest p0, String p1, String p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.source;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.pid;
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
        return this.source;
    }

    public final String component2()
    {
        return this.pid;
    }

    public final int component3()
    {
        return this.pageNum;
    }

    public final int component4()
    {
        return this.pageSize;
    }

    public final com.yunke.home.model.request.GetListByGroupRequest copy(String p1, String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "source");
        com.yunke.home.model.request.GetListByGroupRequest v0_1 = new com.yunke.home.model.request.GetListByGroupRequest;
        v0_1(p1, p2, p3, p4);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetListByGroupRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.home.model.request.GetListByGroupRequest) p5).source)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.pid, ((com.yunke.home.model.request.GetListByGroupRequest) p5).pid)) {
                        if (this.pageNum == ((com.yunke.home.model.request.GetListByGroupRequest) p5).pageNum) {
                            if (this.pageSize == ((com.yunke.home.model.request.GetListByGroupRequest) p5).pageSize) {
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

    public final String getPid()
    {
        return this.pid;
    }

    public final String getSource()
    {
        return this.source;
    }

    public int hashCode()
    {
        int v1_3;
        int v0_6 = (this.source.hashCode() * 31);
        int v1_2 = this.pid;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        return (((((v0_6 + v1_3) * 31) + Integer.hashCode(this.pageNum)) * 31) + Integer.hashCode(this.pageSize));
    }

    public String toString()
    {
        String v0_0 = this.source;
        String v1 = this.pid;
        int v2 = this.pageNum;
        String v5_3 = this.pageSize;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("GetListByGroupRequest(source=");
        v3_1.append(v0_0);
        v3_1.append(", pid=");
        v3_1.append(v1);
        v3_1.append(", pageNum=");
        v3_1.append(v2);
        v3_1.append(", pageSize=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
