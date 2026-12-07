package com.yunke.home.model.request;
public final class ScriptLibraryListRequest {
    private final Integer categoryId;
    private final boolean isPage;
    private final String keyword;
    private final int pageNum;
    private final int pageSize;
    private final String title;

    public ScriptLibraryListRequest()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public ScriptLibraryListRequest(int p1, int p2, boolean p3, Integer p4, String p5, String p6)
    {
        this.pageNum = p1;
        this.pageSize = p2;
        this.isPage = p3;
        this.categoryId = p4;
        this.title = p5;
        this.keyword = p6;
        return;
    }

    public synthetic ScriptLibraryListRequest(int p2, int p3, boolean p4, Integer p5, String p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 1;
        }
        if ((p8 & 2) != 0) {
            p3 = 20;
        }
        if ((p8 & 4) != 0) {
            p4 = 1;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.home.model.request.ScriptLibraryListRequest copy$default(com.yunke.home.model.request.ScriptLibraryListRequest p0, int p1, int p2, boolean p3, Integer p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.pageNum;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.pageSize;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.isPage;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.categoryId;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.title;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.keyword;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final int component1()
    {
        return this.pageNum;
    }

    public final int component2()
    {
        return this.pageSize;
    }

    public final boolean component3()
    {
        return this.isPage;
    }

    public final Integer component4()
    {
        return this.categoryId;
    }

    public final String component5()
    {
        return this.title;
    }

    public final String component6()
    {
        return this.keyword;
    }

    public final com.yunke.home.model.request.ScriptLibraryListRequest copy(int p1, int p2, boolean p3, Integer p4, String p5, String p6)
    {
        return new com.yunke.home.model.request.ScriptLibraryListRequest(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.ScriptLibraryListRequest)) {
                if (this.pageNum == ((com.yunke.home.model.request.ScriptLibraryListRequest) p5).pageNum) {
                    if (this.pageSize == ((com.yunke.home.model.request.ScriptLibraryListRequest) p5).pageSize) {
                        if (this.isPage == ((com.yunke.home.model.request.ScriptLibraryListRequest) p5).isPage) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.categoryId, ((com.yunke.home.model.request.ScriptLibraryListRequest) p5).categoryId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.home.model.request.ScriptLibraryListRequest) p5).title)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.keyword, ((com.yunke.home.model.request.ScriptLibraryListRequest) p5).keyword)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final Integer getCategoryId()
    {
        return this.categoryId;
    }

    public final String getKeyword()
    {
        return this.keyword;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((Integer.hashCode(this.pageNum) * 31) + Integer.hashCode(this.pageSize)) * 31) + Boolean.hashCode(this.isPage)) * 31);
        int v1_1 = this.categoryId;
        int v2 = 0;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        int v1_3 = this.title;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v0_7 = ((v0_5 + v1_4) * 31);
        String v3_1 = this.keyword;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_7 + v2);
    }

    public final boolean isPage()
    {
        return this.isPage;
    }

    public String toString()
    {
        String v0_0 = this.pageNum;
        int v1 = this.pageSize;
        boolean v2 = this.isPage;
        Integer v3 = this.categoryId;
        String v4 = this.title;
        String v7_3 = this.keyword;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("ScriptLibraryListRequest(pageNum=");
        v5_1.append(v0_0);
        v5_1.append(", pageSize=");
        v5_1.append(v1);
        v5_1.append(", isPage=");
        v5_1.append(v2);
        v5_1.append(", categoryId=");
        v5_1.append(v3);
        v5_1.append(", title=");
        v5_1.append(v4);
        v5_1.append(", keyword=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
