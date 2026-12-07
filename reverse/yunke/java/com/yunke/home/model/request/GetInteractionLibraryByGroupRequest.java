package com.yunke.home.model.request;
public final class GetInteractionLibraryByGroupRequest {
    private final String action;
    private final String groupId;
    private final int pageNum;
    private final int pageSize;
    private final String platform;

    public GetInteractionLibraryByGroupRequest(int p1, int p2, String p3, String p4, String p5)
    {
        this.pageNum = p1;
        this.pageSize = p2;
        this.action = p3;
        this.groupId = p4;
        this.platform = p5;
        return;
    }

    public synthetic GetInteractionLibraryByGroupRequest(int p2, int p3, String p4, String p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.home.model.request.GetInteractionLibraryByGroupRequest copy$default(com.yunke.home.model.request.GetInteractionLibraryByGroupRequest p0, int p1, int p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.pageNum;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.pageSize;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.action;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.groupId;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.platform;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final int component1()
    {
        return this.pageNum;
    }

    public final int component2()
    {
        return this.pageSize;
    }

    public final String component3()
    {
        return this.action;
    }

    public final String component4()
    {
        return this.groupId;
    }

    public final String component5()
    {
        return this.platform;
    }

    public final com.yunke.home.model.request.GetInteractionLibraryByGroupRequest copy(int p1, int p2, String p3, String p4, String p5)
    {
        return new com.yunke.home.model.request.GetInteractionLibraryByGroupRequest(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetInteractionLibraryByGroupRequest)) {
                if (this.pageNum == ((com.yunke.home.model.request.GetInteractionLibraryByGroupRequest) p5).pageNum) {
                    if (this.pageSize == ((com.yunke.home.model.request.GetInteractionLibraryByGroupRequest) p5).pageSize) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.action, ((com.yunke.home.model.request.GetInteractionLibraryByGroupRequest) p5).action)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.home.model.request.GetInteractionLibraryByGroupRequest) p5).groupId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.home.model.request.GetInteractionLibraryByGroupRequest) p5).platform)) {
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

    public final String getAction()
    {
        return this.action;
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

    public final String getPlatform()
    {
        return this.platform;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_9 = (((Integer.hashCode(this.pageNum) * 31) + Integer.hashCode(this.pageSize)) * 31);
        int v1_5 = this.action;
        int v2 = 0;
        if (v1_5 != 0) {
            v1_0 = v1_5.hashCode();
        } else {
            v1_0 = 0;
        }
        int v1_2;
        int v0_2 = ((v0_9 + v1_0) * 31);
        int v1_1 = this.groupId;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_5 = ((v0_2 + v1_2) * 31);
        String v3_1 = this.platform;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_5 + v2);
    }

    public String toString()
    {
        String v0_0 = this.pageNum;
        int v1 = this.pageSize;
        String v2 = this.action;
        String v3 = this.groupId;
        String v6_3 = this.platform;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("GetInteractionLibraryByGroupRequest(pageNum=");
        v4_1.append(v0_0);
        v4_1.append(", pageSize=");
        v4_1.append(v1);
        v4_1.append(", action=");
        v4_1.append(v2);
        v4_1.append(", groupId=");
        v4_1.append(v3);
        v4_1.append(", platform=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
