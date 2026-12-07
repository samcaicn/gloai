package com.yunke.home.model.request;
public final class GetGroupRequest {
    private final String groupId;
    private final int pageNum;
    private final int pageSize;
    private final String source;

    public GetGroupRequest()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public GetGroupRequest(String p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "source");
        this.source = p2;
        this.groupId = p3;
        this.pageNum = p4;
        this.pageSize = p5;
        return;
    }

    public synthetic GetGroupRequest(String p1, String p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = "2";
        }
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        if ((p5 & 4) != 0) {
            p3 = 1;
        }
        if ((p5 & 8) != 0) {
            p4 = 10000;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.request.GetGroupRequest copy$default(com.yunke.home.model.request.GetGroupRequest p0, String p1, String p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.source;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.groupId;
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
        return this.groupId;
    }

    public final int component3()
    {
        return this.pageNum;
    }

    public final int component4()
    {
        return this.pageSize;
    }

    public final com.yunke.home.model.request.GetGroupRequest copy(String p1, String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "source");
        com.yunke.home.model.request.GetGroupRequest v0_1 = new com.yunke.home.model.request.GetGroupRequest;
        v0_1(p1, p2, p3, p4);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetGroupRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.home.model.request.GetGroupRequest) p5).source)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.home.model.request.GetGroupRequest) p5).groupId)) {
                        if (this.pageNum == ((com.yunke.home.model.request.GetGroupRequest) p5).pageNum) {
                            if (this.pageSize == ((com.yunke.home.model.request.GetGroupRequest) p5).pageSize) {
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

    public final String getGroupId()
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

    public final String getSource()
    {
        return this.source;
    }

    public int hashCode()
    {
        int v1_3;
        int v0_6 = (this.source.hashCode() * 31);
        int v1_2 = this.groupId;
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
        String v1 = this.groupId;
        int v2 = this.pageNum;
        String v5_3 = this.pageSize;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("GetGroupRequest(source=");
        v3_1.append(v0_0);
        v3_1.append(", groupId=");
        v3_1.append(v1);
        v3_1.append(", pageNum=");
        v3_1.append(v2);
        v3_1.append(", pageSize=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
