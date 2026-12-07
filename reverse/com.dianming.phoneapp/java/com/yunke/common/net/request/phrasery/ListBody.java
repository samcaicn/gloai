package com.yunke.common.net.request.phrasery;
public final class ListBody implements com.yunke.common.net.request.Body {
    private Integer groupId;
    private boolean isPage;
    private int pageNum;
    private int pageSize;
    private String searchValue;
    private Integer supportMoments;

    public ListBody()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public ListBody(int p1, int p2, boolean p3, Integer p4, Integer p5, String p6)
    {
        this.pageNum = p1;
        this.pageSize = p2;
        this.isPage = p3;
        this.groupId = p4;
        this.supportMoments = p5;
        this.searchValue = p6;
        return;
    }

    public synthetic ListBody(int p2, int p3, boolean p4, Integer p5, Integer p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 1;
        }
        if ((p8 & 2) != 0) {
            p3 = 5;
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
        String v8_2;
        if ((p8 & 32) == 0) {
            v8_2 = p7;
        } else {
            v8_2 = 0;
        }
        this(p2, p3, p4, p5, p6, v8_2);
        return;
    }

    public static synthetic com.yunke.common.net.request.phrasery.ListBody copy$default(com.yunke.common.net.request.phrasery.ListBody p0, int p1, int p2, boolean p3, Integer p4, Integer p5, String p6, int p7, Object p8)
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
            p4 = p0.groupId;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.supportMoments;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.searchValue;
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
        return this.groupId;
    }

    public final Integer component5()
    {
        return this.supportMoments;
    }

    public final String component6()
    {
        return this.searchValue;
    }

    public final com.yunke.common.net.request.phrasery.ListBody copy(int p8, int p9, boolean p10, Integer p11, Integer p12, String p13)
    {
        return new com.yunke.common.net.request.phrasery.ListBody(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.phrasery.ListBody)) {
                if (this.pageNum == ((com.yunke.common.net.request.phrasery.ListBody) p5).pageNum) {
                    if (this.pageSize == ((com.yunke.common.net.request.phrasery.ListBody) p5).pageSize) {
                        if (this.isPage == ((com.yunke.common.net.request.phrasery.ListBody) p5).isPage) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.common.net.request.phrasery.ListBody) p5).groupId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.supportMoments, ((com.yunke.common.net.request.phrasery.ListBody) p5).supportMoments)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.searchValue, ((com.yunke.common.net.request.phrasery.ListBody) p5).searchValue)) {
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

    public final Integer getGroupId()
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

    public final String getSearchValue()
    {
        return this.searchValue;
    }

    public final Integer getSupportMoments()
    {
        return this.supportMoments;
    }

    public int hashCode()
    {
        int v0_10 = ((Integer.hashCode(this.pageNum) * 31) + Integer.hashCode(this.pageSize));
        String v1_0 = this.isPage;
        if (v1_0 != null) {
            v1_0 = 1;
        }
        String v1_2;
        int v0_2 = (((v0_10 * 31) + v1_0) * 31);
        String v1_1 = this.groupId;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        String v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        String v1_3 = this.supportMoments;
        if (v1_3 != null) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v0_7 = ((v0_5 + v1_4) * 31);
        String v1_5 = this.searchValue;
        if (v1_5 != null) {
            v2 = v1_5.hashCode();
        }
        return (v0_7 + v2);
    }

    public final boolean isPage()
    {
        return this.isPage;
    }

    public final void setGroupId(Integer p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setPage(boolean p1)
    {
        this.isPage = p1;
        return;
    }

    public final void setPageNum(int p1)
    {
        this.pageNum = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.pageSize = p1;
        return;
    }

    public final void setSearchValue(String p1)
    {
        this.searchValue = p1;
        return;
    }

    public final void setSupportMoments(Integer p1)
    {
        this.supportMoments = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("ListBody(pageNum=");
        v0_1.append(this.pageNum);
        v0_1.append(", pageSize=");
        v0_1.append(this.pageSize);
        v0_1.append(", isPage=");
        v0_1.append(this.isPage);
        v0_1.append(", groupId=");
        v0_1.append(this.groupId);
        v0_1.append(", supportMoments=");
        v0_1.append(this.supportMoments);
        v0_1.append(", searchValue=");
        v0_1.append(this.searchValue);
        v0_1.append(41);
        return v0_1.toString();
    }
}
