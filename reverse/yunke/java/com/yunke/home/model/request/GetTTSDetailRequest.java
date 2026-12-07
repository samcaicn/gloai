package com.yunke.home.model.request;
public final class GetTTSDetailRequest {
    private final boolean isPage;
    private final String packageId;
    private final Integer pageNum;
    private final Integer pageSize;
    private final int sortType;

    public GetTTSDetailRequest(Integer p2, Integer p3, boolean p4, String p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "packageId");
        this.pageNum = p2;
        this.pageSize = p3;
        this.isPage = p4;
        this.packageId = p5;
        this.sortType = p6;
        return;
    }

    public synthetic GetTTSDetailRequest(Integer p2, Integer p3, boolean p4, String p5, int p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = Integer.valueOf(20);
        }
        if ((p7 & 2) != 0) {
            p3 = Integer.valueOf(1);
        }
        if ((p7 & 4) != 0) {
            p4 = 1;
        }
        if ((p7 & 16) != 0) {
            p6 = 2;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public final String getPackageId()
    {
        return this.packageId;
    }

    public final Integer getPageNum()
    {
        return this.pageNum;
    }

    public final Integer getPageSize()
    {
        return this.pageSize;
    }

    public final int getSortType()
    {
        return this.sortType;
    }

    public final boolean isPage()
    {
        return this.isPage;
    }
}
