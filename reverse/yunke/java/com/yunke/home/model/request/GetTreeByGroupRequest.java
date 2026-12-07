package com.yunke.home.model.request;
public final class GetTreeByGroupRequest {
    private final String name;
    private final int pageNum;
    private final int pageSize;
    private final String pid;
    private final String source;

    public GetTreeByGroupRequest()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public GetTreeByGroupRequest(String p2, String p3, int p4, int p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "source");
        this.source = p2;
        this.pid = p3;
        this.pageNum = p4;
        this.pageSize = p5;
        this.name = p6;
        return;
    }

    public synthetic GetTreeByGroupRequest(String p2, String p3, int p4, int p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = "2";
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 20;
        }
        if ((p7 & 8) != 0) {
            p5 = 1;
        }
        com.yunke.home.model.request.GetTreeByGroupRequest v3_1;
        com.yunke.home.model.request.GetTreeByGroupRequest v5_1;
        String v6_1;
        int v8_2;
        int v7_2;
        String v4_1;
        if ((p7 & 16) == 0) {
            v8_2 = p6;
            v7_2 = p5;
            v5_1 = p3;
            v6_1 = p4;
            v3_1 = this;
            v4_1 = p2;
        } else {
            v8_2 = 0;
            v6_1 = p4;
            v7_2 = p5;
            v4_1 = p2;
            v5_1 = p3;
            v3_1 = this;
        }
        v3_1(v4_1, v5_1, v6_1, v7_2, v8_2);
        return;
    }

    public static synthetic com.yunke.home.model.request.GetTreeByGroupRequest copy$default(com.yunke.home.model.request.GetTreeByGroupRequest p0, String p1, String p2, int p3, int p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.source;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.pid;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.pageNum;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.pageSize;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.name;
        }
        return p0.copy(p1, p2, p3, p4, p5);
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

    public final String component5()
    {
        return this.name;
    }

    public final com.yunke.home.model.request.GetTreeByGroupRequest copy(String p7, String p8, int p9, int p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "source");
        return new com.yunke.home.model.request.GetTreeByGroupRequest(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetTreeByGroupRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.home.model.request.GetTreeByGroupRequest) p5).source)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.pid, ((com.yunke.home.model.request.GetTreeByGroupRequest) p5).pid)) {
                        if (this.pageNum == ((com.yunke.home.model.request.GetTreeByGroupRequest) p5).pageNum) {
                            if (this.pageSize == ((com.yunke.home.model.request.GetTreeByGroupRequest) p5).pageSize) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.request.GetTreeByGroupRequest) p5).name)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getName()
    {
        return this.name;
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
        int v1_5;
        int v0_9 = (this.source.hashCode() * 31);
        int v1_4 = this.pid;
        int v2 = 0;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v0_7 = ((((((v0_9 + v1_5) * 31) + Integer.hashCode(this.pageNum)) * 31) + Integer.hashCode(this.pageSize)) * 31);
        String v3_1 = this.name;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_7 + v2);
    }

    public String toString()
    {
        String v0_0 = this.source;
        String v1 = this.pid;
        int v2 = this.pageNum;
        int v3 = this.pageSize;
        String v6_3 = this.name;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("GetTreeByGroupRequest(source=");
        v4_1.append(v0_0);
        v4_1.append(", pid=");
        v4_1.append(v1);
        v4_1.append(", pageNum=");
        v4_1.append(v2);
        v4_1.append(", pageSize=");
        v4_1.append(v3);
        v4_1.append(", name=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
