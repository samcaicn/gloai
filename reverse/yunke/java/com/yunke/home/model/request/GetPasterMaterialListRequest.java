package com.yunke.home.model.request;
public final class GetPasterMaterialListRequest {
    private final String groupId;
    private final int pageNum;
    private final int pageSize;
    private final int source;
    private final int type;

    public GetPasterMaterialListRequest()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public GetPasterMaterialListRequest(int p1, int p2, String p3, int p4, int p5)
    {
        this.type = p1;
        this.source = p2;
        this.groupId = p3;
        this.pageNum = p4;
        this.pageSize = p5;
        return;
    }

    public synthetic GetPasterMaterialListRequest(int p1, int p2, String p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p1 = 3;
        }
        if ((p6 & 2) != 0) {
            p2 = 4;
        }
        if ((p6 & 4) != 0) {
            p3 = 0;
        }
        if ((p6 & 8) != 0) {
            p4 = 1;
        }
        if ((p6 & 16) != 0) {
            p5 = 20;
        }
        this(p1, p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.home.model.request.GetPasterMaterialListRequest copy$default(com.yunke.home.model.request.GetPasterMaterialListRequest p0, int p1, int p2, String p3, int p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.source;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.groupId;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.pageNum;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.pageSize;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final int component1()
    {
        return this.type;
    }

    public final int component2()
    {
        return this.source;
    }

    public final String component3()
    {
        return this.groupId;
    }

    public final int component4()
    {
        return this.pageNum;
    }

    public final int component5()
    {
        return this.pageSize;
    }

    public final com.yunke.home.model.request.GetPasterMaterialListRequest copy(int p1, int p2, String p3, int p4, int p5)
    {
        return new com.yunke.home.model.request.GetPasterMaterialListRequest(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetPasterMaterialListRequest)) {
                if (this.type == ((com.yunke.home.model.request.GetPasterMaterialListRequest) p5).type) {
                    if (this.source == ((com.yunke.home.model.request.GetPasterMaterialListRequest) p5).source) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.home.model.request.GetPasterMaterialListRequest) p5).groupId)) {
                            if (this.pageNum == ((com.yunke.home.model.request.GetPasterMaterialListRequest) p5).pageNum) {
                                if (this.pageSize == ((com.yunke.home.model.request.GetPasterMaterialListRequest) p5).pageSize) {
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

    public final int getSource()
    {
        return this.source;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_9 = (((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.source)) * 31);
        int v1_5 = this.groupId;
        if (v1_5 != 0) {
            v1_0 = v1_5.hashCode();
        } else {
            v1_0 = 0;
        }
        return (((((v0_9 + v1_0) * 31) + Integer.hashCode(this.pageNum)) * 31) + Integer.hashCode(this.pageSize));
    }

    public String toString()
    {
        String v0_0 = this.type;
        int v1 = this.source;
        String v2 = this.groupId;
        int v3 = this.pageNum;
        String v6_3 = this.pageSize;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("GetPasterMaterialListRequest(type=");
        v4_1.append(v0_0);
        v4_1.append(", source=");
        v4_1.append(v1);
        v4_1.append(", groupId=");
        v4_1.append(v2);
        v4_1.append(", pageNum=");
        v4_1.append(v3);
        v4_1.append(", pageSize=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
