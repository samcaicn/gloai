package com.yunke.home.model.request;
public final class GoodsListRequest {
    private final String firstCategory;
    private final String name;
    private final int pageNum;
    private final int pageSize;
    private final String secondCategory;

    public GoodsListRequest()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public GoodsListRequest(String p1, String p2, String p3, int p4, int p5)
    {
        this.name = p1;
        this.firstCategory = p2;
        this.secondCategory = p3;
        this.pageNum = p4;
        this.pageSize = p5;
        return;
    }

    public synthetic GoodsListRequest(String p2, String p3, String p4, int p5, int p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 1;
        }
        if ((p7 & 16) != 0) {
            p6 = 20;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.home.model.request.GoodsListRequest copy$default(com.yunke.home.model.request.GoodsListRequest p0, String p1, String p2, String p3, int p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.firstCategory;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.secondCategory;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.pageNum;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.pageSize;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.firstCategory;
    }

    public final String component3()
    {
        return this.secondCategory;
    }

    public final int component4()
    {
        return this.pageNum;
    }

    public final int component5()
    {
        return this.pageSize;
    }

    public final com.yunke.home.model.request.GoodsListRequest copy(String p1, String p2, String p3, int p4, int p5)
    {
        return new com.yunke.home.model.request.GoodsListRequest(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GoodsListRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.request.GoodsListRequest) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.firstCategory, ((com.yunke.home.model.request.GoodsListRequest) p5).firstCategory)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.secondCategory, ((com.yunke.home.model.request.GoodsListRequest) p5).secondCategory)) {
                            if (this.pageNum == ((com.yunke.home.model.request.GoodsListRequest) p5).pageNum) {
                                if (this.pageSize == ((com.yunke.home.model.request.GoodsListRequest) p5).pageSize) {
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

    public final String getFirstCategory()
    {
        return this.firstCategory;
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

    public final String getSecondCategory()
    {
        return this.secondCategory;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.name;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        String v2_0;
        int v0_9 = (v0_8 * 31);
        String v2_2 = this.firstCategory;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_9 + v2_0) * 31);
        String v2_1 = this.secondCategory;
        if (v2_1 != null) {
            v1_0 = v2_1.hashCode();
        }
        return (((((v0_2 + v1_0) * 31) + Integer.hashCode(this.pageNum)) * 31) + Integer.hashCode(this.pageSize));
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v1 = this.firstCategory;
        String v2 = this.secondCategory;
        int v3 = this.pageNum;
        String v6_3 = this.pageSize;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("GoodsListRequest(name=");
        v4_1.append(v0_0);
        v4_1.append(", firstCategory=");
        v4_1.append(v1);
        v4_1.append(", secondCategory=");
        v4_1.append(v2);
        v4_1.append(", pageNum=");
        v4_1.append(v3);
        v4_1.append(", pageSize=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
