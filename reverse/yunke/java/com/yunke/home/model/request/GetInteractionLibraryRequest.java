package com.yunke.home.model.request;
public final class GetInteractionLibraryRequest {
    private final String name;
    private final int pageNum;
    private final int pageSize;
    private final String platform;

    public GetInteractionLibraryRequest(int p1, int p2, String p3, String p4)
    {
        this.pageNum = p1;
        this.pageSize = p2;
        this.name = p3;
        this.platform = p4;
        return;
    }

    public synthetic GetInteractionLibraryRequest(int p2, int p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.home.model.request.GetInteractionLibraryRequest copy$default(com.yunke.home.model.request.GetInteractionLibraryRequest p0, int p1, int p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.pageNum;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.pageSize;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.platform;
        }
        return p0.copy(p1, p2, p3, p4);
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
        return this.name;
    }

    public final String component4()
    {
        return this.platform;
    }

    public final com.yunke.home.model.request.GetInteractionLibraryRequest copy(int p1, int p2, String p3, String p4)
    {
        this = new com.yunke.home.model.request.GetInteractionLibraryRequest;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetInteractionLibraryRequest)) {
                if (this.pageNum == ((com.yunke.home.model.request.GetInteractionLibraryRequest) p5).pageNum) {
                    if (this.pageSize == ((com.yunke.home.model.request.GetInteractionLibraryRequest) p5).pageSize) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.request.GetInteractionLibraryRequest) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.home.model.request.GetInteractionLibraryRequest) p5).platform)) {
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

    public final String getPlatform()
    {
        return this.platform;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_7 = (((Integer.hashCode(this.pageNum) * 31) + Integer.hashCode(this.pageSize)) * 31);
        int v1_3 = this.name;
        int v2 = 0;
        if (v1_3 != 0) {
            v1_0 = v1_3.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_2 = ((v0_7 + v1_0) * 31);
        String v3_1 = this.platform;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        String v0_0 = this.pageNum;
        int v1 = this.pageSize;
        String v2 = this.name;
        String v5_3 = this.platform;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("GetInteractionLibraryRequest(pageNum=");
        v3_1.append(v0_0);
        v3_1.append(", pageSize=");
        v3_1.append(v1);
        v3_1.append(", name=");
        v3_1.append(v2);
        v3_1.append(", platform=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
