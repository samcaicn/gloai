package com.yunke.home.model.request;
public final class GetPasterLibraryItemRequest {
    private final String groupId;
    private final int pageNum;
    private final int pageSize;

    public GetPasterLibraryItemRequest(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "groupId");
        this.groupId = p2;
        this.pageNum = p3;
        this.pageSize = p4;
        return;
    }

    public static synthetic com.yunke.home.model.request.GetPasterLibraryItemRequest copy$default(com.yunke.home.model.request.GetPasterLibraryItemRequest p0, String p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.groupId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.pageNum;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.pageSize;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.groupId;
    }

    public final int component2()
    {
        return this.pageNum;
    }

    public final int component3()
    {
        return this.pageSize;
    }

    public final com.yunke.home.model.request.GetPasterLibraryItemRequest copy(String p1, int p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "groupId");
        com.yunke.home.model.request.GetPasterLibraryItemRequest v0_1 = new com.yunke.home.model.request.GetPasterLibraryItemRequest;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetPasterLibraryItemRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.home.model.request.GetPasterLibraryItemRequest) p5).groupId)) {
                    if (this.pageNum == ((com.yunke.home.model.request.GetPasterLibraryItemRequest) p5).pageNum) {
                        if (this.pageSize == ((com.yunke.home.model.request.GetPasterLibraryItemRequest) p5).pageSize) {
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

    public int hashCode()
    {
        return ((((this.groupId.hashCode() * 31) + Integer.hashCode(this.pageNum)) * 31) + Integer.hashCode(this.pageSize));
    }

    public String toString()
    {
        String v0_0 = this.groupId;
        int v1 = this.pageNum;
        String v4_3 = this.pageSize;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("GetPasterLibraryItemRequest(groupId=");
        v2_1.append(v0_0);
        v2_1.append(", pageNum=");
        v2_1.append(v1);
        v2_1.append(", pageSize=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
