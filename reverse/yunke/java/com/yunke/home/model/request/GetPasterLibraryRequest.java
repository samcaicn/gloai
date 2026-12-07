package com.yunke.home.model.request;
public final class GetPasterLibraryRequest {
    private final String name;
    private final int pageNum;
    private final int pageSize;

    public GetPasterLibraryRequest(int p1, int p2, String p3)
    {
        this.pageNum = p1;
        this.pageSize = p2;
        this.name = p3;
        return;
    }

    public synthetic GetPasterLibraryRequest(int p1, int p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.home.model.request.GetPasterLibraryRequest copy$default(com.yunke.home.model.request.GetPasterLibraryRequest p0, int p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.pageNum;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.pageSize;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.name;
        }
        return p0.copy(p1, p2, p3);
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

    public final com.yunke.home.model.request.GetPasterLibraryRequest copy(int p1, int p2, String p3)
    {
        this = new com.yunke.home.model.request.GetPasterLibraryRequest;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetPasterLibraryRequest)) {
                if (this.pageNum == ((com.yunke.home.model.request.GetPasterLibraryRequest) p5).pageNum) {
                    if (this.pageSize == ((com.yunke.home.model.request.GetPasterLibraryRequest) p5).pageSize) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.request.GetPasterLibraryRequest) p5).name)) {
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

    public int hashCode()
    {
        int v2_1;
        int v0_5 = (((Integer.hashCode(this.pageNum) * 31) + Integer.hashCode(this.pageSize)) * 31);
        int v2_2 = this.name;
        if (v2_2 != 0) {
            v2_1 = v2_2.hashCode();
        } else {
            v2_1 = 0;
        }
        return (v0_5 + v2_1);
    }

    public String toString()
    {
        String v0_0 = this.pageNum;
        int v1 = this.pageSize;
        String v4_3 = this.name;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("GetPasterLibraryRequest(pageNum=");
        v2_1.append(v0_0);
        v2_1.append(", pageSize=");
        v2_1.append(v1);
        v2_1.append(", name=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
